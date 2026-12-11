package lehjr.powersuits.common.item.module.environmental;

import lehjr.numina.common.capabilities.module.powermodule.ModuleCategory;
import lehjr.numina.common.capabilities.module.powermodule.ModuleTarget;
import lehjr.numina.common.capabilities.module.tickable.PlayerTickModule;
import lehjr.numina.common.constants.ModuleProperties;
import lehjr.numina.common.utils.ElectricItemUtils;
import lehjr.numina.common.utils.TagUtils;
import lehjr.powersuits.common.config.module.EnvironmentalModuleConfig;
import lehjr.powersuits.common.constants.MPSConstants;
import lehjr.powersuits.common.item.module.AbstractPowerModule;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.food.FoodData;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class AutoFeederModule extends AbstractPowerModule {
    public AutoFeederModule(Properties properties) {
        super(properties);
    }

    public static class Ticker extends PlayerTickModule {
        public Ticker(ItemStack module) {
            super(module, ModuleCategory.ENVIRONMENTAL, ModuleTarget.HEADONLY);
            addBaseProperty(ModuleProperties.ENERGY_CONSUMPTION, EnvironmentalModuleConfig.autoFeederModuleEnergyConsumptionBase);
            addBaseProperty(ModuleProperties.AUTO_FEEDER_EFFICIENCY, EnvironmentalModuleConfig.autoFeederModuleEatingEfficiencyBase);
            addTradeoffProperty(ModuleProperties.EFFICIENCY, ModuleProperties.ENERGY_CONSUMPTION,
                EnvironmentalModuleConfig.magnetModuleEnergyConsumptionRadiusMultiplier, "FE");
            addTradeoffProperty(ModuleProperties.EFFICIENCY, ModuleProperties.AUTO_FEEDER_EFFICIENCY,
                EnvironmentalModuleConfig.autoFeederModuleEfficiencyEatingEfficiencyMultiplier);
        }

        @Override
        public int getTier() {
            return 1;
        }

        @Override
        public String getModuleGroup() {
            return "";
        }

        @Override
        public boolean isAllowed() {
            return EnvironmentalModuleConfig.autoFeederModuleIsAllowed;
        }


        // TODO: backort this to earlier versions
        @Override
        public boolean onPlayerTickActive(Player player, Level level, ItemStack modularItemStack, int moduleIndex) {
            if (level.isClientSide()) {
                return false;
            }

            float foodLevel = getFoodLevel(getModule());
            float saturationLevel = getSaturationLevel(getModule());
            boolean dirty = false;

            Inventory inv = player.getInventory();
            double eatingEnergyConsumption = applyPropertyModifiers(ModuleProperties.ENERGY_CONSUMPTION);
            double efficiency = applyPropertyModifiers(ModuleProperties.AUTO_FEEDER_EFFICIENCY);

            FoodData foodStats = player.getFoodData();
            int foodNeeded = 20 - foodStats.getFoodLevel();
            float saturationNeeded = 20 - foodStats.getSaturationLevel();

            if (EnvironmentalModuleConfig.autoFeederModuleUseOldAutoFeeder) {
                for (int i = 0; i < inv.getContainerSize(); i++) {
                    ItemStack stack = inv.getItem(i);
                    FoodProperties foodProperties = stack.get(DataComponents.FOOD);
                    if (foodProperties != null) {
                        for (int a = 0; a < stack.getCount(); a++) {
                            foodLevel += (float) (foodProperties.nutrition() * efficiency) * 0.01F;
                            saturationLevel += (float) (Math.min(foodProperties.nutrition() * foodProperties.saturation() * 2.0D, 20D) * efficiency * 0.01);
                        }
                        player.getInventory().setItem(i, ItemStack.EMPTY);
                        dirty = true;
                    }
                }
            } else {
                for (int i = 0; i < inv.getContainerSize(); i++) {
                    if (foodNeeded <= foodLevel) {
                        break;
                    }
                    ItemStack stack = inv.getItem(i);
                    FoodProperties foodProperties = stack.get(DataComponents.FOOD);
                    if (foodProperties != null) {
                        while (foodNeeded > foodLevel && !stack.isEmpty()) {
                            foodLevel += (float) (foodProperties.nutrition() * efficiency) * 0.01F;
                            saturationLevel += (float) (Math.min(foodProperties.nutrition() * foodProperties.saturation() * 2.0D, 20D) * efficiency * 0.01);
                            stack.shrink(1);
                            player.getInventory().setItem(i, stack.isEmpty() ? ItemStack.EMPTY : stack);
                            dirty = true;
                        }
                    }
                }
            }

            if (foodNeeded > 0 && foodLevel >= 1) {
                int foodUsed = 0;
                double playerEnergy = ElectricItemUtils.getPlayerEnergy(player);
                if (foodLevel >= foodNeeded && foodNeeded * eatingEnergyConsumption * 0.5 < playerEnergy) {
                    foodUsed = foodNeeded;
                } else if ((foodNeeded - foodLevel) > 0 && foodLevel * eatingEnergyConsumption * 0.5 < playerEnergy) {
                    foodUsed = (int) foodLevel;
                } else if (eatingEnergyConsumption * 0.5 < playerEnergy && foodLevel >= 1) {
                    foodUsed = 1;
                }

                if (foodUsed > 0) {
                    foodStats.setFoodLevel(Math.min(20, foodStats.getFoodLevel() + foodUsed));
                    foodLevel -= foodUsed;
                    ElectricItemUtils.drainPlayerEnergy(player, (int) (eatingEnergyConsumption * 0.5 * foodUsed), false);
                    dirty = true;

                    if (saturationNeeded >= 1.0D) {
                        int saturationUsed = 0;
                        playerEnergy = ElectricItemUtils.getPlayerEnergy(player);
                        if (saturationLevel >= saturationNeeded && saturationNeeded * eatingEnergyConsumption * 0.5 < playerEnergy) {
                            saturationUsed = (int) saturationNeeded;
                        } else if ((saturationNeeded - saturationLevel) > 0 && saturationLevel * eatingEnergyConsumption * 0.5 < playerEnergy) {
                            saturationUsed = (int) saturationLevel;
                        } else if (eatingEnergyConsumption * 0.5 < playerEnergy && saturationLevel >= 1) {
                            saturationUsed = 1;
                        }

                        if (saturationUsed > 0) {
                            foodStats.setSaturation(Math.min(foodStats.getFoodLevel(), foodStats.getSaturationLevel() + saturationUsed));
                            saturationLevel -= saturationUsed;
                            ElectricItemUtils.drainPlayerEnergy(player, (int) (eatingEnergyConsumption * 0.5 * saturationUsed), false);
                        }
                    }
                }
            }

            if (dirty) {
                setFoodLevel(foodLevel);
                setSaturationLevel(saturationLevel);
            }
            return dirty;
        }

        public void setFoodLevel(float food) {
            this.module = TagUtils.setModuleFloat(getModule(), MPSConstants.TAG_FOOD, food);
        }

        public void setSaturationLevel(float saturation) {
            this.module = TagUtils.setModuleFloat(getModule(), MPSConstants.TAG_SATURATION, saturation);
        }
    }

    public static float getFoodLevel(ItemStack stack) {
        return TagUtils.getModuleFloat(stack, MPSConstants.TAG_FOOD);
    }

    public static float getSaturationLevel(ItemStack stack) {
        return TagUtils.getModuleFloat(stack, MPSConstants.TAG_SATURATION);
    }
}
