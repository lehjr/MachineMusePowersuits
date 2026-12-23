package lehjr.powersuits.common.item.module.miningenhancement;

import lehjr.numina.common.capabilities.inventory.modechanging.IModeChangingItem;
import lehjr.numina.common.capabilities.module.blockbreaking.IBlockBreakingModule;
import lehjr.numina.common.capabilities.module.enhancement.MiningEnhancement;
import lehjr.numina.common.capabilities.module.powermodule.IPowerModule;
import lehjr.numina.common.capabilities.module.powermodule.ModuleCategory;
import lehjr.numina.common.capabilities.module.powermodule.ModuleTarget;
import lehjr.numina.common.capabilities.render.highlight.IHighlight;
import lehjr.numina.common.constants.ModuleProperties;
import lehjr.numina.common.registration.NuminaCapabilities;
import lehjr.numina.common.utils.ElectricItemUtils;
import lehjr.powersuits.common.config.module.MiningEnhancementModuleConfig;
import lehjr.powersuits.common.item.module.AbstractPowerModule;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.NonNullList;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import net.minecraftforge.common.util.LazyOptional;

import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.IntStream;

public class TunnelBoreModule extends AbstractPowerModule {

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

        public static class Enhancement extends MiningEnhancement implements IHighlight {
            public Enhancement(@Nonnull ItemStack module) {
                super(module, ModuleCategory.MINING_ENHANCEMENT, ModuleTarget.TOOLONLY);
                addBaseProperty(ModuleProperties.ENERGY_CONSUMPTION, MiningEnhancementModuleConfig.tunnelBoreModuleEnergyConsumptionBase, "FE/Block");
                addBaseProperty(ModuleProperties.HARVEST_SPEED, MiningEnhancementModuleConfig.tunnelBoreModuleHarvestSpeedBase, "x");
                addTradeoffProperty(ModuleProperties.OVERCLOCK, ModuleProperties.ENERGY_CONSUMPTION, MiningEnhancementModuleConfig.tunnelBoreModuleEnergyConsumptionOverclockMultiplier);
                addTradeoffProperty(ModuleProperties.OVERCLOCK, ModuleProperties.HARVEST_SPEED, MiningEnhancementModuleConfig.tunnelBoreModuleHarvestSpeedOverclockMultiplier);
                addIntTradeoffProperty(ModuleProperties.DIAMETER, ModuleProperties.MINING_DIAMETER, MiningEnhancementModuleConfig.tunnelBoreModuleMaxDiameter, "m", 2, 1);
            }

            @Override
            public int getTier() {
                return 1;
            }

            @Override
            public boolean isAllowed() {
                return MiningEnhancementModuleConfig.tunnelBoreModuleIsAllowed;
            }

            @Override
            public boolean onBlockStartBreak(ItemStack itemStack, BlockHitResult hitResult, Player player, Level level) {
                if (!isModuleOnline() || level.isClientSide()) {
                    return false;
                }

                int radius = (int) (applyPropertyModifiers(ModuleProperties.MINING_DIAMETER) - 1) / 2;
                if (radius == 0) {
                    return false;
                }

                double playerEnergy = ElectricItemUtils.getPlayerEnergy(player);
                if (!player.isCreative() && getEnergyUsage() > playerEnergy) {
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

                double moduleEnergyUsage = getEnergyUsage();
                double totalEnergyUsage = 0.0;
                boolean brokeAny = false;

                for (Map.Entry<IHighlight.BlockPostionData, Integer> entry : getBlockPositions(itemStack, hitResult, player, level, modules, playerEnergy).entrySet()) {
                    IHighlight.BlockPostionData blockPosData = entry.getKey();
                    int miningLevel = entry.getValue();
                    if (!blockPosData.canHarvest()) {
                        continue;
                    }

                    BlockPos blockPos = blockPosData.pos().immutable();
                    BlockState state = level.getBlockState(blockPos);
                    if (state.isAir() || (!player.isCreative() && (state.is(Blocks.BEDROCK) || state.getDestroySpeed(level, blockPos) < 0))) {
                        continue;
                    }

                    if (!player.isCreative()) {
                        BlockEntity blockEntity = level.getBlockEntity(blockPos);
                        Block.dropResources(state, level, blockPos, blockEntity, player, itemStack);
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

            @Override
            public HashMap<BlockPostionData, Integer> getBlockPositions(@Nonnull ItemStack tool, @Nonnull BlockHitResult result, @Nonnull Player player, @Nonnull Level level, NonNullList<IBlockBreakingModule> modules, double playerEnergy) {
                HashMap<BlockPostionData, Integer> retMap = new HashMap<>();
                BlockPos pos = result.getBlockPos();
                Direction side = result.getDirection();
                int radius = (int) (applyPropertyModifiers(ModuleProperties.MINING_DIAMETER) - 1) / 2;
                double energyRemaining = playerEnergy;
                final double moduleEnergyUsage = getEnergyUsage();

                List<BlockPos> positions = switch (side) {
                    case UP, DOWN -> BlockPos.betweenClosedStream(pos.north(radius).west(radius), pos.south(radius).east(radius)).map(BlockPos::immutable).toList();
                    case EAST, WEST -> BlockPos.betweenClosedStream(pos.above(radius).north(radius), pos.below(radius).south(radius)).map(BlockPos::immutable).toList();
                    case NORTH, SOUTH -> BlockPos.betweenClosedStream(pos.above(radius).west(radius), pos.below(radius).east(radius)).map(BlockPos::immutable).toList();
                };

                Set<BlockPos> seen = new HashSet<>();
                for (BlockPos immutablePos : positions) {
                    if (!seen.add(immutablePos)) {
                        continue;
                    }

                    BlockState state = level.getBlockState(immutablePos);
                    if (state.isAir() || state.getDestroySpeed(level, immutablePos) < 0) {
                        continue;
                    }

                    if (player.isCreative()) {
                        retMap.put(new BlockPostionData(immutablePos, true, null), 2);
                        continue;
                    }

                    IBlockBreakingModule chosenBbm = null;
                    for (IBlockBreakingModule bbm : modules) {
                        if (bbm.canHarvestBlock(tool, state, player, immutablePos, energyRemaining)) {
                            chosenBbm = bbm;
                            break;
                        }
                    }

                    if (chosenBbm == null && !state.requiresCorrectToolForDrops()) {
                        final double budget = energyRemaining;
                        chosenBbm = modules.stream()
                                .filter(bbm -> bbm.getEnergyUsage() <= budget)
                                .min(Comparator.comparingDouble(IBlockBreakingModule::getEnergyUsage))
                                .orElse(null);
                    }
                    if (chosenBbm != null) {
                        double toolCost = chosenBbm.getEnergyUsage();
                        if (energyRemaining >= toolCost + moduleEnergyUsage) {
                            retMap.put(new BlockPostionData(immutablePos, true, chosenBbm), 2);
                            energyRemaining -= (toolCost + moduleEnergyUsage);
                        } else if (energyRemaining >= toolCost) {
                            retMap.put(new BlockPostionData(immutablePos, true, chosenBbm), 1);
                            energyRemaining -= toolCost;
                        } else {
                            retMap.put(new BlockPostionData(immutablePos, false, null), 0);
                        }
                    } else {
                        retMap.put(new BlockPostionData(immutablePos, false, null), 0);
                    }
                }
                return retMap;
            }
        }
        @Override
        @Nonnull
        public  LazyOptional getCapability(@Nonnull final Capability capability, final @Nullable Direction side) {
            final LazyOptional powerModuleCapability = NuminaCapabilities.Module.POWER_MODULE.orEmpty(capability, powerModuleHolder);
            if (powerModuleCapability.isPresent()) {
                return powerModuleCapability;
            }
            return LazyOptional.empty();
        }
    }
}