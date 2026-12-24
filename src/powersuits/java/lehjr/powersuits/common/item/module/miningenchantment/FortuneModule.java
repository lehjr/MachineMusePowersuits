package lehjr.powersuits.common.item.module.miningenchantment;


import lehjr.numina.common.capabilities.module.enchantment.EnchantmentModule;
import lehjr.numina.common.capabilities.module.powermodule.ModuleCategory;
import lehjr.numina.common.capabilities.module.powermodule.ModuleTarget;
import lehjr.numina.common.constants.ModuleProperties;
import lehjr.numina.common.utils.TagUtils;
import lehjr.powersuits.common.config.module.MiningEnchantmentModuleConfig;
import lehjr.powersuits.common.constants.MPSConstants;
import lehjr.powersuits.common.item.module.AbstractPowerModule;
import net.minecraft.core.Holder;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.Level;

import javax.annotation.Nonnull;

public class FortuneModule extends AbstractPowerModule {
    public static class TickingEnchantment extends EnchantmentModule {
        boolean added;
        boolean removed;
        public TickingEnchantment(@Nonnull ItemStack module) {
            super(module, ModuleCategory.MINING_ENCHANTMENT, ModuleTarget.TOOLONLY);
            addBaseProperty(ModuleProperties.ENERGY_CONSUMPTION, 500, "FE");
            addTradeoffProperty(ModuleProperties.ENCHANTMENT_LEVEL, ModuleProperties.ENERGY_CONSUMPTION, MiningEnchantmentModuleConfig.fortuneModuleEnergyConsumptionEnchantmentMultiplier);
            addIntTradeoffProperty(ModuleProperties.ENCHANTMENT_LEVEL, ModuleProperties.FORTUNE_ENCHANTMENT_LEVEL, 3, "", 1, 1);

            // setting to and loading these just allow values to be persistant when capability reloads
            added = TagUtils.getModuleBoolean(module, "added");
            removed = TagUtils.getModuleBoolean(module, "removed");
        }

        @Override
        public double getEnergyUsage() {
            return applyPropertyModifiers(ModuleProperties.ENERGY_CONSUMPTION);
        }

        @Override
        public Holder<Enchantment> getEnchantment(Level level) {
            return level.holderOrThrow(Enchantments.FORTUNE);
        }

        @Override
        public int getLevel() {
            return (int) applyPropertyModifiers(ModuleProperties.FORTUNE_ENCHANTMENT_LEVEL);
        }

        @Override
        public int getTier() {
            return 3;
        }

        @Override
        public boolean isAllowed() {
            return MiningEnchantmentModuleConfig.fortuneModuleIsAllowed;
        }
    }
}
