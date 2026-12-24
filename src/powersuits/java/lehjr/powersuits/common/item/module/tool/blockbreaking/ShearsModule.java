package lehjr.powersuits.common.item.module.tool.blockbreaking;

import lehjr.numina.common.capabilities.module.blockbreaking.IBlockBreakingModule;
import lehjr.numina.common.capabilities.module.powermodule.ModuleCategory;
import lehjr.numina.common.capabilities.module.powermodule.ModuleTarget;
import lehjr.numina.common.capabilities.module.rightclick.IRightClickModule;
import lehjr.numina.common.capabilities.module.toggleable.ToggleableModule;
import lehjr.numina.common.constants.ModuleProperties;
import lehjr.numina.common.utils.ElectricItemUtils;
import lehjr.powersuits.common.config.module.ToolModuleConfig;
import lehjr.powersuits.common.item.module.AbstractPowerModule;
import net.minecraft.advancements.CriteriaTriggers;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gameevent.GameEvent;
import net.neoforged.neoforge.common.IShearable;
import net.neoforged.neoforge.common.ItemAbilities;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;

public class ShearsModule extends AbstractPowerModule {
    static final ResourceLocation CABLE_INSULATOR = ResourceLocation.fromNamespaceAndPath("energizedpower", "cable_insulator");

    public static class BlockBreaker extends ToggleableModule implements IBlockBreakingModule, IRightClickModule {
        public BlockBreaker(ItemStack module) {
            super(module, ModuleCategory.TOOL, ModuleTarget.TOOLONLY);
            addBaseProperty(ModuleProperties.ENERGY_CONSUMPTION, ToolModuleConfig.shearsModuleEnergyConsumptionBase, "FE");
            addBaseProperty(ModuleProperties.HARVEST_SPEED, ToolModuleConfig.shearsModuleEnergyHarvestSpeedBase, "x");
        }

        @Override
        public boolean isAllowed() {
            return ToolModuleConfig.shearsModuleIsAllowed;
        }

        @Override
        public int getTier() {
            return 1;
        }

        @Override
        public boolean mineBlock(ItemStack powerFist, Level level, BlockState state, BlockPos pos, LivingEntity entityLiving, double playerEnergy) {
            if (level.isClientSide() || state.is(BlockTags.FIRE)) {
                return false;
            }

            if (Double.compare(ElectricItemUtils.getPlayerEnergy(entityLiving), getEnergyUsage()) == 1 && getEmulatedTool().isCorrectToolForDrops(state)) {
                if (entityLiving instanceof Player player) {
                    getEmulatedTool().mineBlock(level, state, pos, player);
                }
                ElectricItemUtils.drainPlayerEnergy(entityLiving, getEnergyUsage(), false);
                return true;
            }
            return false;
        }

        @Override
        public ItemStack getEmulatedTool() {
            return new ItemStack(Items.SHEARS);
        }

        @Override
        public double getEnergyUsage() {
            return applyPropertyModifiers(ModuleProperties.ENERGY_CONSUMPTION);
        }

        @Override
        public void handleBreakSpeed(PlayerEvent.BreakSpeed event) {
            event.setNewSpeed((float) (event.getNewSpeed() * applyPropertyModifiers(ModuleProperties.HARVEST_SPEED)));
        }

        @Override
        public InteractionResult useOn(UseOnContext context) {
            if (!isModuleOnline()) {
                return InteractionResult.PASS;
            }

            Player player = context.getPlayer();
            if (player == null) {
                return InteractionResult.PASS;
            }

            double playerEnergy = ElectricItemUtils.getPlayerEnergy(player);
            double energyUsage = getEnergyUsage();
            if (Double.compare(energyUsage, playerEnergy) == 1) {
                return InteractionResult.PASS;
            }

            Level level = context.getLevel();
            BlockPos blockpos = context.getClickedPos();
            if (!level.mayInteract(player, blockpos)) {
                return InteractionResult.PASS;
            }

            BlockState blockstate = level.getBlockState(blockpos);
            if (blockstate.is(BlockTags.WOOL) && BuiltInRegistries.ITEM.containsKey(CABLE_INSULATOR)) {
                ItemStack cableInsulator = new ItemStack(BuiltInRegistries.ITEM.get(CABLE_INSULATOR), 18);
                if (!cableInsulator.isEmpty()) {
                    if (!level.isClientSide) {
                        if (!player.isCreative()) {
                            ElectricItemUtils.drainPlayerEnergy(player, energyUsage, false);
                        }

                        level.destroyBlock(blockpos, false, player);
                        ItemEntity itemEntity = new ItemEntity(
                            level,
                            blockpos.getX() + 0.5D,
                            blockpos.getY() + 0.5D,
                            blockpos.getZ() + 0.5D,
                            cableInsulator,
                            0.0D, 0.0D, 0.0D
                        );
                        itemEntity.setPickUpDelay(20);
                        level.addFreshEntity(itemEntity);
                        level.playSound(null, blockpos, SoundEvents.SHEEP_SHEAR, SoundSource.BLOCKS, 1.0F, 1.0F);
                    }
                    return InteractionResult.sidedSuccess(level.isClientSide);
                }
            }

            BlockState trimmedState = blockstate.getToolModifiedState(context, ItemAbilities.SHEARS_TRIM, false);
            if (trimmedState != null) {
                if (player instanceof ServerPlayer serverPlayer) {
                    CriteriaTriggers.ITEM_USED_ON_BLOCK.trigger(serverPlayer, blockpos, context.getItemInHand());
                }

                level.playSound(player, blockpos, SoundEvents.GROWING_PLANT_CROP, SoundSource.BLOCKS, 1.0F, 1.0F);
                level.setBlockAndUpdate(blockpos, trimmedState);
                level.gameEvent(GameEvent.BLOCK_CHANGE, blockpos, GameEvent.Context.of(player, trimmedState));
                if (!level.isClientSide) {
                    ElectricItemUtils.drainPlayerEnergy(player, energyUsage, false);
                }
                return InteractionResult.sidedSuccess(level.isClientSide);
            }

            return InteractionResult.PASS;
        }

        @Override
        public InteractionResultHolder<ItemStack> interactLivingEntity(ItemStack itemStackIn, Player player, LivingEntity entity, InteractionHand hand) {
            if (!isModuleOnline()) {
                return InteractionResultHolder.pass(itemStackIn);
            }

            if (entity instanceof IShearable target && Double.compare(ElectricItemUtils.getPlayerEnergy(player), getEnergyUsage()) == 1) {
                BlockPos pos = entity.blockPosition();
                if (target.isShearable(player, getEmulatedTool(), entity.level(), pos)) {
                    Level level = entity.level();
                    if (level.isClientSide) {
                        return InteractionResultHolder.success(itemStackIn);
                    }
                    for (ItemStack drop : target.onSheared(player, getEmulatedTool(), level, pos)) {
                        target.spawnShearedDrop(level, pos, drop);
                    }
                    entity.gameEvent(GameEvent.SHEAR, player);
                    ElectricItemUtils.drainPlayerEnergy(player, getEnergyUsage(), false);
                    return InteractionResultHolder.consume(itemStackIn);
                }
            }

            return InteractionResultHolder.pass(itemStackIn);
        }
    }
}
