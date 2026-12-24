package lehjr.powersuits.common.item.module.energygeneration;

import lehjr.numina.common.capabilities.module.powermodule.ModuleCategory;
import lehjr.numina.common.capabilities.module.powermodule.ModuleTarget;
import lehjr.numina.common.capabilities.module.tickable.PlayerTickModule;
import lehjr.numina.common.constants.ModuleProperties;
import lehjr.numina.common.utils.ElectricItemUtils;
import lehjr.numina.common.utils.HeatUtils;
import lehjr.powersuits.common.config.module.EnergyGenerationModuleConfig;
import lehjr.powersuits.common.constants.MPSConstants;
import lehjr.powersuits.common.item.module.AbstractPowerModule;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LightLayer;
import org.jetbrains.annotations.NotNull;

public class SolarGeneratorModule extends AbstractPowerModule {

    public SolarGeneratorModule(Properties properties) {
        super(properties);
    }

    public static class SolarGeneratorTickingCapability extends PlayerTickModule {
        int tier;
        public SolarGeneratorTickingCapability(ItemStack module, int tier) {
            super(module, ModuleCategory.ENERGY_GENERATION, ModuleTarget.HEADONLY);
            this.tier = tier;

            switch(tier) {
                case 1-> {
                    addBaseProperty(ModuleProperties.ENERGY_GENERATION_DAY, EnergyGenerationModuleConfig.solarGeneratorModule_1_energyGenerationDay, "FE");
                    addBaseProperty(ModuleProperties.ENERGY_GENERATION_NIGHT, EnergyGenerationModuleConfig.solarGeneratorModule_1_energyGenerationNight, "FE");
                    addBaseProperty(ModuleProperties.HEAT_GENERATION_DAY, EnergyGenerationModuleConfig.solarGeneratorModule_1_heatGenerationDay);
                    addBaseProperty(ModuleProperties.HEAT_GENERATION_NIGHT, EnergyGenerationModuleConfig.solarGeneratorModule_1_heatGenerationNight);
                }
                case 2 ->{
                    addBaseProperty(ModuleProperties.ENERGY_GENERATION_DAY, EnergyGenerationModuleConfig.solarGeneratorModule_2_energyGenerationDay, "FE");
                    addBaseProperty(ModuleProperties.ENERGY_GENERATION_NIGHT, EnergyGenerationModuleConfig.solarGeneratorModule_2_energyGenerationNight, "FE");
                    addBaseProperty(ModuleProperties.HEAT_GENERATION_DAY, EnergyGenerationModuleConfig.solarGeneratorModule_2_heatGenerationDay);
                    addBaseProperty(ModuleProperties.HEAT_GENERATION_NIGHT, EnergyGenerationModuleConfig.solarGeneratorModule_2_heatGenerationNight);
                }

                case 3 -> {
                    addBaseProperty(ModuleProperties.ENERGY_GENERATION_DAY, EnergyGenerationModuleConfig.solarGeneratorModule_3_energyGenerationDay, "FE");
                    addBaseProperty(ModuleProperties.ENERGY_GENERATION_NIGHT, EnergyGenerationModuleConfig.solarGeneratorModule_3_energyGenerationNight, "FE");
                    addBaseProperty(ModuleProperties.HEAT_GENERATION_DAY, EnergyGenerationModuleConfig.solarGeneratorModule_3_heatGenerationDay);
                    addBaseProperty(ModuleProperties.HEAT_GENERATION_NIGHT, EnergyGenerationModuleConfig.solarGeneratorModule_3_heatGenerationNight);
                }

                case 4 -> {
                    addBaseProperty(ModuleProperties.ENERGY_GENERATION_DAY, EnergyGenerationModuleConfig.solarGeneratorModule_4_energyGenerationDay, "FE");
                    addBaseProperty(ModuleProperties.ENERGY_GENERATION_NIGHT, EnergyGenerationModuleConfig.solarGeneratorModule_4_energyGenerationNight, "FE");
                    addBaseProperty(ModuleProperties.HEAT_GENERATION_DAY, EnergyGenerationModuleConfig.solarGeneratorModule_4_heatGenerationDay);
                    addBaseProperty(ModuleProperties.HEAT_GENERATION_NIGHT, EnergyGenerationModuleConfig.solarGeneratorModule_4_heatGenerationNight);
                }
            }
        }

        @Override
        public boolean isAllowed() {
            switch (tier) {
                case 1-> {
                    return EnergyGenerationModuleConfig.solarGeneratorModule_1_IsAllowed;
                }
                case 2-> {
                    return EnergyGenerationModuleConfig.solarGeneratorModule_2_IsAllowed;
                }
                case 3-> {
                    return EnergyGenerationModuleConfig.solarGeneratorModule_3_IsAllowed;
                }
                case 4-> {
                    return EnergyGenerationModuleConfig.solarGeneratorModule_4_IsAllowed;
                }
            }
            return false;
        }

        @Override
        public boolean onPlayerTickActive(Player player, Level level, @NotNull ItemStack item, int moduleIndex) {
            if (level.isClientSide()) {
                return false;
            }

            if (level.dimensionType().hasSkyLight() && (level.getGameTime() % 80) == 0) {
                boolean canRain = level.getBiome(player.blockPosition()).value().hasPrecipitation();
                boolean isRaining = canRain && (level.isRaining() || level.isThundering());
                boolean canSeeSky = level.canSeeSkyFromBelowWater(player.blockPosition().above());

                boolean sunVisible = level.isBrightOutside() && !isRaining && canSeeSky;
                boolean moonVisible = level.isDarkOutside() && !isRaining && canSeeSky;

                float lightLevelScaled = Mth.clamp((level.getBrightness(LightLayer.SKY, player.blockPosition().above()) - level.getSkyDarken()) / 15.0F, 0.0F, 1.0F);

                if (sunVisible) {
                    ElectricItemUtils.givePlayerEnergy(player, (int) (applyPropertyModifiers(ModuleProperties.ENERGY_GENERATION_DAY) * lightLevelScaled), false);
                    HeatUtils.heatPlayer(player, applyPropertyModifiers(ModuleProperties.HEAT_GENERATION_DAY) * lightLevelScaled / 2);
                } else if (moonVisible) {
                    ElectricItemUtils.givePlayerEnergy(player, (int) (applyPropertyModifiers(ModuleProperties.ENERGY_GENERATION_NIGHT) * lightLevelScaled), false);
                    HeatUtils.heatPlayer(player, applyPropertyModifiers(ModuleProperties.HEAT_GENERATION_NIGHT) * lightLevelScaled / 2);
                }
            }
            return false;
        }

        @Override
        public int getTier() {
            return tier;
        }

        @Override
        public String getModuleGroup() {
            return MPSConstants.MOD_ID + ":solar_generator";
        }
    }
}
