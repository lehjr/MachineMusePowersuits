package lehjr.powersuits.common.item.module.tool.blockbreaking;

import lehjr.numina.common.capabilities.module.blockbreaking.IBlockBreakingModule;
import lehjr.numina.common.capabilities.module.powermodule.ModuleCategory;
import lehjr.numina.common.capabilities.module.powermodule.ModuleTarget;
import lehjr.numina.common.capabilities.module.rightclick.IRightClickModule;
import lehjr.numina.common.capabilities.module.toggleable.ToggleableModule;
import lehjr.numina.common.constants.ModuleProperties;
import lehjr.numina.common.utils.ElectricItemUtils;
import lehjr.numina.imixin.common.item.IUseOnContextMixn;
import lehjr.powersuits.common.config.module.AxeModuleConfig;
import lehjr.powersuits.common.constants.MPSConstants;
import lehjr.powersuits.common.item.module.AbstractPowerModule;
import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.common.ItemAbilities;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;

import javax.annotation.Nonnull;

public class AxeModule extends AbstractPowerModule {

    public AxeModule(Properties properties) {
        super(properties);
    }

    public static class BlockBreaker extends ToggleableModule implements IBlockBreakingModule, IRightClickModule {
        int tier;

        public BlockBreaker(@Nonnull ItemStack module, int tier) {
            super(module, ModuleCategory.AXE, ModuleTarget.TOOLONLY);
            this.tier = tier;

            switch (tier) {
            case 1 -> {
                addBaseProperty(ModuleProperties.ENERGY_CONSUMPTION, AxeModuleConfig.stoneAxeModuleEnergyConsumptionBase, "FE");
                addBaseProperty(ModuleProperties.HARVEST_SPEED, AxeModuleConfig.stoneAxeModuleHarvestSpeedBase, "x");
                addTradeoffProperty(ModuleProperties.OVERCLOCK, ModuleProperties.ENERGY_CONSUMPTION, AxeModuleConfig.stoneAxeModuleEnergyConsumptionOverclockMultiplier);
                addTradeoffProperty(ModuleProperties.OVERCLOCK, ModuleProperties.HARVEST_SPEED, AxeModuleConfig.stoneAxeModuleHarvestSpeedOverclockMultiplier);
            }
            case 2 -> {
                addBaseProperty(ModuleProperties.ENERGY_CONSUMPTION, AxeModuleConfig.ironAxeModuleEnergyConsumptionBase, "FE");
                addBaseProperty(ModuleProperties.HARVEST_SPEED, AxeModuleConfig.ironAxeModuleHarvestSpeedBase, "x");
                addTradeoffProperty(ModuleProperties.OVERCLOCK, ModuleProperties.ENERGY_CONSUMPTION, AxeModuleConfig.ironAxeModuleEnergyConsumptionOverclockMultiplier);
                addTradeoffProperty(ModuleProperties.OVERCLOCK, ModuleProperties.HARVEST_SPEED, AxeModuleConfig.ironAxeModuleHarvestSpeedOverclockMultiplier);
            }
            case 3 -> {
                addBaseProperty(ModuleProperties.ENERGY_CONSUMPTION, AxeModuleConfig.diamondAxeModuleEnergyConsumptionBase, "FE");
                addBaseProperty(ModuleProperties.HARVEST_SPEED, AxeModuleConfig.diamondAxeModuleHarvestSpeedBase, "x");
                addTradeoffProperty(ModuleProperties.OVERCLOCK, ModuleProperties.ENERGY_CONSUMPTION, AxeModuleConfig.diamondAxeModuleEnergyConsumptionOverclockMultiplier);
                addTradeoffProperty(ModuleProperties.OVERCLOCK, ModuleProperties.HARVEST_SPEED, AxeModuleConfig.diamondAxeModuleHarvestSpeedOverclockMultiplier);
            }
            case 4 -> {
                addBaseProperty(ModuleProperties.ENERGY_CONSUMPTION, AxeModuleConfig.netheriteAxeModuleEnergyConsumptionBase, "FE");
                addBaseProperty(ModuleProperties.HARVEST_SPEED, AxeModuleConfig.netheriteAxeModuleHarvestSpeedBase, "x");
                addTradeoffProperty(ModuleProperties.OVERCLOCK, ModuleProperties.ENERGY_CONSUMPTION, AxeModuleConfig.netheriteAxeModuleEnergyConsumptionOverclockMultiplier);
                addTradeoffProperty(ModuleProperties.OVERCLOCK, ModuleProperties.HARVEST_SPEED, AxeModuleConfig.netheriteAxeModuleHarvestSpeedOverclockMultiplier);
            }
            }
        }

        @Override
        public InteractionResult useOn(UseOnContext context) {
            Player player = context.getPlayer();
            if (player == null) {
                return InteractionResult.PASS;
            }

            double playerEnergy = ElectricItemUtils.getPlayerEnergy(player);
            if (playerEnergy < getEnergyUsage()) {
                return InteractionResult.PASS;
            }

            ItemStack emulatedTool = getEmulatedTool();
            if (emulatedTool.canPerformAction(ItemAbilities.AXE_DIG)) {
                UseOnContext alteredContext = new UseOnContext(
                    context.getLevel(),
                    player,
                    context.getHand(),
                    emulatedTool,
                    ((IUseOnContextMixn) context).machineMusePowersuits$getBlockHitResult()
                );
                InteractionResult result = emulatedTool.useOn(alteredContext);
                if (result.consumesAction()) {
                    ElectricItemUtils.drainPlayerEnergy(player, getEnergyUsage(), false);
                }
                return result;
            }
            return InteractionResult.PASS;
        }

        @Override
        public boolean mineBlock(@Nonnull ItemStack powerFist, Level worldIn, BlockState state, BlockPos pos, LivingEntity entityLiving, double playerEnergy) {
            if (this.canHarvestBlock(powerFist, state, (Player) entityLiving, pos, playerEnergy)) {
                ElectricItemUtils.drainPlayerEnergy((Player) entityLiving, getEnergyUsage(), false);
                return true;
            }
            return false;
        }

        @Nonnull
        @Override
        public ItemStack getEmulatedTool() {
            return switch (tier) {
                case 1 -> new ItemStack(Items.STONE_AXE);
                case 2 -> new ItemStack(Items.IRON_AXE);
                case 3 -> new ItemStack(Items.DIAMOND_AXE);
                case 4 -> new ItemStack(Items.NETHERITE_AXE);
                default -> new ItemStack(Items.STICK);
            };
        }

        @Override
        public boolean isAllowed() {
            return switch (tier) {
                case 1 -> AxeModuleConfig.stoneAxeModuleIsAllowed;
                case 2 -> AxeModuleConfig.ironAxeModuleIsAllowed;
                case 3 -> AxeModuleConfig.diamondAxeModuleIsAllowed;
                case 4 -> AxeModuleConfig.netheriteAxeModuleIsAllowed;
                default -> false;
            };
        }

        @Override
        public int getTier() {
            return tier;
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
        public String getModuleGroup() {
            return MPSConstants.MOD_ID + ":axe";
        }
    }
}
