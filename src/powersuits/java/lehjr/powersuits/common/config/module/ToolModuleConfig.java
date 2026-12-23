package lehjr.powersuits.common.config.module;

import lehjr.numina.common.constants.ModuleProperties;
import lehjr.numina.common.constants.NuminaConstants;
import lehjr.powersuits.common.constants.MPSConstants;
import net.minecraftforge.common.ForgeConfigSpec;
import net.minecraftforge.fml.event.config.ModConfigEvent;

public class ToolModuleConfig {
    // Miscellaneous Modules ------------------------------------------------------------------------------------------
    // Flint and Steel -------------------------------------------------------
    private static final ForgeConfigSpec.Builder FLINT_AND_STEEL_MODULE__SETTINGS_BUILDER =  new ForgeConfigSpec.Builder().push("Tool_Modules").push("Miscellaneous").push("Flint_And_Steel_Module");
    private static final ForgeConfigSpec.BooleanValue FLINT_AND_STEEL__IS_ALLOWED = FLINT_AND_STEEL_MODULE__SETTINGS_BUILDER.define(NuminaConstants.CONFIG_IS_ALLOWED, true);
    private static final ForgeConfigSpec.DoubleValue FLINT_AND_STEEL_MODULE__ENERGY_CONSUMPTION_BASE = FLINT_AND_STEEL_MODULE__SETTINGS_BUILDER.defineInRange(ModuleProperties.ENERGY_CONSUMPTION_BASE, 10000, 0, 100000.0D);

    // Leaf Blower
    private static final ForgeConfigSpec.Builder LEAF_BLOWER_MODULE__SETTINGS_BUILDER = FLINT_AND_STEEL_MODULE__SETTINGS_BUILDER.pop().push("Leaf_Blower_Module");
    private static final ForgeConfigSpec.BooleanValue LEAF_BLOWER_MODULE__IS_ALLOWED = LEAF_BLOWER_MODULE__SETTINGS_BUILDER.define(NuminaConstants.CONFIG_IS_ALLOWED, true);
    private static final ForgeConfigSpec.IntValue LEAF_BLOWER_MODULE__RADIUS_MAX = LEAF_BLOWER_MODULE__SETTINGS_BUILDER.defineInRange(ModuleProperties.RADIUS_MAX, 10, 3, 50);
    private static final ForgeConfigSpec.DoubleValue LEAF_BLOWER_MODULE__ENERGY_CONSUMPTION_BASE = LEAF_BLOWER_MODULE__SETTINGS_BUILDER.defineInRange(ModuleProperties.ENERGY_CONSUMPTION_BASE, 500, 0, 10000000.0D);
    private static final ForgeConfigSpec.DoubleValue LEAF_BLOWER_MODULE__ENERGY_CONSUMPTION_RADIUS_MULTIPLIER = LEAF_BLOWER_MODULE__SETTINGS_BUILDER.defineInRange(ModuleProperties.ENERGY_CONSUMPTION + ModuleProperties.RADIUS_MULTIPLIER  , 9500, 0, 10000000.0D);


    // Lux Capacitor
    private static final ForgeConfigSpec.Builder LUX_CAPACITOR_MODULE__SETTINGS_BUILDER = LEAF_BLOWER_MODULE__SETTINGS_BUILDER.pop().push("Lux_Capacitor_Module");
    private static final ForgeConfigSpec.BooleanValue LUX_CAPACITOR_MODULE__IS_ALLOWED = LUX_CAPACITOR_MODULE__SETTINGS_BUILDER.define(NuminaConstants.CONFIG_IS_ALLOWED, true);
    private static final ForgeConfigSpec.DoubleValue LUX_CAPACITOR_MODULE__ENERGY_CONSUMPTION_BASE = LUX_CAPACITOR_MODULE__SETTINGS_BUILDER.defineInRange(ModuleProperties.ENERGY_CONSUMPTION_BASE, 1000, 0, 100000.0D);

    // Shears
    private static final ForgeConfigSpec.Builder SHEARS_MODULE__SETTINGS_BUILDER = LUX_CAPACITOR_MODULE__SETTINGS_BUILDER.pop().push("Shears_Module");
    private static final ForgeConfigSpec.BooleanValue SHEARS_MODULE__IS_ALLOWED = SHEARS_MODULE__SETTINGS_BUILDER.define(NuminaConstants.CONFIG_IS_ALLOWED, true);
    private static final ForgeConfigSpec.DoubleValue SHEARS_MODULE__ENERGY_CONSUMPTION_BASE = SHEARS_MODULE__SETTINGS_BUILDER.defineInRange(ModuleProperties.ENERGY_CONSUMPTION_BASE, 1000, 0, 100000.0D);
    private static final ForgeConfigSpec.DoubleValue SHEARS_MODULE__HARVEST_SPEED_BASE = SHEARS_MODULE__SETTINGS_BUILDER.defineInRange(ModuleProperties.HARVEST_SPEED_BASE, 4, 0, 100.0D);

    // Crafting Table
    private static final ForgeConfigSpec.Builder CRAFTING_TABLE_AS_A_MODULE__SETTINGS_BUILDER = SHEARS_MODULE__SETTINGS_BUILDER.pop().push("Crafting_Table_As_Module");
    private static final ForgeConfigSpec.BooleanValue CRAFTING_TABLE_AS_A_MODULE__IS_ALLOWED = CRAFTING_TABLE_AS_A_MODULE__SETTINGS_BUILDER.define(NuminaConstants.CONFIG_IS_ALLOWED, true);

    private static final ForgeConfigSpec.Builder TINKER_TABLE_AS_A_MODULE__SETTINGS_BUILDER = CRAFTING_TABLE_AS_A_MODULE__SETTINGS_BUILDER.pop().push("Crafting_Table_As_Module");
    private static final ForgeConfigSpec.BooleanValue TINKER_TABLE_AS_A_MODULE__IS_ALLOWED = TINKER_TABLE_AS_A_MODULE__SETTINGS_BUILDER.define(NuminaConstants.CONFIG_IS_ALLOWED, true);



    public static final ForgeConfigSpec MPS_TOOL_MODULE_SPEC = TINKER_TABLE_AS_A_MODULE__SETTINGS_BUILDER.build();

    // Flint and Steel
    public static boolean flintAndSteelModuleIsAllowed;
    public static double flintAndSteelEnergyConsumption;

    // Leaf Blower
    public static boolean leafBlowerModuleIsAllowed;
    public static int leafBlowerModuleRadiusMax;
    public static double leafBlowerModuleEnergyConsumptionBase;
    public static double leafBlowerModuleEnergyConsumptionRadiusMultipler;

    // Lux Capacitor
    public static boolean luxCapacitorModuleIsAllowed;
    public static double luxCapacitorEnergyConsumptionBase;

    // Shears
    public static boolean shearsModuleIsAllowed;
    public static double shearsModuleEnergyConsumptionBase;
    public static double shearsModuleEnergyHarvestSpeedBase;

    // Crafting Table
    public static boolean craftingTableIsAllowed;

    // Tinker Table
    public static boolean tinkerTableIsAllowed;

    public static void onLoad(final ModConfigEvent event) {
        if (event.getConfig().getSpec() == MPS_TOOL_MODULE_SPEC) {

            // Flint And Steel
            flintAndSteelModuleIsAllowed = FLINT_AND_STEEL__IS_ALLOWED.get();
            flintAndSteelEnergyConsumption = FLINT_AND_STEEL_MODULE__ENERGY_CONSUMPTION_BASE.get();

            // Leaf Blower
            leafBlowerModuleIsAllowed = LEAF_BLOWER_MODULE__IS_ALLOWED.get();
            leafBlowerModuleRadiusMax = LEAF_BLOWER_MODULE__RADIUS_MAX.get();
            leafBlowerModuleEnergyConsumptionBase = LEAF_BLOWER_MODULE__ENERGY_CONSUMPTION_BASE.get();
            leafBlowerModuleEnergyConsumptionRadiusMultipler = LEAF_BLOWER_MODULE__ENERGY_CONSUMPTION_RADIUS_MULTIPLIER.get();

            // Lux Capacitor
            luxCapacitorModuleIsAllowed = LUX_CAPACITOR_MODULE__IS_ALLOWED.get();
            luxCapacitorEnergyConsumptionBase = LUX_CAPACITOR_MODULE__ENERGY_CONSUMPTION_BASE.get();

            // Shears
            shearsModuleIsAllowed = SHEARS_MODULE__IS_ALLOWED.get();
            shearsModuleEnergyConsumptionBase = SHEARS_MODULE__ENERGY_CONSUMPTION_BASE.get();
            shearsModuleEnergyHarvestSpeedBase = SHEARS_MODULE__HARVEST_SPEED_BASE.get();

            // Crafting Table
            craftingTableIsAllowed = CRAFTING_TABLE_AS_A_MODULE__IS_ALLOWED.get();

            // Tinker Table
            tinkerTableIsAllowed = TINKER_TABLE_AS_A_MODULE__IS_ALLOWED.get();
        }
    }
}
