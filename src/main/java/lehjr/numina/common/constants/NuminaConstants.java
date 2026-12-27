package lehjr.numina.common.constants;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Util;

public class NuminaConstants {
    /**
     * Mod ----------------------------------------------------------------------------------------
     */
    public static final String MOD_ID = "numina";
    public static final String CREATIVE_TAB_TRANSLATION_KEY = MOD_ID + ".creative.tab";

    /**
     * Common Config ------------------------------------------------------------------------------
     */
    public static final String CONFIG_IS_ALLOWED = "isAllowed";
    public static final String CONFIG_MAX_TRANSFER = "maxEnergyTransfer";
    public static final String CONFIG_MAX_ENERGY = "maxEnergy";
    public static final String KEEP_MODULAR_ITEMS_ON_DEATH = "keepModularItemsOnDeath";

    /**
     * Client Config ------------------------------------------------------------------------------
     */
    public static final String CONFIG_PREFIX = "config." + MOD_ID + ".";
    public static final String CONFIG_USE_FOV_FIX = CONFIG_PREFIX + "useFOVFix";
    public static final String CONFIG_USE_FOV_NORMALIZE = CONFIG_PREFIX + "normalizeFOV";
    public static final String CONFIG_FOV_FIX_DEAULT_STATE = CONFIG_PREFIX + "FOVFixDefaultState";
    public static final String CONFIG_USE_SOUNDS = CONFIG_PREFIX + "useSounds";
    public static final String CONFIG_DEBUGGING_INFO = CONFIG_PREFIX + "useDebuggingInfo";

    /**
     * Textures -----------------------------------------------------------------------------------
     */
    public static final Identifier GLASS_SPRITE = Identifier.fromNamespaceAndPath(MOD_ID, "glass");
    public static final Identifier TEXTURE_WHITE = Identifier.fromNamespaceAndPath(NuminaConstants.MOD_ID, "textures/models/white.png");
    public static final Identifier TEXTURE_ARMOR_STAND = Identifier.fromNamespaceAndPath(NuminaConstants.MOD_ID, "textures/models/armorstand2.png");

    /**
     * Tag Constants ------------------------------------------------------------------------------
     */
    public static final String MODULE_TRADEOFF_PREFIX = "module.tradeoff.";

    public static final String MODULAR_ITEM_TAG = "MMModItem";// Machine Muse Mod

    // Energy Storage -----------------------------------------------------------------------------
    public static final String ENERGY_TAG = "energy";
    public static final String MAX_ENERGY = "maxEnergy";
    public static final String MAX_TRAMSFER = "maxTransfer";

    // Heat Storage -------------------------------------------------------------------------------
    public static final String MAXIMUM_HEAT = "maxHeat";

    // Inventory ----------------------------------------------------------------------------------
    public static final String MODULES_TAG ="Modules";

    // Misc ---------------------------------------------------------------------------------------
    public static final String BLOCK = "block";

    // Model Stuff --------------------------------------------------------------------------------
    public static final String BINDING = "binding";
    public static final String BINDINGS = "bindings";
    public static final String BODY = "body";
    public static final String COLOR = "color"; // single color, like LuxCapacitor
    public static final String COLORS = "colors";
    public static final String COLOUR_INDEX = "colorindex";
    public static final String DEFAULT = "default";
    public static final String DISPLAY = "display";
    public static final String FILE = "file";
    public static final String GLOW = "glow";
    public static final String ITEM_SLOT = "itemSlot";
    public static final String LEGS = "legs";
    public static final String MODEL = "model";
    public static final String MODEL_SPEC = "modelSpec";
    public static final String MODELS = "models";
    public static final String NAME = "name";
    public static final String PART = "part";
    public static final String PARTS = "parts";
    public static final String RENDER_TAG = "render";
    public static final String ROTATION = "rotation";
    public static final String SCALE = "scale";
    public static final String SPEC_NAME = "specName";
    public static final String SPECLIST = "specList";
    public static final String TARGET = "target";
    public static final String TEXTURE = "texture";
    public static final String TRANSFORMATION_MATRIX = "transformationMatrix";
    public static final String TRANSLATION = "translation";
    public static final String TYPE = "type";

    /**
     * Smithing Upgrades --------------------------------------------------------------------------
     */
    static final ChatFormatting DESCRIPTION_FORMAT = ChatFormatting.BLUE;

    public static final Identifier TIER_2_SMITHING_TEMPLATE = getRegName("tier_2_smithing_template");
    public static final Component TIER_2_UPGRADE_APPLIES_TO = Component.translatable(Util.makeDescriptionId("item", Identifier.withDefaultNamespace("smithing_template.tier_2_upgrade.applies_to"))).withStyle(DESCRIPTION_FORMAT);
    public static final Component TIER_2_UPGRADE_INGREDIENTS = Component.translatable(Util.makeDescriptionId("item", Identifier.withDefaultNamespace("smithing_template.tier_2_upgrade.ingredients"))).withStyle(DESCRIPTION_FORMAT);
    public static final Component TIER_2_UPGRADE_BASE_SLOT_DESCRIPTION = Component.translatable(Util.makeDescriptionId("item", Identifier.withDefaultNamespace("smithing_template.tier_2_upgrade.base_slot_description")));
    public static final Component TIER_2_UPGRADE_ADDITIONS_SLOT_DESCRIPTION = Component.translatable(Util.makeDescriptionId("item", Identifier.withDefaultNamespace("smithing_template.tier_2_upgrade.additions_slot_description")));

    public static final Identifier TIER_3_SMITHING_TEMPLATE = getRegName("tier_3_smithing_template");
    public static final Component TIER_3_UPGRADE_APPLIES_TO = Component.translatable(Util.makeDescriptionId("item", Identifier.withDefaultNamespace("smithing_template.tier_3_upgrade.applies_to"))).withStyle(DESCRIPTION_FORMAT);
    public static final Component TIER_3_UPGRADE_INGREDIENTS = Component.translatable(Util.makeDescriptionId("item", Identifier.withDefaultNamespace("smithing_template.tier_3_upgrade.ingredients"))).withStyle(DESCRIPTION_FORMAT);
    public static final Component TIER_3_UPGRADE_BASE_SLOT_DESCRIPTION = Component.translatable(Util.makeDescriptionId("item", Identifier.withDefaultNamespace("smithing_template.tier_3_upgrade.base_slot_description")));
    public static final Component TIER_3_UPGRADE_ADDITIONS_SLOT_DESCRIPTION = Component.translatable(Util.makeDescriptionId("item", Identifier.withDefaultNamespace("smithing_template.tier_3_upgrade.additions_slot_description")));

    public static final Identifier TIER_4_SMITHING_TEMPLATE =  getRegName("tier_4_smithing_template");
    public static final Component TIER_4_UPGRADE_APPLIES_TO = Component.translatable(Util.makeDescriptionId("item", Identifier.withDefaultNamespace("smithing_template.tier_4_upgrade.applies_to"))).withStyle(DESCRIPTION_FORMAT);
    public static final Component TIER_4_UPGRADE_INGREDIENTS = Component.translatable(Util.makeDescriptionId("item", Identifier.withDefaultNamespace("smithing_template.tier_4_upgrade.ingredients"))).withStyle(DESCRIPTION_FORMAT);
    public static final Component TIER_4_UPGRADE_BASE_SLOT_DESCRIPTION = Component.translatable(Util.makeDescriptionId("item", Identifier.withDefaultNamespace("smithing_template.tier_4_upgrade.base_slot_description")));
    public static final Component TIER_4_UPGRADE_ADDITIONS_SLOT_DESCRIPTION = Component.translatable(Util.makeDescriptionId("item", Identifier.withDefaultNamespace("smithing_template.tier_4_upgrade.additions_slot_description")));

    /**
     *  Tooltips -----------------------------------------------------------------------------------------
     */
    public static final String TOOLTIP_MODE = getTooltip("mode");
    public static final String TOOLTIP_CHANGE_MODES = getTooltip(  "changeModes");
    public static final String TOOLTIP_INSTALLED_MODULES = getTooltip("installedModules");
    public static final String TOOLTIP_NO_MODULES = getTooltip("noModules");
    public static final String TOOLTIP_CHARGING_BASE = getTooltip(NuminaRegistryNames.CHARGING_BASE_REGNAME.getPath());
    public static final String TOOLTIP_BATTERY_ENERGY = getTooltip("battery.energy");
    public static final String TOOLTIP_PRESS_SHIFT = getTooltip("pressShift");
    public static final String TOOLTIP_ENERGY = getTooltip("energy");

    static String getTooltip(String tooltipName) {
        return new StringBuilder("tooltip.").append(NuminaConstants.MOD_ID).append(".").append(tooltipName).toString();
    }

    /**
     * GUI ------------------------------------------------------------------------------------------------------------
     */
    public static final String TOOLTIP_MODULE_TIER = "tooltip.numina.module_tier";
    public static final String GUI_CREATIVE_INSTALL = getGUI("creative.install");
    public static final String GUI_CREATIVE_INSTALL_DESC = getGUI("creative.install.desc");

    public static final String GUI_CREATIVE_INSTALL_ALL = getGUI("creative.install.all");
    public static final String GUI_CREATIVE_INSTALL_ALL_DESC = getGUI("creative.install.all.desc");

    static String getGUI(String guiString) {
        return "gui." + MOD_ID + "." + guiString;
    }

    public static Identifier getRegName(String regNameString) {
        return Identifier.fromNamespaceAndPath(MOD_ID, regNameString);
    }
}
