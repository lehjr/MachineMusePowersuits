package lehjr.powersuits.common.item.module.movement;

import lehjr.numina.common.capabilities.module.powermodule.ModuleCategory;
import lehjr.numina.common.capabilities.module.powermodule.ModuleTarget;
import lehjr.numina.common.capabilities.module.tickable.PlayerTickModule;
import lehjr.numina.common.constants.ModuleProperties;
import lehjr.numina.common.utils.ElectricItemUtils;
import lehjr.powersuits.common.config.module.MovementModuleConfig;
import lehjr.powersuits.common.constants.MPSConstants;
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
    public SprintAssistModule(Properties properties) {
        super(properties);
    }

    public static class Ticker extends PlayerTickModule {
        public Ticker(@Nonnull ItemStack module) {
            super(module, ModuleCategory.MOVEMENT, ModuleTarget.LEGSONLY);
            // Sprinting ------------------------------------------------------------------------------------------------------------------
            addBaseProperty(ModuleProperties.SPRINT_ENERGY_CONSUMPTION,MovementModuleConfig.sprintAssistModuleSprintEnergyConsumptionBase, "RF");
            addTradeoffProperty(ModuleProperties.SPRINT_ASSIST, ModuleProperties.SPRINT_ENERGY_CONSUMPTION, MovementModuleConfig.sprintAssistModuleSprintEnergyConsumptionAssistMultiplier);
            addBaseProperty(ModuleProperties.SPRINT_SPEED_MULTIPLIER, MovementModuleConfig.sprintAssistModuleSprintSpeedBase, "%");
            addTradeoffProperty(ModuleProperties.SPRINT_ASSIST, ModuleProperties.SPRINT_SPEED_MULTIPLIER, MovementModuleConfig.sprintAssistModuleSprintSpeedAssistMultiplier);

            // Sprint Food Compensation -------------------------------------------------------------------------------
            addBaseProperty(ModuleProperties.EXHAUSTION_COMPENSATION, MovementModuleConfig.sprintAssistModuleExhaustionCompensationBase, "%");
            addTradeoffProperty(ModuleProperties.COMPENSATION, ModuleProperties.SPRINT_ENERGY_CONSUMPTION, MovementModuleConfig.sprintAssistExhaustionCompensationEnergyConsumptionMultiplier);
            addTradeoffProperty(ModuleProperties.COMPENSATION, ModuleProperties.EXHAUSTION_COMPENSATION, MovementModuleConfig.sprintAssistExhaustionCompensationCompensationMultiplier);


            // Walking --------------------------------------------------------------------------------------------------------------------
            addBaseProperty(ModuleProperties.WALKING_ENERGY_CONSUMPTION, MovementModuleConfig.sprintAssistModuleWalkingEnergyBase, "RF");
            addTradeoffProperty(ModuleProperties.WALKING_ASSISTANCE, ModuleProperties.WALKING_ENERGY_CONSUMPTION, MovementModuleConfig.sprintAssistModuleWalkingEnergyWalkingAssistanceMultiplier);
            addBaseProperty(ModuleProperties.WALKING_SPEED_MULTIPLIER, MovementModuleConfig.sprintAssistModuleWalkingSpeedMultiplierBase, "%");
            addTradeoffProperty(ModuleProperties.WALKING_ASSISTANCE, ModuleProperties.WALKING_SPEED_MULTIPLIER, MovementModuleConfig.sprintAssistModuleWalkingSpeedMultiplierWalkingAssistMultiplier);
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
            return MovementModuleConfig.sprintAssistModuleIsAllowed;
        }


        /*
         * Testing shows neither walkDistO or deltaMovement update on the server side, and deltaMovement often returns NaN
         */
        @Override
        public boolean onPlayerTickActive(Player player, Level level, @Nonnull ItemStack armorLegs, int moduleIndex) {
            // Normal:
            // ----------------------------------------
            // player speed .1 walking, .13 sprinting
            // ----------------------------------------
            if (player.getAbilities().flying || player.isPassenger() || player.isFallFlying()  || player.isInWater()) {
                setPlayerSpeed(0, 0);
                return false;
            }

            if (level.isClientSide()) {
                double horzMovement = Math.hypot(player.getX() - player.xo, player.getZ() - player.zo);
                double totalEnergy = ElectricItemUtils.getPlayerEnergy(player);

                if (horzMovement > 0.001) { // stop doing drain calculations or when player hasn't moved
                    if (player.isSprinting()) {
                        double exhaustion = Math.round(horzMovement * 100.0F) * 0.01;
                        double sprintCost = applyPropertyModifiers(ModuleProperties.SPRINT_ENERGY_CONSUMPTION);
                        if (sprintCost < totalEnergy) {
                            double exhaustionComp = applyPropertyModifiers(ModuleProperties.EXHAUSTION_COMPENSATION);
                            double sprintMultiplier = applyPropertyModifiers(ModuleProperties.SPRINT_SPEED_MULTIPLIER) * 0.13;
                            setPlayerSpeed(sprintMultiplier, (int)(sprintCost * horzMovement) * 20);
                            player.getFoodData().addExhaustion((float) (-0.01 * exhaustion * exhaustionComp));
                            player.getAbilities().setFlyingSpeed(player.getSpeed() * 0.2f);
                        }
                    } else {
                        double walkCost = applyPropertyModifiers(ModuleProperties.WALKING_ENERGY_CONSUMPTION);
                        if (walkCost < totalEnergy) {
                            double walkMultiplier = applyPropertyModifiers(ModuleProperties.WALKING_SPEED_MULTIPLIER) * 0.1; // value * normalWalkingSpeed
                            setPlayerSpeed(walkMultiplier, (int) (walkCost * horzMovement));
                            player.getAbilities().setFlyingSpeed(player.getSpeed() * 0.2f);
                        }
                    }
                } else {
                    setPlayerSpeed(0, 0);
                }
            }
            return false;
        }

        @Override
        public boolean onPlayerTickInactive(Player player, Level level, @Nonnull ItemStack itemStack, int moduleIndex) {
            setPlayerSpeed(0, 0);
            player.getAbilities().setFlyingSpeed(0.02f); // fixme
            return false;
        }

        void setPlayerSpeed(double value, int drainAmount) {
            try {
                MPSPackets.sendToServer(new SetSprintAssistDoubleAndDrainServerBound(value, drainAmount));
            } catch (Exception e) {
                e.printStackTrace();
//                NuminaLogger.logDebug("value: " + value + ", drain amount: " + drainAmount );
            }
        }
    }
}
