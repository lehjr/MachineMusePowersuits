package lehjr.powersuits.common.item.module.miningenhancement;

import lehjr.numina.common.capabilities.inventory.modechanging.IModeChangingItem;
import lehjr.numina.common.capabilities.module.blockbreaking.IBlockBreakingModule;
import lehjr.numina.common.capabilities.module.enhancement.MiningEnhancement;
import lehjr.numina.common.capabilities.module.powermodule.IPowerModule;
import lehjr.numina.common.capabilities.module.powermodule.ModuleCategory;
import lehjr.numina.common.capabilities.module.powermodule.ModuleTarget;
import lehjr.numina.common.capabilities.module.rightclick.IRightClickModule;
import lehjr.numina.common.capabilities.render.chameleon.IChameleon;
import lehjr.numina.common.capabilities.render.highlight.IHighlight;
import lehjr.numina.common.constants.ModuleProperties;
import lehjr.numina.common.registration.NuminaCapabilities;
import lehjr.numina.common.utils.ElectricItemUtils;
import lehjr.numina.common.utils.TagUtils;
import lehjr.numina.common.utils.block.CheckBlocksFrom;
import lehjr.numina.common.utils.block.CheckOreBlocksFrom;
import lehjr.powersuits.common.config.module.MiningEnhancementModuleConfig;
import lehjr.powersuits.common.item.module.AbstractPowerModule;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.NonNullList;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import net.minecraftforge.common.util.LazyOptional;

import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.IntStream;

public class SelectiveMiner extends AbstractPowerModule {

    @Nullable
    @Override
    public ICapabilityProvider initCapabilities(ItemStack stack, @Nullable CompoundTag nbt) {
        return new CapProvider(stack);
    }

    public static class CapProvider implements ICapabilityProvider {
        private final Enhancement miningEnhancement;
        private final LazyOptional<IPowerModule> powerModuleHolder;

        public CapProvider(@Nonnull ItemStack module) {
            this.miningEnhancement = new Enhancement(module);
            this.powerModuleHolder = LazyOptional.of(() -> {
                miningEnhancement.loadCapValues();
                return miningEnhancement;
            });
        }

        public static class Enhancement extends MiningEnhancement implements IRightClickModule, IHighlight, IChameleon {
            public Enhancement(@Nonnull ItemStack module) {
                super(module, ModuleCategory.MINING_ENHANCEMENT, ModuleTarget.TOOLONLY);
                addBaseProperty(ModuleProperties.ENERGY_CONSUMPTION, MiningEnhancementModuleConfig.selectiveMinerModuleEnergyConsumptionBase, "FE");
                addBaseProperty(ModuleProperties.HARVEST_SPEED, MiningEnhancementModuleConfig.selectiveMinerModuleHarvestSpeedBase, "x");
                addTradeoffProperty(ModuleProperties.OVERCLOCK, ModuleProperties.ENERGY_CONSUMPTION, MiningEnhancementModuleConfig.selectiveMinerModuleEnergyConsumptionOverclockMultiplier);
                addTradeoffProperty(ModuleProperties.OVERCLOCK, ModuleProperties.HARVEST_SPEED, MiningEnhancementModuleConfig.selectiveMinerModuleHarvestSpeedOverclockMultiplier);
                addBaseProperty(ModuleProperties.SELECTIVE_MINER_LIMIT, 1);
                addIntTradeoffProperty(ModuleProperties.SELECTIVE_MINER_LIMIT, ModuleProperties.SELECTIVE_MINER_LIMIT, MiningEnhancementModuleConfig.selectiveMinerModuleBlockLimit, "Blocks", 1, 0);
            }

            @Override
            public BlockState getTargetBlockState(Level level) {
                return TagUtils.getModuleBlockState(getModule(), level);
            }

            @Override
            public InteractionResultHolder<ItemStack> use(ItemStack itemStackIn, Level level, Player playerIn, InteractionHand hand) {
                if (level.isClientSide() && playerIn.isShiftKeyDown()) {
                    BlockHitResult rayTraceResult = getPlayerPOVHitResult(level, playerIn, ClipContext.Fluid.NONE);
                    if (rayTraceResult.getType() == HitResult.Type.BLOCK) {
                        setTargetBlockStateByPos(rayTraceResult.getBlockPos());
                    } else if (rayTraceResult.getType() == HitResult.Type.MISS) {
                        setClearTargetBlockState();
                    }
                }
                return super.use(itemStackIn, level, playerIn, hand);
            }

            @Override
            public InteractionResult onItemUseFirst(ItemStack stack, UseOnContext context) {
                Player player = context.getPlayer();
                if (player != null && context.getHand() == InteractionHand.MAIN_HAND && context.getLevel().isClientSide() && player.isShiftKeyDown()) {
                    BlockHitResult rayTraceResult = getPlayerPOVHitResult(context.getLevel(), player, ClipContext.Fluid.NONE);
                    if (rayTraceResult.getType() == HitResult.Type.BLOCK) {
                        setTargetBlockStateByPos(rayTraceResult.getBlockPos());
                    } else if (rayTraceResult.getType() == HitResult.Type.MISS) {
                        setClearTargetBlockState();
                    }
                }
                return super.onItemUseFirst(stack, context);
            }

            @Override
            public int getTier() {
                return 2;
            }

            @Override
            public boolean isAllowed() {
                return MiningEnhancementModuleConfig.selectiveMinerModuleIsAllowed;
            }

            @Override
            public boolean onBlockStartBreak(ItemStack itemStack, BlockHitResult hitResult, Player player, Level level) {
                if (!isModuleOnline()) {
                    return false;
                }

                BlockPos originPos = hitResult.getBlockPos();
                BlockState originState = level.getBlockState(originPos);
                BlockState targetState = getTargetBlockState(level);

                if (!CheckOreBlocksFrom.matchesOreOrBlock(originState, targetState)) {
                    return false;
                }

                if (!player.isCreative() && originState.is(Blocks.BEDROCK)) {
                    return false;
                }

                IModeChangingItem mci = NuminaCapabilities.getModeChangingModularItem(itemStack);
                if (mci == null) {
                    return false;
                }

                NonNullList<IBlockBreakingModule> modules = NonNullList.create();
                IntStream.range(0, mci.getSlots()).forEach(i -> {
                    IPowerModule pm = mci.getModuleCapability(mci.getStackInSlot(i));
                    if (pm instanceof IBlockBreakingModule bm && bm.isModuleOnline()) {
                        modules.add(bm);
                    }
                });

                double playerEnergy = ElectricItemUtils.getPlayerEnergy(player);
                double totalEnergyUsage = 0.0;
                final double moduleEnergyUsage = getEnergyUsage();
                boolean brokeAny = false;

                HashMap<BlockPostionData, Integer> posMap = getBlockPositions(itemStack, hitResult, player, level, modules, playerEnergy);
                for (Map.Entry<BlockPostionData, Integer> entry : posMap.entrySet()) {
                    BlockPostionData blockPosData = entry.getKey();
                    int miningLevel = entry.getValue();
                    if (!blockPosData.canHarvest()) {
                        continue;
                    }

                    BlockPos blockPos = blockPosData.pos().immutable();
                    BlockState blockState = level.getBlockState(blockPos);
                    if (blockState.isAir() || (!player.isCreative() && blockState.is(Blocks.BEDROCK))) {
                        continue;
                    }

                    if (!player.isCreative()) {
                        BlockEntity blockEntity = level.getBlockEntity(blockPos);
                        Block.dropResources(blockState, level, blockPos, blockEntity, player, itemStack);
                    }
                    level.destroyBlock(blockPos, false, player, 512);
                    brokeAny = true;

                    if (!player.isCreative() && blockPosData.bbm() != null) {
                        if (miningLevel > 0) {
                            totalEnergyUsage += blockPosData.bbm().getEnergyUsage();
                        }
                        if (miningLevel > 1) {
                            totalEnergyUsage += moduleEnergyUsage;
                        }
                    }
                }

                if (totalEnergyUsage > 0) {
                    ElectricItemUtils.drainPlayerEnergy(player, totalEnergyUsage, false);
                }
                return brokeAny;
            }

            @Override
            public double getEnergyUsage() {
                return applyPropertyModifiers(ModuleProperties.ENERGY_CONSUMPTION);
            }

            public HashMap<BlockPostionData, Integer> getBlockPositions(@Nonnull ItemStack tool, @Nonnull BlockHitResult result, @Nonnull Player player, @Nonnull Level level, NonNullList<IBlockBreakingModule> modules, double playerEnergy) {
                HashMap<BlockPostionData, Integer> retMap = new HashMap<>();
                if (modules.isEmpty()) {
                    return retMap;
                }
                int blockLimit = (int) applyPropertyModifiers(ModuleProperties.SELECTIVE_MINER_LIMIT);
                double playerEnergyRemaining = playerEnergy;
                BlockPos pos = result.getBlockPos();
                BlockState state = level.getBlockState(pos);
                BlockState targetState = getTargetBlockState(level);
                if (!CheckOreBlocksFrom.matchesOreOrBlock(state, targetState)) {
                    return retMap;
                }

                IBlockBreakingModule bbm = null;
                for (IBlockBreakingModule module : modules) {
                    if (module.canHarvestBlock(ItemStack.EMPTY, state, player, pos, playerEnergyRemaining)) {
                        bbm = module;
                        break;
                    }
                }
                if (bbm == null && !state.requiresCorrectToolForDrops()) {
                    bbm = modules.stream()
                            .filter(module -> module.getEnergyUsage() <= playerEnergy)
                            .min(Comparator.comparingDouble(IBlockBreakingModule::getEnergyUsage))
                            .orElse(null);
                }
                if (bbm == null) {
                    return retMap;
                }
                double energyUsage = bbm.getEnergyUsage() + getEnergyUsage();
                CheckBlocksFrom bcf = new CheckOreBlocksFrom(pos, blockLimit);
                NonNullList<BlockPos> matches = bcf.startCheck(level);
                for (BlockPos posCheck : matches) {
                    if (player.isCreative()) {
                        retMap.put(new BlockPostionData(posCheck, true, null), 2);
                    } else if (playerEnergyRemaining >= energyUsage) {
                        retMap.put(new BlockPostionData(posCheck, true, bbm), 2);
                        playerEnergyRemaining -= energyUsage;
                    } else {
                        break;
                    }
                }
                return retMap;
            }
        }
        @Override
        @Nonnull
        public <T> LazyOptional<T> getCapability(@Nonnull final Capability<T> capability, final @Nullable Direction side) {
            final LazyOptional<T> powerModuleCapability = NuminaCapabilities.Module.POWER_MODULE.orEmpty(capability, powerModuleHolder);
            if (powerModuleCapability.isPresent()) {
                return powerModuleCapability;
            }
            return LazyOptional.empty();
        }
    }
}