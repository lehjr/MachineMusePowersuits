package lehjr.numina.common.constants;

import lehjr.numina.common.utils.StringUtils;

public final class ModuleProperties {
    private ModuleProperties() {
    }

    // Core NBT & Tradeoff Prefixes -----------------------------------------------------------------------------------
    public static final String TAG_ITEM_PREFIX = "MMModItem"; // Machine Muse Mod
    public static final String TAG_MODULE_PREFIX = "MMModModule"; // Machine Muse Mod Module
    public static final String MODULE_TRADEOFF_PREFIX = "module.tradeoff.";
    public static final String TAG_MODULE_SETTINGS = "Module Settings";
    public static final String MODE = "Mode";
    public static final String BLOCK = "block";
    public static final String BLOCKSTATE = "blockState";

    // Toggleable -----------------------------------------------------------------------------------------------------
    public static final String TAG_ONLINE = "Active";

    // Energy Storage -------------------------------------------------------------------------------------------------
    public static final String ENERGY = "energy";
    public static final String MAX_ENERGY = "maxEnergy";
    public static final String MAX_TRAMSFER = "maxTransfer";

    // Heat Storage ---------------------------------------------------------------------------------------------------
    public static final String HEAT = "heat";
    public static final String MAXIMUM_HEAT = "maxHeat";

    // Model & Cosmetic Render Tags -----------------------------------------------------------------------------------
    public static final String SPECLIST = "specList";
    public static final String RENDER = "render";
    public static final String COSMETIC_PRESET = "cosmeticPreset";
    public static final String COLOR = "color"; // single color, like LuxCapacitor
    public static final String COLORS = "colors";
    public static final String MODEL = "model";
    public static final String PART = "part";
    public static final String GLOW = "glow";
    public static final String COLOUR_INDEX = "colorindex";

    // Generic Modifiers & Suffixes -----------------------------------------------------------------------------------
    public static final String BASE = "Base";
    public static final String MULTIPLIER = "Multiplier";
    public static final String OVERCLOCK_MULTIPLIER = "Overclock" + MULTIPLIER;
    public static final String CONFIG_INVENTORY_SLOTS = "inventorySlots";

    // General Energy, Speed & Resistance -----------------------------------------------------------------------------
    public static final String COMPENSATION = "compensation";
    public static final String ENERGY_CONSUMPTION = "energyCon";
    public static final String ENERGY_CONSUMPTION_BASE = ENERGY_CONSUMPTION + BASE;
    public static final String ENERGY_CONSUMPTION_MULTIPLIER = ENERGY_CONSUMPTION + MULTIPLIER;
    public static final String ENERGY_CONSUMPTION_OVERCLOCK_MULTIPLIER = ENERGY_CONSUMPTION + OVERCLOCK_MULTIPLIER;
    public static final String HARVEST_ENERGY_CONSUMPTION = "harvestEnergyCon";
    public static final String ON_USE_ENERGY_CONSUMPTION = "onUseEnergyCon";
    public static final String ENERGY_PER_TICK = "energyPerTick";
    public static final String ENERGY_PER_TICK_BASE = ENERGY_PER_TICK + BASE;

    public static final String POWER = "power";
    public static final String DIAMETER = "diameter";
    public static final String OVERCLOCK = "overclock";
    public static final String RADIUS = "radius";
    public static final String RADIUS_MAX = "radiusMax";
    public static final String RADIUS_MULTIPLIER = RADIUS + "_" + MULTIPLIER;
    public static final String ENERGY_CONSUMPTION_RADIUS_MULTIPLIER = ENERGY_CONSUMPTION + "_" + RADIUS + "_" + MULTIPLIER;
    public static final String ENERGY_CONSUMPTION_DIAMETER_MULTIPLIER = ENERGY_CONSUMPTION + StringUtils.capitalize(DIAMETER) + MULTIPLIER;
    public static final String DISTANCE_REDUCTION = "distanceReduction";

    public static final String HARVEST_SPEED = "harvestSpeed";
    public static final String HARVEST_SPEED_BASE = HARVEST_SPEED + BASE;
    public static final String HARVEST_SPEED_OVERCLOCK_MULTIPLIER = HARVEST_SPEED + OVERCLOCK_MULTIPLIER;
    public static final String MOVEMENT_RESISTANCE = "movementResistance";

    public static final String ENERGY_CONSUMPTION_POWER_BASE = ENERGY_CONSUMPTION + StringUtils.capitalize(POWER) + BASE;
    public static final String ENERGY_CONSUMPTION_POWER_MULTIPLIER = ENERGY_CONSUMPTION + StringUtils.capitalize(POWER) + MULTIPLIER;
    public static final String ENERGY_CONSUMPTION_COMPENSATION_BASE = ENERGY_CONSUMPTION + StringUtils.capitalize(COMPENSATION) + BASE;
    public static final String ENERGY_CONSUMPTION_COMPENSATION_MULTIPLIER = ENERGY_CONSUMPTION + StringUtils.capitalize(COMPENSATION) + MULTIPLIER;

    // Armor & Shielding ----------------------------------------------------------------------------------------------
    public static final String ARMOR_VALUE_PHYSICAL = "armorPhysical";
    public static final String ARMOR_POINTS = "armorPoints";
    public static final String ARMOR_VALUE_ENERGY = "armorEnergy";
    public static final String ARMOR_ENERGY_CONSUMPTION = "armorEnergyPerDamage";
    public static final String KNOCKBACK_RESISTANCE = "knockbackResistance";
    public static final String ARMOR_TOUGHNESS = "armorToughness";
    public static final String MODULE_FIELD_STRENGTH = "fieldStrength";

    // Environmental & Thermal ----------------------------------------------------------------------------------------
    public static final String COOLING_BONUS = "coolingBonus";
    public static final String ENERGY_CONSUMPTION_COOLING_BONUS_MULTIPLIER = ENERGY_CONSUMPTION + COOLING_BONUS + MULTIPLIER;
    public static final String FLUID_TANK_SIZE = "fluidTankSize";
    public static final String HEAT_ACTIVATION_PERCENT = "heatActivationPercent";
    public static final String HEAT_ACTIVATION_PERCENT_BASE = HEAT_ACTIVATION_PERCENT + BASE;
    public static final String HEAT_ACTIVATION_PERCENT_MULTIPLIER = HEAT_ACTIVATION_PERCENT + MULTIPLIER;
    public static final String ACTIVATION_PERCENT = "activationPercent";
    public static final String HEAT_GENERATION = "heatGen";
    public static final String HEAT_EMISSION = "heatEmission";
    public static final String HEAT_EMISSION_BASE = HEAT_EMISSION + BASE;
    public static final String HEAT_EMISSION_VOLTAGE_MULTIPLIER = HEAT_EMISSION + "voltage" + MULTIPLIER;

    // Auto-Feeder ----------------------------------------------------------------------------------------------------
    public static final String TAG_FOOD = "food";
    public static final String TAG_SATURATION = "saturation";
    public static final String AUTO_FEEDER_EFFICIENCY = "autoFeederEfficiency";
    public static final String EFFICIENCY = "efficiency";
    public static final String USE_OLD_AUTO_FEEDER = "useOldAutoFeeder";

    // Energy Generation ----------------------------------------------------------------------------------------------
    public static final String ENERGY_GENERATION_PER_BLOCK = "energyPerBlock";
    public static final String ENERGY_GENERATION = ENERGY_GENERATION_PER_BLOCK;
    public static final String ENERGY_GENERATED = "energyGenerated";
    public static final String THERMOELECTRIC_ENERGY_GENERATION = "thermoelectricEnergyGeneration";
    public static final String STEAM_ELECTRIC_ENERGY_GENERATION = "steamEnergyGeneration";
    public static final String STEAM_ELECTRIC_WATER_CONSUMPTION = "steamWaterConsumption";

    public static final String ENERGY_GENERATION_DAY = "daytimeEnergyGen";
    public static final String ENERGY_GENERATION_DAY_BASE = ENERGY_GENERATION_DAY + BASE;
    public static final String ENERGY_GENERATION_NIGHT = "nightTimeEnergyGen";
    public static final String ENERGY_GENERATION_NIGHT_BASE = ENERGY_GENERATION_NIGHT + BASE;

    public static final String HEAT_GENERATION_DAY = "daytimeHeatGen";
    public static final String HEAT_GENERATION_DAY_BASE = HEAT_GENERATION_DAY + BASE;
    public static final String HEAT_GENERATION_NIGHT = "nightTimeHeatGen";
    public static final String HEAT_GENERATION_NIGHT_BASE = HEAT_GENERATION_NIGHT + BASE;

    // Mining Enchantments & Enhancements -----------------------------------------------------------------------------
    public static final String ENCHANTMENT_LEVEL = "enchLevel";
    public static final String AQUA_HARVEST_SPEED = "aquaHarvSpeed";
    public static final String FORTUNE_ENCHANTMENT_LEVEL = "fortuneLevel";
    public static final String FORTUNE_ENERGY_CONSUMPTION = "fortuneEnCon";
    public static final String SILK_TOUCH_ENERGY_CONSUMPTION = "silkTouchEnCon";
    public static final String MINING_DIAMETER = "miningDiameter";
    public static final String SELECTIVE_MINER_LIMIT = "selMinerLimit";
    public static final String MINING_DIAMETER_MAX = MINING_DIAMETER + "Max";

    // Movement & Thrusters -------------------------------------------------------------------------------------------
    public static final String THRUST = "thrust";
    public static final String THRUST_MULTIPLIER = THRUST + MULTIPLIER;
    public static final String ENERGY_CONSUMPTION_THRUST_MULTIPLIER = ENERGY_CONSUMPTION + StringUtils.capitalize(THRUST) + MULTIPLIER;
    public static final String MOVEMENT_SPEED = "movement_speed";
    public static final String SWIM_SPEED = "swim_speed";
    public static final String STEP_HEIGHT = "step_height";
    public static final String JUMP_BOOST = "jumpBoost";
    public static final String JUMP_BOOST_BASE = JUMP_BOOST + BASE;

    public static final String RANGE = "range";
    public static final String RANGE_BASE = RANGE + BASE;
    public static final String RANGE_MULTIPLIER = RANGE + MULTIPLIER;
    public static final String ENERGY_CONSUMPTION_RANGE_MULTIPLIER = ENERGY_CONSUMPTION + StringUtils.capitalize(RANGE) + MULTIPLIER;

    public static final String VERTICALITY = "vertically";
    public static final String FLIGHT_VERTICALITY = "yLookRatio";
    public static final String JETBOOTS_THRUST = "jetbootsThrust";
    public static final String JETPACK_THRUST = "jetpackThrust";
    public static final String SPRINT_ENERGY_CONSUMPTION = "sprintEnergyCon";
    public static final String SPRINT_SPEED_MULTIPLIER = "sprintSpeedMult";
    public static final String SPRINT_ASSIST = "sprintAssist";
    public static final String EXHAUSTION_COMPENSATION = "exhaustionComp";
    public static final String WALKING_ENERGY_CONSUMPTION = "walkingEnergyCon";
    public static final String WALKING_SPEED_MULTIPLIER = "walkingSpeedMult";
    public static final String WALKING_ASSISTANCE = "walkingAssist";
    public static final String SWIM_BOOST_AMOUNT = "underwaterMovBoost";

    // Special & Vision -----------------------------------------------------------------------------------------------
    public static final String ACTIVE_CAMOUFLAGE_ENERGY = "invisibilityEnergy";
    public static final String FOV = "fieldOfView";
    public static final String FOV_BASE = FOV + BASE;
    public static final String FIELD_OF_VIEW = "fOVMult";
    public static final String FOV_FIELD_OF_VIEW_MULTIPLIER = FOV + FIELD_OF_VIEW + MULTIPLIER;

    // Lux Capacitor Color Sliders ------------------------------------------------------------------------------------
    public static final String RED = "red";
    public static final String GREEN = "green";
    public static final String BLUE = "blue";
    public static final String ALPHA = "alpha";
    public static final String RED_HUE = "redHue";
    public static final String RED_HUE_MULTIPLIER = RED_HUE + MULTIPLIER;
    public static final String BLUE_HUE = "blueHue";
    public static final String BLUE_HUE_MULTIPLIER = BLUE_HUE + MULTIPLIER;
    public static final String GREEN_HUE = "greenHue";
    public static final String GREEN_HUE_MULTIPLIER = GREEN_HUE + MULTIPLIER;
    public static final String OPACITY = "opacity";
    public static final String OPACITY_MULTIPLIER = OPACITY + MULTIPLIER;

    // Weapons --------------------------------------------------------------------------------------------------------
    public static final String BLADE_DAMAGE = "spinBladeDam";
    public static final String PUNCH_DAMAGE = "meleeDamage";
    public static final String PUNCH_DAMAGE_BASE = PUNCH_DAMAGE + BASE;
    public static final String PUNCH_KNOCKBACK = "meleeKnockback";
    public static final String IMPACT = "Impact";
    public static final String CARRY_THROUGH = "carryThrough";
    public static final String ENERGY_CONSUMPTION_IMPACT_MULTIPLIER = ENERGY_CONSUMPTION + IMPACT + MULTIPLIER;
    public static final String ENERGY_CONSUMPTION_CARRY_THROUGH_MULTIPLIER = ENERGY_CONSUMPTION + CARRY_THROUGH + MULTIPLIER;
    public static final String PUNCH_KNOCKBACK_CARRY_THROUGH_MULTIPLIER = PUNCH_KNOCKBACK + CARRY_THROUGH + MULTIPLIER;
    public static final String PUNCH_DAMAGE_IMPACT_MULTIPLIER = PUNCH_DAMAGE + IMPACT + MULTIPLIER;
    public static final String AMPERAGE = "amperage";
    public static final String CREEPER = "creeper";
    public static final String VOLTAGE = "voltage";
    public static final String ENERGY_PER_TICK_VOLTAGE_MULTIPLIER = ENERGY_PER_TICK + VOLTAGE + MULTIPLIER;
    public static final String ENERGY_PER_TICK_AMPERAGE_MULTIPLIER = ENERGY_PER_TICK + AMPERAGE + MULTIPLIER;
    public static final String PLASMA_CANNON_DAMAGE_AT_FULL_CHARGE = "plasmaDamage";
    public static final String PLASMA_CANNON_DAMAGE_AT_FULL_CHARGE_BASE = PLASMA_CANNON_DAMAGE_AT_FULL_CHARGE + BASE;
    public static final String PLASMA_CANNON_DAMAGE_AT_FULL_CHARGE_AMPERAGE_MULTIPLIER = PLASMA_CANNON_DAMAGE_AT_FULL_CHARGE + AMPERAGE + MULTIPLIER;
    public static final String PLASMA_CANNON_EXPLOSIVENESS = "plasmaExplosiveness";
    public static final String PLASMA_CANNON_EXPLOSIVENESS_VOLTAGE_MULTIPLIER = PLASMA_CANNON_EXPLOSIVENESS + VOLTAGE + MULTIPLIER;
    public static final String TOTAL_IMPULSE = "totalImpulse";
    public static final String TOTAL_IMPULSE_BASE = TOTAL_IMPULSE + BASE;
    public static final String ENERGY_CONSUMPTION_VOLTAGE_MULTIPLIER = ENERGY_CONSUMPTION + VOLTAGE + MULTIPLIER;
    public static final String TOTAL_IMPULSE_VOLTAGE_MULTIPLIER = TOTAL_IMPULSE + VOLTAGE + MULTIPLIER;
    public static final String COOLDOWN_TIMER = "cooldown";
}
