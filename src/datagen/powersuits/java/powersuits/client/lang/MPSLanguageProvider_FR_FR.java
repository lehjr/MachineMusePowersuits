package powersuits.client.lang;

import lehjr.powersuits.common.constants.MPSConstants;
import lehjr.powersuits.common.registration.MPSBlocks;
import lehjr.powersuits.common.registration.MPSItems;
import net.minecraft.data.PackOutput;

public class MPSLanguageProvider_FR_FR extends AbstractLangageProviderMPS {
    public MPSLanguageProvider_FR_FR(PackOutput output) {
        super(output, MPSConstants.MOD_ID, "fr_fr");
    }

    @Override
    public void addItemGroup() {
        add(MPSConstants.CREATIVE_TAB_TRANSLATION_KEY, "Modular Powersuits");
    }

    @Override
    public void addModularItems() {
        add(MPSItems.POWER_ARMOR_HELMET_1.get(), "Casque d'armure énergétique 1");
        add(MPSItems.POWER_ARMOR_HELMET_2.get(), "Casque d'armure énergétique 2");
        add(MPSItems.POWER_ARMOR_HELMET_3.get(), "Casque d'armure énergétique 3");
        add(MPSItems.POWER_ARMOR_HELMET_4.get(), "Casque d'armure énergétique 4");

        add(MPSItems.POWER_ARMOR_CHESTPLATE_1.get(), "Plastron d'armure énergétique 1");
        add(MPSItems.POWER_ARMOR_CHESTPLATE_2.get(), "Plastron d'armure énergétique 2");
        add(MPSItems.POWER_ARMOR_CHESTPLATE_3.get(), "Plastron d'armure énergétique 3");
        add(MPSItems.POWER_ARMOR_CHESTPLATE_4.get(), "Plastron d'armure énergétique 4");

        add(MPSItems.POWER_ARMOR_LEGGINGS_1.get(), "Jambières d'armure énergétique 1");
        add(MPSItems.POWER_ARMOR_LEGGINGS_2.get(), "Jambières d'armure énergétique 2");
        add(MPSItems.POWER_ARMOR_LEGGINGS_3.get(), "Jambières d'armure énergétique 3");
        add(MPSItems.POWER_ARMOR_LEGGINGS_4.get(), "Jambières d'armure énergétique 4");

        add(MPSItems.POWER_ARMOR_BOOTS_1.get(), "Bottes d'armure énergétique 1");
        add(MPSItems.POWER_ARMOR_BOOTS_2.get(), "Bottes d'armure énergétique 2");
        add(MPSItems.POWER_ARMOR_BOOTS_3.get(), "Bottes d'armure énergétique 3");
        add(MPSItems.POWER_ARMOR_BOOTS_4.get(), "Bottes d'armure énergétique 4");

        add(MPSItems.POWER_FIST_1.get(), "Gantelet énergétique 1");
        add(MPSItems.POWER_FIST_2.get(), "Gantelet énergétique 2");
        add(MPSItems.POWER_FIST_3.get(), "Gantelet énergétique 3");
        add(MPSItems.POWER_FIST_4.get(), "Gantelet énergétique 4");
    }

    @Override
    public void addModules() {
        // Armor =======================================================================================
        add(MPSItems.IRON_PLATING_MODULE.get(), "Blindage en fer");
        addItemDescriptions(MPSItems.IRON_PLATING_MODULE.get(), "Le blindage en fer est lourd mais offre un peu plus de protection.");

        add(MPSItems.DIAMOND_PLATING_MODULE.get(), "Blindage en diamant");
        addItemDescriptions(MPSItems.DIAMOND_PLATING_MODULE.get(), "Le blindage en diamant est plus dur et plus coûteux à fabriquer, mais offre une meilleure protection.");

        add(MPSItems.NETHERITE_PLATING_MODULE.get(), "Blindage en Netherite");
        addItemDescriptions(MPSItems.NETHERITE_PLATING_MODULE.get(), "Blindage d'armure fabriqué en Netherite.");

        add(MPSItems.ENERGY_SHIELD_MODULE.get(), "Bouclier énergétique");
        addItemDescriptions(MPSItems.ENERGY_SHIELD_MODULE.get(), "Les boucliers énergétiques sont beaucoup plus légers que le blindage, mais consomment de l'énergie.");

        // Cosmetic ====================================================================================
        add(MPSItems.TRANSPARENT_ARMOR_MODULE.get(), "Armure transparente");
        addItemDescriptions(MPSItems.TRANSPARENT_ARMOR_MODULE.get(), "Rend l'objet transparent afin que vous puissiez montrer votre apparence sans perdre d'armure.");

        // Energy Generation ===========================================================================
        add(MPSItems.COMBUSTION_GENERATOR_MODULE.get(), "Générateur à charbon");
        addItemDescriptions(MPSItems.COMBUSTION_GENERATOR_MODULE.get(), "Produit de l'énergie à partir de combustibles solides.");

        add(MPSItems.SOLAR_GENERATOR_MODULE_1.get(), "Générateur solaire 1");
        addItemDescriptions(MPSItems.SOLAR_GENERATOR_MODULE_1.get(), "Laissez le soleil alimenter vos aventures.");

        add(MPSItems.SOLAR_GENERATOR_MODULE_2.get(), "Générateur solaire 2");
        addItemDescriptions(MPSItems.SOLAR_GENERATOR_MODULE_2.get(), "Laissez le soleil alimenter vos aventures.");

        add(MPSItems.SOLAR_GENERATOR_MODULE_3.get(), "Générateur solaire 3");
        addItemDescriptions(MPSItems.SOLAR_GENERATOR_MODULE_3.get(), "Laissez le soleil alimenter vos aventures.");

        add(MPSItems.SOLAR_GENERATOR_MODULE_4.get(), "Générateur solaire 4");
        addItemDescriptions(MPSItems.SOLAR_GENERATOR_MODULE_4.get(), "Laissez le soleil alimenter vos aventures.");

        add(MPSItems.KINETIC_GENERATOR_MODULE.get(), "Générateur cinétique");
        addItemDescriptions(MPSItems.KINETIC_GENERATOR_MODULE.get(), "Produit de l'énergie grâce à vos mouvements.");

        add(MPSItems.THERMAL_GENERATOR_MODULE_1.get(), "Générateur thermique 1");
        addItemDescriptions(MPSItems.THERMAL_GENERATOR_MODULE_1.get(), "Produit de l'énergie à partir de chaleurs extrêmes.");

        add(MPSItems.THERMAL_GENERATOR_MODULE_2.get(), "Générateur thermique 2");
        addItemDescriptions(MPSItems.THERMAL_GENERATOR_MODULE_2.get(), "Produit de l'énergie à partir de chaleurs extrêmes.");

        add(MPSItems.THERMAL_GENERATOR_MODULE_3.get(), "Générateur thermique 3");
        addItemDescriptions(MPSItems.THERMAL_GENERATOR_MODULE_3.get(), "Produit de l'énergie à partir de chaleurs extrêmes.");

        add(MPSItems.THERMAL_GENERATOR_MODULE_4.get(), "Générateur thermique 4");
        addItemDescriptions(MPSItems.THERMAL_GENERATOR_MODULE_4.get(), "Produit de l'énergie à partir de chaleurs extrêmes.");

        // Environmental ===============================================================================
        add(MPSItems.AUTO_FEEDER_MODULE.get(), "Auto-alimentateur");
        addItemDescriptions(MPSItems.AUTO_FEEDER_MODULE.get(), "Dès que vous avez faim, ce module prend la nourriture la plus en bas à gauche de votre inventaire pour vous nourrir et stocke le reste pour plus tard.");

        add(MPSItems.COOLANT_TANK_MODULE_1.get(), "Réservoir de liquide de refroidissement 1");
        addItemDescriptions(MPSItems.COOLANT_TANK_MODULE_1.get(), "Augmente le rendement des générateurs thermiques et fournit un refroidissement d'urgence.");

        add(MPSItems.COOLANT_TANK_MODULE_2.get(), "Réservoir de liquide de refroidissement 2");
        addItemDescriptions(MPSItems.COOLANT_TANK_MODULE_2.get(), "Augmente le rendement des générateurs thermiques et fournit un refroidissement d'urgence.");

        add(MPSItems.COOLANT_TANK_MODULE_3.get(), "Réservoir de liquide de refroidissement 3");
        addItemDescriptions(MPSItems.COOLANT_TANK_MODULE_3.get(), "Augmente le rendement des générateurs thermiques et fournit un refroidissement d'urgence.");

        add(MPSItems.COOLANT_TANK_MODULE_4.get(), "Réservoir de liquide de refroidissement 4");
        addItemDescriptions(MPSItems.COOLANT_TANK_MODULE_4.get(), "Augmente le rendement des générateurs thermiques et fournit un refroidissement d'urgence.");

        add(MPSItems.MOB_REPULSOR_MODULE.get(), "Répulseur de créatures");
        addItemDescriptions(MPSItems.MOB_REPULSOR_MODULE.get(), "Repousse les créatures lorsqu'il est activé, mais consomme constamment de l'énergie. Il est fortement recommandé d'attribuer une touche à ce module en raison de sa forte consommation.");

        add(MPSItems.WATER_ELECTROLYZER_MODULE.get(), "Électrolyseur d'eau");
        addItemDescriptions(MPSItems.WATER_ELECTROLYZER_MODULE.get(), "Lorsque vous manquez d'air, ce module électrise l'eau autour de vous pour créer une petite bulle d'oxygène.");

        // Mining Enchantments =========================================================================
        add(MPSItems.AQUA_AFFINITY_MODULE.get(), "Affinité aquatique");
        addItemDescriptions(MPSItems.AQUA_AFFINITY_MODULE.get(), "Réduit la pénalité de vitesse lors de l'utilisation de votre outil sous l'eau.");

        add(MPSItems.SILK_TOUCH_MODULE.get(), "Enchantement Toucher de soie");
        addItemDescriptions(MPSItems.SILK_TOUCH_MODULE.get(), "Un module qui confère l'enchantement Toucher de soie.");

        add(MPSItems.FORTUNE_MODULE.get(), "Enchantement Fortune");
        addItemDescriptions(MPSItems.FORTUNE_MODULE.get(), "Un module qui confère l'enchantement Fortune.");

        // Mining Enhancements =========================================================================
        add(MPSItems.VEIN_MINER_MODULE.get(), "Mineur de filons");
        addItemDescriptions(MPSItems.VEIN_MINER_MODULE.get(), "Un module permettant de miner des filons entiers de minerai.");

        add(MPSItems.TUNNEL_BORE_MODULE.get(), "Tunnelier");
        addItemDescriptions(MPSItems.TUNNEL_BORE_MODULE.get(), "Un module permettant au module pioche de miner une zone de 5x5 blocs simultanément.");

        add(MPSItems.SELECTIVE_MINER_MODULE.get(), "Mineur sélectif");
        addItemDescriptions(MPSItems.SELECTIVE_MINER_MODULE.get(), "Casse les blocs comme le mineur de filons, mais de façon sélective. Maintenez Maj et cliquez pour choisir le type de bloc.");

        // Movement ====================================================================================
        add(MPSItems.BLINK_DRIVE_MODULE.get(), "Propulseur de téléportation");
        addItemDescriptions(MPSItems.BLINK_DRIVE_MODULE.get(), "Allez du point A au point C en passant par le point B, où le point B est un pli dans l'espace-temps.");

        add(MPSItems.CLIMB_ASSIST_MODULE.get(), "Assistance d'escalade");
        addItemDescriptions(MPSItems.CLIMB_ASSIST_MODULE.get(), "Une paire de servomoteurs dédiés vous permet de franchir sans effort des rebords d'un mètre de haut.");

        add(MPSItems.DIMENSIONAL_RIFT_MODULE.get(), "Générateur de faille dimensionnelle");

        addItemDescriptions(MPSItems.DIMENSIONAL_RIFT_MODULE.get(), "Génère une faille dans le continuum espace-temps qui téléporte le joueur aux coordonnées correspondantes dans le Nether ou la Surface.");
        add(MPSItems.FLIGHT_CONTROL_MODULE.get(), "Contrôle de vol");
        addItemDescriptions(MPSItems.FLIGHT_CONTROL_MODULE.get(), "Un circuit de contrôle intégré pour vous aider à mieux voler. Appuyez sur Z pour descendre.");
        add(MPSItems.GLIDER_MODULE.get(), "Planeur");
        addItemDescriptions(MPSItems.GLIDER_MODULE.get(), "Ajoutez des ailes pour convertir votre chute en élan vers l'avant. Maintenez S'accroupir + Avancer en tombant pour activer.");
        add(MPSItems.JET_BOOTS_MODULE.get(), "Bottes à réaction");
        addItemDescriptions(MPSItems.JET_BOOTS_MODULE.get(), "Les bottes à réaction ne sont pas aussi puissantes qu'un jetpack, mais elles suffisent au moins à contrer la gravité.");
        add(MPSItems.JETPACK_MODULE.get(), "Jetpack");
        addItemDescriptions(MPSItems.JETPACK_MODULE.get(), "Un jetpack devrait vous permettre de sauter indéfiniment, ou du moins jusqu'à ce que vous n'ayez plus d'énergie.");
        add(MPSItems.JUMP_ASSIST_MODULE.get(), "Assistance au saut");
        addItemDescriptions(MPSItems.JUMP_ASSIST_MODULE.get(), "Un autre jeu de servomoteurs pour vous aider à sauter plus haut.");
        add(MPSItems.PARACHUTE_MODULE.get(), "Parachute");
        addItemDescriptions(MPSItems.PARACHUTE_MODULE.get(), "Ajoutez un parachute pour ralentir votre descente. Activez-le en vous accroupissant (Maj par défaut) en plein vol.");
        add(MPSItems.SHOCK_ABSORBER_MODULE.get(), "Amortisseur de chocs");
        addItemDescriptions(MPSItems.SHOCK_ABSORBER_MODULE.get(), "Avec quelques servomoteurs, des ressorts et du rembourrage, vous devriez pouvoir annuler une partie des dégâts de chute.");
        add(MPSItems.SPRINT_ASSIST_MODULE.get(), "Assistance au sprint");
        addItemDescriptions(MPSItems.SPRINT_ASSIST_MODULE.get(), "Un ensemble de servomoteurs pour vous aider à sprinter (appuyez deux fois sur Avancer) et marcher plus vite.");
        add(MPSItems.SWIM_ASSIST_MODULE.get(), "Propulsion aquatique");
        addItemDescriptions(MPSItems.SWIM_ASSIST_MODULE.get(), "En adaptant un propulseur ionique pour un usage sous-marin, vous pouvez ajouter une poussée supplémentaire vers l'avant (ou l'arrière) sous l'eau.");
        // Special =====================================================================================
        add(MPSItems.ACTIVE_CAMOUFLAGE_MODULE.get(), "Camouflage actif");
        addItemDescriptions(MPSItems.ACTIVE_CAMOUFLAGE_MODULE.get(), "Émet un hologramme de votre environnement pour vous rendre presque imperceptible.");
        add(MPSItems.MAGNET_MODULE.get(), "Aimant");
        addItemDescriptions(MPSItems.MAGNET_MODULE.get(), "Génère un champ magnétique assez puissant pour attirer les objets vers le joueur. ATTENTION : ce module consomme de l'énergie en continu. Désactivez-le lorsqu'il n'est pas nécessaire.");
        add(MPSItems.PIGLIN_PACIFICATION_MODULE.get(), "Module de pacification des Piglins");
        addItemDescriptions(MPSItems.PIGLIN_PACIFICATION_MODULE.get(), "Un module simple qui rend les Piglins neutres comme si vous portiez une armure en or.");
        // Vision ======================================================================================
        add(MPSItems.BINOCULARS_MODULE.get(), "Jumelles");
        addItemDescriptions(MPSItems.BINOCULARS_MODULE.get(), "Avec les problèmes qui touchent OptiFine ces derniers temps, vous avez décidé de prendre cette fonction de zoom en main.");
        add(MPSItems.NIGHTVISION_MODULE.get(), "Vision nocturne");
        addItemDescriptions(MPSItems.NIGHTVISION_MODULE.get(), "Une paire de lunettes à vision augmentée pour vous aider à voir la nuit et sous l'eau.");
        // Tools =======================================================================================
        add(MPSItems.STONE_AXE_MODULE.get(), "Module hache en pierre");
        addItemDescriptions(MPSItems.STONE_AXE_MODULE.get(), "Primitif, mais fait le travail.");
        add(MPSItems.IRON_AXE_MODULE.get(), "Module hache en fer");
        addItemDescriptions(MPSItems.IRON_AXE_MODULE.get(), "Une amélioration par rapport à la pierre.");
        add(MPSItems.DIAMOND_AXE_MODULE.get(), "Module hache en diamant");
        addItemDescriptions(MPSItems.DIAMOND_AXE_MODULE.get(), "Une amélioration par rapport au fer.");
        add(MPSItems.NETHERITE_AXE_MODULE.get(), "Module hache en Netherite");
        addItemDescriptions(MPSItems.NETHERITE_AXE_MODULE.get(), "On ne fait pas mieux.");
        add(MPSItems.FLINT_AND_STEEL_MODULE.get(), "Briquet");
        addItemDescriptions(MPSItems.FLINT_AND_STEEL_MODULE.get(), "Un allumeur portable qui crée du feu grâce à l'énergie.");
        add(MPSItems.STONE_ROTOTILLER_MODULE.get(), "Module houe en pierre");
        addItemDescriptions(MPSItems.STONE_ROTOTILLER_MODULE.get(), "Un accessoire de labourage automatisé permettant de labourer facilement de vastes étendues de terre à la fois.");
        add(MPSItems.IRON_ROTOTILLER_MODULE.get(), "Module houe en fer");
        addItemDescriptions(MPSItems.IRON_ROTOTILLER_MODULE.get(), "Un accessoire de labourage automatisé permettant de labourer facilement de vastes étendues de terre à la fois.");
        add(MPSItems.DIAMOND_ROTOTILLER_MODULE.get(), "Module houe en diamant");
        addItemDescriptions(MPSItems.DIAMOND_ROTOTILLER_MODULE.get(), "Un accessoire de labourage automatisé permettant de labourer facilement de vastes étendues de terre à la fois.");
        add(MPSItems.NETHERITE_ROTOTILLER_MODULE.get(), "Module houe en Netherite");
        addItemDescriptions(MPSItems.NETHERITE_ROTOTILLER_MODULE.get(), "Un accessoire de labourage automatisé permettant de labourer facilement de vastes étendues de terre à la fois.");
        add(MPSItems.LEAF_BLOWER_MODULE.get(), "Souffleur de feuilles");
        addItemDescriptions(MPSItems.LEAF_BLOWER_MODULE.get(), "Crée un torrent d'air pour arracher les plantes du sol et faire tomber les feuilles des arbres.");
        add(MPSItems.LUX_CAPACITOR_MODULE.get(), "Condensateur Lux");
        addItemDescriptions(MPSItems.LUX_CAPACITOR_MODULE.get(), "Lancez un nombre quasi infini de sources lumineuses esthétiques sur les murs.");
        add(MPSItems.STONE_PICKAXE_MODULE.get(), "Module pioche en pierre");
        addItemDescriptions(MPSItems.STONE_PICKAXE_MODULE.get(), "Le module de minage le plus basique que vous puissiez fabriquer.");
        add(MPSItems.IRON_PICKAXE_MODULE.get(), "Module pioche en fer");
        addItemDescriptions(MPSItems.IRON_PICKAXE_MODULE.get(), "Un module de minage légèrement plus avancé.");
        add(MPSItems.DIAMOND_PICKAXE_MODULE.get(), "Module pioche en diamant");
        addItemDescriptions(MPSItems.DIAMOND_PICKAXE_MODULE.get(), "Un module de minage très avancé.");
        add(MPSItems.NETHERITE_PICKAXE_MODULE.get(), "Module pioche en Netherite");
        addItemDescriptions(MPSItems.NETHERITE_PICKAXE_MODULE.get(), "Un module de minage de niveau supérieur.");
        add(MPSItems.SHEARS_MODULE.get(), "Cisailles");
        addItemDescriptions(MPSItems.SHEARS_MODULE.get(), "Coupe aussi bien les feuilles que la laine et les Creepers.");
        add(MPSItems.STONE_SHOVEL_MODULE.get(), "Module pelle en pierre");
        addItemDescriptions(MPSItems.STONE_SHOVEL_MODULE.get(), "Les pelles sont efficaces pour les matériaux meubles comme la terre et le sable.");
        add(MPSItems.IRON_SHOVEL_MODULE.get(), "Module pelle en fer");
        addItemDescriptions(MPSItems.IRON_SHOVEL_MODULE.get(), "Les pelles sont efficaces pour les matériaux meubles comme la terre et le sable.");
        add(MPSItems.DIAMOND_SHOVEL_MODULE.get(), "Module pelle en diamant");
        addItemDescriptions(MPSItems.DIAMOND_SHOVEL_MODULE.get(), "Les pelles sont efficaces pour les matériaux meubles comme la terre et le sable.");
        add(MPSItems.NETHERITE_SHOVEL_MODULE.get(), "Module pelle en Netherite");
        addItemDescriptions(MPSItems.NETHERITE_SHOVEL_MODULE.get(), "Les pelles sont efficaces pour les matériaux meubles comme la terre et le sable.");
        // Weapons =====================================================================================
        add(MPSItems.BLADE_LAUNCHER_MODULE.get(), "Lance-lames");
        addItemDescriptions(MPSItems.BLADE_LAUNCHER_MODULE.get(), "Lance une lame rotative mortelle (ou de tonte).");
        add(MPSItems.LIGHTNING_SUMMONER_MODULE.get(), "Invocateur d'éclairs");
        addItemDescriptions(MPSItems.LIGHTNING_SUMMONER_MODULE.get(), "Vous permet d'invoquer la foudre moyennant un coût énergétique élevé.");
        add(MPSItems.MELEE_ASSIST_MODULE.get(), "Assistance de mêlée");
        addItemDescriptions(MPSItems.MELEE_ASSIST_MODULE.get(), "Une amélioration bien plus simple qui rend les coups de votre outil énergétique plus puissants.");
        add(MPSItems.PLASMA_CANNON_MODULE.get(), "Canon à plasma");
        addItemDescriptions(MPSItems.PLASMA_CANNON_MODULE.get(), "Utilise des arcs électriques dans un champ de confinement pour surchauffer l'air en plasma et le projeter sur les ennemis.");
        add(MPSItems.RAILGUN_MODULE.get(), "Canon électrique");
        addItemDescriptions(MPSItems.RAILGUN_MODULE.get(), "Un dispositif qui accélère un projectile à des vitesses supersoniques grâce à la force magnétique. Fort recul.");
        add(MPSItems.SONIC_WEAPON_MODULE.get(), "Arme sonique");
        addItemDescriptions(MPSItems.SONIC_WEAPON_MODULE.get(), "La puissance d'un Gardien des temples dans votre main.");
    }
    @Override
    public void addBlocks() {
        add(MPSBlocks.LUX_CAPACITOR_BLOCK.get(), "Condensateur Lux");
        add(MPSBlocks.TINKER_TABLE_BLOCK.get(), "Table de bricolage d'armure énergétique");
    }
    @Override
    public void addGui() {
        add(MPSConstants.GUI_ARMOR, "Armure");
        add(MPSConstants.GUI_COLOR_PREFIX, "Couleur :");
        add(MPSConstants.GUI_COMPATIBLE_MODULES, "Modules compatibles");
        add(MPSConstants.GUI_ENERGY_STORAGE, "Stockage d'énergie");
        add(MPSConstants.GUI_EQUIPPED_TOTALS, "Totaux équipés");
        add(MPSConstants.GUI_INSTALL, "Installer");
        add(MPSConstants.GUI_INSTALL_DESC, "Installe le module dans l'objet sélectionné");
        add("gui." + MPSConstants.MOD_ID + ".installed.modules", "Modules installés");
        add("gui." + MPSConstants.MOD_ID + ".line1", "Aucun objet Modular Powersuit \n trouvé dans l'inventaire. Fabriquez-en !");
        add("gui." + MPSConstants.MOD_ID + ".showOnHud", "Afficher sur le HUD :");
        add(MPSConstants.GUI_INSTALL_SALVAGE, "Installer/Récupérer");
        add("gui." + MPSConstants.MOD_ID + ".tab.keybinds", "Touches");
        add("gui." + MPSConstants.MOD_ID + ".tab.module.tweak", "Réglage des modules");
        add("gui." + MPSConstants.MOD_ID + ".tab.visual", "Apparence");
        add("gui." + MPSConstants.MOD_ID + ".tinker", "Bricoler");
        add("gui." + MPSConstants.MOD_ID + ".modularitem.inventory", "Inventaire de l'objet modulaire");
    }
    @Override
    public void addKeybinds() {
        add("key.categories.powersuits.general", "Modular Powersuits Général");
        addKeybinding("goDownKey", "Descendre");
        addKeybinding("cycleToolBackward", "Outil précédent (MPS)");
        addKeybinding("cycleToolForward", "Outil suivant (MPS)");
        addKeybinding("toggleModule", "Activer/désactiver %s");
        addKeybinding("openKeybindGUI", "Ouvrir l'interface des touches");
        addKeybinding("openCosmeticGUI", "Ouvrir l'interface cosmétique");
        addKeybinding("openModuleTweakGUI", "Ouvrir l'interface de réglage des modules");
        addKeybinding("openInstallSalvageGUI", "Ouvrir l'interface d'installation/récupération");
    }
    void addKeybinding(String name, String description) {
        add("keybinding." + MPSConstants.MOD_ID + "." + name, description);
    }
    @Override
    public void addModels() {
        add("javaModel.head.Head.partName", "Tête");
        add("javaModel.chest.Body.partName", "Corps");
        add("javaModel.chest.partName.partName", "Torse");
        add("javaModel.chest.LeftArm.partName", "Bras gauche");
        add("javaModel.chest.RightArm.partName", "Bras droit");
        add("javaModel.legs.partName", "Jambes");
        add("javaModel.legs.LeftLeg.partName", "Jambe gauche");
        add("javaModel.legs.RightLeg.partName", "Jambe droite");
        add("javaModel.feet.partName", "Pieds");
        add("javaModel.feet.LeftFoot.partName", "Pied gauche");
        add("javaModel.feet.RightFoot.partName", "Pied droit");
        add("javaModel.citizenjoe_armorskin.specName", "Apparence d'armure Citizen Joe");
        add("javaModel.default_armorskin.specName", "Apparence d'armure par défaut");
        add("javaModel.powerfist.specName", "Gantelet énergétique");
        addPowerfistPart("mainarm", "Bras principal");
        addPowerfistPart("armorright", "Blindage droit");
        addPowerfistPart("armorleft", "Blindage gauche");
        addPowerfistPart("wristtopright", "Poignet haut droit");
        addPowerfistPart("wristtopleft", "Poignet haut gauche");
        addPowerfistPart("wristbottomright", "Poignet bas droit");
        addPowerfistPart("wristbottomleft", "Poignet bas gauche");
        addPowerfistPart("fingerguard", "Protège-doigts");
        addPowerfistPart("crystalholder", "Support de cristal");
        addPowerfistPart("crystal", "Cristal");
        addPowerfistPart("supportright1", "Support droit 1");
        addPowerfistPart("supportright2", "Support droit 2");
        addPowerfistPart("supportright3", "Support droit 3");
        addPowerfistPart("supportright4", "Support droit 4");
        addPowerfistPart("supportright5", "Support droit 5");
        addPowerfistPart("supportbaseright", "Base de support droite");
        addPowerfistPart("supportrightfront", "Support avant droit");
        addPowerfistPart("supportbaseleft", "Base de support gauche");
        addPowerfistPart("supportleftfront", "Support avant gauche");
        addPowerfistPart("supportleft1", "Support gauche 1");
        addPowerfistPart("supportleft2", "Support gauche 2");
        addPowerfistPart("supportleft3", "Support gauche 3");
        addPowerfistPart("supportleft4", "Support gauche 4");
        addPowerfistPart("supportleft5", "Support gauche 5");
        addPowerfistPart("palm", "Paume");
        addPowerfistPart("palm.index1", "Index 1");
        addPowerfistPart("palm.index1.index2", "Index 2");
        addPowerfistPart("palm.middlefinger1", "Majeur 1");
        addPowerfistPart("palm.middlefinger1.middlefinger2", "Majeur 2");
        addPowerfistPart("palm.ringfinger1", "Annulaire 1");
        addPowerfistPart("palm.ringfinger1.ringfinger2", "Annulaire 2");
        addPowerfistPart("palm.pinky1", "Auriculaire 1");
        addPowerfistPart("palm.pinky1.pinky2", "Auriculaire 2");
        addPowerfistPart("palm.thumb1", "Pouce 1");
        addPowerfistPart("palm.thumb1.thumb2", "Pouce 2");
        add("model.mps_helm.modelName", "Casque MPS");
        add("model.mps_helm.helm_main.partName", "Casque");
        add("model.mps_helm.helm_tubes.partName", "Tubes");
        add("model.mps_helm.helm_tube_entry1.partName", "Entrée de tube gauche");
        add("model.mps_helm.helm_tube_entry2.partName", "Entrée de tube droite");
        add("model.mps_helm.visor.partName", "Visière");
        add("model.mps_chest.modelName", "Plastron MPS");
        add("model.mps_chest.chest_main.partName", "Blindage thoracique");
        add("model.mps_chest.chest_padding.partName", "Rembourrage thoracique");
        add("model.mps_chest.crystal_belt.partName", "Cristal de ceinture");
        add("model.mps_chest.backpack.partName", "Sac à dos");
        add("model.mps_chest.belt.partName", "Ceinture");
        add("model.mps_chest.polySurface36.partName", "Accessoire");
        add("model.mps_arms.modelName", "Bras MPS");
        add("model.mps_arms.arms2.partName", "Bras gauche");
        add("model.mps_arms.arms3.partName", "Bras droit");
        add("model.mps_arms.crystal_shoulder_1.partName", "Cristal d'épaule gauche");
        add("model.mps_arms.crystal_shoulder_2.partName", "Cristal d'épaule droit");
        add("model.jetpack.modelName", "Jetpack MPS");
        add("model.jetpack.default.partName", "Principal");
        add("model.jetpack.jetpack5.partName", "Secondaire");
        add("model.jetpack.jetpack_glow.partName", "Lumières");
        add("model.mps_pantaloons.modelName", "Jambières MPS");
        add("model.mps_pantaloons.leg1.partName", "Jambe droite");
        add("model.mps_pantaloons.leg2.partName", "Jambe gauche");
        add("model.mps_boots.modelName", "Bottes MPS");
        add("model.mps_boots.boots1.partName", "Botte droite");
        add("model.mps_boots.boots2.partName", "Botte gauche");
        add("model.armor2.modelName", "Armure 2");
        addModel2Part("helmetmain", "Casque");
        addModel2Part("helmetglow1", "Tubes et visière du casque");
        addModel2Part("chestmain", "Protection thoracique avant");
        addModel2Part("chestgray", "Base du plastron");
        addModel2Part("chestback1", "Protection dorsale");
        addModel2Part("chestglowback", "Cristaux énergétiques dorsaux");
        addModel2Part("chestglowfront", "Cristal énergétique avant");
        addModel2Part("armmain", "Protection des bras et épaules");
        addModel2Part("armmain1", "Protection des bras et épaules");
        addModel2Part("bootglow", "Lueur de botte gauche");
        addModel2Part("bootglow1", "Lueur de botte droite");
        addModel2Part("bootmain", "Botte gauche");
        addModel2Part("bootmain1", "Botte droite");
        addModel2Part("armglow", "Lumière d'épaule");
        addModel2Part("armglow1", "Lumière d'épaule");
        addModel2Part("armgray", "Base des bras");
        addModel2Part("armgray1", "Base des bras");
        addModel2Part("leggray", "Base de jambe gauche");
        addModel2Part("leggray1", "Base de jambe droite");
        addModel2Part("legbit", "Protection de jambe gauche");
        addModel2Part("legbit1", "Protection de jambe droite");
        addModel2Part("legglow", "Lumière de jambe gauche");
        addModel2Part("legglow1", "Lumière de jambe droite");
    }
}
