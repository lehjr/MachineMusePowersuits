package lehjr.powersuits.common.config.module;

import lehjr.numina.common.constants.ModuleProperties;
import lehjr.numina.common.constants.NuminaConstants;
import lehjr.numina.common.utils.StringUtils;
import lehjr.powersuits.common.constants.MPSConstants;
import net.minecraftforge.common.ForgeConfigSpec;
import net.minecraftforge.fml.event.config.ModConfigEvent;

public class MovementModuleConfig {
    // Blink Drive
    private static final ForgeConfigSpec.Builder BLINK_DRIVE_MODULE__SETTINGS_BUILDER = new ForgeConfigSpec.Builder().push("Movement_Modules").push("Blink_Drive");
    private static final ForgeConfigSpec.BooleanValue BLINK_DRIVE_MODULE__IS_ALLOWED = BLINK_DRIVE_MODULE__SETTINGS_BUILDER.define(NuminaConstants.CONFIG_IS_ALLOWED, true);
    private static final ForgeConfigSpec.DoubleValue BLINK_DRIVE_MODULE__ENERGY_CONSUMPTION_BASE = BLINK_DRIVE_MODULE__SETTINGS_BUILDER.defineInRange(ModuleProperties.ENERGY_CONSUMPTION_BASE, 10000, 0, 400000.0D);
    private static final ForgeConfigSpec.DoubleValue BLINK_DRIVE_MODULE__RANGE_BASE = BLINK_DRIVE_MODULE__SETTINGS_BUILDER.defineInRange(ModuleProperties.RANGE_BASE, 5, 0, 1000D);
    private static final ForgeConfigSpec.DoubleValue BLINK_DRIVE_MODULE__ENERGY_CONSUMPTION_RANGE_MULTIPLIER = BLINK_DRIVE_MODULE__SETTINGS_BUILDER.defineInRange(ModuleProperties.ENERGY_CONSUMPTION_RANGE_MULTIPLIER, 140000, 0, 1000000.0D);
    private static final ForgeConfigSpec.DoubleValue BLINK_DRIVE_MODULE__RANGE_MULTIPLIER = BLINK_DRIVE_MODULE__SETTINGS_BUILDER.defineInRange(ModuleProperties.RANGE_MULTIPLIER, 95, 0, 10000.0D);

    // Climb Assist
    private static final ForgeConfigSpec.Builder CLIMB_ASSIST_MODULE__SETTINGS_BUILDER =  BLINK_DRIVE_MODULE__SETTINGS_BUILDER.pop().push("Climb_Assist");
    private static final ForgeConfigSpec.BooleanValue CLIMB_ASSIST_MODULE__IS_ALLOWED = CLIMB_ASSIST_MODULE__SETTINGS_BUILDER.define(NuminaConstants.CONFIG_IS_ALLOWED, true);

    // Dimensional Rift Module
    private static final ForgeConfigSpec.Builder DIMENSIONAL_RIFT_MODULE__SETTINGS_BUILDER = CLIMB_ASSIST_MODULE__SETTINGS_BUILDER.pop().push("Dimensional_Rift");
    private static final ForgeConfigSpec.BooleanValue DIMENSIONAL_RIFT_MODULE__IS_ALLOWED = DIMENSIONAL_RIFT_MODULE__SETTINGS_BUILDER.define(NuminaConstants.CONFIG_IS_ALLOWED, true);
    private static final ForgeConfigSpec.DoubleValue DIMENSIONAL_RIFT_MODULE__HEAT_GENERATION_BASE = DIMENSIONAL_RIFT_MODULE__SETTINGS_BUILDER.defineInRange(ModuleProperties.RANGE_MULTIPLIER, 55, 0, 10000.0D);
    private static final ForgeConfigSpec.DoubleValue DIMENSIONAL_RIFT_MODULE__ENERGY_CONSUMPTION_BASE = DIMENSIONAL_RIFT_MODULE__SETTINGS_BUILDER.defineInRange(ModuleProperties.ENERGY_CONSUMPTION_BASE, 200000, 0, 1000000.0D);

    // Flight Control
    private static final ForgeConfigSpec.Builder FLIGHT_CONTROL_MODULE__SETTINGS_BUILDER = DIMENSIONAL_RIFT_MODULE__SETTINGS_BUILDER.pop().push("Flight_Control");
    private static final ForgeConfigSpec.BooleanValue FLIGHT_CONTRTOL_MODULE__IS_ALLOWED = FLIGHT_CONTROL_MODULE__SETTINGS_BUILDER.define(NuminaConstants.CONFIG_IS_ALLOWED, true);

    // Glider
    private static final ForgeConfigSpec.Builder GLIDER_MODULE__SETTINGS_BUILDER = DIMENSIONAL_RIFT_MODULE__SETTINGS_BUILDER.pop().push("Glider");
    private static final ForgeConfigSpec.BooleanValue GLIDER_MODULE__IS_ALLOWED = GLIDER_MODULE__SETTINGS_BUILDER.define(NuminaConstants.CONFIG_IS_ALLOWED, true);

    // JetBoots
    private static final ForgeConfigSpec.Builder JETBOOTS_MODULE__SETTINGS_BUILDER = GLIDER_MODULE__SETTINGS_BUILDER.pop().push("JetBoots");
    private static final ForgeConfigSpec.BooleanValue JETBOOTS_MODULE__IS_ALLOWED = JETBOOTS_MODULE__SETTINGS_BUILDER.define(NuminaConstants.CONFIG_IS_ALLOWED, true);
    private static final ForgeConfigSpec.DoubleValue JETBOOTS_MODULE__ENERGY_CONSUMPTION_BASE = JETBOOTS_MODULE__SETTINGS_BUILDER.defineInRange(ModuleProperties.ENERGY_CONSUMPTION_BASE, 0, 0, 10000000.0D);
    private static final ForgeConfigSpec.DoubleValue JETBOOTS_MODULE__THRUST_BASE = JETBOOTS_MODULE__SETTINGS_BUILDER.defineInRange(ModuleProperties.THRUST, 0, 0, 0.01);
    private static final ForgeConfigSpec.DoubleValue JETBOOTS_MODULE__ENERGY_CONSUMPTION_THRUST_MULTIPLIER = JETBOOTS_MODULE__SETTINGS_BUILDER.defineInRange(ModuleProperties.ENERGY_CONSUMPTION_THRUST_MULTIPLIER, 750, 0, 10000000.0D);
    private static final ForgeConfigSpec.DoubleValue JETBOOTS_MODULE__THRUST_MULTIPLIER = JETBOOTS_MODULE__SETTINGS_BUILDER.defineInRange(ModuleProperties.THRUST_MULTIPLIER, 0.06, 0, 0.4);

    // JetPack
    private static final ForgeConfigSpec.Builder JETPACK_MODULE__SETTINGS_BUILDER = JETBOOTS_MODULE__SETTINGS_BUILDER.pop().push("JetPack");
    private static final ForgeConfigSpec.BooleanValue JETPACK_MODULE__IS_ALLOWED = JETPACK_MODULE__SETTINGS_BUILDER.define(NuminaConstants.CONFIG_IS_ALLOWED, true);
    private static final ForgeConfigSpec.DoubleValue JETPACK_MODULE__ENERGY_CONSUMPTION_BASE = JETPACK_MODULE__SETTINGS_BUILDER.defineInRange(ModuleProperties.ENERGY_CONSUMPTION_BASE, 0, 0, 10000000.0D);
    private static final ForgeConfigSpec.DoubleValue JETPACK_MODULE__THRUST_BASE = JETPACK_MODULE__SETTINGS_BUILDER.defineInRange(ModuleProperties.THRUST, 0, 0, 0.01);
    private static final ForgeConfigSpec.DoubleValue JETPACK_MODULE__ENERGY_CONSUMPTION_THRUST_MULTIPLIER = JETPACK_MODULE__SETTINGS_BUILDER.defineInRange(ModuleProperties.ENERGY_CONSUMPTION_THRUST_MULTIPLIER, 15000, 0, 10000000.0D);
    private static final ForgeConfigSpec.DoubleValue JETPACK_MODULE__THRUST_MULTIPLIER = JETPACK_MODULE__SETTINGS_BUILDER.defineInRange(ModuleProperties.THRUST_MULTIPLIER, 0.08, 0, 0.16);

    // Jump Assist
    private static final ForgeConfigSpec.Builder JUMP_ASSIST_MODULE__SETTINGS_BUILDER = JETPACK_MODULE__SETTINGS_BUILDER.pop().push("Jump_Assist");
    private static final ForgeConfigSpec.BooleanValue JUMP_ASSIST_MODULE__IS_ALLOWED = JUMP_ASSIST_MODULE__SETTINGS_BUILDER.define(NuminaConstants.CONFIG_IS_ALLOWED, true);
    private static final ForgeConfigSpec.DoubleValue JUMP_ASSIST_MODULE__ENERGY_CONSUMPTION_BASE = JUMP_ASSIST_MODULE__SETTINGS_BUILDER.defineInRange(ModuleProperties.ENERGY_CONSUMPTION_BASE, 0, 0, 10000000.0D);
    private static final ForgeConfigSpec.DoubleValue JUMP_ASSIST_MODULE__ENERGY_CONSUMPTION_POWER_MULTIPLIER = JUMP_ASSIST_MODULE__SETTINGS_BUILDER.defineInRange(ModuleProperties.ENERGY_CONSUMPTION_POWER_MULTIPLIER, 250, 0, 10000000.0D);
    private static final ForgeConfigSpec.DoubleValue JUMP_ASSIST_MODULE__JUMP_BOOST_BASE = JUMP_ASSIST_MODULE__SETTINGS_BUILDER.defineInRange(ModuleProperties.JUMP_BOOST_BASE, 0, 0, 10000000.0D);
    private static final ForgeConfigSpec.DoubleValue JUMP_ASSIST_MODULE__JUMP_BOOST_POWER_MULTIPLIER = JUMP_ASSIST_MODULE__SETTINGS_BUILDER.defineInRange(ModuleProperties.JUMP_BOOST + StringUtils.capitalize(ModuleProperties.POWER) + ModuleProperties.MULTIPLIER, 4, 0, 10000000.0D);
    private static final ForgeConfigSpec.DoubleValue JUMP_ASSIST_MODULE__ENERGY_CONSUMPTION_COMPENSATION_MULTIPLIER = JUMP_ASSIST_MODULE__SETTINGS_BUILDER.defineInRange(ModuleProperties.ENERGY_CONSUMPTION_COMPENSATION_MULTIPLIER, 50, 0, 10000000.0D);
    private static final ForgeConfigSpec.DoubleValue JUMP_ASSIST_MODULE__EXHAUSTION_COMPENSATION_BASE = JUMP_ASSIST_MODULE__SETTINGS_BUILDER.defineInRange(ModuleProperties.EXHAUSTION_COMPENSATION + ModuleProperties.BASE, 0, 0, 10000000.0D);
    private static final ForgeConfigSpec.DoubleValue JUMP_ASSIST_MODULE__EXHAUSTION_COMPENSATION_COMPENSATION_MULTIPLIER = JUMP_ASSIST_MODULE__SETTINGS_BUILDER.defineInRange(ModuleProperties.EXHAUSTION_COMPENSATION + StringUtils.capitalize(ModuleProperties.COMPENSATION) + ModuleProperties.MULTIPLIER, 1, 0, 10000000.0D);

    // Pararachute
    private static final ForgeConfigSpec.Builder PARACHUTE_MODULE__SETTINGS_BUILDER = JUMP_ASSIST_MODULE__SETTINGS_BUILDER.pop().push("Parachute");
    private static final ForgeConfigSpec.BooleanValue PARACHUTE_MODULE__IS_ALLOWED = PARACHUTE_MODULE__SETTINGS_BUILDER.define(NuminaConstants.CONFIG_IS_ALLOWED, true);

    // Shock Absorber
    private static final ForgeConfigSpec.Builder SHOCK_ABSORBER_MODULE__SETTINGS_BUILDER = PARACHUTE_MODULE__SETTINGS_BUILDER.pop().push("Shock_Absorber");
    private static final ForgeConfigSpec.BooleanValue SHOCK_ABSORBER_MODULE__IS_ALLOWED = SHOCK_ABSORBER_MODULE__SETTINGS_BUILDER.define(NuminaConstants.CONFIG_IS_ALLOWED, true);
    private static final ForgeConfigSpec.DoubleValue SHOCK_ABSORBER_MODULE__ENERGY_CONSUMPTION_BASE = SHOCK_ABSORBER_MODULE__SETTINGS_BUILDER.defineInRange(ModuleProperties.ENERGY_CONSUMPTION + ModuleProperties.BASE, 0, 0, 10000000.0D);
    private static final ForgeConfigSpec.DoubleValue SHOCK_ABSORBER_MODULE__ENERGY_CONSUMPTION_POWER_MULTIPLIER = SHOCK_ABSORBER_MODULE__SETTINGS_BUILDER.defineInRange(ModuleProperties.ENERGY_CONSUMPTION_POWER_MULTIPLIER, 100, 0, 10000000.0D);
    private static final ForgeConfigSpec.DoubleValue SHOCK_ABSORBER_MODULE__DISTANCE_REDUCTION_BASE = SHOCK_ABSORBER_MODULE__SETTINGS_BUILDER.defineInRange(ModuleProperties.DISTANCE_REDUCTION + ModuleProperties.BASE, 0, 0, 10000000.0D);
    private static final ForgeConfigSpec.DoubleValue SHOCK_ABSORBER_MODULE__DISTANCE_REDUCTION_POWER_MULTIPLIER = SHOCK_ABSORBER_MODULE__SETTINGS_BUILDER.defineInRange(ModuleProperties.DISTANCE_REDUCTION + StringUtils.capitalize(ModuleProperties.POWER) + ModuleProperties.BASE, 10, 0, 10000000.0D);

    // Sprint Assist
    private static final ForgeConfigSpec.Builder SPRINT_ASSIST_MODULE__SETTINGS_BUILDER = SHOCK_ABSORBER_MODULE__SETTINGS_BUILDER.pop().push("Sprint_Assist");
    private static final ForgeConfigSpec.BooleanValue SPRINT_ASSIST_MODULE__IS_ALLOWED = SPRINT_ASSIST_MODULE__SETTINGS_BUILDER.define(NuminaConstants.CONFIG_IS_ALLOWED, true);
    private static final ForgeConfigSpec.DoubleValue SPRINT_ASSIST_MODULE__SPRINT_ENERGY_CONSUMPTION_BASE = SPRINT_ASSIST_MODULE__SETTINGS_BUILDER.defineInRange(ModuleProperties.SPRINT_ENERGY_CONSUMPTION + ModuleProperties.BASE, 0, 0, 10000000.0D);
    private static final ForgeConfigSpec.DoubleValue SPRINT_ASSIST_MODULE__SPRINT_ENERGY_CONSUMPTION_ASSIST_MULTIPLIER = SPRINT_ASSIST_MODULE__SETTINGS_BUILDER.defineInRange(ModuleProperties.SPRINT_ENERGY_CONSUMPTION + ModuleProperties.SPRINT_ASSIST + ModuleProperties.BASE, 100, 0, 10000000.0D);
    private static final ForgeConfigSpec.DoubleValue SPRINT_ASSIST_MODULE__SPRINT_SPEED_BASE = SPRINT_ASSIST_MODULE__SETTINGS_BUILDER.defineInRange(ModuleProperties.SPRINT_SPEED_MULTIPLIER + ModuleProperties.BASE, 0.01, 0, 100.0D);
    private static final ForgeConfigSpec.DoubleValue SPRINT_ASSIST_MODULE__SPRINT_SPEED_ASSIST_MULTIPLIER = SPRINT_ASSIST_MODULE__SETTINGS_BUILDER.defineInRange(ModuleProperties.SPRINT_SPEED_MULTIPLIER + ModuleProperties.SPRINT_ASSIST + ModuleProperties.BASE, 2.49, 0, 10000.0D);
    private static final ForgeConfigSpec.DoubleValue SPRINT_ASSIST_MODULE__EXHAUSTION_COMPENSATION_BASE = SPRINT_ASSIST_MODULE__SETTINGS_BUILDER.defineInRange(ModuleProperties.EXHAUSTION_COMPENSATION + ModuleProperties.BASE, 0, 0, 10000000.0D);
    private static final ForgeConfigSpec.DoubleValue SPRINT_ASSIST_MODULE__EXHAUSTION_COMPENSATION_ENERGY_CONSUMPTION_MULTIPLIER = SPRINT_ASSIST_MODULE__SETTINGS_BUILDER.defineInRange(ModuleProperties.EXHAUSTION_COMPENSATION + ModuleProperties.ENERGY_CONSUMPTION + ModuleProperties.BASE, 20, 0, 100000.0D);
    private static final ForgeConfigSpec.DoubleValue SPRINT_ASSIST_MODULE__EXHAUSTION_COMPENSATION_COMPENSATION_MULTIPLIER = SPRINT_ASSIST_MODULE__SETTINGS_BUILDER.defineInRange(ModuleProperties.EXHAUSTION_COMPENSATION + StringUtils.capitalize(ModuleProperties.COMPENSATION) + ModuleProperties.BASE, 1, 0, 10000.0D);
    private static final ForgeConfigSpec.DoubleValue SPRINT_ASSIST_MODULE__WALKING_ENERGY_CONSUMPTION_BASE = SPRINT_ASSIST_MODULE__SETTINGS_BUILDER.defineInRange(ModuleProperties.WALKING_ENERGY_CONSUMPTION + ModuleProperties.BASE, 0, 0, 10000.0D);
    private static final ForgeConfigSpec.DoubleValue SPRINT_ASSIST_MODULE__WALKING_ENERGY_CONSUMPTION_WALKING_ASSISTANCE_MULTIPLIER = SPRINT_ASSIST_MODULE__SETTINGS_BUILDER.defineInRange(ModuleProperties.WALKING_ENERGY_CONSUMPTION + ModuleProperties.WALKING_ASSISTANCE + ModuleProperties.BASE, 100, 0, 10000000.0D);
    private static final ForgeConfigSpec.DoubleValue SPRINT_ASSIST_MODULE__WALKING_SPEED_MULTIPLIER_BASE = SPRINT_ASSIST_MODULE__SETTINGS_BUILDER.defineInRange(ModuleProperties.WALKING_SPEED_MULTIPLIER + ModuleProperties.BASE, 0.01, 0, 100000.0D);
    private static final ForgeConfigSpec.DoubleValue SPRINT_ASSIST_MODULE__WALKING_SPEED_MULTIPLIER_WALKING_ASSISTANCE_MULTIPLIER = SPRINT_ASSIST_MODULE__SETTINGS_BUILDER.defineInRange(ModuleProperties.WALKING_SPEED_MULTIPLIER + ModuleProperties.WALKING_ASSISTANCE + ModuleProperties.MULTIPLIER, 1.99, 0, 10000.0D);

    // Swim Assist
    private static final ForgeConfigSpec.Builder SWIM_ASSIST_MODULE__SETTINGS_BUILDER = SPRINT_ASSIST_MODULE__SETTINGS_BUILDER.pop().push("Swim_Assist");
    private static final ForgeConfigSpec.BooleanValue SWIM_ASSIST_MODULE__IS_ALLOWED = SWIM_ASSIST_MODULE__SETTINGS_BUILDER.define(NuminaConstants.CONFIG_IS_ALLOWED, true);
    private static final ForgeConfigSpec.DoubleValue SWIM_ASSIST_MODULE__ENERGY_CONSUMPTION_RANGE_MULTIPLIER = SWIM_ASSIST_MODULE__SETTINGS_BUILDER.defineInRange(ModuleProperties.ENERGY_CONSUMPTION_THRUST_MULTIPLIER, 1000, 0, 1000000.0D);
    private static final ForgeConfigSpec.DoubleValue SWIM_ASSIST_MODULE__THRUST_BOOST_MULTIPLIER = SWIM_ASSIST_MODULE__SETTINGS_BUILDER.defineInRange(ModuleProperties.THRUST.toUpperCase() + ModuleProperties.SWIM_BOOST_AMOUNT + ModuleProperties.MULTIPLIER, 1, 0, 100.0D);

    // Bink Drive
    public static boolean blinkDriveModuleIsAllowed;
    public static double blinkDriveModuleEnergyConsumptionBase;
    public static double blinkDriveModuleRangeBase;
    public static double blinkDriveModuleEnergyConsumptionRangeMultiplier;
    public static double blinkDriveModuleRangeMultiplier;

    // Climb Assist
    public static boolean climbAssistModuleIsAllowed;

    // Dimensional Rift
    public static boolean dimensionalRiftModuleIsAllowed;
    public static double dimensionalRiftModuleHeatGenerationBase;
    public static double dimensionalRiftModuleEnergyConsumptionBase;

    // Flight Control
    public static boolean flightControlModuleIsAllowed;

    // Glider
    public static boolean gliderModuleIsAllowed;

    // JetBoots
    public static boolean jetBootsModuleIsAllowed;
    public static double jetBootsModuleEnergyConsumptionBase;
    public static double jetBootsThrustBase;
    public static double jetBootsEnergyConsumptionThrustMultiplier;
    public static double jetBootsThrustMultiplier;

    // JetPack
    public static boolean jetPackModuleIsAllowed;
    public static double jetPackModuleEnergyConsumptionBase;
    public static double jetPackThrustBase;
    public static double jetPackEnergyConsumptionThrustMultiplier;
    public static double jetPackThrustMultiplier;

    // Jump Assist
    public static boolean jumpAssistModuleIsAllowed;
    public static double jumpAssistModuleEnergyConsumptionBase;
    public static double jumpAssistModuleEnergyConsumptionPowerMultiplier;
    public static double jumpAssistModuleJumpBoostBase;
    public static double jumpAssistModuleJumpBoostPowerMultiplier;
    public static double jumpAssistModuleEnergyConsumptionCompensationMultiplier;
    public static double jumpAssistModuleExhaustionCompensationBase;
    public static double jumpAssistModuleExhaustionCompensationCompensationMultiplier;

    // Parachute
    public static boolean parachuteModuleIsAllowed;

    // Shock Absorber
    public static boolean shockAbsorberModuleIsAllowed;
    public static double shockAbsorberEnergyConsumptionBase;
    public static double shockAbsorberEnergyConsumptionPowerMultiplier;
    public static double shockAbsorberDistanceReductionBase;
    public static double shockAbsorberDistanceReductionPowerMultiplier;

    // Sprint Assist
    public static boolean sprintAssistModuleIsAllowed;
    public static double sprintAssistModuleSprintEnergyConsumptionBase;
    public static double sprintAssistModuleSprintEnergyConsumptionAssistMultiplier;
    public static double sprintAssistModuleSprintSpeedBase;
    public static double sprintAssistModuleSprintSpeedAssistMultiplier;
    public static double sprintAssistModuleExhaustionCompensationBase;
    public static double sprintAssistExhaustionCompensationEnergyConsumptionMultiplier;
    public static double sprintAssistExhaustionCompensationCompensationMultiplier;
    public static double sprintAssistModuleWalkingEnergyBase;
    public static double sprintAssistModuleWalkingEnergyWalkingAssistanceMultiplier;
    public static double sprintAssistModuleWalkingSpeedMultiplierBase;
    public static double sprintAssistModuleWalkingSpeedMultiplierWalkingAssistMultiplier;

    // Swim Assist
    public static boolean swimAssistModuleIsAllowed;
    public static double swimAssistModuleEnergyConsumptionThrustMultiplier;
    public static double swimAssistModuleThrustBoostMultiplier;

    public static final ForgeConfigSpec MPS_MOVEMENGT_MODULE_SPEC = SWIM_ASSIST_MODULE__SETTINGS_BUILDER.build();

    public static void onLoad(final ModConfigEvent event) {
        if (event.getConfig().getSpec() == MPS_MOVEMENGT_MODULE_SPEC) {
            // Blink Drive
            blinkDriveModuleIsAllowed = BLINK_DRIVE_MODULE__IS_ALLOWED.get();
            blinkDriveModuleEnergyConsumptionBase = BLINK_DRIVE_MODULE__ENERGY_CONSUMPTION_BASE.get();
            blinkDriveModuleRangeBase = BLINK_DRIVE_MODULE__RANGE_BASE.get();
            blinkDriveModuleEnergyConsumptionRangeMultiplier = BLINK_DRIVE_MODULE__ENERGY_CONSUMPTION_RANGE_MULTIPLIER.get();
            blinkDriveModuleRangeMultiplier = BLINK_DRIVE_MODULE__RANGE_MULTIPLIER.get();

            // Climb Assist
            climbAssistModuleIsAllowed = CLIMB_ASSIST_MODULE__IS_ALLOWED.get();

            // Dimensional Rift
            dimensionalRiftModuleIsAllowed = DIMENSIONAL_RIFT_MODULE__IS_ALLOWED.get();
            dimensionalRiftModuleHeatGenerationBase = DIMENSIONAL_RIFT_MODULE__HEAT_GENERATION_BASE.get();
            dimensionalRiftModuleEnergyConsumptionBase = DIMENSIONAL_RIFT_MODULE__ENERGY_CONSUMPTION_BASE.get();

            // Flight Control
            flightControlModuleIsAllowed = FLIGHT_CONTRTOL_MODULE__IS_ALLOWED.get();

            // Glider
            gliderModuleIsAllowed = GLIDER_MODULE__IS_ALLOWED.get();

            //  JetBoots
            jetBootsModuleIsAllowed = JETBOOTS_MODULE__IS_ALLOWED.get();
            jetBootsModuleEnergyConsumptionBase = JETBOOTS_MODULE__ENERGY_CONSUMPTION_BASE.get();
            jetBootsThrustBase = JETBOOTS_MODULE__THRUST_BASE.get();
            jetBootsEnergyConsumptionThrustMultiplier = JETBOOTS_MODULE__ENERGY_CONSUMPTION_THRUST_MULTIPLIER.get();
            jetBootsThrustMultiplier = JETBOOTS_MODULE__THRUST_MULTIPLIER.get();

            //  JetPack
            jetPackModuleIsAllowed = JETPACK_MODULE__IS_ALLOWED.get();
            jetPackModuleEnergyConsumptionBase = JETPACK_MODULE__ENERGY_CONSUMPTION_BASE.get();
            jetPackThrustBase = JETPACK_MODULE__THRUST_BASE.get();
            jetPackEnergyConsumptionThrustMultiplier = JETPACK_MODULE__ENERGY_CONSUMPTION_THRUST_MULTIPLIER.get();
            jetPackThrustMultiplier = JETPACK_MODULE__THRUST_MULTIPLIER.get();

            // Jump Assist
            jumpAssistModuleIsAllowed = JUMP_ASSIST_MODULE__IS_ALLOWED.get();
            jumpAssistModuleEnergyConsumptionBase = JUMP_ASSIST_MODULE__ENERGY_CONSUMPTION_BASE.get();
            jumpAssistModuleEnergyConsumptionPowerMultiplier = JUMP_ASSIST_MODULE__ENERGY_CONSUMPTION_POWER_MULTIPLIER.get();
            jumpAssistModuleJumpBoostBase = JUMP_ASSIST_MODULE__JUMP_BOOST_BASE.get();
            jumpAssistModuleJumpBoostPowerMultiplier = JUMP_ASSIST_MODULE__JUMP_BOOST_POWER_MULTIPLIER.get();
            jumpAssistModuleEnergyConsumptionCompensationMultiplier = JUMP_ASSIST_MODULE__ENERGY_CONSUMPTION_COMPENSATION_MULTIPLIER.get();
            jumpAssistModuleExhaustionCompensationBase = JUMP_ASSIST_MODULE__EXHAUSTION_COMPENSATION_BASE.get();
            jumpAssistModuleExhaustionCompensationCompensationMultiplier = JUMP_ASSIST_MODULE__EXHAUSTION_COMPENSATION_COMPENSATION_MULTIPLIER.get();
            sprintAssistModuleWalkingSpeedMultiplierBase = SPRINT_ASSIST_MODULE__WALKING_SPEED_MULTIPLIER_BASE.get();
            sprintAssistModuleWalkingSpeedMultiplierWalkingAssistMultiplier = SPRINT_ASSIST_MODULE__WALKING_SPEED_MULTIPLIER_WALKING_ASSISTANCE_MULTIPLIER.get();

            // Parachute
            shockAbsorberModuleIsAllowed = PARACHUTE_MODULE__IS_ALLOWED.get();

            // Shock Absorber
            shockAbsorberModuleIsAllowed = SHOCK_ABSORBER_MODULE__IS_ALLOWED.get();
            shockAbsorberEnergyConsumptionBase = SHOCK_ABSORBER_MODULE__ENERGY_CONSUMPTION_BASE.get();
            shockAbsorberEnergyConsumptionPowerMultiplier = SHOCK_ABSORBER_MODULE__ENERGY_CONSUMPTION_POWER_MULTIPLIER.get();
            shockAbsorberDistanceReductionBase = SHOCK_ABSORBER_MODULE__DISTANCE_REDUCTION_BASE.get();
            shockAbsorberDistanceReductionPowerMultiplier = SHOCK_ABSORBER_MODULE__DISTANCE_REDUCTION_POWER_MULTIPLIER.get();

            // Sprint Assist
            sprintAssistModuleIsAllowed = SPRINT_ASSIST_MODULE__IS_ALLOWED.get();
            sprintAssistModuleSprintEnergyConsumptionBase = SPRINT_ASSIST_MODULE__SPRINT_ENERGY_CONSUMPTION_BASE.get();
            sprintAssistModuleSprintEnergyConsumptionAssistMultiplier = SPRINT_ASSIST_MODULE__SPRINT_ENERGY_CONSUMPTION_ASSIST_MULTIPLIER.get();
            sprintAssistModuleSprintSpeedBase = SPRINT_ASSIST_MODULE__SPRINT_SPEED_BASE.get();
            sprintAssistModuleSprintSpeedAssistMultiplier = SPRINT_ASSIST_MODULE__SPRINT_SPEED_ASSIST_MULTIPLIER.get();
            sprintAssistModuleExhaustionCompensationBase = SPRINT_ASSIST_MODULE__EXHAUSTION_COMPENSATION_BASE.get();
            sprintAssistExhaustionCompensationEnergyConsumptionMultiplier = SPRINT_ASSIST_MODULE__EXHAUSTION_COMPENSATION_ENERGY_CONSUMPTION_MULTIPLIER.get();
            sprintAssistExhaustionCompensationCompensationMultiplier = SPRINT_ASSIST_MODULE__EXHAUSTION_COMPENSATION_COMPENSATION_MULTIPLIER.get();
            sprintAssistModuleWalkingEnergyBase = SPRINT_ASSIST_MODULE__WALKING_ENERGY_CONSUMPTION_BASE.get();
            sprintAssistModuleWalkingEnergyWalkingAssistanceMultiplier = SPRINT_ASSIST_MODULE__WALKING_ENERGY_CONSUMPTION_WALKING_ASSISTANCE_MULTIPLIER.get();

            // Swim Assist
            swimAssistModuleIsAllowed = SWIM_ASSIST_MODULE__IS_ALLOWED.get();
            swimAssistModuleEnergyConsumptionThrustMultiplier = SWIM_ASSIST_MODULE__ENERGY_CONSUMPTION_RANGE_MULTIPLIER.get();
            swimAssistModuleThrustBoostMultiplier = SWIM_ASSIST_MODULE__THRUST_BOOST_MULTIPLIER.get();
        }
    }
}
