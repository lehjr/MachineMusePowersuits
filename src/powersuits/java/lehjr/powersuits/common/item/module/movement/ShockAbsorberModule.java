package lehjr.powersuits.common.item.module.movement;

import lehjr.numina.common.capabilities.module.powermodule.ModuleCategory;
import lehjr.numina.common.capabilities.module.powermodule.ModuleTarget;
import lehjr.numina.common.capabilities.module.toggleable.ToggleableModule;
import lehjr.numina.common.constants.ModuleProperties;
import lehjr.powersuits.common.config.module.MovementModuleConfig;
import lehjr.powersuits.common.constants.MPSConstants;
import lehjr.powersuits.common.item.module.AbstractPowerModule;
import net.minecraft.world.item.ItemStack;

import javax.annotation.Nonnull;

public class ShockAbsorberModule extends AbstractPowerModule {
    public ShockAbsorberModule(Properties properties) {
        super(properties);
    }

    public static class Toggler extends ToggleableModule {
        public Toggler(@Nonnull ItemStack module) {
            super(module, ModuleCategory.MOVEMENT, ModuleTarget.FEETONLY);
            addBaseProperty(ModuleProperties.ENERGY_CONSUMPTION, MovementModuleConfig.shockAbsorberEnergyConsumptionBase, "FE/m");
            addTradeoffProperty(ModuleProperties.POWER, ModuleProperties.ENERGY_CONSUMPTION, MovementModuleConfig.shockAbsorberEnergyConsumptionPowerMultiplier);
            addBaseProperty(ModuleProperties.DISTANCE_REDUCTION, MovementModuleConfig.shockAbsorberDistanceReductionBase, "%");
            addTradeoffProperty(ModuleProperties.POWER, ModuleProperties.DISTANCE_REDUCTION, MovementModuleConfig.shockAbsorberDistanceReductionPowerMultiplier);
        }

        @Override
        public int getTier() {
            return 1;
        }

        @Override
        public String getModuleGroup() {
            return "";
        }

        @Override
        public boolean isAllowed() {
            return MovementModuleConfig.shockAbsorberModuleIsAllowed;
        }
    }
}
