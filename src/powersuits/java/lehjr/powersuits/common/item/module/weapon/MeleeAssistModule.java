package lehjr.powersuits.common.item.module.weapon;

import lehjr.numina.common.capabilities.module.powermodule.ModuleCategory;
import lehjr.numina.common.capabilities.module.powermodule.ModuleTarget;
import lehjr.numina.common.capabilities.module.powermodule.PowerModule;
import lehjr.numina.common.constants.ModuleProperties;
import lehjr.powersuits.common.config.module.WeaponModuleConfig;
import lehjr.powersuits.common.constants.MPSConstants;
import lehjr.powersuits.common.item.module.AbstractPowerModule;
import net.minecraft.world.item.ItemStack;

public class MeleeAssistModule extends AbstractPowerModule {

    public MeleeAssistModule(Properties properties) {
        super(properties);
    }

    public static class PMCap extends PowerModule {

        public PMCap(ItemStack module) {
            super(module, ModuleCategory.WEAPON, ModuleTarget.TOOLONLY);
            addBaseProperty(ModuleProperties.ENERGY_CONSUMPTION, WeaponModuleConfig.meleeAssistEnergyConsumptionBase, "FE");
            addBaseProperty(ModuleProperties.PUNCH_DAMAGE, WeaponModuleConfig.meleeAssistPunchDamageBase, "pt");
            addTradeoffProperty(ModuleProperties.IMPACT, ModuleProperties.ENERGY_CONSUMPTION, WeaponModuleConfig.meleeAssistEnergyConsumptionImpactMultiplier, "FE");
            addTradeoffProperty(ModuleProperties.IMPACT, ModuleProperties.PUNCH_DAMAGE, WeaponModuleConfig.meleeAssistPunchDamageImpactMultiplier, "pt");
            addTradeoffProperty(ModuleProperties.CARRY_THROUGH, ModuleProperties.ENERGY_CONSUMPTION, WeaponModuleConfig.meleeAssistEnergyConsumptionCarryThroughMultiplier, "FE");
            addTradeoffProperty(ModuleProperties.CARRY_THROUGH, ModuleProperties.PUNCH_KNOCKBACK,  WeaponModuleConfig.meleeAssistPunchKnockBackCarryThroughMultiplier, "P");
        }

        @Override
        public int getTier() {
            return 2;
        }

        @Override
        public String getModuleGroup() {
            return "";
        }

        @Override
        public boolean isAllowed() {
            return WeaponModuleConfig.meleeAssistIsAllowed;
        }

        @Override
        public boolean isModuleOnline() {
            return true;
        }
    }
}
