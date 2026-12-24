package lehjr.powersuits.common.item.module.tool.blockbreaking;

import lehjr.numina.common.capabilities.module.blockbreaking.IBlockBreakingModule;
import lehjr.numina.common.capabilities.module.powermodule.ModuleCategory;
import lehjr.numina.common.capabilities.module.powermodule.ModuleTarget;
import lehjr.numina.common.capabilities.module.rightclick.IRightClickModule;
import lehjr.numina.common.capabilities.module.toggleable.ToggleableModule;
import lehjr.numina.common.constants.ModuleProperties;
import lehjr.numina.common.utils.ElectricItemUtils;
import lehjr.powersuits.common.config.module.HoeModuleConfig;
import lehjr.powersuits.common.constants.MPSConstants;
import lehjr.powersuits.common.item.module.AbstractPowerModule;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.common.ItemAbilities;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;

import javax.annotation.Nonnull;
import java.util.stream.IntStream;

public class RototllerModule extends AbstractPowerModule {
    public static class RightClickie extends ToggleableModule implements IBlockBreakingModule, IRightClickModule {
        int tier;

        public RightClickie(@Nonnull ItemStack module, int tier) {
            super(module, ModuleCategory.HOE, ModuleTarget.TOOLONLY);
            this.tier = tier;

            switch (tier) {
            case 1 -> {
                addBaseProperty(ModuleProperties.ON_USE_ENERGY_CONSUMPTION, HoeModuleConfig.stoneRototillerModuleEnergyConsumptionBase, "FE");
                addIntTradeoffProperty(ModuleProperties.RADIUS, ModuleProperties.RADIUS, HoeModuleConfig.stoneRototillerModuleRadiusMultiplier, "m", 1, 1);
                addBaseProperty(ModuleProperties.ENERGY_CONSUMPTION, HoeModuleConfig.stoneRototillerModuleEnergyConsumptionBase, "FE");
                addBaseProperty(ModuleProperties.HARVEST_SPEED, HoeModuleConfig.stoneRototillerModuleHarvestSpeedBase, "x");
                addTradeoffProperty(ModuleProperties.OVERCLOCK, ModuleProperties.ENERGY_CONSUMPTION, HoeModuleConfig.stoneRototillerModuleEnergyConsumptionOverclockMultiplier);
                addTradeoffProperty(ModuleProperties.OVERCLOCK, ModuleProperties.HARVEST_SPEED, HoeModuleConfig.stoneRototillerModuleHarvestSpeedOverclockMultiplier);
            }
            case 2 -> {
                addBaseProperty(ModuleProperties.ON_USE_ENERGY_CONSUMPTION, HoeModuleConfig.ironRototillerModuleEnergyConsumptionBase, "FE");
                addIntTradeoffProperty(ModuleProperties.RADIUS, ModuleProperties.RADIUS, HoeModuleConfig.ironRototillerModuleRadiusMultiplier, "m", 1, 1);
                addBaseProperty(ModuleProperties.ENERGY_CONSUMPTION, HoeModuleConfig.ironRototillerModuleEnergyConsumptionBase, "FE");
                addBaseProperty(ModuleProperties.HARVEST_SPEED, HoeModuleConfig.ironRototillerModuleHarvestSpeedBase, "x");
                addTradeoffProperty(ModuleProperties.OVERCLOCK, ModuleProperties.ENERGY_CONSUMPTION, HoeModuleConfig.ironRototillerModuleEnergyConsumptionOverclockMultiplier);
                addTradeoffProperty(ModuleProperties.OVERCLOCK, ModuleProperties.HARVEST_SPEED, HoeModuleConfig.ironRototillerModuleHarvestSpeedOverclockMultiplier);
            }
            case 3 -> {
                addBaseProperty(ModuleProperties.ON_USE_ENERGY_CONSUMPTION, HoeModuleConfig.diamondRototillerModuleEnergyConsumptionBase, "FE");
                addIntTradeoffProperty(ModuleProperties.RADIUS, ModuleProperties.RADIUS, HoeModuleConfig.diamondRototillerModuleRadiusMultiplier, "m", 1, 1);
                addBaseProperty(ModuleProperties.ENERGY_CONSUMPTION, HoeModuleConfig.diamondRototillerModuleEnergyConsumptionBase, "FE");
                addBaseProperty(ModuleProperties.HARVEST_SPEED, HoeModuleConfig.diamondRototillerModuleHarvestSpeedBase, "x");
                addTradeoffProperty(ModuleProperties.OVERCLOCK, ModuleProperties.ENERGY_CONSUMPTION, HoeModuleConfig.diamondRototillerModuleEnergyConsumptionOverclockMultiplier);
                addTradeoffProperty(ModuleProperties.OVERCLOCK, ModuleProperties.HARVEST_SPEED, HoeModuleConfig.diamondRototillerModuleHarvestSpeedOverclockMultiplier);
            }
            case 4 -> {
                addBaseProperty(ModuleProperties.ON_USE_ENERGY_CONSUMPTION, HoeModuleConfig.netheriteRototillerModuleEnergyConsumptionBase, "FE");
                addIntTradeoffProperty(ModuleProperties.RADIUS, ModuleProperties.RADIUS, HoeModuleConfig.netheriteRototillerModuleRadiusMultiplier, "m", 1, 1);
                addBaseProperty(ModuleProperties.ENERGY_CONSUMPTION, HoeModuleConfig.netheriteRototillerModuleEnergyConsumptionBase, "FE");
                addBaseProperty(ModuleProperties.HARVEST_SPEED, HoeModuleConfig.netheriteRototillerModuleHarvestSpeedBase, "x");
                addTradeoffProperty(ModuleProperties.OVERCLOCK, ModuleProperties.ENERGY_CONSUMPTION, HoeModuleConfig.netheriteRototillerModuleEnergyConsumptionOverclockMultiplier);
                addTradeoffProperty(ModuleProperties.OVERCLOCK, ModuleProperties.HARVEST_SPEED, HoeModuleConfig.netheriteRototillerModuleHarvestSpeedOverclockMultiplier);
            }
            }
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
            int energyConsumed = (int) applyPropertyModifiers(ModuleProperties.ON_USE_ENERGY_CONSUMPTION, 0);

            Level level = context.getLevel();
            BlockPos blockPos = context.getClickedPos();
            Direction facing = context.getClickedFace();
            ItemStack itemStack = context.getItemInHand();
            boolean tilledAny = false;

            if (player.mayUseItemAt(blockPos, facing, itemStack)) {
                int radius = Math.abs((int) applyPropertyModifiers(ModuleProperties.RADIUS));
                int effectiveRadius = Math.max(0, radius - 1);
                for (int i : IntStream.rangeClosed(-effectiveRadius, effectiveRadius).toArray()) {
                    for (int j : IntStream.rangeClosed(-effectiveRadius, effectiveRadius).toArray()) {
                        if (i * i + j * j <= effectiveRadius * effectiveRadius) {
                            BlockPos newPos = blockPos.offset(i, 0, j);
                            if (level.getBlockState(newPos.above()).isAir()
                                && !level.getBlockState(newPos).isAir()
                                && Double.compare(ElectricItemUtils.getPlayerEnergy(player), energyConsumed) != -1) {
                                BlockHitResult hitResult = new BlockHitResult(Vec3.atCenterOf(newPos), Direction.DOWN, newPos, true);
                                UseOnContext ctx1 = new UseOnContext(level, player, context.getHand(), getEmulatedTool(), hitResult);
                                BlockState toolModifiedState = level.getBlockState(newPos).getToolModifiedState(ctx1, ItemAbilities.HOE_TILL, false);
                                if (toolModifiedState != null) {
                                    if (!level.isClientSide()) {
                                        level.setBlock(newPos, toolModifiedState, 11);
                                        level.gameEvent(GameEvent.BLOCK_CHANGE, newPos, GameEvent.Context.of(player, toolModifiedState));
                                        ElectricItemUtils.drainPlayerEnergy(player, energyConsumed, false);
                                    }
                                    tilledAny = true;
                                }
                            }
                        }
                    }
                }
            }

            if (tilledAny) {
                level.playSound(player, blockPos, SoundEvents.HOE_TILL, SoundSource.BLOCKS, 1.0F, 1.0F);
                return InteractionResult.sidedSuccess(level.isClientSide());
            }
            return InteractionResult.PASS;
        }

        @Override
        public boolean mineBlock(@Nonnull ItemStack powerFist, Level worldIn, BlockState state, BlockPos pos, LivingEntity entityLiving, double playerEnergy) {
            if (this.canHarvestBlock(powerFist, state, entityLiving, pos, playerEnergy)) {
                ElectricItemUtils.drainPlayerEnergy(entityLiving, getEnergyUsage(), false);
                return true;
            }
            return false;
        }

        @Override
        public void handleBreakSpeed(PlayerEvent.BreakSpeed event) {
            event.setNewSpeed((float) (event.getNewSpeed() * applyPropertyModifiers(ModuleProperties.HARVEST_SPEED)));
        }

        @Override
        public double getEnergyUsage() {
            return applyPropertyModifiers(ModuleProperties.ENERGY_CONSUMPTION);
        }

        @Override
        public int getTier() {
            return tier;
        }

        @Override
        public String getModuleGroup() {
            return MPSConstants.MOD_ID + ":rototiller";
        }

        @Override
        public boolean isAllowed() {
            return switch (tier) {
                case 1 -> HoeModuleConfig.stoneRototillerModuleIsAllowed;
                case 2 -> HoeModuleConfig.ironRototillerModuleIsAllowed;
                case 3 -> HoeModuleConfig.diamondRototillerModuleIsAllowed;
                case 4 -> HoeModuleConfig.netheriteRototillerModuleIsAllowed;
                default -> false;
            };
        }
        @Nonnull
        @Override
        public ItemStack getEmulatedTool() {
            return switch (tier) {
                case 1 -> new ItemStack(Items.STONE_HOE);
                case 2 -> new ItemStack(Items.IRON_HOE);
                case 3 -> new ItemStack(Items.DIAMOND_HOE);
                case 4 -> new ItemStack(Items.NETHERITE_HOE);
                default -> new ItemStack(Items.STICK);
            };
        }
    }
}
