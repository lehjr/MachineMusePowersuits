package lehjr.powersuits.common.item.module.movement;

import lehjr.numina.common.capabilities.inventory.modularitem.IModularItem;
import lehjr.numina.common.capabilities.module.powermodule.ModuleCategory;
import lehjr.numina.common.capabilities.module.powermodule.ModuleTarget;
import lehjr.numina.common.capabilities.module.tickable.PlayerTickModule;
import lehjr.numina.common.constants.ModuleProperties;
import lehjr.numina.common.registration.NuminaCapabilities;
import lehjr.numina.common.utils.ElectricItemUtils;
import lehjr.powersuits.common.config.module.MovementModuleConfig;
import lehjr.powersuits.common.item.module.AbstractPowerModule;
import lehjr.powersuits.common.network.MPSPackets;
import lehjr.powersuits.common.network.packets.serverbound.SetSprintAssistDoubleAndDrainServerBound;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

import javax.annotation.Nonnull;

/**
 * Ported by leon on 10/18/16.
 */
public class SprintAssistModule extends AbstractPowerModule {
    public static class Ticker extends PlayerTickModule {
        public Ticker(ItemStack module) {
            super(module, ModuleCategory.MOVEMENT, ModuleTarget.LEGSONLY);
            // Sprinting ------------------------------------------------------------------------------------------------------------------
            addBaseProperty(ModuleProperties.SPRINT_ENERGY_CONSUMPTION, MovementModuleConfig.sprintAssistModuleSprintEnergyConsumptionBase, "RF");
            addTradeoffProperty(ModuleProperties.SPRINT_ASSIST, ModuleProperties.SPRINT_ENERGY_CONSUMPTION,
                MovementModuleConfig.sprintAssistModuleSprintEnergyConsumptionAssistMultiplier);
            addBaseProperty(ModuleProperties.SPRINT_SPEED_MULTIPLIER, MovementModuleConfig.sprintAssistModuleSprintSpeedBase, "%");
            addTradeoffProperty(ModuleProperties.SPRINT_ASSIST, ModuleProperties.SPRINT_SPEED_MULTIPLIER,
                MovementModuleConfig.sprintAssistModuleSprintSpeedAssistMultiplier);

            // Sprint Food Compensation -------------------------------------------------------------------------------
            addBaseProperty(ModuleProperties.EXHAUSTION_COMPENSATION, MovementModuleConfig.sprintAssistModuleExhaustionCompensationBase, "%");
            addTradeoffProperty(ModuleProperties.COMPENSATION, ModuleProperties.SPRINT_ENERGY_CONSUMPTION,
                MovementModuleConfig.sprintAssistExhaustionCompensationEnergyConsumptionMultiplier);
            addTradeoffProperty(ModuleProperties.COMPENSATION, ModuleProperties.EXHAUSTION_COMPENSATION,
                MovementModuleConfig.sprintAssistExhaustionCompensationCompensationMultiplier);

            // Walking --------------------------------------------------------------------------------------------------------------------
            addBaseProperty(ModuleProperties.WALKING_ENERGY_CONSUMPTION, MovementModuleConfig.sprintAssistModuleWalkingEnergyBase, "RF");
            addTradeoffProperty(ModuleProperties.WALKING_ASSISTANCE, ModuleProperties.WALKING_ENERGY_CONSUMPTION,
                MovementModuleConfig.sprintAssistModuleWalkingEnergyWalkingAssistanceMultiplier);
            addBaseProperty(ModuleProperties.WALKING_SPEED_MULTIPLIER, MovementModuleConfig.sprintAssistModuleWalkingSpeedMultiplierBase, "%");
            addTradeoffProperty(ModuleProperties.WALKING_ASSISTANCE, ModuleProperties.WALKING_SPEED_MULTIPLIER,
                MovementModuleConfig.sprintAssistModuleWalkingSpeedMultiplierWalkingAssistMultiplier);
        }

        @Override
        public int getTier() {
            return 1;
        }

        @Override
        public boolean isAllowed() {
            return MovementModuleConfig.sprintAssistModuleIsAllowed;
        }

        @Override
        public boolean onPlayerTickActive(Player player, Level level, @Nonnull ItemStack armorLegs, int moduleIndex) {
            IModularItem iModularItem = NuminaCapabilities.getModularItem(armorLegs);
            if (iModularItem == null) {
                return false;
            }

            boolean restricted = player.getAbilities().flying || player.isPassenger() || player.isFallFlying() || player.isInWaterOrBubble();
            double totalEnergy = ElectricItemUtils.getPlayerEnergy(player);

            // Server-side periodic energy drain & exhaustion compensation while speed boost is active
            if (!level.isClientSide()) {
                double activeBoost = iModularItem.getModuleDouble(moduleIndex, ModuleProperties.MOVEMENT_SPEED);
                if (Double.compare(activeBoost, 0.0) == 1 && (level.getGameTime() % 20) == 0) {
                    boolean sprinting = player.isSprinting();
                    double cost = sprinting ?
                        applyPropertyModifiers(ModuleProperties.SPRINT_ENERGY_CONSUMPTION) :
                        applyPropertyModifiers(ModuleProperties.WALKING_ENERGY_CONSUMPTION);
                    ElectricItemUtils.drainPlayerEnergy(player, (int) Math.ceil(cost), false);
                    if (sprinting) {
                        double exhaustionComp = applyPropertyModifiers(ModuleProperties.EXHAUSTION_COMPENSATION);
                        if (Double.compare(exhaustionComp, 0.0) == 1) {
                            player.getFoodData().addExhaustion((float) (-0.01 * exhaustionComp));
                        }
                    }
                }
                return false;
            }

            // Client-side: compute desired boost from player input (survives jumping!)
            double targetSpeed = 0;
            int drainAmount = 0;

            if (!restricted && (Math.abs(player.zza) > 1e-3 || Math.abs(player.xxa) > 1e-3)) {
                if (player.isSprinting()) {
                    double sprintCost = applyPropertyModifiers(ModuleProperties.SPRINT_ENERGY_CONSUMPTION);
                    if (Double.compare(sprintCost, totalEnergy) == -1) {
                        targetSpeed = applyPropertyModifiers(ModuleProperties.SPRINT_SPEED_MULTIPLIER) * 0.13;
                        drainAmount = (int) Math.ceil(sprintCost);
                    }
                } else {
                    double walkCost = applyPropertyModifiers(ModuleProperties.WALKING_ENERGY_CONSUMPTION);
                    if (Double.compare(walkCost, totalEnergy) == -1) {
                        targetSpeed = applyPropertyModifiers(ModuleProperties.WALKING_SPEED_MULTIPLIER) * 0.1;
                        drainAmount = (int) Math.ceil(walkCost);
                    }
                }
            }

            double currentSpeed = iModularItem.getModuleDouble(moduleIndex, ModuleProperties.MOVEMENT_SPEED);
            if (Math.abs(targetSpeed - currentSpeed) > 1e-4) {
                setPlayerSpeed(targetSpeed, drainAmount);
            }
            player.getAbilities().setFlyingSpeed(Double.compare(targetSpeed, 0.0) == 1 ? player.getSpeed() * 0.2f : 0.02f);
            return false;
        }

        @Override
        public boolean onPlayerTickInactive(Player player, Level level, @Nonnull ItemStack itemStack, int moduleIndex) {
            if (level.isClientSide()) {
                IModularItem iModularItem = NuminaCapabilities.getModularItem(itemStack);
                double currentSpeed = iModularItem != null ? iModularItem.getModuleDouble(moduleIndex, ModuleProperties.MOVEMENT_SPEED) : 0.0;
                if (Math.abs(currentSpeed) > 1e-4) {
                    setPlayerSpeed(0, 0);
                }
                player.getAbilities().setFlyingSpeed(0.02f);
            }
            return false;
        }

        void setPlayerSpeed(double value, int drainAmount) {
            try {
                MPSPackets.sendToServer(new SetSprintAssistDoubleAndDrainServerBound(value, drainAmount));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
