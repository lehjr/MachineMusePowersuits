package lehjr.powersuits.common.item.module.armor;

import lehjr.numina.common.capabilities.module.powermodule.ModuleCategory;
import lehjr.numina.common.capabilities.module.powermodule.ModuleTarget;
import lehjr.numina.common.capabilities.module.powermodule.PowerModule;
import lehjr.numina.common.constants.ModuleProperties;
import lehjr.numina.common.constants.NuminaConstants;
import lehjr.powersuits.common.config.module.ArmorModuleConfig;
import lehjr.powersuits.common.constants.MPSConstants;
import lehjr.powersuits.common.item.module.AbstractPowerModule;
import net.minecraft.world.item.ItemStack;

public class ArmorPlatingModule extends AbstractPowerModule {
    public ArmorPlatingModule(Properties properties) {
        super(properties);
    }

    public static class ArmorPlatingCapabilityWrapper extends PowerModule {
        int tier;

        public ArmorPlatingCapabilityWrapper(ItemStack module, int tier) {
            super(module, ModuleCategory.ARMOR, ModuleTarget.ARMORONLY);
            this.tier = tier;
            switch (tier) {
                case 1 -> {
                    addBaseProperty(ModuleProperties.ARMOR_VALUE_PHYSICAL, ArmorModuleConfig.ironPlatingArmorPhysical, NuminaConstants.MODULE_TRADEOFF_PREFIX + ModuleProperties.ARMOR_POINTS);
                    addBaseProperty(NuminaConstants.MAXIMUM_HEAT, ArmorModuleConfig.ironPlatingMaxHeat);
                    addBaseProperty(ModuleProperties.KNOCKBACK_RESISTANCE, ArmorModuleConfig.ironPlatingKnockBackResistance);
                    addBaseProperty(ModuleProperties.ARMOR_TOUGHNESS, ArmorModuleConfig.ironPlatingArmorToughness);
                }
                case 2-> {
                    addBaseProperty(ModuleProperties.ARMOR_VALUE_PHYSICAL,  ArmorModuleConfig.diamondPlatingArmorPhysical, NuminaConstants.MODULE_TRADEOFF_PREFIX + ModuleProperties.ARMOR_POINTS);
                    addBaseProperty(NuminaConstants.MAXIMUM_HEAT,  ArmorModuleConfig.diamondPlatingMaxHeat);
                    addBaseProperty(ModuleProperties.KNOCKBACK_RESISTANCE,  ArmorModuleConfig.diamondPlatingKnockBackResistance);
                    addBaseProperty(ModuleProperties.ARMOR_TOUGHNESS,  ArmorModuleConfig.diamondPlatingArmorToughness);
                }
                case 3 -> {
                    addBaseProperty(ModuleProperties.ARMOR_VALUE_PHYSICAL, ArmorModuleConfig.netheritePlatingArmorPhysical, NuminaConstants.MODULE_TRADEOFF_PREFIX + ModuleProperties.ARMOR_POINTS);
                    addBaseProperty(NuminaConstants.MAXIMUM_HEAT, ArmorModuleConfig.netheritePlatingMaxHeat);
                    addBaseProperty(ModuleProperties.KNOCKBACK_RESISTANCE, ArmorModuleConfig.netheritePlatingKnockBackResistance);
                    addBaseProperty(ModuleProperties.ARMOR_TOUGHNESS, ArmorModuleConfig.netheritePlatingArmorToughness);
                }
            }
        }

        @Override
        public String getModuleGroup() {
            return MPSConstants.MOD_ID + ":armor";
        }

        @Override
        public int getTier() {
            return tier;
        }

        @Override
        public boolean isAllowed() {
            return switch (tier) {
                case 1-> ArmorModuleConfig.ironPlatingIsAllowed;
                case 2-> ArmorModuleConfig.diamondPlatingIsAllowed;
                case 3-> ArmorModuleConfig.netheritePlatingIsAllowed;
                default -> false;
            };
        }

        @Override
        public boolean isModuleOnline() {
            return true;
        }
    }
}
