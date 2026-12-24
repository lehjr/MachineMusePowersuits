package lehjr.numina.common.constants;

import net.minecraft.resources.ResourceLocation;// Mode Changing ... (it's in the name)

public class NuminaRegistryNames {
    public static final ResourceLocation MODE_CHANGING_ICON_RENDERER = getRegName("numina_mode_changing_icon");

    // Overheat damage type
    public static final ResourceLocation OVERHEAT_DAMAGE_REGANAME = getRegName("overheat");

    // Armor Stand
    public static final ResourceLocation ARMORSTAND_REGNAME = getRegName("armor_stand");
    public static final ResourceLocation ARMOR_STAND__ENTITY_TYPE_REGNAME = getRegName(ARMORSTAND_REGNAME.getPath() + "_entity");

    // Blocks
    public static final ResourceLocation CHARGING_BASE_REGNAME = getRegName("chargingbase");

    // Batteries ----------------------------------------------------------------------------------
    public static final ResourceLocation MODULE_BATTERY_1__REGNAME = getRegName("battery_1");
    public static final ResourceLocation MODULE_BATTERY_2__REGNAME = getRegName("battery_2");
    public static final ResourceLocation MODULE_BATTERY_3__REGNAME = getRegName("battery_3");
    public static final ResourceLocation MODULE_BATTERY_4__REGNAME = getRegName("battery_4");

    // Components ---------------------------------------------------------------------------------
    public static final ResourceLocation COMPONENT__ARTIFICIAL_MUSCLE__REGNAME = getComponentName("artificial_muscle");
    public static final ResourceLocation COMPONENT__WIRING_COPPER__REGNAME = getComponentName("wiring_copper");
    public static final ResourceLocation COMPONENT__WIRING_GOLD__REGNAME = getComponentName("wiring_gold");
    public static final ResourceLocation COMPONENT__CAPACAITOR_1__REGNAME = getComponentName("capacitor_1");
    public static final ResourceLocation COMPONENT__CAPACAITOR_2__REGNAME = getComponentName("capacitor_2");
    public static final ResourceLocation COMPONENT__CAPACAITOR_3__REGNAME = getComponentName("capacitor_3");
    public static final ResourceLocation COMPONENT__CAPACAITOR_4__REGNAME = getComponentName("capacitor_4");
    public static final ResourceLocation COMPONENT__CARBON_MYOFIBER__REGNAME = getComponentName("carbon_myofiber");
    public static final ResourceLocation COMPONENT__COMPUTER_CHIP__REGNAME = getComponentName("computer_chip");
    public static final ResourceLocation COMPONENT__CONTROL_CIRCUIT_1__REGNAME = getComponentName("control_circuit_1");
    public static final ResourceLocation COMPONENT__CONTROL_CIRCUIT_2__REGNAME = getComponentName("control_circuit_2");
    public static final ResourceLocation COMPONENT__CONTROL_CIRCUIT_3__REGNAME = getComponentName("control_circuit_3");
    public static final ResourceLocation COMPONENT__CONTROL_CIRCUIT_4__REGNAME = getComponentName("control_circuit_4");
    public static final ResourceLocation COMPONENT__FIELD_EMITTER__REGNAME = getComponentName("field_emitter");
    public static final ResourceLocation COMPONENT__GLIDER_WING__REGNAME = getComponentName("glider_wing");
    public static final ResourceLocation COMPONENT__ION_THRUSTER__REGNAME = getComponentName("ion_thruster");
    public static final ResourceLocation COMPONENT__LASER_EMITTER__REGNAME = getComponentName("laser_emitter");
    public static final ResourceLocation COMPONENT__MAGNET__REGNAME = getComponentName("magnet");
    public static final ResourceLocation COMPONENT__MYOFIBER_GEL__REGNAME = getComponentName("myofiber_gel");
    public static final ResourceLocation COMPONENT__PARACHUTE__REGNAME = getComponentName("parachute");
    public static final ResourceLocation COMPONENT__PLATING_IRON__REGNAME = getComponentName("plating_iron");
    public static final ResourceLocation COMPONENT__PLATING_DIAMOND__REGNAME = getComponentName("plating_diamond");
    public static final ResourceLocation COMPONENT__PLATING_NETHERITE__REGNAME = getComponentName("plating_netherite");
    public static final ResourceLocation COMPONENT__RUBBER_HOSE__REGNAME = getComponentName("rubber_hose");
    public static final ResourceLocation COMPONENT__SERVO__REGNAME = getComponentName("servo");
    public static final ResourceLocation COMPONENT__SOLAR_PANEL__REGNAME = getComponentName("solar_panel");
    public static final ResourceLocation COMPONENT__SOLENOID__REGNAME = getComponentName("solenoid");

    static ResourceLocation getComponentName(String component) {
        return getRegName("component_" + component);
    }

    public static ResourceLocation getRegName(String regNameString) {
        return ResourceLocation.fromNamespaceAndPath(NuminaConstants.MOD_ID, regNameString);
    }
}
