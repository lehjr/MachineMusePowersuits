package lehjr.powersuits.common.item.module.tool.blockbreaking;

import lehjr.numina.common.capabilities.module.blockbreaking.IBlockBreakingModule;
import lehjr.numina.common.capabilities.module.powermodule.ModuleCategory;
import lehjr.numina.common.capabilities.module.powermodule.ModuleTarget;
import lehjr.numina.common.capabilities.module.powermodule.PowerModule;
import lehjr.numina.common.capabilities.module.rightclick.IRightClickModule;
import lehjr.numina.common.capabilities.module.toggleable.IToggleableModule;
import lehjr.numina.common.constants.ModuleProperties;
import lehjr.numina.common.constants.NuminaConstants;
import lehjr.numina.common.utils.ElectricItemUtils;
import lehjr.numina.imixin.common.item.IUseOnContextMixn;
import lehjr.powersuits.common.config.module.ShovelModuleConfig;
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

public class ShovelModule extends AbstractPowerModule {
    public ShovelModule(Properties properties) {
        super(properties);
    }

    public static class BlockBreaker extends PowerModule implements IBlockBreakingModule, IRightClickModule, IToggleableModule {
        int tier;

        public BlockBreaker(ItemStack module, int tier) {
            super(module, ModuleCategory.SHOVEL, ModuleTarget.TOOLONLY);
            this.tier = tier;

            switch (tier) {
            case 1 -> {
                addBaseProperty(ModuleProperties.ENERGY_CONSUMPTION, ShovelModuleConfig.stoneShovelModuleEnergyConsumptionBase, "FE");
                addBaseProperty(ModuleProperties.HARVEST_SPEED, ShovelModuleConfig.stoneShovelModuleHarvestSpeedBase, "x");
                addTradeoffProperty(ModuleProperties.OVERCLOCK, ModuleProperties.ENERGY_CONSUMPTION, ShovelModuleConfig.stoneShovelModuleEnergyConsumptionOverclockMultiplier);
                addTradeoffProperty(ModuleProperties.OVERCLOCK, ModuleProperties.HARVEST_SPEED, ShovelModuleConfig.stoneShovelModuleHarvestSpeedOverclockMultiplier);
            }
            case 2 -> {
                addBaseProperty(ModuleProperties.ENERGY_CONSUMPTION, ShovelModuleConfig.ironShovelModuleEnergyConsumptionBase, "FE");
                addBaseProperty(ModuleProperties.HARVEST_SPEED, ShovelModuleConfig.ironShovelModuleHarvestSpeedBase, "x");
                addTradeoffProperty(ModuleProperties.OVERCLOCK, ModuleProperties.ENERGY_CONSUMPTION, ShovelModuleConfig.ironShovelModuleEnergyConsumptionOverclockMultiplier);
                addTradeoffProperty(ModuleProperties.OVERCLOCK, ModuleProperties.HARVEST_SPEED, ShovelModuleConfig.ironShovelModuleHarvestSpeedOverclockMultiplier);
            }
            case 3 -> {
                addBaseProperty(ModuleProperties.ENERGY_CONSUMPTION, ShovelModuleConfig.diamondShovelModuleEnergyConsumptionBase, "FE");
                addBaseProperty(ModuleProperties.HARVEST_SPEED, ShovelModuleConfig.diamondShovelModuleHarvestSpeedBase, "x");
                addTradeoffProperty(ModuleProperties.OVERCLOCK, ModuleProperties.ENERGY_CONSUMPTION, ShovelModuleConfig.diamondShovelModuleEnergyConsumptionOverclockMultiplier);
                addTradeoffProperty(ModuleProperties.OVERCLOCK, ModuleProperties.HARVEST_SPEED, ShovelModuleConfig.diamondShovelModuleHarvestSpeedOverclockMultiplier);
            }
            case 4 -> {
                addBaseProperty(ModuleProperties.ENERGY_CONSUMPTION, ShovelModuleConfig.netheriteShovelModuleEnergyConsumptionBase, "FE");
                addBaseProperty(ModuleProperties.HARVEST_SPEED, ShovelModuleConfig.netheriteShovelModuleHarvestSpeedBase, "x");
                addTradeoffProperty(ModuleProperties.OVERCLOCK, ModuleProperties.ENERGY_CONSUMPTION, ShovelModuleConfig.netheriteShovelModuleEnergyConsumptionOverclockMultiplier);
                addTradeoffProperty(ModuleProperties.OVERCLOCK, ModuleProperties.HARVEST_SPEED, ShovelModuleConfig.netheriteShovelModuleHarvestSpeedOverclockMultiplier);
            }
            }
        }

        @Override
        public boolean mineBlock(ItemStack powerFist, Level worldIn, BlockState state, BlockPos pos, LivingEntity entityLiving, double playerEnergy) {
            if (this.canHarvestBlock(powerFist, state, (Player) entityLiving, pos, playerEnergy)) {
                ElectricItemUtils.drainPlayerEnergy(entityLiving, getEnergyUsage(), false);
                return true;
            }
            return false;
        }

        @Override
        public int getTier() {
            return tier;
        }

        @Override
        public ItemStack getEmulatedTool() {
            return switch (tier) {
                case 1 -> new ItemStack(Items.STONE_SHOVEL);
                case 2 -> new ItemStack(Items.IRON_SHOVEL);
                case 3 -> new ItemStack(Items.DIAMOND_SHOVEL);
                case 4 -> new ItemStack(Items.NETHERITE_SHOVEL);
                default -> new ItemStack(Items.STICK);
            };
        }

        @Override
        public boolean isAllowed() {
            return switch (tier) {
                case 1 -> ShovelModuleConfig.stoneShovelModuleIsAllowed;
                case 2 -> ShovelModuleConfig.ironShovelModuleIsAllowed;
                case 3 -> ShovelModuleConfig.diamondShovelModuleIsAllowed;
                case 4 -> ShovelModuleConfig.netheriteShovelModuleIsAllowed;
                default -> false;
            };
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
            double energyUsage = applyPropertyModifiers(ModuleProperties.ENERGY_CONSUMPTION, 0);
            Player player = context.getPlayer();
            if (player == null) {
                return InteractionResult.PASS;
            }

            double playerEnergy = ElectricItemUtils.getPlayerEnergy(player);
            if (playerEnergy >= energyUsage) {
                ItemStack emulatedTool = getEmulatedTool();
                if (emulatedTool.canPerformAction(ItemAbilities.SHOVEL_DIG)) {
                    UseOnContext alteredContext = new UseOnContext(
                        context.getLevel(),
                        player,
                        context.getHand(),
                        emulatedTool,
                        ((IUseOnContextMixn) context).machineMusePowersuits$getBlockHitResult()
                    );
                    InteractionResult result = emulatedTool.useOn(alteredContext);
                    if (result.consumesAction() && !context.getLevel().isClientSide()) {
                        ElectricItemUtils.drainPlayerEnergy(player, energyUsage, false);
                    }
                    return result;
                }
            }
            return InteractionResult.PASS;
        }

        @Override
        public String getModuleGroup() {
            return MPSConstants.MOD_ID + ":shovel";
        }
    }
}
