package lehjr.powersuits.common.item.module.environmental;

import lehjr.numina.common.capabilities.module.powermodule.ModuleCategory;
import lehjr.numina.common.capabilities.module.powermodule.ModuleTarget;
import lehjr.numina.common.capabilities.module.tickable.PlayerTickModule;
import lehjr.numina.common.constants.ModuleProperties;
import lehjr.numina.common.utils.ElectricItemUtils;
import lehjr.powersuits.client.sound.MPSSoundDictionary;
import lehjr.powersuits.common.config.module.EnvironmentalModuleConfig;
import lehjr.powersuits.common.item.module.AbstractPowerModule;
import net.minecraft.sounds.SoundSource;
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
            return 1;
        }

        @Override
        public boolean isAllowed() {
            return EnvironmentalModuleConfig.waterElectrolyzerIsAllowed;
        }

        @Override
        public double getEnergyUsage() {
            return applyPropertyModifiers(ModuleProperties.ENERGY_CONSUMPTION);
        }

        @Override
        public boolean onPlayerTickActive(Player player, Level level, ItemStack item, int moduleIndex) {
            if (level.isClientSide()) {
                return false;
            }
            double energy = ElectricItemUtils.getPlayerEnergy(player);
            double energyConsumption = Math.round(getEnergyUsage());
            if (Double.compare(energy, energyConsumption) != -1 && player.getAirSupply() < 10) {
                level.playSound(null, player.blockPosition(), MPSSoundDictionary.SOUND_EVENT_ELECTROLYZER.get(), SoundSource.PLAYERS, 1.0F, 1.0F);
                ElectricItemUtils.drainPlayerEnergy(player, energyConsumption, false);
                player.setAirSupply(player.getMaxAirSupply());
            }
            return false;
        }
    }
}
