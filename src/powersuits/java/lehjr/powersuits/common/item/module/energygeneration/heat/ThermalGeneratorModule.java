package lehjr.powersuits.common.item.module.energygeneration.heat;

import lehjr.numina.common.capabilities.module.powermodule.ModuleCategory;
import lehjr.numina.common.capabilities.module.powermodule.ModuleTarget;
import lehjr.numina.common.capabilities.module.tickable.PlayerTickModule;
import lehjr.numina.common.constants.ModuleProperties;
import lehjr.numina.common.utils.ElectricItemUtils;
import lehjr.numina.common.utils.HeatUtils;
import lehjr.powersuits.common.config.module.EnergyGenerationModuleConfig;
import lehjr.powersuits.common.constants.MPSConstants;
import lehjr.powersuits.common.item.module.AbstractPowerModule;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.material.Fluids;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.transfer.ResourceHandler;
import net.neoforged.neoforge.transfer.access.ItemAccess;
import net.neoforged.neoforge.transfer.fluid.FluidResource;
import net.neoforged.neoforge.transfer.transaction.Transaction;
import org.jspecify.annotations.NonNull;

/**
 * Created by User: Andrew2448
 * 6:43 PM 4/23/13
 */
public class ThermalGeneratorModule extends AbstractPowerModule {
    public ThermalGeneratorModule(Properties properties) {
        super(properties);
    }

    public static class ThermalGeneratorTickingCapability extends PlayerTickModule {
        final int tier;

        public ThermalGeneratorTickingCapability(ItemStack module, int tier) {
            super(module, ModuleCategory.ENERGY_GENERATION, ModuleTarget.TORSOONLY);
            this.tier = tier;
            switch (tier) {
            case 1 -> {
                addBaseProperty(ModuleProperties.THERMOELECTRIC_ENERGY_GENERATION, EnergyGenerationModuleConfig.thermalEnergyGenerator_1_thermoelectricEnergyGeneration);

                addBaseProperty(ModuleProperties.STEAM_ELECTRIC_ENERGY_GENERATION, EnergyGenerationModuleConfig.thermalEnergyGenerator_1_steamElectricEnergyGenerationBase, "FE");
                addBaseProperty(ModuleProperties.STEAM_ELECTRIC_WATER_CONSUMPTION, EnergyGenerationModuleConfig.thermalEnergyGenerator_1_steamElectricWaterConsumptionBase, "mb");
                addTradeoffProperty(ModuleProperties.STEAM_ELECTRIC_ENERGY_GENERATION, ModuleProperties.STEAM_ELECTRIC_ENERGY_GENERATION, EnergyGenerationModuleConfig.thermalEnergyGenerator_1_steamElectricEnergyGenerationMultiplier);
                addTradeoffProperty(ModuleProperties.STEAM_ELECTRIC_ENERGY_GENERATION, ModuleProperties.STEAM_ELECTRIC_WATER_CONSUMPTION, EnergyGenerationModuleConfig.thermalEnergyGenerator_1_steamElectricWaterConsumptionMultiplier);
            }
            case 2 -> {
                addBaseProperty(ModuleProperties.THERMOELECTRIC_ENERGY_GENERATION, EnergyGenerationModuleConfig.thermalEnergyGenerator_2_thermoelectricEnergyGeneration);

                addBaseProperty(ModuleProperties.STEAM_ELECTRIC_ENERGY_GENERATION, EnergyGenerationModuleConfig.thermalEnergyGenerator_2_steamElectricEnergyGenerationBase, "FE");
                addBaseProperty(ModuleProperties.STEAM_ELECTRIC_WATER_CONSUMPTION, EnergyGenerationModuleConfig.thermalEnergyGenerator_2_steamElectricWaterConsumptionBase, "mb");
                addTradeoffProperty(ModuleProperties.STEAM_ELECTRIC_ENERGY_GENERATION, ModuleProperties.STEAM_ELECTRIC_ENERGY_GENERATION, EnergyGenerationModuleConfig.thermalEnergyGenerator_2_steamElectricEnergyGenerationMultiplier);
                addTradeoffProperty(ModuleProperties.STEAM_ELECTRIC_ENERGY_GENERATION, ModuleProperties.STEAM_ELECTRIC_WATER_CONSUMPTION, EnergyGenerationModuleConfig.thermalEnergyGenerator_2_steamElectricWaterConsumptionMultiplier);
            }
            case 3 -> {
                addBaseProperty(ModuleProperties.THERMOELECTRIC_ENERGY_GENERATION, EnergyGenerationModuleConfig.thermalEnergyGenerator_3_thermoelectricEnergyGeneration);

                addBaseProperty(ModuleProperties.STEAM_ELECTRIC_ENERGY_GENERATION, EnergyGenerationModuleConfig.thermalEnergyGenerator_3_steamElectricEnergyGenerationBase, "FE");
                addBaseProperty(ModuleProperties.STEAM_ELECTRIC_WATER_CONSUMPTION, EnergyGenerationModuleConfig.thermalEnergyGenerator_3_steamElectricWaterConsumptionBase, "mb");
                addTradeoffProperty(ModuleProperties.STEAM_ELECTRIC_ENERGY_GENERATION, ModuleProperties.STEAM_ELECTRIC_ENERGY_GENERATION, EnergyGenerationModuleConfig.thermalEnergyGenerator_3_steamElectricEnergyGenerationMultiplier);
                addTradeoffProperty(ModuleProperties.STEAM_ELECTRIC_ENERGY_GENERATION, ModuleProperties.STEAM_ELECTRIC_WATER_CONSUMPTION, EnergyGenerationModuleConfig.thermalEnergyGenerator_3_steamElectricWaterConsumptionMultiplier);
            }
            case 4 -> {
                addBaseProperty(ModuleProperties.THERMOELECTRIC_ENERGY_GENERATION, EnergyGenerationModuleConfig.thermalEnergyGenerator_4_thermoelectricEnergyGeneration);

                addBaseProperty(ModuleProperties.STEAM_ELECTRIC_ENERGY_GENERATION, EnergyGenerationModuleConfig.thermalEnergyGenerator_4_steamElectricEnergyGenerationBase, "FE");
                addBaseProperty(ModuleProperties.STEAM_ELECTRIC_WATER_CONSUMPTION, EnergyGenerationModuleConfig.thermalEnergyGenerator_4_steamElectricWaterConsumptionBase, "mb");
                addTradeoffProperty(ModuleProperties.STEAM_ELECTRIC_ENERGY_GENERATION, ModuleProperties.STEAM_ELECTRIC_ENERGY_GENERATION, EnergyGenerationModuleConfig.thermalEnergyGenerator_4_steamElectricEnergyGenerationMultiplier);
                addTradeoffProperty(ModuleProperties.STEAM_ELECTRIC_ENERGY_GENERATION, ModuleProperties.STEAM_ELECTRIC_WATER_CONSUMPTION, EnergyGenerationModuleConfig.thermalEnergyGenerator_4_steamElectricWaterConsumptionMultiplier);
            }
            }
        }

        int ticksPerAction = 20;

        @Override
        public boolean onPlayerTickActive(@NonNull Player player, Level level, @NonNull ItemStack item, int moduleIndex) {
            if (level.isClientSide()) {
                return false;
            }

            double currentHeat = HeatUtils.getPlayerHeat(player).currentHeat();
            double maxHeat = HeatUtils.getPlayerHeat(player).maxHeat();
            double steamPowerPercent = 1;
            double coolingAmount = 0;
            double coolingFactor = 1;
            double generationAmount = 0;

            if (level.getGameTime() % ticksPerAction == 0) {
                int waterAmount = 0;
                double waterConsumption = 0;
                HeatUtils.PlayerHeat heat = HeatUtils.getPlayerHeat(player);
                if (heat.currentHeat() == 0) {
                    return false;
                }
                double efficiency = heat.currentHeat() / heat.maxHeat();

                // Steam electric
                ResourceHandler<FluidResource> fluidHandler = item.getCapability(Capabilities.Fluid.ITEM, ItemAccess.forStack(item));
                if (fluidHandler != null && fluidHandler.size() > 0) {
                    FluidResource fluidResource = fluidHandler.getResource(0);
                    int amountInTank = fluidHandler.getAmountAsInt(0);
                    if (fluidResource.is(Fluids.WATER) && amountInTank > 0) {
                        waterAmount = amountInTank;
                    }
                    waterConsumption = ticksPerAction * applyPropertyModifiers(ModuleProperties.STEAM_ELECTRIC_WATER_CONSUMPTION);
                }

                if (fluidHandler != null && waterAmount > 0 && waterConsumption > 0) {
                    if (waterConsumption > waterAmount) {
                        steamPowerPercent = waterAmount / waterConsumption;
                    }

                    generationAmount = ElectricItemUtils.givePlayerEnergy(
                        player,
                        (int) (ticksPerAction * steamPowerPercent * applyPropertyModifiers(ModuleProperties.STEAM_ELECTRIC_ENERGY_GENERATION)),
                        true
                    );

                    int toDrain = (int) (steamPowerPercent * waterConsumption);
                    if (toDrain > 0) {
                        try (Transaction tx = Transaction.openRoot()) {
                            fluidHandler.extract(FluidResource.of(Fluids.WATER), toDrain, tx);
                            tx.commit();
                        }
                    }
                } else {
                    coolingFactor = currentHeat / maxHeat;
                    efficiency = coolingFactor;
                    generationAmount = ElectricItemUtils.givePlayerEnergy(
                        player,
                        (int) (ticksPerAction * applyPropertyModifiers(ModuleProperties.THERMOELECTRIC_ENERGY_GENERATION)),
                        true
                    );
                }

                coolingAmount = Math.min(generationAmount, currentHeat) * coolingFactor;
                generationAmount = generationAmount * efficiency;

                if (coolingAmount > 0 && generationAmount > 0) {
                    ElectricItemUtils.givePlayerEnergy(player, generationAmount, false);
                    HeatUtils.coolPlayer(player, coolingAmount);
                }
            }
            return false;
        }

        @Override
        public int getTier() {
            return tier;
        }

        @Override
        public boolean isAllowed() {
            return switch (tier) {
                case 1 -> EnergyGenerationModuleConfig.thermalEnergyGenerator_1_isAllowed;
                case 2 -> EnergyGenerationModuleConfig.thermalEnergyGenerator_2_isAllowed;
                case 3 -> EnergyGenerationModuleConfig.thermalEnergyGenerator_3_isAllowed;
                case 4 -> EnergyGenerationModuleConfig.thermalEnergyGenerator_4_isAllowed;
                default -> false;
            };
        }
        @Override
        public boolean onPlayerTickInactive(@NonNull Player player, @NonNull Level level, @NonNull ItemStack item, int moduleIndex) {
            return super.onPlayerTickInactive(player, level, item, moduleIndex);
        }

        @Override
        public String getModuleGroup() {
            return MPSConstants.MOD_ID + ":thermal_generator";
        }
    }
}
