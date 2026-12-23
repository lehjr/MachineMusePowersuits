package numina.client.lang;

import lehjr.numina.common.capabilities.module.powermodule.ModuleCategory;
import lehjr.numina.common.constants.ModuleProperties;
import lehjr.numina.common.constants.NuminaConstants;
import lehjr.numina.common.registration.NuminaBlocks;
import lehjr.numina.common.registration.NuminaEntities;
import lehjr.numina.common.registration.NuminaItems;
import net.minecraft.data.PackOutput;

public class NuminaLanguageProvider_DE_DE extends AbstractLanguageProviderNumina {
    public NuminaLanguageProvider_DE_DE(PackOutput output) {
        super(output, NuminaConstants.MOD_ID, "de_de");
    }

    @Override
    public void addItemGroup() {
        add(NuminaConstants.CREATIVE_TAB_TRANSLATION_KEY, "Numina");
    }

    @Override
    public void addGui() {
        add("gui.numina.chargingbase", "Ladestation");
        add(NuminaConstants.TOOLTIP_CHARGING_BASE, "Lädt die ausgerüsteten Gegenstände einer Entität auf");

        add("numina.energy", "Energie");
        add("key.numina.fovfixtoggle", "Sichtfeld-Korrektur umschalten");
        add("message.numina.fovfixtoggle.enabled", "Sichtfeld-Korrektur aktiviert");
        add("message.numina.fovfixtoggle.disabled", "Sichtfeld-Korrektur deaktiviert");

        add(NuminaConstants.GUI_CREATIVE_INSTALL, "Installieren");
        add(NuminaConstants.GUI_CREATIVE_INSTALL_DESC, "Installiert das Modul im Kreativmodus in den ausgewählten modularen Gegenstand");
        add(NuminaConstants.GUI_CREATIVE_INSTALL_ALL, "Alle installieren");
        add(NuminaConstants.GUI_CREATIVE_INSTALL_ALL_DESC, "Installiert alle kompatiblen Module der höchsten Stufe im Kreativmodus in den ausgewählten modularen Gegenstand");
    }

    @Override
    public void addArmorStand() {
        add(NuminaItems.ARMOR_STAND_ITEM.get(), "Rüstungsständer");
        add(NuminaEntities.ARMOR_STAND__ENTITY_TYPE.get(), "Rüstungsständer");
    }

    @Override
    public void addModuleTradeoffs() {
        addTradeoff(ModuleProperties.MAX_ENERGY, "Maximale Energie");
        addTradeoff(ModuleProperties.MAX_TRAMSFER, "Maximaler Transfer pro Tick");
        addTradeoff(ModuleProperties.HARVEST_SPEED, "Abbaugeschwindigkeit");
        addTradeoff(ModuleProperties.ACTIVATION_PERCENT, "Aktivierungsprozentsatz");
        addTradeoff(ModuleProperties.ALPHA, "Alpha");
        addTradeoff(ModuleProperties.AMPERAGE, "Stromstärke");
        addTradeoff(ModuleProperties.ARMOR_VALUE_ENERGY, "Rüstung (Energie)");
        addTradeoff(ModuleProperties.ARMOR_ENERGY_CONSUMPTION, "Energie pro Schaden");
        addTradeoff(ModuleProperties.ARMOR_VALUE_PHYSICAL, "Rüstung (Physisch)");
        addTradeoff(ModuleProperties.ARMOR_TOUGHNESS, "Härte");
        addTradeoff(ModuleProperties.AUTO_FEEDER_EFFICIENCY, "Auto-Fütterungs-Effizienz");
        addTradeoff(ModuleProperties.SELECTIVE_MINER_LIMIT, "Blocklimit");
        addTradeoff(ModuleProperties.COOLING_BONUS, "Kühlungsbonus");
        addTradeoff(ModuleProperties.HEAT_ACTIVATION_PERCENT, "Hitze-Aktivierung %");
        addTradeoff(ModuleProperties.MINING_DIAMETER, "Abbaudurchmesser");
        addTradeoff(ModuleProperties.AQUA_HARVEST_SPEED, "Abbaugeschwindigkeit");
        addTradeoff(ModuleProperties.ARMOR_POINTS, "Pkt.");
        addTradeoff(ModuleProperties.BLUE, "Blau");
        addTradeoff(ModuleProperties.BLUE_HUE, "Lux-Kondensator Blauton");
        addTradeoff(ModuleProperties.CARRY_THROUGH, "Durchschlag");
        addTradeoff(ModuleProperties.COMPENSATION, "Kompensation");
        addTradeoff(ModuleProperties.DIAMETER, "Durchmesser");
        addTradeoff(ModuleProperties.DISTANCE_REDUCTION, "Distanzreduzierung");
        addTradeoff(ModuleProperties.EFFICIENCY, "Effizienz");
        addTradeoff(ModuleProperties.ENCHANTMENT_LEVEL, "Verzauberungsstufe");
        addTradeoff(ModuleProperties.ENERGY_CONSUMPTION, "Energieverbrauch");
        addTradeoff(ModuleProperties.ENERGY_GENERATED, "Erzeugte Energie");
        addTradeoff(ModuleProperties.ENERGY_GENERATION_PER_BLOCK, "Energie pro Block");
        addTradeoff(ModuleProperties.ENERGY_GENERATION_DAY, "Energieerzeugung am Tag");
        addTradeoff(ModuleProperties.ENERGY_GENERATION_NIGHT, "Energieerzeugung bei Nacht");
        addTradeoff(ModuleProperties.ENERGY_PER_TICK, "Energie pro Tick");
        addTradeoff(ModuleProperties.FIELD_OF_VIEW, "Sichtfeld-Multiplikator");
        addTradeoff(ModuleProperties.FOV, "Sichtfeld");
        addTradeoff(ModuleProperties.MODULE_FIELD_STRENGTH, "Feldstärke");
        addTradeoff(ModuleProperties.FORTUNE_ENERGY_CONSUMPTION, "Glück-Energieverbrauch");
        addTradeoff(ModuleProperties.FORTUNE_ENCHANTMENT_LEVEL, "Glück-Stufe");
        addTradeoff(ModuleProperties.GREEN, "Grün");
        addTradeoff(ModuleProperties.GREEN_HUE, "Lux-Kondensator Grünton");
        addTradeoff(ModuleProperties.MAXIMUM_HEAT, "Maximale Hitze");
        addTradeoff(ModuleProperties.HEAT_EMISSION, "Wärmeabgabe");
        addTradeoff(ModuleProperties.HEAT_GENERATION, "Wärmeerzeugung");
        addTradeoff(ModuleProperties.HEAT_GENERATION_DAY, "Wärmeerzeugung am Tag");
        addTradeoff(ModuleProperties.HEAT_GENERATION_NIGHT, "Wärmeerzeugung bei Nacht");
        addTradeoff(ModuleProperties.FLUID_TANK_SIZE, "Tankgröße");
        addTradeoff(ModuleProperties.IMPACT, "Aufprall");
        addTradeoff(ModuleProperties.JUMP_BOOST, "Sprungverstärkung");
        addTradeoff(ModuleProperties.JETBOOTS_THRUST, "Jetboots-Schub");
        addTradeoff(ModuleProperties.JETPACK_THRUST, "Jetpack-Schub");
        addTradeoff(ModuleProperties.KNOCKBACK_RESISTANCE, "Standfestigkeit");
        addTradeoff(ModuleProperties.PUNCH_DAMAGE, "Nahkampfschaden");
        addTradeoff(ModuleProperties.PUNCH_KNOCKBACK, "Nahkampf-Rückstoß");
        addTradeoff(ModuleProperties.MOVEMENT_RESISTANCE, "Bewegungswiderstand");
        addTradeoff(ModuleProperties.MULTIPLIER, "Multiplikator");
        addTradeoff(ModuleProperties.OPACITY, "Lux-Kondensator Deckkraft");
        addTradeoff(ModuleProperties.OVERCLOCK, "Übertaktung");
        addTradeoff(ModuleProperties.PLASMA_CANNON_DAMAGE_AT_FULL_CHARGE, "Plasmaschaden bei voller Ladung");
        addTradeoff(ModuleProperties.PLASMA_CANNON_EXPLOSIVENESS, "Plasma-Explosivität");
        addTradeoff(ModuleProperties.POWER, "Leistung");
        addTradeoff(ModuleProperties.HARVEST_ENERGY_CONSUMPTION, "Abbau-Energie");
        addTradeoff(ModuleProperties.ON_USE_ENERGY_CONSUMPTION, "Nutzungs-Energie");
        addTradeoff(ModuleProperties.RADIUS, "Radius");
        addTradeoff(ModuleProperties.RANGE, "Reichweite");
        addTradeoff(ModuleProperties.RED, "Rot");
        addTradeoff(ModuleProperties.RED_HUE, "Lux-Kondensator Rotton");
        addTradeoff(ModuleProperties.SILK_TOUCH_ENERGY_CONSUMPTION, "Behutsamkeit-Energieverbrauch");
        addTradeoff(ModuleProperties.BLADE_DAMAGE, "Sägeblattschaden");
        addTradeoff(ModuleProperties.SPRINT_ASSIST, "Sprint-Assistent");
        addTradeoff(ModuleProperties.SPRINT_ENERGY_CONSUMPTION, "Sprint-Energieverbrauch");
        addTradeoff(ModuleProperties.EXHAUSTION_COMPENSATION, "Erschöpfungskompensation");
        addTradeoff(ModuleProperties.SPRINT_SPEED_MULTIPLIER, "Sprintgeschwindigkeits-Multiplikator");
        addTradeoff(ModuleProperties.STEAM_ELECTRIC_ENERGY_GENERATION, "Dampferzeugung");
        addTradeoff(ModuleProperties.STEAM_ELECTRIC_WATER_CONSUMPTION, "Wasserverbrauch");
        addTradeoff(ModuleProperties.THERMOELECTRIC_ENERGY_GENERATION, "Thermoelektrische Erzeugung");
        addTradeoff(ModuleProperties.THRUST, "Schub");
        addTradeoff(ModuleProperties.SWIM_BOOST_AMOUNT, "Schwimm-Boost");
        addTradeoff(ModuleProperties.VERTICALITY, "Vertikalität");
        addTradeoff(ModuleProperties.VOLTAGE, "Spannung");
        addTradeoff(ModuleProperties.WALKING_ASSISTANCE, "Geh-Assistent");
        addTradeoff(ModuleProperties.WALKING_ENERGY_CONSUMPTION, "Geh-Energieverbrauch");
        addTradeoff(ModuleProperties.WALKING_SPEED_MULTIPLIER, "Gehgeschwindigkeits-Multiplikator");
        addTradeoff(ModuleProperties.FLIGHT_VERTICALITY, "Y-Blickverhältnis");
    }

    @Override
    public void addBlocks() {
        add(NuminaBlocks.CHARGING_BASE_BLOCK.get(), "Ladestation");
    }

    @Override
    public void addToolTips() {
        add(NuminaConstants.TOOLTIP_BATTERY_ENERGY, "%s/%s FE");
        add(NuminaConstants.TOOLTIP_PRESS_SHIFT, "Halte SHIFT für weitere Informationen gedrückt.");
        add(NuminaConstants.TOOLTIP_CHANGE_MODES, "Modus wechseln: Halte die Zahl des Schnellzugriffsplatzes der Energiefaust gedrückt.");
        add(NuminaConstants.TOOLTIP_ENERGY, "Energie: ");
        add(NuminaConstants.TOOLTIP_NO_MODULES, "Keine Module installiert! Dieser Gegenstand ist nutzlos, bis du an einem Tüftlertisch Module hinzufügst.");
        add(NuminaConstants.TOOLTIP_INSTALLED_MODULES, "Installierte Module:");
        add(NuminaConstants.TOOLTIP_MODE, "Modus: ");
    }

    @Override
    public void addModules() {
        add(NuminaItems.BATTERY_1.get(), "Einfache Batterie");
        addItemDescriptions(NuminaItems.BATTERY_1.get(), "Integriere eine Batterie, damit der Gegenstand Energie speichern kann.");

        add(NuminaItems.BATTERY_2.get(), "Fortschrittliche Batterie");
        addItemDescriptions(NuminaItems.BATTERY_2.get(), "Integriere eine Batterie, damit der Gegenstand Energie speichern kann.");

        add(NuminaItems.BATTERY_3.get(), "Elite-Batterie");
        addItemDescriptions(NuminaItems.BATTERY_3.get(), "Integriere die fortschrittlichste Batterie, um eine enorme Energiemenge zu speichern.");

        add(NuminaItems.BATTERY_4.get(), "Ultimative Batterie");
        addItemDescriptions(NuminaItems.BATTERY_4.get(), "Experimenteller High-End-Energiespeicher, jetzt fast ohne Explosionsgefahr (glauben wir). Trotz böser Gerüchte basiert er nicht auf gestohlener Außerirdischen-Technologie.");
    }

    @Override
    public void addComponents() {
        add(NuminaItems.ARTIFICIAL_MUSCLE.get(), "Künstlicher Muskel");
        addItemDescriptions(NuminaItems.ARTIFICIAL_MUSCLE.get(), "Ein elektrischer, künstlicher Muskel mit geringerem Bewegungsspielraum als ein menschlicher Muskel, aber um Größenordnungen stärker.");
        add(NuminaItems.CARBON_MYOFIBER.get(), "Karbon-Myofaser");
        addItemDescriptions(NuminaItems.CARBON_MYOFIBER.get(), "Ein kleines Bündel aus Kohlenstofffasern, veredelt für die Verwendung in künstlichen Muskeln.");
        add(NuminaItems.CAPACITOR_1.get(), "Kondensator Mk1");
        addItemDescriptions(NuminaItems.CAPACITOR_1.get(), "Ein sehr einfacher Kondensator.");
        add(NuminaItems.CAPACITOR_2.get(), "Kondensator Mk2");
        addItemDescriptions(NuminaItems.CAPACITOR_2.get(), "Ein leicht verbesserter Kondensator.");
        add(NuminaItems.CAPACITOR_3.get(), "Kondensator Mk3");
        addItemDescriptions(NuminaItems.CAPACITOR_3.get(), "Ein deutlich verbesserter Kondensator.");
        add(NuminaItems.CAPACITOR_4.get(), "Kondensator Mk4");
        addItemDescriptions(NuminaItems.CAPACITOR_4.get(), "Ein drastisch verbesserter, extrem leistungsstarker Kondensator.");
        add(NuminaItems.COMPUTER_CHIP.get(), "Computerchip");
        addItemDescriptions(NuminaItems.COMPUTER_CHIP.get(), "Ein aufgerüsteter Steuerschaltkreis mit einer CPU, die zu komplexeren Berechnungen fähig ist.");
        add(NuminaItems.CONTROL_CIRCUIT_1.get(), "Primitiver Steuerschaltkreis");
        addItemDescriptions(NuminaItems.CONTROL_CIRCUIT_1.get(), "Bist du sicher, dass das Ding wirklich funktioniert? Soll das so qualmen?");
        add(NuminaItems.CONTROL_CIRCUIT_2.get(), "Prototyp-Steuerschaltkreis");
        addItemDescriptions(NuminaItems.CONTROL_CIRCUIT_2.get(), "Oh, sieh mal. Jetzt funktioniert es irgendwie.");
        add(NuminaItems.CONTROL_CIRCUIT_3.get(), "Prototyp-Steuerschaltkreis Mk2");
        addItemDescriptions(NuminaItems.CONTROL_CIRCUIT_3.get(), "Ein einfacher netzwerkfähiger Mikrocontroller zur Koordination einer einzelnen Komponente.");
        add(NuminaItems.CONTROL_CIRCUIT_4.get(), "Steuerschaltkreis");
        addItemDescriptions(NuminaItems.CONTROL_CIRCUIT_4.get(), "Ein hochentwickelter netzwerkfähiger Mikrocontroller.");
        add(NuminaItems.FIELD_EMITTER.get(), "Kraftfeld-Emitter");
        addItemDescriptions(NuminaItems.FIELD_EMITTER.get(), "Ein fortschrittliches Gerät, das elektromagnetische und gravitative Felder in einem Bereich direkt manipuliert.");
        add(NuminaItems.GLIDER_WING.get(), "Gleitflügel");
        addItemDescriptions(NuminaItems.GLIDER_WING.get(), "Ein leichter aerodynamischer Flügel mit einem Elektromagneten zum schnellen Aus- und Einfahren.");
        add(NuminaItems.ION_THRUSTER.get(), "Ionentriebwerk");
        addItemDescriptions(NuminaItems.ION_THRUSTER.get(), "Im Grunde ein Miniatur-Teilchenbeschleuniger. Beschleunigt Ionen nahezu auf Lichtgeschwindigkeit, um Schub zu erzeugen.");
        add(NuminaItems.LASER_EMITTER.get(), "Hologramm-Emitter");
        addItemDescriptions(NuminaItems.LASER_EMITTER.get(), "Ein mehrfarbiges Laser-Array, das das Aussehen von Objekten kostengünstig verändern kann.");
        add(NuminaItems.MAGNET.get(), "Magnet");
        addItemDescriptions(NuminaItems.MAGNET.get(), "Ein metallisches Gerät, das ein Magnetfeld erzeugt und Gegenstände zum Spieler zieht.");
        add(NuminaItems.MYOFIBER_GEL.get(), "Myofaser-Gel");
        addItemDescriptions(NuminaItems.MYOFIBER_GEL.get(), "Eine dicke, leitfähige Paste, ideal als Zwischenschicht für Myofasern in einem künstlichen Muskel.");
        add(NuminaItems.PLATING_IRON.get(), "Eisenplatte");
        addItemDescriptions(NuminaItems.PLATING_IRON.get(), "Strukturelle Herstellungskomponente aus Eisen, die für bestimmte Module verwendet wird.");
        add(NuminaItems.PLATING_DIAMOND.get(), "Diamantplatte");
        addItemDescriptions(NuminaItems.PLATING_DIAMOND.get(), "Strukturelle Herstellungskomponente aus Diamant, die für bestimmte Module verwendet wird.");
        add(NuminaItems.PLATING_NETHERITE.get(), "Netheritplatte");
        addItemDescriptions(NuminaItems.PLATING_NETHERITE.get(), "Strukturelle Herstellungskomponente aus Netherit, die für bestimmte Module verwendet wird.");
        add(NuminaItems.PARACHUTE.get(), "Fallschirm");
        addItemDescriptions(NuminaItems.PARACHUTE.get(), "Ein einfacher wiederverwendbarer Fallschirm, der in der Luft geöffnet und wieder eingeholt werden kann.");
        add(NuminaItems.RUBBER_HOSE.get(), "Isolierter Gummischlauch");
        addItemDescriptions(NuminaItems.RUBBER_HOSE.get(), "Ein stark isolierter Gummischlauch, der extremer Hitze oder Kälte standhält.");
        add(NuminaItems.SERVO.get(), "Servomotor");
        addItemDescriptions(NuminaItems.SERVO.get(), "Ein spezieller Motortyp, der ein pulsmoduliertes Signal für sehr präzise Bewegungen nutzt.");
        add(NuminaItems.SOLAR_PANEL.get(), "Solarmodul");
        addItemDescriptions(NuminaItems.SOLAR_PANEL.get(), "Ein lichtempfindliches Gerät, das Strom aus Sonnenlicht erzeugt.");
        add(NuminaItems.SOLENOID.get(), "Magnetspule");
        addItemDescriptions(NuminaItems.SOLENOID.get(), "Um einen ferromagnetischen Kern gewickelte Drähte erzeugen einen einfachen Elektromagneten.");
        add(NuminaItems.WIRING_COPPER.get(), "Kupferverkabelung");
        addItemDescriptions(NuminaItems.WIRING_COPPER.get(), "Eine spezielle Verkabelung mit hoher Spannungskapazität und Präzision, notwendig für die empfindliche Elektronik von Energierüstungen.");
        add(NuminaItems.WIRING_GOLD.get(), "Goldverkabelung");
        addItemDescriptions(NuminaItems.WIRING_GOLD.get(), "Eine ganz besondere Verkabelung mit hoher Spannungskapazität und Präzision, notwendig für die empfindliche Elektronik von Energierüstungen.");
    }
    @Override
    public void addItemUpgrades() {
        add(NuminaItems.TIER_2_SMITHING_UPGRADE_TEMPLATE.get(), "Schmiedeaufwertung Stufe 2");
        addItemDescriptions(NuminaItems.TIER_2_SMITHING_UPGRADE_TEMPLATE.get(), "Wird verwendet, um bestimmte Module und modulare Gegenstände von Stufe 1 auf Stufe 2 aufzuwerten.");
        add(NuminaItems.TIER_3_SMITHING_UPGRADE_TEMPLATE.get(), "Schmiedeaufwertung Stufe 3");
        addItemDescriptions(NuminaItems.TIER_3_SMITHING_UPGRADE_TEMPLATE.get(), "Wird verwendet, um bestimmte Module und modulare Gegenstände von Stufe 2 auf Stufe 3 aufzuwerten.");
        add(NuminaItems.TIER_4_SMITHING_UPGRADE_TEMPLATE.get(), "Schmiedeaufwertung Stufe 4");
        addItemDescriptions(NuminaItems.TIER_4_SMITHING_UPGRADE_TEMPLATE.get(), "Wird verwendet, um bestimmte Module und modulare Gegenstände von Stufe 3 auf Stufe 4 aufzuwerten.");
    }
    @Override
    public void addModuleCategories() {
        add(ModuleCategory.NONE.getTranslationKey(), "Keine");
        add(ModuleCategory.DEBUG.getTranslationKey(), "Debug-Module");
        add(ModuleCategory.ARMOR.getTranslationKey(), "Rüstungsmodule");
        add(ModuleCategory.ENERGY_STORAGE.getTranslationKey(), "Energiespeicher");
        add(ModuleCategory.ENERGY_GENERATION.getTranslationKey(), "Energieerzeugung");
        add(ModuleCategory.FLUID_STORAGE.getTranslationKey(), "Flüssigkeitsspeicher");
        add(ModuleCategory.TOOL.getTranslationKey(), "Werkzeug");
        add(ModuleCategory.AXE.getTranslationKey(), "Axt");
        add(ModuleCategory.HOE.getTranslationKey(), "Hacke");
        add(ModuleCategory.PICKAXE.getTranslationKey(), "Spitzhacke");
        add(ModuleCategory.SHOVEL.getTranslationKey(), "Schaufel");
        add(ModuleCategory.WEAPON.getTranslationKey(), "Waffe");
        add(ModuleCategory.MOVEMENT.getTranslationKey(), "Bewegung");
        add(ModuleCategory.COSMETIC.getTranslationKey(), "Kosmetik");
        add(ModuleCategory.VISION.getTranslationKey(), "Sicht");
        add(ModuleCategory.ENVIRONMENTAL.getTranslationKey(), "Umgebung");
        add(ModuleCategory.SPECIAL.getTranslationKey(), "Spezial");
        add(ModuleCategory.MINING_ENHANCEMENT.getTranslationKey(), "Abbau-Verbesserung");
        add(ModuleCategory.MINING_ENCHANTMENT.getTranslationKey(), "Abbau-Verzauberung");
    }
    @Override
    public void addConfig() {
        add(NuminaConstants.CONFIG_USE_FOV_FIX, "Sichtfeld-Korrektur verwenden");
        add(NuminaConstants.CONFIG_USE_FOV_NORMALIZE, "Sichtfeld normalisieren");
        add(NuminaConstants.CONFIG_FOV_FIX_DEAULT_STATE, "Standardstatus der Sichtfeld-Korrektur");
        add(NuminaConstants.CONFIG_USE_SOUNDS, "Sounds verwenden");
        add(NuminaConstants.CONFIG_DEBUGGING_INFO, "Debug-Informationen aktivieren");
    }
}
