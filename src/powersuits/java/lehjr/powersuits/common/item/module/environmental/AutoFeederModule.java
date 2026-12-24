package lehjr.powersuits.common.item.module.environmental;

import lehjr.numina.common.capabilities.inventory.modularitem.IModularItem;
import lehjr.numina.common.capabilities.module.powermodule.ModuleCategory;
import lehjr.numina.common.capabilities.module.powermodule.ModuleTarget;
import lehjr.numina.common.capabilities.module.tickable.PlayerTickModule;
import lehjr.numina.common.constants.ModuleProperties;
import lehjr.numina.common.registration.NuminaCapabilities;
import lehjr.numina.common.utils.ElectricItemUtils;
import lehjr.numina.common.utils.TagUtils;
import lehjr.powersuits.common.config.module.EnvironmentalModuleConfig;
import lehjr.powersuits.common.item.module.AbstractPowerModule;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.food.FoodData;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

import javax.annotation.Nonnull;
import java.util.stream.IntStream;

public class AutoFeederModule extends AbstractPowerModule {
    public static float getFoodLevel(@Nonnull ItemStack stack) {
        return TagUtils.getModuleFloat(stack, ModuleProperties.TAG_FOOD);
    }

    public static void setFoodLevel(@Nonnull ItemStack stack, float food) {
        TagUtils.setModuleFloat(stack, ModuleProperties.TAG_FOOD, food);
    }

    public static float getSaturationLevel(@Nonnull ItemStack stack) {
        return TagUtils.getModuleFloat(stack, ModuleProperties.TAG_SATURATION);
    }

    public static void setSaturationLevel(@Nonnull ItemStack stack, float saturation) {
        TagUtils.setModuleFloat(stack, ModuleProperties.TAG_SATURATION, saturation);
    }

    public static class Ticker extends PlayerTickModule {
        public Ticker(ItemStack module) {
            super(module, ModuleCategory.ENVIRONMENTAL, ModuleTarget.HEADONLY);
            addBaseProperty(ModuleProperties.ENERGY_CONSUMPTION, EnvironmentalModuleConfig.autoFeederModuleEnergyConsumptionBase);
            addBaseProperty(ModuleProperties.AUTO_FEEDER_EFFICIENCY, EnvironmentalModuleConfig.autoFeederModuleEatingEfficiencyBase);
            addTradeoffProperty(ModuleProperties.EFFICIENCY, ModuleProperties.ENERGY_CONSUMPTION, EnvironmentalModuleConfig.autoFeederModuleEfficiencyEnergyConsumptionMultiplier, "FE");
            addTradeoffProperty(ModuleProperties.EFFICIENCY, ModuleProperties.AUTO_FEEDER_EFFICIENCY, EnvironmentalModuleConfig.autoFeederModuleEfficiencyEatingEfficiencyMultiplier);
        }

        @Override
        public int getTier() {
            return 1;
        }

        @Override
        public boolean isAllowed() {
            return EnvironmentalModuleConfig.autoFeederModuleIsAllowed;
        }

        @Override
        public boolean onPlayerTickActive(Player player, Level level, ItemStack modularItemStack, int moduleIndex) {
            if (level.isClientSide()) {
                return false;
            }

            IModularItem modularItem = NuminaCapabilities.getModularItem(modularItemStack);
            if (modularItem == null) {
                return false;
            }

            float initialFood = modularItem.getModuleFloat(moduleIndex, ModuleProperties.TAG_FOOD);
            float initialSaturation = modularItem.getModuleFloat(moduleIndex, ModuleProperties.TAG_SATURATION);
            float foodLevel = initialFood;
            float saturationLevel = initialSaturation;

            Inventory inv = player.getInventory();
            double eatingEnergyConsumption = applyPropertyModifiers(ModuleProperties.ENERGY_CONSUMPTION);
            double efficiency = applyPropertyModifiers(ModuleProperties.AUTO_FEEDER_EFFICIENCY);

            FoodData foodStats = player.getFoodData();
            int foodNeeded = 20 - foodStats.getFoodLevel();
            float saturationNeeded = 20.0F - foodStats.getSaturationLevel();

            // Absorb food from inventory into module buffer
            if (EnvironmentalModuleConfig.autoFeederModuleUseOldAutoFeeder) {
                for (int i : IntStream.range(0, inv.getContainerSize()).toArray()) {
                    ItemStack stack = inv.getItem(i);
                    FoodProperties foodProperties = stack.getFoodProperties(player);
                    if (foodProperties != null && foodProperties.nutrition() > 0) {
                        int count = stack.getCount();
                        foodLevel += (float) (foodProperties.nutrition() * efficiency * 0.01D * count);
                        saturationLevel += (float) (Math.min(foodProperties.nutrition() * foodProperties.saturation() * 2.0D, 20.0D) * efficiency * 0.01D * count);
                        inv.setItem(i, ItemStack.EMPTY);
                    }
                }
            } else if (Float.compare(foodNeeded, foodLevel) == 1) {
                for (int i : IntStream.range(0, inv.getContainerSize()).toArray()) {
                    if (Float.compare(foodNeeded, foodLevel) != 1) {
                        break;
                    }
                    ItemStack stack = inv.getItem(i);
                    FoodProperties foodProperties = stack.getFoodProperties(player);
                    if (foodProperties != null && foodProperties.nutrition() > 0) {
                        float nutritionPerItem = (float) (foodProperties.nutrition() * efficiency * 0.01D);
                        float saturationPerItem = (float) (Math.min(foodProperties.nutrition() * foodProperties.saturation() * 2.0D, 20.0D) * efficiency * 0.01D);
                        while (!stack.isEmpty() && Float.compare(foodNeeded, foodLevel) == 1) {
                            foodLevel += nutritionPerItem;
                            saturationLevel += saturationPerItem;
                            stack.shrink(1);
                        }
                        if (stack.isEmpty()) {
                            inv.setItem(i, ItemStack.EMPTY);
                        }
                    }
                }
            }

            // Feed player from module buffer when hungry
            double playerEnergy = ElectricItemUtils.getPlayerEnergy(player);
            double halfCost = eatingEnergyConsumption * 0.5D;

            if (foodNeeded > 0 && Float.compare(foodLevel, 1.0F) != -1 && Double.compare(halfCost, playerEnergy) == -1) {
                int maxAffordableFood = Double.compare(halfCost, 0.0) == 1 ? (int) (playerEnergy / halfCost) : foodNeeded;
                int foodUsed = Math.min(foodNeeded, Math.min((int) foodLevel, maxAffordableFood));

                if (foodUsed > 0) {
                    foodStats.setFoodLevel(Math.min(20, foodStats.getFoodLevel() + foodUsed));
                    foodLevel -= foodUsed;
                    int foodEnergyCost = (int) Math.ceil(halfCost * foodUsed);
                    ElectricItemUtils.drainPlayerEnergy(player, foodEnergyCost, false);
                    playerEnergy -= foodEnergyCost;

                    if (Float.compare(saturationNeeded, 1.0F) != -1 && Float.compare(saturationLevel, 1.0F) != -1 && Double.compare(halfCost, playerEnergy) == -1) {
                        int maxAffordableSat = Double.compare(halfCost, 0.0) == 1 ? (int) (playerEnergy / halfCost) : (int) saturationNeeded;
                        int saturationUsed = Math.min((int) saturationNeeded, Math.min((int) saturationLevel, maxAffordableSat));

                        if (saturationUsed > 0) {
                            foodStats.setSaturation(Math.min(20.0F, foodStats.getSaturationLevel() + saturationUsed));
                            saturationLevel -= saturationUsed;
                            ElectricItemUtils.drainPlayerEnergy(player, (int) Math.ceil(halfCost * saturationUsed), false);
                        }
                    }
                }
            }

            // Only persist DataComponent when buffer values actually changed
            if (Math.abs(foodLevel - initialFood) > 1e-4F) {
                modularItem.setModuleFloat(moduleIndex, ModuleProperties.TAG_FOOD, foodLevel);
            }
            if (Math.abs(saturationLevel - initialSaturation) > 1e-4F) {
                modularItem.setModuleFloat(moduleIndex, ModuleProperties.TAG_SATURATION, saturationLevel);
            }
            return false;
        }
    }
}
