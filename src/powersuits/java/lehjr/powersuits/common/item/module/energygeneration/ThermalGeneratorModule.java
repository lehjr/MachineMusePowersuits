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
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.material.Fluids;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.fluids.capability.IFluidHandler;
import net.neoforged.neoforge.fluids.capability.IFluidHandlerItem;
import org.jspecify.annotations.NonNull;

/**
 * Created by User: Andrew2448
 * 6:43 PM 4/23/13
 */
public class ThermalGeneratorModule extends AbstractPowerModule {
    public static class ThermalGeneratorTickingCapability extends PlayerTickModule {
        final int tier;

        public ThermalGeneratorTickingCapability(ItemStack module, int tier) {
            super(module, ModuleCategory.ENERGY_GENERATION, ModuleTarget.TORSOONLY);
            this.tier = tier;
            switch (tier) {
            case 1 -> {
                addBaseProperty(ModuleProperties.THERMOELECTRIC_ENERGY_GENERATION,
                    EnergyGenerationModuleConfig.thermalEnergyGenerator_1_thermoelectricEnergyGeneration);
                addBaseProperty(ModuleProperties.STEAM_ELECTRIC_ENERGY_GENERATION,
                    EnergyGenerationModuleConfig.thermalEnergyGenerator_1_steamElectricEnergyGenerationBase, "FE");
                addBaseProperty(ModuleProperties.STEAM_ELECTRIC_WATER_CONSUMPTION,
                    EnergyGenerationModuleConfig.thermalEnergyGenerator_1_steamElectricWaterConsumptionBase, "mb");
                addTradeoffProperty(ModuleProperties.STEAM_ELECTRIC_ENERGY_GENERATION, ModuleProperties.STEAM_ELECTRIC_ENERGY_GENERATION,
                    EnergyGenerationModuleConfig.thermalEnergyGenerator_1_steamElectricEnergyGenerationMultiplier);
                addTradeoffProperty(ModuleProperties.STEAM_ELECTRIC_ENERGY_GENERATION, ModuleProperties.STEAM_ELECTRIC_WATER_CONSUMPTION,
                    EnergyGenerationModuleConfig.thermalEnergyGenerator_1_steamElectricWaterConsumptionMultiplier);
            }
            case 2 -> {
                addBaseProperty(ModuleProperties.THERMOELECTRIC_ENERGY_GENERATION,
                    EnergyGenerationModuleConfig.thermalEnergyGenerator_2_thermoelectricEnergyGeneration);
                addBaseProperty(ModuleProperties.STEAM_ELECTRIC_ENERGY_GENERATION,
                    EnergyGenerationModuleConfig.thermalEnergyGenerator_2_steamElectricEnergyGenerationBase, "FE");
                addBaseProperty(ModuleProperties.STEAM_ELECTRIC_WATER_CONSUMPTION,
                    EnergyGenerationModuleConfig.thermalEnergyGenerator_2_steamElectricWaterConsumptionBase, "mb");
                addTradeoffProperty(ModuleProperties.STEAM_ELECTRIC_ENERGY_GENERATION, ModuleProperties.STEAM_ELECTRIC_ENERGY_GENERATION,
                    EnergyGenerationModuleConfig.thermalEnergyGenerator_2_steamElectricEnergyGenerationMultiplier);
                addTradeoffProperty(ModuleProperties.STEAM_ELECTRIC_ENERGY_GENERATION, ModuleProperties.STEAM_ELECTRIC_WATER_CONSUMPTION,
                    EnergyGenerationModuleConfig.thermalEnergyGenerator_2_steamElectricWaterConsumptionMultiplier);
            }
            case 3 -> {
                addBaseProperty(ModuleProperties.THERMOELECTRIC_ENERGY_GENERATION,
                    EnergyGenerationModuleConfig.thermalEnergyGenerator_3_thermoelectricEnergyGeneration);
                addBaseProperty(ModuleProperties.STEAM_ELECTRIC_ENERGY_GENERATION,
                    EnergyGenerationModuleConfig.thermalEnergyGenerator_3_steamElectricEnergyGenerationBase, "FE");
                addBaseProperty(ModuleProperties.STEAM_ELECTRIC_WATER_CONSUMPTION,
                    EnergyGenerationModuleConfig.thermalEnergyGenerator_3_steamElectricWaterConsumptionBase, "mb");
                addTradeoffProperty(ModuleProperties.STEAM_ELECTRIC_ENERGY_GENERATION, ModuleProperties.STEAM_ELECTRIC_ENERGY_GENERATION,
                    EnergyGenerationModuleConfig.thermalEnergyGenerator_3_steamElectricEnergyGenerationMultiplier);
                addTradeoffProperty(ModuleProperties.STEAM_ELECTRIC_ENERGY_GENERATION, ModuleProperties.STEAM_ELECTRIC_WATER_CONSUMPTION,
                    EnergyGenerationModuleConfig.thermalEnergyGenerator_3_steamElectricWaterConsumptionMultiplier);
            }
            case 4 -> {
                addBaseProperty(ModuleProperties.THERMOELECTRIC_ENERGY_GENERATION,
                    EnergyGenerationModuleConfig.thermalEnergyGenerator_4_thermoelectricEnergyGeneration);
                addBaseProperty(ModuleProperties.STEAM_ELECTRIC_ENERGY_GENERATION,
                    EnergyGenerationModuleConfig.thermalEnergyGenerator_4_steamElectricEnergyGenerationBase, "FE");
                addBaseProperty(ModuleProperties.STEAM_ELECTRIC_WATER_CONSUMPTION,
                    EnergyGenerationModuleConfig.thermalEnergyGenerator_4_steamElectricWaterConsumptionBase, "mb");
                addTradeoffProperty(ModuleProperties.STEAM_ELECTRIC_ENERGY_GENERATION, ModuleProperties.STEAM_ELECTRIC_ENERGY_GENERATION,
                    EnergyGenerationModuleConfig.thermalEnergyGenerator_4_steamElectricEnergyGenerationMultiplier);
                addTradeoffProperty(ModuleProperties.STEAM_ELECTRIC_ENERGY_GENERATION, ModuleProperties.STEAM_ELECTRIC_WATER_CONSUMPTION,
                    EnergyGenerationModuleConfig.thermalEnergyGenerator_4_steamElectricWaterConsumptionMultiplier);
            }
            }
        }

        int ticksPerAction = 20;

        @Override
        public boolean onPlayerTickActive(@NonNull Player player, Level level, @NonNull ItemStack item, int moduleIndex) {
            if (level.isClientSide() || level.getGameTime() % ticksPerAction != 0) {
                return false;
            }

            HeatUtils.PlayerHeat heat = HeatUtils.getPlayerHeat(player);
            double currentHeat = heat.currentHeat();
            double maxHeat = heat.maxHeat();
            if (Double.compare(currentHeat, 0.0) != 1 || Double.compare(maxHeat, 0.0) != 1) {
                return false;
            }

            double heatRatio = Math.min(1.0D, currentHeat / maxHeat);
            double steamPowerPercent = 1.0D;
            double coolingFactor = 1.0D;
            double generationAmount;
            int toDrain = 0;

            IFluidHandlerItem fluidHandler = item.getCapability(Capabilities.FluidHandler.ITEM);

            int waterAmount = 0;
            double waterConsumption = 0;
            if (fluidHandler != null && fluidHandler.getTanks() > 0) {
                FluidStack fluidStack = fluidHandler.getFluidInTank(0);
                if (fluidStack.is(Fluids.WATER) && fluidStack.getAmount() > 0) {
                    waterAmount = fluidStack.getAmount();
                }
                waterConsumption = ticksPerAction * applyPropertyModifiers(ModuleProperties.STEAM_ELECTRIC_WATER_CONSUMPTION);
            }

            if (fluidHandler != null && waterAmount > 0 && Double.compare(waterConsumption, 0.0) == 1) {
                if (Double.compare(waterConsumption, waterAmount) == 1) {
                    steamPowerPercent = waterAmount / waterConsumption;
                }

                double maxPossibleGen = ticksPerAction * steamPowerPercent * applyPropertyModifiers(ModuleProperties.STEAM_ELECTRIC_ENERGY_GENERATION);
                generationAmount = ElectricItemUtils.givePlayerEnergy(player, maxPossibleGen, true) * heatRatio;
                if (Double.compare(maxPossibleGen, 0.0) == 1 && Double.compare(generationAmount, 0.0) == 1) {
                    double acceptedRatio = Math.min(1.0D, generationAmount / maxPossibleGen);
                    toDrain = (int) Math.floor(steamPowerPercent * waterConsumption * acceptedRatio);
                }
            } else {
                coolingFactor = heatRatio;
                double maxPossibleGen = ticksPerAction * applyPropertyModifiers(ModuleProperties.THERMOELECTRIC_ENERGY_GENERATION);
                generationAmount = ElectricItemUtils.givePlayerEnergy(player, maxPossibleGen, true) * heatRatio;
            }

            double coolingAmount = Math.min(generationAmount, currentHeat) * coolingFactor;

            if (Double.compare(coolingAmount, 0.0) == 1 && Double.compare(generationAmount, 0.0) == 1) {
                if (toDrain > 0 && fluidHandler != null) {
                    fluidHandler.drain(new FluidStack(Fluids.WATER, toDrain), IFluidHandler.FluidAction.EXECUTE);
                }
                ElectricItemUtils.givePlayerEnergy(player, generationAmount, false);
                HeatUtils.coolPlayer(player, coolingAmount);
            }
            return false;
        }

        @Override
        public int getTier() {
            return tier;
        }

        @Override
        public String getModuleGroup() {
            return MPSConstants.MOD_ID + ":thermal_generator";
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
    }
}
