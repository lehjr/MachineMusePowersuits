package lehjr.powersuits.common.item.module.environmental;

import lehjr.numina.common.capabilities.module.powermodule.ModuleCategory;
import lehjr.numina.common.capabilities.module.powermodule.ModuleTarget;
import lehjr.numina.common.capabilities.module.tickable.PlayerTickModule;
import lehjr.numina.common.constants.ModuleProperties;
import lehjr.numina.common.utils.ElectricItemUtils;
import lehjr.powersuits.common.config.module.EnvironmentalModuleConfig;
import lehjr.powersuits.common.item.module.AbstractPowerModule;
import net.minecraft.core.Holder;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class ActiveCamouflageModule extends AbstractPowerModule {
    private static final Holder<MobEffect> INVISIBILITY = MobEffects.INVISIBILITY;

    public ActiveCamouflageModule(Properties properties) {
        super(properties);
    }

    public static class Ticker extends PlayerTickModule {
        public Ticker(ItemStack module) {
            super(module, ModuleCategory.SPECIAL, ModuleTarget.TOOLONLY);
            addBaseProperty(ModuleProperties.ENERGY_CONSUMPTION, EnvironmentalModuleConfig.activeCamouflageModuleEnergyConsumptionBase, "FE");
        }

        @Override
        public int getTier() {
            return 2;
        }

        @Override
        public boolean isAllowed() {
            return EnvironmentalModuleConfig.activeCamouflageModuleIsAllowed;
        }

        @Override
        public boolean onPlayerTickActive(Player player, Level level, ItemStack item, int moduleIndex) {
            if (level.isClientSide()) {
                return false;
            }
            double energyUsage = getEnergyUsage();
            if (Double.compare(ElectricItemUtils.getPlayerEnergy(player), energyUsage) != -1) {
                MobEffectInstance invis = player.getEffect(INVISIBILITY);
                if (invis == null || invis.getDuration() <= 210) {
                    player.addEffect(new MobEffectInstance(INVISIBILITY, 220, 0, false, false, false));
                }
                ElectricItemUtils.drainPlayerEnergy(player, energyUsage, false);
            } else {
                onPlayerTickInactive(player, level, item, moduleIndex);
            }
            return false;
        }

        @Override
        public boolean onPlayerTickInactive(Player player, Level level, ItemStack item, int moduleIndex) {
            if (!level.isClientSide()) {
                MobEffectInstance invis = player.getEffect(INVISIBILITY);
                if (invis != null && invis.getDuration() <= 220) {
                    player.removeEffect(INVISIBILITY);
                }
            }
            return false;
        }

        @Override
        public double getEnergyUsage() {
            return applyPropertyModifiers(ModuleProperties.ENERGY_CONSUMPTION);
        }
    }
}
