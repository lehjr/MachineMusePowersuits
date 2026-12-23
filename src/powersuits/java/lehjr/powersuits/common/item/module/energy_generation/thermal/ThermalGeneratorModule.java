package lehjr.powersuits.common.item.module.energy_generation.thermal;

import lehjr.numina.common.capabilities.module.powermodule.IPowerModule;
import lehjr.numina.common.capabilities.module.powermodule.ModuleCategory;
import lehjr.numina.common.capabilities.module.powermodule.ModuleTarget;
import lehjr.numina.common.capabilities.module.tickable.PlayerTickModule;
import lehjr.numina.common.constants.ModuleProperties;
import lehjr.numina.common.registration.NuminaCapabilities;
import lehjr.numina.common.utils.ElectricItemUtils;
import lehjr.numina.common.utils.HeatUtils;
import lehjr.powersuits.common.config.module.EnergyGenerationModuleConfig;
import lehjr.powersuits.common.constants.MPSConstants;
import lehjr.powersuits.common.item.module.AbstractPowerModule;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.material.Fluids;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.ForgeCapabilities;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import net.minecraftforge.common.util.LazyOptional;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.capability.IFluidHandler;
import net.minecraftforge.fluids.capability.IFluidHandlerItem;

import javax.annotation.Nullable;

/**
 * Created by User: Andrew2448
 * 6:43 PM 4/23/13
 */
public class ThermalGeneratorModule extends AbstractPowerModule {
    int tier;
    public ThermalGeneratorModule(int tierIn) {
        tier = tierIn;
    }

    @Nullable
    @Override
    public ICapabilityProvider initCapabilities (ItemStack stack, @Nullable CompoundTag nbt){
        return new CapProvider(stack, tier);
    }

    public static class CapProvider implements ICapabilityProvider {
        ItemStack module;
        private final ThermalGeneratorTickingCapability ticker;
        private final LazyOptional<IPowerModule> powerModuleHolder;

        public CapProvider(ItemStack module, int tier) {
            this.module = module;
            this.ticker = new ThermalGeneratorTickingCapability(module, tier);

            powerModuleHolder = LazyOptional.of(() -> {
                ticker.loadCapValues();
                return ticker;
            });
        }

        public static class ThermalGeneratorTickingCapability extends PlayerTickModule {
            int tier;
            public ThermalGeneratorTickingCapability(ItemStack module, int tier) {
                super(module, ModuleCategory.ENERGY_GENERATION, ModuleTarget.TORSOONLY);
                this.tier = tier;
                switch(tier) {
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

            int ticksPerAction = 20; // Todo: test and implement where possible... maybe add another config for this

            @Override
            public boolean onPlayerTickActive(Player player, Level level, ItemStack item, int moduleIndex) {
                if (level.isClientSide() || level.getGameTime() % ticksPerAction != 0) {
                    return false;
                }

                HeatUtils.PlayerHeat heat = HeatUtils.getPlayerHeat(player);
                double currentHeat = heat.currentHeat();
                double maxHeat = heat.maxHeat();
                if (currentHeat <= 0 || maxHeat <= 0) {
                    return false;
                }

                double heatRatio = Math.min(1.0D, currentHeat / maxHeat);
                double steamPowerPercent = 1.0D;
                double coolingFactor = 1.0D;
                double generationAmount;
                int toDrain = 0;

                IFluidHandlerItem fluidHandler = item.getCapability(ForgeCapabilities.FLUID_HANDLER_ITEM).resolve().orElse(null);

                int waterAmount = 0;
                double waterConsumption = 0;
                if (fluidHandler != null && fluidHandler.getTanks() > 0) {
                    FluidStack fluidStack = fluidHandler.getFluidInTank(0);
                    if (fluidStack.getFluid() == Fluids.WATER && fluidStack.getAmount() > 0) {
                        waterAmount = fluidStack.getAmount();
                    }
                    waterConsumption = ticksPerAction * applyPropertyModifiers(ModuleProperties.STEAM_ELECTRIC_WATER_CONSUMPTION);
                }

                if (fluidHandler != null && waterAmount > 0 && waterConsumption > 0) {
                    if (waterConsumption > waterAmount) {
                        steamPowerPercent = waterAmount / waterConsumption;
                    }

                    double maxPossibleGen = ticksPerAction * steamPowerPercent * applyPropertyModifiers(ModuleProperties.STEAM_ELECTRIC_ENERGY_GENERATION);
                    generationAmount = ElectricItemUtils.givePlayerEnergy(player, maxPossibleGen, true) * heatRatio;
                    if (maxPossibleGen > 0 && generationAmount > 0) {
                        double acceptedRatio = Math.min(1.0D, generationAmount / maxPossibleGen);
                        toDrain = (int) Math.floor(steamPowerPercent * waterConsumption * acceptedRatio);
                    }
                } else {
                    coolingFactor = heatRatio;
                    double maxPossibleGen = ticksPerAction * applyPropertyModifiers(ModuleProperties.THERMOELECTRIC_ENERGY_GENERATION);
                    generationAmount = ElectricItemUtils.givePlayerEnergy(player, maxPossibleGen, true) * heatRatio;
                }

                double coolingAmount = Math.min(generationAmount, currentHeat) * coolingFactor;

                if (coolingAmount > 0 && generationAmount > 0) {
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
                    case 1-> EnergyGenerationModuleConfig.thermalEnergyGenerator_1_isAllowed;
                    case 2-> EnergyGenerationModuleConfig.thermalEnergyGenerator_2_isAllowed;
                    case 3-> EnergyGenerationModuleConfig.thermalEnergyGenerator_3_isAllowed;
                    case 4-> EnergyGenerationModuleConfig.thermalEnergyGenerator_4_isAllowed;
                    default -> false;
                };
            }

            @Override
            public boolean onPlayerTickInactive(Player player, Level level, ItemStack item, int moduleIndex) {
                return super.onPlayerTickInactive(player, level, item, moduleIndex);
            }
        }
        /** ICapabilityProvider ----------------------------------------------------------------------- */
        @Override
        public <T> LazyOptional<T> getCapability(final Capability<T> capability, final Direction side) {
            final LazyOptional<T> powerModuleCapability = NuminaCapabilities.Module.POWER_MODULE.orEmpty(capability, powerModuleHolder);
            if (powerModuleCapability.isPresent()) {
                return powerModuleCapability;
            }
            return LazyOptional.empty();
        }
    }
}