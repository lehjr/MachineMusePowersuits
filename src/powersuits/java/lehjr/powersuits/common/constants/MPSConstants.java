package lehjr.powersuits.common.constants;

import net.minecraft.resources.Identifier;

public final class MPSConstants {
    private MPSConstants() {
    }

    // Mod ============================================================================================================
    public static final String MOD_ID = "powersuits";
    public static final String CREATIVE_TAB_TRANSLATION_KEY = MOD_ID + ".creative.tab";

    // Tags -----------------------------------------------------------------------------------------------------------
    // AutoFeeder
    public static final String TAG_FOOD = "food";
    public static final String TAG_SATURATION = "saturation";

    // AbstractContainerMenu ------------------------------------------------------------------------------------------
    public static final String INSTALL_SALVAGE_CONTAINER_TYPE = "install_salvage_container_type";

    // GUI ------------------------------------------------------------------------------------------------------------
    public static final String GUI_INSTALL_SALVAGE = getGUI("tab.install.salvage");
    public static final String GUI_ARMOR = getGUI("armor");
    public static final String GUI_COLOR_PREFIX = getGUI("colorPrefix");
    public static final String GUI_COMPATIBLE_MODULES = getGUI("compatible.modules");
    public static final String GUI_ENERGY_STORAGE = getGUI("energyStorage");
    public static final String GUI_EQUIPPED_TOTALS = getGUI("equippedTotals");
    public static final String GUI_INSTALL = getGUI("install");
    public static final String GUI_INSTALL_DESC = getGUI("install.desc");

    static String getGUI(String guiString) {
        return "gui." + MOD_ID + "." + guiString;
    }

    // Common Config --------------------------------------------------------------------------------------------------
    public static final String CONFIG_PREFIX = "config." + MOD_ID + ".";

    // General
    public static final String CONFIG_PREFIX_GENERAL = CONFIG_PREFIX + "general.";
    public static final String CONFIG_GENERAL_MAX_FLYING_SPEED = CONFIG_PREFIX_GENERAL + "maxFlyingSpeed";

    // Armor
    public static final String CONFIG_INVENTORY_SLOTS = "inventorySlots";

    // Environmental - Auto Feeder
    public static final String USE_OLD_AUTO_FEEDER = "useOldAutoFeeder";

    // HUD
    public static final String CONFIG_HUD_DISPLAY_KB_HUD = makeHUD("DisplayKBHUD");
    public static final String CONFIG_HUD_KEYBIND_HUD_X = makeHUD("Xposition");
    public static final String CONFIG_HUD_KEYBIND_HUD_Y = makeHUD("Yposition");
    public static final String CONFIG_HUD_USE_GRAPHICAL_METERS = makeHUD("useGraphicalMeters");
    public static final String CONFIG_HUD_USE_24_HOUR_CLOCK = makeHUD("use24HrClock");

    static String makeHUD(String name) {
        return CONFIG_PREFIX + "hud." + name;
    }

    // External Registry Names ----------------------------------------------------------------------------------------
    public static final Identifier AE2_METEOR_COMPASS = Identifier.fromNamespaceAndPath("ae2", "meteorite_compass");
}
