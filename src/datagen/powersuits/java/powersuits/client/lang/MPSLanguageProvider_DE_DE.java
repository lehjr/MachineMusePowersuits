package powersuits.client.lang;

import lehjr.powersuits.common.constants.MPSConstants;
import lehjr.powersuits.common.registration.MPSBlocks;
import lehjr.powersuits.common.registration.MPSItems;
import net.minecraft.data.PackOutput;

public class MPSLanguageProvider_DE_DE extends AbstractLangageProviderMPS {
    public MPSLanguageProvider_DE_DE(PackOutput output) {
        super(output, MPSConstants.MOD_ID, "de_de");
    }

    @Override
    public void addItemGroup() {
        add(MPSConstants.CREATIVE_TAB_TRANSLATION_KEY, "Modular Powersuits");
    }

    @Override
    public void addModularItems() {
        add(MPSItems.POWER_ARMOR_HELMET_1.get(), "Energierüstungs-Helm 1");
        add(MPSItems.POWER_ARMOR_HELMET_2.get(), "Energierüstungs-Helm 2");
        add(MPSItems.POWER_ARMOR_HELMET_3.get(), "Energierüstungs-Helm 3");
        add(MPSItems.POWER_ARMOR_HELMET_4.get(), "Energierüstungs-Helm 4");

        add(MPSItems.POWER_ARMOR_CHESTPLATE_1.get(), "Energierüstungs-Brustplatte 1");
        add(MPSItems.POWER_ARMOR_CHESTPLATE_2.get(), "Energierüstungs-Brustplatte 2");
        add(MPSItems.POWER_ARMOR_CHESTPLATE_3.get(), "Energierüstungs-Brustplatte 3");
        add(MPSItems.POWER_ARMOR_CHESTPLATE_4.get(), "Energierüstungs-Brustplatte 4");

        add(MPSItems.POWER_ARMOR_LEGGINGS_1.get(), "Energierüstungs-Beinschutz 1");
        add(MPSItems.POWER_ARMOR_LEGGINGS_2.get(), "Energierüstungs-Beinschutz 2");
        add(MPSItems.POWER_ARMOR_LEGGINGS_3.get(), "Energierüstungs-Beinschutz 3");
        add(MPSItems.POWER_ARMOR_LEGGINGS_4.get(), "Energierüstungs-Beinschutz 4");

        add(MPSItems.POWER_ARMOR_BOOTS_1.get(), "Energierüstungs-Stiefel 1");
        add(MPSItems.POWER_ARMOR_BOOTS_2.get(), "Energierüstungs-Stiefel 2");
        add(MPSItems.POWER_ARMOR_BOOTS_3.get(), "Energierüstungs-Stiefel 3");
        add(MPSItems.POWER_ARMOR_BOOTS_4.get(), "Energierüstungs-Stiefel 4");

        add(MPSItems.POWER_FIST_1.get(), "Energiefaust 1");
        add(MPSItems.POWER_FIST_2.get(), "Energiefaust 2");
        add(MPSItems.POWER_FIST_3.get(), "Energiefaust 3");
        add(MPSItems.POWER_FIST_4.get(), "Energiefaust 4");
    }

    @Override
    public void addModules() {
        // Armor =======================================================================================
        add(MPSItems.IRON_PLATING_MODULE.get(), "Eisenpanzerung");
        addItemDescriptions(MPSItems.IRON_PLATING_MODULE.get(), "Eisenpanzerung ist schwer, bietet aber etwas mehr Schutz.");

        add(MPSItems.DIAMOND_PLATING_MODULE.get(), "Diamantpanzerung");
        addItemDescriptions(MPSItems.DIAMOND_PLATING_MODULE.get(), "Diamantpanzerung ist härter und teurer in der Herstellung, bietet aber besseren Schutz.");

        add(MPSItems.NETHERITE_PLATING_MODULE.get(), "Netheritpanzerung");
        addItemDescriptions(MPSItems.NETHERITE_PLATING_MODULE.get(), "Rüstungspanzerung aus Netherit.");

        add(MPSItems.ENERGY_SHIELD_MODULE.get(), "Energieschild");
        addItemDescriptions(MPSItems.ENERGY_SHIELD_MODULE.get(), "Energieschilde sind viel leichter als Panzerung, verbrauchen aber Energie.");

        // Cosmetic ====================================================================================
        add(MPSItems.TRANSPARENT_ARMOR_MODULE.get(), "Transparente Rüstung");
        addItemDescriptions(MPSItems.TRANSPARENT_ARMOR_MODULE.get(), "Macht den Gegenstand transparent, sodass du deinen Skin zeigen kannst, ohne Rüstungsschutz zu verlieren.");

        // Energy Generation ===========================================================================
        add(MPSItems.COMBUSTION_GENERATOR_MODULE.get(), "Kohlegenerator");
        addItemDescriptions(MPSItems.COMBUSTION_GENERATOR_MODULE.get(), "Erzeugt Energie aus festen Brennstoffen.");

        add(MPSItems.SOLAR_GENERATOR_MODULE_1.get(), "Solargenerator 1");
        addItemDescriptions(MPSItems.SOLAR_GENERATOR_MODULE_1.get(), "Lass die Sonne deine Abenteuer antreiben.");

        add(MPSItems.SOLAR_GENERATOR_MODULE_2.get(), "Solargenerator 2");
        addItemDescriptions(MPSItems.SOLAR_GENERATOR_MODULE_2.get(), "Lass die Sonne deine Abenteuer antreiben.");

        add(MPSItems.SOLAR_GENERATOR_MODULE_3.get(), "Solargenerator 3");
        addItemDescriptions(MPSItems.SOLAR_GENERATOR_MODULE_3.get(), "Lass die Sonne deine Abenteuer antreiben.");

        add(MPSItems.SOLAR_GENERATOR_MODULE_4.get(), "Solargenerator 4");
        addItemDescriptions(MPSItems.SOLAR_GENERATOR_MODULE_4.get(), "Lass die Sonne deine Abenteuer antreiben.");

        add(MPSItems.KINETIC_GENERATOR_MODULE.get(), "Kinetischer Generator");
        addItemDescriptions(MPSItems.KINETIC_GENERATOR_MODULE.get(), "Erzeugt Energie durch deine Bewegung.");

        add(MPSItems.THERMAL_GENERATOR_MODULE_1.get(), "Thermalgenerator 1");
        addItemDescriptions(MPSItems.THERMAL_GENERATOR_MODULE_1.get(), "Erzeugt Energie aus extremer Hitze.");

        add(MPSItems.THERMAL_GENERATOR_MODULE_2.get(), "Thermalgenerator 2");
        addItemDescriptions(MPSItems.THERMAL_GENERATOR_MODULE_2.get(), "Erzeugt Energie aus extremer Hitze.");

        add(MPSItems.THERMAL_GENERATOR_MODULE_3.get(), "Thermalgenerator 3");
        addItemDescriptions(MPSItems.THERMAL_GENERATOR_MODULE_3.get(), "Erzeugt Energie aus extremer Hitze.");

        add(MPSItems.THERMAL_GENERATOR_MODULE_4.get(), "Thermalgenerator 4");
        addItemDescriptions(MPSItems.THERMAL_GENERATOR_MODULE_4.get(), "Erzeugt Energie aus extremer Hitze.");

        // Environmental ===============================================================================
        add(MPSItems.AUTO_FEEDER_MODULE.get(), "Auto-Fütterer");
        addItemDescriptions(MPSItems.AUTO_FEEDER_MODULE.get(), "Immer wenn du hungrig bist, nimmt dieses Modul die Nahrung ganz unten links aus deinem Inventar, füttert dich damit und speichert den Rest für später.");

        add(MPSItems.COOLANT_TANK_MODULE_1.get(), "Kühlmitteltank 1");
        addItemDescriptions(MPSItems.COOLANT_TANK_MODULE_1.get(), "Steigert die Leistung von Thermalgeneratoren und sorgt für Notfallkühlung.");

        add(MPSItems.COOLANT_TANK_MODULE_2.get(), "Kühlmitteltank 2");
        addItemDescriptions(MPSItems.COOLANT_TANK_MODULE_2.get(), "Steigert die Leistung von Thermalgeneratoren und sorgt für Notfallkühlung.");

        add(MPSItems.COOLANT_TANK_MODULE_3.get(), "Kühlmitteltank 3");
        addItemDescriptions(MPSItems.COOLANT_TANK_MODULE_3.get(), "Steigert die Leistung von Thermalgeneratoren und sorgt für Notfallkühlung.");

        add(MPSItems.COOLANT_TANK_MODULE_4.get(), "Kühlmitteltank 4");
        addItemDescriptions(MPSItems.COOLANT_TANK_MODULE_4.get(), "Steigert die Leistung von Thermalgeneratoren und sorgt für Notfallkühlung.");

        add(MPSItems.MOB_REPULSOR_MODULE.get(), "Mob-Abstoßer");
        addItemDescriptions(MPSItems.MOB_REPULSOR_MODULE.get(), "Stößt Kreaturen von dir weg, wenn aktiviert, verbraucht aber ständig Energie. Wegen des hohen Energieverbrauchs wird dringend empfohlen, dieses Modul auf eine Taste zu legen.");

        add(MPSItems.WATER_ELECTROLYZER_MODULE.get(), "Wasserelektrolyseur");
        addItemDescriptions(MPSItems.WATER_ELECTROLYZER_MODULE.get(), "Wenn dir die Luft ausgeht, versetzt dieses Modul das Wasser um dich herum unter Strom und erzeugt eine kleine Luftblase zum Atmen.");

        // Mining Enchantments =========================================================================
        add(MPSItems.AQUA_AFFINITY_MODULE.get(), "Wasseraffinität");
        addItemDescriptions(MPSItems.AQUA_AFFINITY_MODULE.get(), "Verringert den Geschwindigkeitsabzug beim Benutzen deines Werkzeugs unter Wasser.");

        add(MPSItems.SILK_TOUCH_MODULE.get(), "Behutsamkeit-Verzauberung");
        addItemDescriptions(MPSItems.SILK_TOUCH_MODULE.get(), "Ein Modul, das die Verzauberung Behutsamkeit verleiht.");

        add(MPSItems.FORTUNE_MODULE.get(), "Glück-Verzauberung");
        addItemDescriptions(MPSItems.FORTUNE_MODULE.get(), "Ein Modul, das die Verzauberung Glück verleiht.");

        // Mining Enhancements =========================================================================
        add(MPSItems.VEIN_MINER_MODULE.get(), "Erzader-Abbauer");
        addItemDescriptions(MPSItems.VEIN_MINER_MODULE.get(), "Ein Modul zum Abbauen ganzer Erzadern.");

        add(MPSItems.TUNNEL_BORE_MODULE.get(), "Tunnelbohrer");
        addItemDescriptions(MPSItems.TUNNEL_BORE_MODULE.get(), "Ein Modul, mit dem das Spitzhacken-Modul einen Bereich von 5x5 Blöcken gleichzeitig abbauen kann.");

        add(MPSItems.SELECTIVE_MINER_MODULE.get(), "Selektiver Abbauer");
        addItemDescriptions(MPSItems.SELECTIVE_MINER_MODULE.get(), "Baut Blöcke ähnlich wie der Erzader-Abbauer ab, aber gezielt. Schleichen und klicken, um den Blocktyp auszuwählen.");

        // Movement ====================================================================================
        add(MPSItems.BLINK_DRIVE_MODULE.get(), "Blink-Antrieb");
        addItemDescriptions(MPSItems.BLINK_DRIVE_MODULE.get(), "Gelange von Punkt A nach Punkt C über Punkt B, wobei Punkt B eine Falte in Raum und Zeit ist.");

        add(MPSItems.CLIMB_ASSIST_MODULE.get(), "Steighilfe");
        addItemDescriptions(MPSItems.CLIMB_ASSIST_MODULE.get(), "Ein Paar spezialisierter Servomotoren ermöglicht es dir, mühelos 1 Meter hohe Absätze hochzusteigen.");

        add(MPSItems.DIMENSIONAL_RIFT_MODULE.get(), "Dimensionsriss-Generator");
        addItemDescriptions(MPSItems.DIMENSIONAL_RIFT_MODULE.get(), "Erzeugt einen Riss im Raum-Zeit-Kontinuum, der den Spieler zu den entsprechenden Koordinaten im Nether oder in der Oberwelt teleportiert.");

        add(MPSItems.FLIGHT_CONTROL_MODULE.get(), "Flugsteuerung");
        addItemDescriptions(MPSItems.FLIGHT_CONTROL_MODULE.get(), "Ein integrierter Steuerschaltkreis, der dir beim Fliegen hilft. Drücke Z, um zu sinken.");

        add(MPSItems.GLIDER_MODULE.get(), "Gleiter");
        addItemDescriptions(MPSItems.GLIDER_MODULE.get(), "Bringe Flügel an, um Fallgeschwindigkeit in Vorwärtsschub umzuwandeln. Drücke im Fall Schleichen + Vorwärts zum Aktivieren.");

        add(MPSItems.JET_BOOTS_MODULE.get(), "Jet-Stiefel");
        addItemDescriptions(MPSItems.JET_BOOTS_MODULE.get(), "Jet-Stiefel sind nicht so stark wie ein Jetpack, sollten aber mindestens stark genug sein, um der Schwerkraft entgegenzuwirken.");
        add(MPSItems.JETPACK_MODULE.get(), "Jetpack");
        addItemDescriptions(MPSItems.JETPACK_MODULE.get(), "Ein Jetpack sollte es dir ermöglichen, endlos zu springen – oder zumindest bis dir die Energie ausgeht.");
        add(MPSItems.JUMP_ASSIST_MODULE.get(), "Sprungassistent");
        addItemDescriptions(MPSItems.JUMP_ASSIST_MODULE.get(), "Ein weiterer Satz Servomotoren, damit du höher springen kannst.");
        add(MPSItems.PARACHUTE_MODULE.get(), "Fallschirm");
        addItemDescriptions(MPSItems.PARACHUTE_MODULE.get(), "Füge einen Fallschirm hinzu, um deinen Sinkflug zu verlangsamen. Aktiviere ihn in der Luft durch Schleichen (standardmäßig Shift).");
        add(MPSItems.SHOCK_ABSORBER_MODULE.get(), "Stoßdämpfer");
        addItemDescriptions(MPSItems.SHOCK_ABSORBER_MODULE.get(), "Mit einigen Servos, Federn und Polsterung solltest du einen Teil des Fallschadens abfangen können.");
        add(MPSItems.SPRINT_ASSIST_MODULE.get(), "Sprint-Assistent");
        addItemDescriptions(MPSItems.SPRINT_ASSIST_MODULE.get(), "Ein Satz Servomotoren, der dir hilft, schneller zu sprinten (zweimal Vorwärts drücken) und zu gehen.");
        add(MPSItems.SWIM_ASSIST_MODULE.get(), "Schwimm-Boost");
        addItemDescriptions(MPSItems.SWIM_ASSIST_MODULE.get(), "Durch den Umbau eines Ionentriebwerks für den Unterwassereinsatz kannst du unter Wasser zusätzlichen Vorwärts- (oder Rückwärts-)Schub erzeugen.");
        // Special =====================================================================================
        add(MPSItems.ACTIVE_CAMOUFLAGE_MODULE.get(), "Aktive Tarnung");
        addItemDescriptions(MPSItems.ACTIVE_CAMOUFLAGE_MODULE.get(), "Projiziert ein Hologramm deiner Umgebung, um dich nahezu unsichtbar zu machen.");
        add(MPSItems.MAGNET_MODULE.get(), "Magnet");
        addItemDescriptions(MPSItems.MAGNET_MODULE.get(), "Erzeugt ein Magnetfeld, das stark genug ist, um Gegenstände zum Spieler zu ziehen. WARNUNG: Dieses Modul verbraucht kontinuierlich Energie. Schalte es aus, wenn es nicht benötigt wird.");
        add(MPSItems.PIGLIN_PACIFICATION_MODULE.get(), "Piglin-Befriedungsmodul");
        addItemDescriptions(MPSItems.PIGLIN_PACIFICATION_MODULE.get(), "Ein einfaches Modul, das Piglins neutral stimmt, als würdest du Goldrüstung tragen.");
        // Vision ======================================================================================
        add(MPSItems.BINOCULARS_MODULE.get(), "Fernglas");
        addItemDescriptions(MPSItems.BINOCULARS_MODULE.get(), "Bei all den Problemen, die OptiFine in letzter Zeit geplagt haben, hast du beschlossen, diese Zoom-Funktion selbst in die Hand zu nehmen.");
        add(MPSItems.NIGHTVISION_MODULE.get(), "Nachtsicht");
        addItemDescriptions(MPSItems.NIGHTVISION_MODULE.get(), "Eine Brille mit erweiterter Sicht, die dir hilft, nachts und unter Wasser zu sehen.");
        // Tools =======================================================================================
        add(MPSItems.STONE_AXE_MODULE.get(), "Steinaxt-Modul");
        addItemDescriptions(MPSItems.STONE_AXE_MODULE.get(), "Primitiv, aber erfüllt seinen Zweck.");
        add(MPSItems.IRON_AXE_MODULE.get(), "Eisenaxt-Modul");
        addItemDescriptions(MPSItems.IRON_AXE_MODULE.get(), "Eine Verbesserung gegenüber Stein.");
        add(MPSItems.DIAMOND_AXE_MODULE.get(), "Diamantaxt-Modul");
        addItemDescriptions(MPSItems.DIAMOND_AXE_MODULE.get(), "Eine Verbesserung gegenüber Eisen.");
        add(MPSItems.NETHERITE_AXE_MODULE.get(), "Netheritaxt-Modul");
        addItemDescriptions(MPSItems.NETHERITE_AXE_MODULE.get(), "Besser geht es nicht.");
        add(MPSItems.FLINT_AND_STEEL_MODULE.get(), "Feuerzeug");
        addItemDescriptions(MPSItems.FLINT_AND_STEEL_MODULE.get(), "Ein tragbarer Zünder, der mithilfe von Energie Feuer erzeugt.");
        add(MPSItems.STONE_ROTOTILLER_MODULE.get(), "Steinhacken-Modul");
        addItemDescriptions(MPSItems.STONE_ROTOTILLER_MODULE.get(), "Ein automatisierter Bodenbearbeitungs-Aufsatz, um große Landflächen auf einmal zu pflügen.");
        add(MPSItems.IRON_ROTOTILLER_MODULE.get(), "Eisenhacken-Modul");
        addItemDescriptions(MPSItems.IRON_ROTOTILLER_MODULE.get(), "Ein automatisierter Bodenbearbeitungs-Aufsatz, um große Landflächen auf einmal zu pflügen.");
        add(MPSItems.DIAMOND_ROTOTILLER_MODULE.get(), "Diamanthacken-Modul");
        addItemDescriptions(MPSItems.DIAMOND_ROTOTILLER_MODULE.get(), "Ein automatisierter Bodenbearbeitungs-Aufsatz, um große Landflächen auf einmal zu pflügen.");
        add(MPSItems.NETHERITE_ROTOTILLER_MODULE.get(), "Netherithacken-Modul");
        addItemDescriptions(MPSItems.NETHERITE_ROTOTILLER_MODULE.get(), "Ein automatisierter Bodenbearbeitungs-Aufsatz, um große Landflächen auf einmal zu pflügen.");
        add(MPSItems.LEAF_BLOWER_MODULE.get(), "Laubbläser");
        addItemDescriptions(MPSItems.LEAF_BLOWER_MODULE.get(), "Erzeugt einen Luftstrom, um Pflanzen aus dem Boden und Blätter von Bäumen zu blasen.");
        add(MPSItems.LUX_CAPACITOR_MODULE.get(), "Lux-Kondensator");
        addItemDescriptions(MPSItems.LUX_CAPACITOR_MODULE.get(), "Feuere eine nahezu unbegrenzte Anzahl attraktiver Lichtquellen an die Wand.");
        add(MPSItems.STONE_PICKAXE_MODULE.get(), "Steinspitzhacken-Modul");
        addItemDescriptions(MPSItems.STONE_PICKAXE_MODULE.get(), "Das einfachste Abbaumodul, das du herstellen kannst.");
        add(MPSItems.IRON_PICKAXE_MODULE.get(), "Eisenspitzhacken-Modul");
        addItemDescriptions(MPSItems.IRON_PICKAXE_MODULE.get(), "Etwas fortschrittlicheres Abbaumodul.");
        add(MPSItems.DIAMOND_PICKAXE_MODULE.get(), "Diamantspitzhacken-Modul");
        addItemDescriptions(MPSItems.DIAMOND_PICKAXE_MODULE.get(), "Sehr fortschrittliches Abbaumodul.");
        add(MPSItems.NETHERITE_PICKAXE_MODULE.get(), "Netheritspitzhacken-Modul");
        addItemDescriptions(MPSItems.NETHERITE_PICKAXE_MODULE.get(), "Spitzenklasse-Abbaumodul.");
        add(MPSItems.SHEARS_MODULE.get(), "Schere");
        addItemDescriptions(MPSItems.SHEARS_MODULE.get(), "Schneidet mühelos durch Blätter, Wolle und Creeper gleichermaßen.");
        add(MPSItems.STONE_SHOVEL_MODULE.get(), "Steinschaufel-Modul");
        addItemDescriptions(MPSItems.STONE_SHOVEL_MODULE.get(), "Schaufeln eignen sich gut für weiche Materialien wie Erde und Sand.");
        add(MPSItems.IRON_SHOVEL_MODULE.get(), "Eisenschaufel-Modul");
        addItemDescriptions(MPSItems.IRON_SHOVEL_MODULE.get(), "Schaufeln eignen sich gut für weiche Materialien wie Erde und Sand.");
        add(MPSItems.DIAMOND_SHOVEL_MODULE.get(), "Diamantschaufel-Modul");
        addItemDescriptions(MPSItems.DIAMOND_SHOVEL_MODULE.get(), "Schaufeln eignen sich gut für weiche Materialien wie Erde und Sand.");
        add(MPSItems.NETHERITE_SHOVEL_MODULE.get(), "Netheritschaufel-Modul");
        addItemDescriptions(MPSItems.NETHERITE_SHOVEL_MODULE.get(), "Schaufeln eignen sich gut für weiche Materialien wie Erde und Sand.");
        // Weapons =====================================================================================
        add(MPSItems.BLADE_LAUNCHER_MODULE.get(), "Klingenwerfer");
        addItemDescriptions(MPSItems.BLADE_LAUNCHER_MODULE.get(), "Feuert eine rotierende Klinge des Todes (oder zum Scheren) ab.");
        add(MPSItems.LIGHTNING_SUMMONER_MODULE.get(), "Blitzbeschwörer");
        addItemDescriptions(MPSItems.LIGHTNING_SUMMONER_MODULE.get(), "Ermöglicht es dir, gegen hohe Energiekosten Blitze zu beschwören.");
        add(MPSItems.MELEE_ASSIST_MODULE.get(), "Nahkampf-Assistent");
        addItemDescriptions(MPSItems.MELEE_ASSIST_MODULE.get(), "Ein viel einfacheres Addon, das die Schläge deines Energiewerkzeugs härter macht.");
        add(MPSItems.PLASMA_CANNON_MODULE.get(), "Plasmakanone");
        addItemDescriptions(MPSItems.PLASMA_CANNON_MODULE.get(), "Nutzt Lichtbögen in einem Eindämmungsfeld, um Luft zu Plasma zu überhitzen und auf Gegner abzufeuern.");
        add(MPSItems.RAILGUN_MODULE.get(), "Railgun");
        addItemDescriptions(MPSItems.RAILGUN_MODULE.get(), "Eine Vorrichtung, die ein Projektil mithilfe magnetischer Kraft auf Überschallgeschwindigkeit beschleunigt. Starker Rückstoß.");
        add(MPSItems.SONIC_WEAPON_MODULE.get(), "Schallwaffe");
        addItemDescriptions(MPSItems.SONIC_WEAPON_MODULE.get(), "Die Kraft eines Tempelwächters in deiner Hand.");
    }
    @Override
    public void addBlocks() {
        add(MPSBlocks.LUX_CAPACITOR_BLOCK.get(), "Lux-Kondensator");
        add(MPSBlocks.TINKER_TABLE_BLOCK.get(), "Energierüstungs-Tüftlertisch");
    }
    @Override
    public void addGui() {
        add(MPSConstants.GUI_ARMOR, "Rüstung");
        add(MPSConstants.GUI_COLOR_PREFIX, "Farbe:");
        add(MPSConstants.GUI_COMPATIBLE_MODULES, "Kompatible Module");
        add(MPSConstants.GUI_ENERGY_STORAGE, "Energiespeicher");
        add(MPSConstants.GUI_EQUIPPED_TOTALS, "Ausgerüstete Gesamtwerte");
        add(MPSConstants.GUI_INSTALL, "Installieren");
        add(MPSConstants.GUI_INSTALL_DESC, "Installiert das Modul im ausgewählten Gegenstand");
        add("gui." + MPSConstants.MOD_ID + ".installed.modules", "Installierte Module");
        add("gui." + MPSConstants.MOD_ID + ".line1", "Keine Modular-Powersuit-Gegenstände \n im Inventar gefunden. Stelle welche her!");
        add("gui." + MPSConstants.MOD_ID + ".showOnHud", "Im HUD anzeigen:");
        add(MPSConstants.GUI_INSTALL_SALVAGE, "Installieren/Bergen");
        add("gui." + MPSConstants.MOD_ID + ".tab.keybinds", "Tastenbelegung");
        add("gui." + MPSConstants.MOD_ID + ".tab.module.tweak", "Modul-Feineinstellung");
        add("gui." + MPSConstants.MOD_ID + ".tab.visual", "Aussehen");
        add("gui." + MPSConstants.MOD_ID + ".tinker", "Tüfteln");
        add("gui." + MPSConstants.MOD_ID + ".modularitem.inventory", "Inventar des modularen Gegenstands");
    }
    @Override
    public void addKeybinds() {
        add("key.categories.powersuits.general", "Modular Powersuits Allgemein");
        addKeybinding("goDownKey", "Sinken");
        addKeybinding("cycleToolBackward", "Werkzeug rückwärts wechseln (MPS)");
        addKeybinding("cycleToolForward", "Werkzeug vorwärts wechseln (MPS)");
        addKeybinding("toggleModule", "%s umschalten");
        addKeybinding("openKeybindGUI", "Tastenbelegungs-GUI öffnen");
        addKeybinding("openCosmeticGUI", "Kosmetik-GUI öffnen");
        addKeybinding("openModuleTweakGUI", "Modul-Feineinstellungs-GUI öffnen");
        addKeybinding("openInstallSalvageGUI", "Installations-/Bergungs-GUI öffnen");
    }
    void addKeybinding(String name, String description) {
        add("keybinding." + MPSConstants.MOD_ID + "." + name, description);
    }
    @Override
    public void addModels() {
        add("javaModel.head.Head.partName", "Kopf");
        add("javaModel.chest.Body.partName", "Körper");
        add("javaModel.chest.partName.partName", "Brust");
        add("javaModel.chest.LeftArm.partName", "Linker Arm");
        add("javaModel.chest.RightArm.partName", "Rechter Arm");
        add("javaModel.legs.partName", "Beine");
        add("javaModel.legs.LeftLeg.partName", "Linkes Bein");
        add("javaModel.legs.RightLeg.partName", "Rechtes Bein");
        add("javaModel.feet.partName", "Füße");
        add("javaModel.feet.LeftFoot.partName", "Linker Fuß");
        add("javaModel.feet.RightFoot.partName", "Rechter Fuß");
        add("javaModel.citizenjoe_armorskin.specName", "Citizen-Joe-Rüstungsskin");
        add("javaModel.default_armorskin.specName", "Standard-Rüstungsskin");
        add("javaModel.powerfist.specName", "Energiefaust");
        addPowerfistPart("mainarm", "Hauptarm");
        addPowerfistPart("armorright", "Panzerung Rechts");
        addPowerfistPart("armorleft", "Panzerung Links");
        addPowerfistPart("wristtopright", "Handgelenk Oben Rechts");
        addPowerfistPart("wristtopleft", "Handgelenk Oben Links");
        addPowerfistPart("wristbottomright", "Handgelenk Unten Rechts");
        addPowerfistPart("wristbottomleft", "Handgelenk Unten Links");
        addPowerfistPart("fingerguard", "Fingerschutz");
        addPowerfistPart("crystalholder", "Kristallhalter");
        addPowerfistPart("crystal", "Kristall");
        addPowerfistPart("supportright1", "Stütze Rechts 1");
        addPowerfistPart("supportright2", "Stütze Rechts 2");
        addPowerfistPart("supportright3", "Stütze Rechts 3");
        addPowerfistPart("supportright4", "Stütze Rechts 4");
        addPowerfistPart("supportright5", "Stütze Rechts 5");
        addPowerfistPart("supportbaseright", "Stützbasis Rechts");
        addPowerfistPart("supportrightfront", "Stütze Rechts Vorne");
        addPowerfistPart("supportbaseleft", "Stützbasis Links");
        addPowerfistPart("supportleftfront", "Stütze Links Vorne");
        addPowerfistPart("supportleft1", "Stütze Links 1");
        addPowerfistPart("supportleft2", "Stütze Links 2");
        addPowerfistPart("supportleft3", "Stütze Links 3");
        addPowerfistPart("supportleft4", "Stütze Links 4");
        addPowerfistPart("supportleft5", "Stütze Links 5");
        addPowerfistPart("palm", "Handfläche");
        addPowerfistPart("palm.index1", "Zeigefinger 1");
        addPowerfistPart("palm.index1.index2", "Zeigefinger 2");
        addPowerfistPart("palm.middlefinger1", "Mittelfinger 1");
        addPowerfistPart("palm.middlefinger1.middlefinger2", "Mittelfinger 2");
        addPowerfistPart("palm.ringfinger1", "Ringfinger 1");
        addPowerfistPart("palm.ringfinger1.ringfinger2", "Ringfinger 2");
        addPowerfistPart("palm.pinky1", "Kleiner Finger 1");
        addPowerfistPart("palm.pinky1.pinky2", "Kleiner Finger 2");
        addPowerfistPart("palm.thumb1", "Daumen 1");
        addPowerfistPart("palm.thumb1.thumb2", "Daumen 2");
        add("model.mps_helm.modelName", "MPS-Helm");
        add("model.mps_helm.helm_main.partName", "Helm");
        add("model.mps_helm.helm_tubes.partName", "Schläuche");
        add("model.mps_helm.helm_tube_entry1.partName", "Linker Schlaucheingang");
        add("model.mps_helm.helm_tube_entry2.partName", "Rechter Schlaucheingang");
        add("model.mps_helm.visor.partName", "Visier");
        add("model.mps_chest.modelName", "MPS-Brustplatte");
        add("model.mps_chest.chest_main.partName", "Brustpanzerung");
        add("model.mps_chest.chest_padding.partName", "Brustpolsterung");
        add("model.mps_chest.crystal_belt.partName", "Gürtelkristall");
        add("model.mps_chest.backpack.partName", "Rucksack");
        add("model.mps_chest.belt.partName", "Gürtel");
        add("model.mps_chest.polySurface36.partName", "Zubehör");
        add("model.mps_arms.modelName", "MPS-Arme");
        add("model.mps_arms.arms2.partName", "Linker Arm");
        add("model.mps_arms.arms3.partName", "Rechter Arm");
        add("model.mps_arms.crystal_shoulder_1.partName", "Linker Schulterkristall");
        add("model.mps_arms.crystal_shoulder_2.partName", "Rechter Schulterkristall");
        add("model.jetpack.modelName", "MPS-Jetpack");
        add("model.jetpack.default.partName", "Hauptteil");
        add("model.jetpack.jetpack5.partName", "Sekundärteil");
        add("model.jetpack.jetpack_glow.partName", "Lichter");
        add("model.mps_pantaloons.modelName", "MPS-Beinschutz");
        add("model.mps_pantaloons.leg1.partName", "Rechtes Bein");
        add("model.mps_pantaloons.leg2.partName", "Linkes Bein");
        add("model.mps_boots.modelName", "MPS-Stiefel");
        add("model.mps_boots.boots1.partName", "Rechter Stiefel");
        add("model.mps_boots.boots2.partName", "Linker Stiefel");
        add("model.armor2.modelName", "Rüstung 2");
        addModel2Part("helmetmain", "Helm");
        addModel2Part("helmetglow1", "Helmschläuche und Visier");
        addModel2Part("chestmain", "Vorderer Brustschutz");
        addModel2Part("chestgray", "Brustbasis");
        addModel2Part("chestback1", "Hinterer Brustschutz");
        addModel2Part("chestglowback", "Wirbelsäulen-Energiekristalle");
        addModel2Part("chestglowfront", "Vorderer Energiekristall");
        addModel2Part("armmain", "Arm- und Schulterschutz");
        addModel2Part("armmain1", "Arm- und Schulterschutz");
        addModel2Part("bootglow", "Linkes Stiefelleuchten");
        addModel2Part("bootglow1", "Rechtes Stiefelleuchten");
        addModel2Part("bootmain", "Linker Stiefel");
        addModel2Part("bootmain1", "Rechter Stiefel");
        addModel2Part("armglow", "Schulterlicht");
        addModel2Part("armglow1", "Schulterlicht");
        addModel2Part("armgray", "Armbasis");
        addModel2Part("armgray1", "Armbasis");
        addModel2Part("leggray", "Linke Beinbasis");
        addModel2Part("leggray1", "Rechte Beinbasis");
        addModel2Part("legbit", "Linker Beinschutz");
        addModel2Part("legbit1", "Rechter Beinschutz");
        addModel2Part("legglow", "Linkes Beinlicht");
        addModel2Part("legglow1", "Rechtes Beinlicht");
    }
}
