package lehjr.powersuits.common.item.module.environmental;

import lehjr.numina.client.config.NuminaClientConfig;
import lehjr.numina.common.capabilities.module.powermodule.ModuleCategory;
import lehjr.numina.common.capabilities.module.powermodule.ModuleTarget;
import lehjr.numina.common.capabilities.module.tickable.PlayerTickModule;
import lehjr.numina.common.constants.ModuleProperties;
import lehjr.numina.common.utils.ElectricItemUtils;
import lehjr.powersuits.client.sound.MPSSoundDictionary;
import lehjr.powersuits.common.config.module.EnvironmentalModuleConfig;
import lehjr.powersuits.common.constants.MPSConstants;
import lehjr.powersuits.common.item.module.AbstractPowerModule;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class WaterElectrolyzerModule extends AbstractPowerModule {

    public WaterElectrolyzerModule(Properties properties) {
        super(properties);
    }

    public static class Ticker extends PlayerTickModule {

        public Ticker(ItemStack module) {
            super(module, ModuleCategory.ENVIRONMENTAL, ModuleTarget.HEADONLY);
            addBaseProperty(ModuleProperties.ENERGY_CONSUMPTION, EnvironmentalModuleConfig.waterElectrolyzerEnergyConsumptionBase, "FE");
        }

        @Override
        public int getTier() {
            return -1;
        }

        @Override
        public String getModuleGroup() {
            return "";
        }

        @Override
        public boolean isAllowed() {
            return EnvironmentalModuleConfig.waterElectrolyzerIsAllowed;
        }

        @Override
        public boolean onPlayerTickActive(Player player, Level level, ItemStack item, int moduleIndex) {
            double energy = ElectricItemUtils.getPlayerEnergy(player);
            double energyConsumption = Math.round(applyPropertyModifiers(ModuleProperties.ENERGY_CONSUMPTION));
            if (energy > energyConsumption && player.getAirSupply() < 10) {
                if ((level.isClientSide()) && NuminaClientConfig.useSounds) {
                    player.playSound(MPSSoundDictionary.SOUND_EVENT_ELECTROLYZER.get(), 1.0f, 1.0f);
                }
                ElectricItemUtils.drainPlayerEnergy(player, energyConsumption, false);
                player.setAirSupply(300);
            }
            return false;
        }
    }
}
