package numina.client.lang;

import lehjr.numina.common.capabilities.module.powermodule.ModuleCategory;
import lehjr.numina.common.constants.ModuleProperties;
import lehjr.numina.common.constants.NuminaConstants;
import lehjr.numina.common.registration.NuminaBlocks;
import lehjr.numina.common.registration.NuminaEntities;
import lehjr.numina.common.registration.NuminaItems;
import net.minecraft.data.PackOutput;

public class NuminaLanguageProvider_EN_US extends AbstractLanguageProviderNumina {
    public NuminaLanguageProvider_EN_US(PackOutput output) {
        super(output, NuminaConstants.MOD_ID, "en_us");
    }

    @Override
    protected void addTranslations() {
        addItemGroup();
        addGui();
        addArmorStand();
        addModuleTradeoffs();
        addBlocks();
        addToolTips();
        addModules();
        addComponents();
        addItemUpgrades();
        addModuleCategories();
    }

    @Override
    public void addItemGroup() {
        add(NuminaConstants.CREATIVE_TAB_TRANSLATION_KEY, "Numina");
    }

    @Override
    public void addGui() {
        add("gui.numina.chargingbase", "Charging Base");
        add(NuminaConstants.TOOLTIP_CHARGING_BASE, "Charges an entity's equipped items");

        // Energy --------------------------------------------------------------------------------------
        add("numina.energy", "Energy");

        // FOV Fix Toggle ------------------------------------------------------------------------------
        add("key.numina.fovfixtoggle", "Toggle field of view fix");

        // FOV fix enabled -----------------------------------------------------------------------------
        add("message.numina.fovfixtoggle.enabled", "Field of view fix enabled");

        // FOV fix disabled ----------------------------------------------------------------------------
        add("message.numina.fovfixtoggle.disabled", "Field of view fix disabled");

        // Install (creative) --------------------------------------------------------------------------
        add(NuminaConstants.GUI_CREATIVE_INSTALL, "Install");

        // Install (creative, description) -------------------------------------------------------------
        add(NuminaConstants.GUI_CREATIVE_INSTALL_DESC, "Installs module into selected modular item while player is in creative mode");

        // Install All (creative) ----------------------------------------------------------------------
        add(NuminaConstants.GUI_CREATIVE_INSTALL_ALL, "Install All");

        // Install All (creative, description) ---------------------------------------------------------
        add(NuminaConstants.GUI_CREATIVE_INSTALL_ALL_DESC, "Installs all top tier compatible modules into selected modular item while player is in creative mode");
    }


    public void addArmorStand() {
        add(NuminaItems.ARMOR_STAND_ITEM.get(), "Armor Stand");
        add(NuminaEntities.ARMOR_STAND__ENTITY_TYPE.get(),  "Armor Stand");
    }

    @Override
    public void addModuleTradeoffs() {
        add(NuminaConstants.MAX_ENERGY, "Maximum Energy");

        add(NuminaConstants.MAX_TRAMSFER, "Maximum Transfer per Tick");

        // Harvest Speed -------------------------------------------------------------------------------
        addTradeoff(ModuleProperties.HARVEST_SPEED, "Harvest Speed");

        // Activation Percent --------------------------------------------------------------------------
        addTradeoff(ModuleProperties.ACTIVATION_PERCENT, "Activation Percent");

        // Alpha ---------------------------------------------------------------------------------------
        addTradeoff(ModuleProperties.ALPHA, "Alpha");

        // Amperage ------------------------------------------------------------------------------------
        addTradeoff(ModuleProperties.AMPERAGE, "Amperage");

        // Armor (Energy) ------------------------------------------------------------------------------
        addTradeoff(ModuleProperties.ARMOR_VALUE_ENERGY, "Armor (Energy)");

        // Armor Energy Per Damage ---------------------------------------------------------------------
        addTradeoff(ModuleProperties.ARMOR_ENERGY_CONSUMPTION, "Energy Per Damage");

        // Armor (Physical) ----------------------------------------------------------------------------
        addTradeoff(ModuleProperties.ARMOR_VALUE_PHYSICAL, "Armor (Physical)");

        // Armor Toughness -----------------------------------------------------------------------------
        addTradeoff(ModuleProperties.ARMOR_TOUGHNESS, "Toughness");

        // Auto-Feeder Efficiency ----------------------------------------------------------------------
        addTradeoff(ModuleProperties.AUTO_FEEDER_EFFICIENCY, "Auto-Feeder Efficiency");

        // Block Limit ---------------------------------------------------------------------------------
        addTradeoff(ModuleProperties.SELECTIVE_MINER_LIMIT, "Block Limit");

        // Cooling Bonus -------------------------------------------------------------------------------
        addTradeoff(ModuleProperties.COOLING_BONUS, "Cooling Bonus");

        // Heat Activation Percent ---------------------------------------------------------------------
        addTradeoff(ModuleProperties.HEAT_ACTIVATION_PERCENT, "Heat Activation %");


        // Mining Diameter -----------------------------------------------------------------------------
        addTradeoff(ModuleProperties.MINING_DIAMETER, "Mining Diameter");

        // Harvest Speed -------------------------------------------------------------------------------
        addTradeoff(ModuleProperties.AQUA_HARVEST_SPEED, "Harvest Speed");

        // pts -----------------------------------------------------------------------------------------
        addTradeoff(ModuleProperties.ARMOR_POINTS, "pts");

        // Blue ----------------------------------------------------------------------------------------
        addTradeoff(ModuleProperties.BLUE, "Blue");

        // Lux Capacitor Blue Hue ----------------------------------------------------------------------
        addTradeoff(ModuleProperties.BLUE_HUE, "Lux Capacitor Blue Hue");

        // Carry-through -------------------------------------------------------------------------------
        addTradeoff(ModuleProperties.CARRY_THROUGH, "Carry-through");

        // Compensation --------------------------------------------------------------------------------
        addTradeoff(ModuleProperties.COMPENSATION, "Compensation");

        // Diameter ------------------------------------------------------------------------------------
        addTradeoff(ModuleProperties.DIAMETER, "Diameter");

        // Distance Reduction --------------------------------------------------------------------------
        addTradeoff(ModuleProperties.DISTANCE_REDUCTION, "Distance Reduction");

        // Efficiency ----------------------------------------------------------------------------------
        addTradeoff(ModuleProperties.EFFICIENCY, "Efficiency");

        // Enchantment Level ---------------------------------------------------------------------------
        addTradeoff(ModuleProperties.ENCHANTMENT_LEVEL, "Enchantment Level");

        // Energy Consumption --------------------------------------------------------------------------
        addTradeoff(ModuleProperties.ENERGY_CONSUMPTION, "Energy Consumption");

        // Energy Per Block Per Second -----------------------------------------------------------------
        addTradeoff(ModuleProperties.ENERGY_GENERATION_PER_BLOCK, "Energy Per Block");

        // Energy Per Tick
        addTradeoff(ModuleProperties.ENERGY_PER_TICK, "Energy Per Tick");

        // FOV multiplier ------------------------------------------------------------------------------
        addTradeoff(ModuleProperties.FIELD_OF_VIEW, "FOV multiplier");

        // Field of View -------------------------------------------------------------------------------
        addTradeoff(ModuleProperties.FOV, "Field of View");

        // Field Strength ------------------------------------------------------------------------------
        addTradeoff(ModuleProperties.MODULE_FIELD_STRENGTH, "Field Strength");

        // Fortune Energy Consumption ------------------------------------------------------------------
        addTradeoff(ModuleProperties.FORTUNE_ENERGY_CONSUMPTION, "Fortune Energy Consumption");

        // Fortune Level -------------------------------------------------------------------------------
        addTradeoff(ModuleProperties.FORTUNE_ENCHANTMENT_LEVEL, "Fortune Level");

        // Green ---------------------------------------------------------------------------------------
        addTradeoff(ModuleProperties.GREEN, "Green");

        // Lux Capacitor Green Hue ---------------------------------------------------------------------
        addTradeoff(ModuleProperties.GREEN_HUE, "Lux Capacitor Green Hue");

        // Max Heat ------------------------------------------------------------------------------------
        addTradeoff(NuminaConstants.MAXIMUM_HEAT, "Max Heat");

        // Heat Emission -------------------------------------------------------------------------------
        addTradeoff(ModuleProperties.HEAT_EMISSION, "Heat Emission");

        // Heat Generation -----------------------------------------------------------------------------
        addTradeoff(ModuleProperties.HEAT_GENERATION, "Heat Generation");

        // Impact --------------------------------------------------------------------------------------
        addTradeoff(ModuleProperties.IMPACT, "Impact");

        // Jump Boost ----------------------------------------------------------------------------------
        addTradeoff(ModuleProperties.JUMP_BOOST, "Jump Boost");

        // Jetboots Thrust -----------------------------------------------------------------------------
        addTradeoff(ModuleProperties.JETBOOTS_THRUST, "Jetboots Thrust");

        // Jetpack Thrust ------------------------------------------------------------------------------
        addTradeoff(ModuleProperties.JETPACK_THRUST, "Jetpack Thrust");

        // Knockback Resistance ------------------------------------------------------------------------
        addTradeoff(ModuleProperties.KNOCKBACK_RESISTANCE, "Knockback Resistance");

        // Melee Damage --------------------------------------------------------------------------------
        addTradeoff(ModuleProperties.PUNCH_DAMAGE, "Melee Damage");

        // Melee Knockback -----------------------------------------------------------------------------
        addTradeoff(ModuleProperties.PUNCH_KNOCKBACK, "Melee Knockback");

        // Multiplier ----------------------------------------------------------------------------------
        addTradeoff(ModuleProperties.MULTIPLIER, "Multiplier");

        // Lux Capacitor Opacity -----------------------------------------------------------------------
        addTradeoff(ModuleProperties.OPACITY, "Lux Capacitor Opacity");

        // Overclock -----------------------------------------------------------------------------------
        addTradeoff(ModuleProperties.OVERCLOCK, "Overclock");

        // Plasma Damage At Full Charge ----------------------------------------------------------------
        addTradeoff(ModuleProperties.PLASMA_CANNON_DAMAGE_AT_FULL_CHARGE, "Plasma Damage At Full Charge");

        // Plasma Explosiveness ------------------------------------------------------------------------
        addTradeoff(ModuleProperties.PLASMA_CANNON_EXPLOSIVENESS, "Plasma Explosiveness");

        // Power ---------------------------------------------------------------------------------------
        addTradeoff(ModuleProperties.POWER, "Power");
        addTradeoff(ModuleProperties.HARVEST_ENERGY_CONSUMPTION, "Harvest Energy");
        addTradeoff(ModuleProperties.ON_USE_ENERGY_CONSUMPTION, "Use Energy");

        // Radius --------------------------------------------------------------------------------------
        addTradeoff(ModuleProperties.RADIUS, "Radius");

        // Range ---------------------------------------------------------------------------------------
        addTradeoff(ModuleProperties.RANGE, "Range");

        // Red -----------------------------------------------------------------------------------------
        addTradeoff(ModuleProperties.RED, "Red");

        // Lux Capacitor Red Hue -----------------------------------------------------------------------
        addTradeoff(ModuleProperties.RED_HUE, "Lux Capacitor Red Hue");

        // Silk Touch Energy Consumption ---------------------------------------------------------------
        addTradeoff(ModuleProperties.SILK_TOUCH_ENERGY_CONSUMPTION, "Silk Touch Energy Consumption");

        // Spinning Blade Damage -----------------------------------------------------------------------
        addTradeoff(ModuleProperties.BLADE_DAMAGE, "Spinning Blade Damage");

        // Sprint Assist -------------------------------------------------------------------------------
        addTradeoff(ModuleProperties.SPRINT_ASSIST, "Sprint Assist");

        // Sprint Energy Consumption -------------------------------------------------------------------
        addTradeoff(ModuleProperties.SPRINT_ENERGY_CONSUMPTION, "Sprint Energy Usage");

        // Sprint Exhaustion Compensation --------------------------------------------------------------
        addTradeoff(ModuleProperties.EXHAUSTION_COMPENSATION, "Exhaustion Compensation");

        // Sprint Speed Multiplier ---------------------------------------------------------------------
        addTradeoff(ModuleProperties.SPRINT_SPEED_MULTIPLIER, "Sprint Speed Multiplier");

        // Steam Energy Generation ---------------------------------------------------------------------
        addTradeoff(ModuleProperties.STEAM_ELECTRIC_ENERGY_GENERATION, "Steam Generation");

        // Steam Water Consumption ---------------------------------------------------------------------
        addTradeoff(ModuleProperties.STEAM_ELECTRIC_WATER_CONSUMPTION, "Water Consumption");

        // Thermoelectric Energy Generation ------------------------------------------------------------
        addTradeoff(ModuleProperties.THERMOELECTRIC_ENERGY_GENERATION, "Thermoelectric Generation");

        // Thrust --------------------------------------------------------------------------------------
        addTradeoff(ModuleProperties.THRUST, "Thrust");

        // Underwater Movement Boost -------------------------------------------------------------------
        addTradeoff(ModuleProperties.SWIM_BOOST_AMOUNT, "Swim Boost");

        // Verticality ---------------------------------------------------------------------------------
        addTradeoff(ModuleProperties.VERTICALITY, "Verticality");

        // Voltage -------------------------------------------------------------------------------------
        addTradeoff(ModuleProperties.VOLTAGE, "Voltage");

        // Walking Assist ------------------------------------------------------------------------------
        addTradeoff(ModuleProperties.WALKING_ASSISTANCE, "Walking Assist");

        // Walking Energy Consumption ------------------------------------------------------------------
        addTradeoff(ModuleProperties.WALKING_ENERGY_CONSUMPTION, "Walking Energy Usage");

        // Walking Speed Multiplier --------------------------------------------------------------------
        addTradeoff(ModuleProperties.WALKING_SPEED_MULTIPLIER, "Walking Speed Multiplier");

        // Y-look ratio --------------------------------------------------------------------------------
        addTradeoff(ModuleProperties.FLIGHT_VERTICALITY, "Y-look ratio");
    }

    @Override
    public void addBlocks() {
        add(NuminaBlocks.CHARGING_BASE_BLOCK.get(), "Charging Base");
    }

    @Override
    public void addToolTips() {
        add(NuminaConstants.TOOLTIP_BATTERY_ENERGY, "%d/%d FE");

        // Press SHIFT ---------------------------------------------------------------------------------
        add(NuminaConstants.TOOLTIP_PRESS_SHIFT, "Press SHIFT for more information.");

        // Mode Change ---------------------------------------------------------------------------------
        add(NuminaConstants.TOOLTIP_CHANGE_MODES, "Change modes: Press and hold the number of the hotbar slot the Power Fist is in.");

        // Energy --------------------------------------------------------------------------------------
        add(NuminaConstants.TOOLTIP_ENERGY, "Energy: ");

        // No Modules Installed ------------------------------------------------------------------------
        add(NuminaConstants.TOOLTIP_NO_MODULES, "No installed modules! This item is useless until you add some modules at a Tinker Table.");

        // Installed Modules: --------------------------------------------------------------------------
        add(NuminaConstants.TOOLTIP_INSTALLED_MODULES, "Installed Modules:");

        // Mode: ---------------------------------------------------------------------------------------
        add(NuminaConstants.TOOLTIP_MODE, "Mode: ");
    }

    @Override
    public void addModules() {
        // Basic Battery -------------------------------------------------------------------------------
        add(NuminaItems.BATTERY_1.get(), "Basic Battery");

        addItemDescriptions(NuminaItems.BATTERY_1.get(), "Integrate a battery to allow the item to store energy.");

        // Advanced Battery ----------------------------------------------------------------------------
        add(NuminaItems.BATTERY_2.get(), "Advanced Battery");

        addItemDescriptions(NuminaItems.BATTERY_2.get(), "Integrate a battery to allow the item to store energy.");

        // Elite Battery -------------------------------------------------------------------------------
        add(NuminaItems.BATTERY_3.get(), "Elite Battery");

        addItemDescriptions(NuminaItems.BATTERY_3.get(), "Integrate a the most advanced battery to store an extensive amount of energy.");

        // Ultimate Battery  ---------------------------------------------------------------------------
        add(NuminaItems.BATTERY_4.get(), "Ultimate Battery");

        addItemDescriptions(NuminaItems.BATTERY_4.get(), "Experimental high end power storage device, now with almost no chance of exploding (we think). Despite nasty rumors, it is not based on stolen alien technology.");
    }

    @Override
    public void addComponents() {
        // Artificial Muscle ---------------------------------------------------------------------------
        add(NuminaItems.ARTIFICIAL_MUSCLE.get(), "Artificial Muscle");
        addItemDescriptions(NuminaItems.ARTIFICIAL_MUSCLE.get(), "An electrical, artificial muscle, with less range of movement than human muscle but orders of magnitude more strength.");

        // Carbon Myofiber -----------------------------------------------------------------------------
        add(NuminaItems.CARBON_MYOFIBER.get(), "Carbon Myofiber");
        addItemDescriptions(NuminaItems.CARBON_MYOFIBER.get(), "A small bundle of carbon fibers, refined for use in artificial muscles.");

        // Capacitor -----------------------------------------------------------------------------------
        add(NuminaItems.CAPACITOR_1.get(), "Capacitor Mk1");
        addItemDescriptions(NuminaItems.CAPACITOR_1.get(), "A very basic capacitor.");

        add(NuminaItems.CAPACITOR_2.get(), "Capacitor Mk2");
        addItemDescriptions(NuminaItems.CAPACITOR_2.get(), "A slightly improved capacitor.");

        add(NuminaItems.CAPACITOR_3.get(), "Capacitor Mk3");
        addItemDescriptions(NuminaItems.CAPACITOR_3.get(), "A drastically improved capacitor.");

        add(NuminaItems.CAPACITOR_4.get(), "Capacitor Mk4");
        addItemDescriptions(NuminaItems.CAPACITOR_4.get(), "A drastically improved, overly powerful capacitor.");

        // Computer Chip -------------------------------------------------------------------------------
        add(NuminaItems.COMPUTER_CHIP.get(), "Computer Chip");
        addItemDescriptions(NuminaItems.COMPUTER_CHIP.get(), "An upgraded control circuit that contains a CPU which is capable of more advanced calculations.");

        // Control Circuit -----------------------------------------------------------------------------
        add(NuminaItems.CONTROL_CIRCUIT_1.get(),  "Primitive Control Circuit");
        addItemDescriptions(NuminaItems.CONTROL_CIRCUIT_1.get(), "Are you sure this thing will actually work? Is it supposed to smoke like that?");

        add(NuminaItems.CONTROL_CIRCUIT_2.get(),  "Prototype Control Circuit");
        addItemDescriptions(NuminaItems.CONTROL_CIRCUIT_2.get(), "Oh, look. It kind of works now.");

        add(NuminaItems.CONTROL_CIRCUIT_3.get(),  "Prototype Control Circuit Mk2");
        addItemDescriptions(NuminaItems.CONTROL_CIRCUIT_3.get(), "A simple networkable microcontroller for coordinating an individual component.");

        add(NuminaItems.CONTROL_CIRCUIT_4.get(),  "Control Circuit");
        addItemDescriptions(NuminaItems.CONTROL_CIRCUIT_4.get(),  "A highly advanced networkable microcontroller.");

        // Force Field Emitter -------------------------------------------------------------------------
        add(NuminaItems.FIELD_EMITTER.get(), "Force Field Emitter");
        addItemDescriptions(NuminaItems.FIELD_EMITTER.get(), "An advanced device which directly manipulates electromagnetic and gravitational fields in an area.");

        // Glider Wing ---------------------------------------------------------------------------------
        add(NuminaItems.GLIDER_WING.get(), "Glider Wing");
        addItemDescriptions(NuminaItems.GLIDER_WING.get(), "A lightweight aerodynamic wing with an electromagnet for quick deployment and retraction.");

        // Ion Thruster --------------------------------------------------------------------------------
        add(NuminaItems.ION_THRUSTER.get(), "Ion Thruster");
        addItemDescriptions(NuminaItems.ION_THRUSTER.get(), "Essentially a miniature particle accelerator. Accelerates ions to near-light speed to produce thrust.");

        // Hologram Emitter ----------------------------------------------------------------------------
        add(NuminaItems.LASER_EMITTER.get(), "Hologram Emitter");
        addItemDescriptions(NuminaItems.LASER_EMITTER.get(), "A multicolored laser array which can cheaply alter the appearance of something.");

        // Magnet --------------------------------------------------------------------------------------
        add(NuminaItems.MAGNET.get(), "Magnet");
        addItemDescriptions(NuminaItems.MAGNET.get(), "A metallic device that generates a magnetic field which pulls items towards the player.");

        // Myofiber Gel --------------------------------------------------------------------------------
        add(NuminaItems.MYOFIBER_GEL.get(), "Myofiber Gel");
        addItemDescriptions(NuminaItems.MYOFIBER_GEL.get(), "A thick, conductive paste, perfect for fitting between myofibers in an artificial muscle.");

        // Plating -------------------------------------------------------------------------------------
        add(NuminaItems.PLATING_IRON.get(), "Iron Plate");
        addItemDescriptions(NuminaItems.PLATING_IRON.get(), "Structural crafting component made of iron and used to create some modules.");

        add(NuminaItems.PLATING_DIAMOND.get(), "Diamond Plate");
        addItemDescriptions(NuminaItems.PLATING_DIAMOND.get(), "Structural crafting component made of diamond and used to create some modules.");

        add(NuminaItems.PLATING_NETHERITE.get(), "Netherite Plate");
        addItemDescriptions(NuminaItems.PLATING_NETHERITE.get(), "Structural crafting component made of netherite and used to create some modules.");

        // Parachute -----------------------------------------------------------------------------------
        add(NuminaItems.PARACHUTE.get(), "Parachute");
        addItemDescriptions(NuminaItems.PARACHUTE.get(), "A simple reusable parachute which can be deployed and recovered in midair.");

        // Rubber Hose ---------------------------------------------------------------------------------
        add(NuminaItems.RUBBER_HOSE.get(), "Insulated Rubber Hose");
        addItemDescriptions(NuminaItems.RUBBER_HOSE.get(), "A heavily insulated rubber hose capable of withstanding extreme heat or cold");

        // Servo Motor ---------------------------------------------------------------------------------
        add(NuminaItems.SERVO.get(), "Servo Motor");
        addItemDescriptions(NuminaItems.SERVO.get(), "A special type of motor which uses a pulse-modulated signal to enact very precise movements.");

        // Solar Panel ---------------------------------------------------------------------------------
        add(NuminaItems.SOLAR_PANEL.get(), "Solar Panel");
        addItemDescriptions(NuminaItems.SOLAR_PANEL.get(), "A light sensitive device that will generate electricity from the sun.");

        // Solenoid ------------------------------------------------------------------------------------
        add(NuminaItems.SOLENOID.get(), "Solenoid");
        addItemDescriptions(NuminaItems.SOLENOID.get(), "Wires wound around a ferromagnetic core produces a basic electromagnet.");

        // Wiring --------------------------------------------------------------------------------------
        add(NuminaItems.WIRING_COPPER.get(), "Copper Wiring");
        addItemDescriptions(NuminaItems.WIRING_COPPER.get(), "A special type of wiring with high voltaic capacity and precision, necessary for the sensitive electronics in power armor.");

        add(NuminaItems.WIRING_GOLD.get(), "Gold Wiring");
        addItemDescriptions(NuminaItems.WIRING_GOLD.get(), "A very special type of wiring with high voltaic capacity and precision, necessary for the sensitive electronics in power armor.");
    }

    public void addItemUpgrades() {
        add(NuminaItems.TIER_2_SMITHING_UPGRADE_TEMPLATE.get(), "Tier 2 Smithing Upgrade");
        addItemDescriptions(NuminaItems.TIER_2_SMITHING_UPGRADE_TEMPLATE.get(), "Used for upgrading some modules and modular items from tier 1 to tier 2");

        add(NuminaItems.TIER_3_SMITHING_UPGRADE_TEMPLATE.get(), "Tier 3 Smithing Upgrade");
        addItemDescriptions(NuminaItems.TIER_3_SMITHING_UPGRADE_TEMPLATE.get(), "Used for upgrading some modules and modular items from tier 2 to tier 3");

        add(NuminaItems.TIER_4_SMITHING_UPGRADE_TEMPLATE.get(), "Tier 4 Smithing Upgrade");
        addItemDescriptions(NuminaItems.TIER_4_SMITHING_UPGRADE_TEMPLATE.get(), "Used for upgrading some modules and modular items from tier 3 to tier 4");
    }

    @Override
    public void addModuleCategories() {
        // None ----------------------------------------------------------------------------------------
        add(ModuleCategory.NONE.getTranslationKey(), "None");

        // Debug Modules -------------------------------------------------------------------------------
        add(ModuleCategory.DEBUG.getTranslationKey(), "Debug Modules");

        // Armor Modules -------------------------------------------------------------------------------
        add(ModuleCategory.ARMOR.getTranslationKey(), "Armor Modules");

        // Energy Storage ------------------------------------------------------------------------------
        add(ModuleCategory.ENERGY_STORAGE.getTranslationKey(), "Energy Storage");

        // Energy Generation ---------------------------------------------------------------------------
        add(ModuleCategory.ENERGY_GENERATION.getTranslationKey(), "Energy Generation");

        // Fluid Storage -------------------------------------------------------------------------------
        add(ModuleCategory.FLUID_STORAGE.getTranslationKey(), "Fluid Storage");

        // Tool ----------------------------------------------------------------------------------------
        add(ModuleCategory.TOOL.getTranslationKey(), "Tool");

        add(ModuleCategory.AXE.getTranslationKey(), "Axe");

        add(ModuleCategory.HOE.getTranslationKey(), "Hoe");

        add(ModuleCategory.PICKAXE.getTranslationKey(), "Pickaxe");

        add(ModuleCategory.SHOVEL.getTranslationKey(), "Shovel");

        // Weapon --------------------------------------------------------------------------------------
        add(ModuleCategory.WEAPON.getTranslationKey(), "Weapon");

        // Movement ------------------------------------------------------------------------------------
        add(ModuleCategory.MOVEMENT.getTranslationKey(), "Movement");

        // Cosmetic ------------------------------------------------------------------------------------
        add(ModuleCategory.COSMETIC.getTranslationKey(), "Cosmetic");

        // Vision --------------------------------------------------------------------------------------
        add(ModuleCategory.VISION.getTranslationKey(), "Vision");

        // Environment ---------------------------------------------------------------------------------
        add(ModuleCategory.ENVIRONMENTAL.getTranslationKey(), "Environment");

        // Special -------------------------------------------------------------------------------------
        add(ModuleCategory.SPECIAL.getTranslationKey(), "Special");

        // Mining Enhancement --------------------------------------------------------------------------
        add(ModuleCategory.MINING_ENHANCEMENT.getTranslationKey(),  "Mining Enhancement");

        // Mining Enchantment --------------------------------------------------------------------------
        add(ModuleCategory.MINING_ENCHANTMENT.getTranslationKey(), "Mining Enchantment");
    }

    @Override
    public void addConfig() {
        add(NuminaConstants.CONFIG_USE_FOV_FIX, "Use FOV Fix");
        add(NuminaConstants.CONFIG_USE_FOV_NORMALIZE, "Normalize FOV");
        add(NuminaConstants.CONFIG_FOV_FIX_DEAULT_STATE, "FOV Fix Default State");
        add(NuminaConstants.CONFIG_USE_SOUNDS, "Use Sounds");
        add(NuminaConstants.CONFIG_DEBUGGING_INFO, "Enable Debugging Info");
    }
}
