package numina.client.lang;

import lehjr.numina.common.capabilities.module.powermodule.ModuleCategory;
import lehjr.numina.common.constants.ModuleProperties;
import lehjr.numina.common.constants.NuminaConstants;
import lehjr.numina.common.registration.NuminaBlocks;
import lehjr.numina.common.registration.NuminaEntities;
import lehjr.numina.common.registration.NuminaItems;
import net.minecraft.data.PackOutput;

public class NuminaLanguageProvider_FR_CA extends AbstractLanguageProviderNumina {
    public NuminaLanguageProvider_FR_CA(PackOutput output) {
        super(output, NuminaConstants.MOD_ID, "fr_ca");
    }

    @Override
    public void addItemGroup() {
        add(NuminaConstants.CREATIVE_TAB_TRANSLATION_KEY, "Numina");
    }

    @Override
    public void addGui() {
        add("gui.numina.chargingbase", "Base de recharge");
        add(NuminaConstants.TOOLTIP_CHARGING_BASE, "Recharge les objets équipés d'une entité");

        add("numina.energy", "Énergie");
        add("key.numina.fovfixtoggle", "Activer ou désactiver la correction du champ de vision");
        add("message.numina.fovfixtoggle.enabled", "Correction du champ de vision activée");
        add("message.numina.fovfixtoggle.disabled", "Correction du champ de vision désactivée");

        add(NuminaConstants.GUI_CREATIVE_INSTALL, "Installer");
        add(NuminaConstants.GUI_CREATIVE_INSTALL_DESC, "Installe le module dans l'objet modulaire sélectionné lorsque le joueur est en mode Créatif");
        add(NuminaConstants.GUI_CREATIVE_INSTALL_ALL, "Tout installer");
        add(NuminaConstants.GUI_CREATIVE_INSTALL_ALL_DESC, "Installe tous les modules compatibles de niveau maximal dans l'objet modulaire sélectionné lorsque le joueur est en mode Créatif");
    }

    @Override
    public void addArmorStand() {
        add(NuminaItems.ARMOR_STAND_ITEM.get(), "Porte-armure");
        add(NuminaEntities.ARMOR_STAND__ENTITY_TYPE.get(), "Porte-armure");
    }

    @Override
    public void addModuleTradeoffs() {
        addTradeoff(ModuleProperties.MAX_ENERGY, "Énergie maximale");
        addTradeoff(ModuleProperties.MAX_TRAMSFER, "Transfert maximal par tick");
        addTradeoff(ModuleProperties.HARVEST_SPEED, "Vitesse de minage");
        addTradeoff(ModuleProperties.ACTIVATION_PERCENT, "Pourcentage d'activation");
        addTradeoff(ModuleProperties.ALPHA, "Alpha");
        addTradeoff(ModuleProperties.AMPERAGE, "Ampérage");
        addTradeoff(ModuleProperties.ARMOR_VALUE_ENERGY, "Armure (Énergie)");
        addTradeoff(ModuleProperties.ARMOR_ENERGY_CONSUMPTION, "Énergie par dégât");
        addTradeoff(ModuleProperties.ARMOR_VALUE_PHYSICAL, "Armure (Physique)");
        addTradeoff(ModuleProperties.ARMOR_TOUGHNESS, "Robustesse");
        addTradeoff(ModuleProperties.AUTO_FEEDER_EFFICIENCY, "Efficacité de l'auto-alimentation");
        addTradeoff(ModuleProperties.SELECTIVE_MINER_LIMIT, "Limite de blocs");
        addTradeoff(ModuleProperties.COOLING_BONUS, "Bonus de refroidissement");
        addTradeoff(ModuleProperties.HEAT_ACTIVATION_PERCENT, "% d'activation thermique");
        addTradeoff(ModuleProperties.MINING_DIAMETER, "Diamètre de minage");
        addTradeoff(ModuleProperties.AQUA_HARVEST_SPEED, "Vitesse de minage");
        addTradeoff(ModuleProperties.ARMOR_POINTS, "pts");
        addTradeoff(ModuleProperties.BLUE, "Bleu");
        addTradeoff(ModuleProperties.BLUE_HUE, "Teinte bleue du condensateur Lux");
        addTradeoff(ModuleProperties.CARRY_THROUGH, "Percée");
        addTradeoff(ModuleProperties.COMPENSATION, "Compensation");
        addTradeoff(ModuleProperties.DIAMETER, "Diamètre");
        addTradeoff(ModuleProperties.DISTANCE_REDUCTION, "Réduction de distance");
        addTradeoff(ModuleProperties.EFFICIENCY, "Efficacité");
        addTradeoff(ModuleProperties.ENCHANTMENT_LEVEL, "Niveau d'enchantement");
        addTradeoff(ModuleProperties.ENERGY_CONSUMPTION, "Consommation d'énergie");
        addTradeoff(ModuleProperties.ENERGY_GENERATED, "Énergie produite");
        addTradeoff(ModuleProperties.ENERGY_GENERATION_PER_BLOCK, "Énergie par bloc");
        addTradeoff(ModuleProperties.ENERGY_GENERATION_DAY, "Production d'énergie de jour");
        addTradeoff(ModuleProperties.ENERGY_GENERATION_NIGHT, "Production d'énergie de nuit");
        addTradeoff(ModuleProperties.ENERGY_PER_TICK, "Énergie par tick");
        addTradeoff(ModuleProperties.FIELD_OF_VIEW, "Multiplicateur de champ de vision");
        addTradeoff(ModuleProperties.FOV, "Champ de vision");
        addTradeoff(ModuleProperties.MODULE_FIELD_STRENGTH, "Intensité du champ");
        addTradeoff(ModuleProperties.FORTUNE_ENERGY_CONSUMPTION, "Consommation d'énergie de Fortune");
        addTradeoff(ModuleProperties.FORTUNE_ENCHANTMENT_LEVEL, "Niveau de Fortune");
        addTradeoff(ModuleProperties.GREEN, "Vert");
        addTradeoff(ModuleProperties.GREEN_HUE, "Teinte verte du condensateur Lux");
        addTradeoff(ModuleProperties.MAXIMUM_HEAT, "Chaleur maximale");
        addTradeoff(ModuleProperties.HEAT_EMISSION, "Émission de chaleur");
        addTradeoff(ModuleProperties.HEAT_GENERATION, "Production de chaleur");
        addTradeoff(ModuleProperties.HEAT_GENERATION_DAY, "Production de chaleur de jour");
        addTradeoff(ModuleProperties.HEAT_GENERATION_NIGHT, "Production de chaleur de nuit");
        addTradeoff(ModuleProperties.FLUID_TANK_SIZE, "Taille du réservoir");
        addTradeoff(ModuleProperties.IMPACT, "Impact");
        addTradeoff(ModuleProperties.JUMP_BOOST, "Amplification de saut");
        addTradeoff(ModuleProperties.JETBOOTS_THRUST, "Poussée des bottes à réaction");
        addTradeoff(ModuleProperties.JETPACK_THRUST, "Poussée du jetpack");
        addTradeoff(ModuleProperties.KNOCKBACK_RESISTANCE, "Résistance au recul");
        addTradeoff(ModuleProperties.PUNCH_DAMAGE, "Dégâts en mêlée");
        addTradeoff(ModuleProperties.PUNCH_KNOCKBACK, "Recul en mêlée");
        addTradeoff(ModuleProperties.MOVEMENT_RESISTANCE, "Résistance au mouvement");
        addTradeoff(ModuleProperties.MULTIPLIER, "Multiplicateur");
        addTradeoff(ModuleProperties.OPACITY, "Opacité du condensateur Lux");
        addTradeoff(ModuleProperties.OVERCLOCK, "Surcadençage");
        addTradeoff(ModuleProperties.PLASMA_CANNON_DAMAGE_AT_FULL_CHARGE, "Dégâts du plasma à pleine charge");
        addTradeoff(ModuleProperties.PLASMA_CANNON_EXPLOSIVENESS, "Explosivité du plasma");
        addTradeoff(ModuleProperties.POWER, "Puissance");
        addTradeoff(ModuleProperties.HARVEST_ENERGY_CONSUMPTION, "Énergie de minage");
        addTradeoff(ModuleProperties.ON_USE_ENERGY_CONSUMPTION, "Énergie d'utilisation");
        addTradeoff(ModuleProperties.RADIUS, "Rayon");
        addTradeoff(ModuleProperties.RANGE, "Portée");
        addTradeoff(ModuleProperties.RED, "Rouge");
        addTradeoff(ModuleProperties.RED_HUE, "Teinte rouge du condensateur Lux");
        addTradeoff(ModuleProperties.SILK_TOUCH_ENERGY_CONSUMPTION, "Consommation d'énergie de Toucher de soie");
        addTradeoff(ModuleProperties.BLADE_DAMAGE, "Dégâts de lame rotative");
        addTradeoff(ModuleProperties.SPRINT_ASSIST, "Assistance au sprint");
        addTradeoff(ModuleProperties.SPRINT_ENERGY_CONSUMPTION, "Énergie utilisée au sprint");
        addTradeoff(ModuleProperties.EXHAUSTION_COMPENSATION, "Compensation d'épuisement");
        addTradeoff(ModuleProperties.SPRINT_SPEED_MULTIPLIER, "Multiplicateur de vitesse de sprint");
        addTradeoff(ModuleProperties.STEAM_ELECTRIC_ENERGY_GENERATION, "Production à vapeur");
        addTradeoff(ModuleProperties.STEAM_ELECTRIC_WATER_CONSUMPTION, "Consommation d'eau");
        addTradeoff(ModuleProperties.THERMOELECTRIC_ENERGY_GENERATION, "Production thermoélectrique");
        addTradeoff(ModuleProperties.THRUST, "Poussée");
        addTradeoff(ModuleProperties.SWIM_BOOST_AMOUNT, "Amplification de nage");
        addTradeoff(ModuleProperties.VERTICALITY, "Verticalité");
        addTradeoff(ModuleProperties.VOLTAGE, "Tension");
        addTradeoff(ModuleProperties.WALKING_ASSISTANCE, "Assistance à la marche");
        addTradeoff(ModuleProperties.WALKING_ENERGY_CONSUMPTION, "Énergie utilisée à la marche");
        addTradeoff(ModuleProperties.WALKING_SPEED_MULTIPLIER, "Multiplicateur de vitesse de marche");
        addTradeoff(ModuleProperties.FLIGHT_VERTICALITY, "Ratio de regard Y");
    }

    @Override
    public void addBlocks() {
        add(NuminaBlocks.CHARGING_BASE_BLOCK.get(), "Base de recharge");
    }

    @Override
    public void addToolTips() {
        add(NuminaConstants.TOOLTIP_BATTERY_ENERGY, "%s/%s FE");
        add(NuminaConstants.TOOLTIP_PRESS_SHIFT, "Maintenez la touche Maj enfoncée pour plus d'informations.");
        add(NuminaConstants.TOOLTIP_CHANGE_MODES, "Changer de mode : maintenez le chiffre de l'emplacement de la barre rapide où se trouve le Gantelet énergétique.");
        add(NuminaConstants.TOOLTIP_ENERGY, "Énergie : ");
        add(NuminaConstants.TOOLTIP_NO_MODULES, "Aucun module installé! Cet objet est inutile tant que vous n'ajoutez pas de modules sur une Table de bricolage.");
        add(NuminaConstants.TOOLTIP_INSTALLED_MODULES, "Modules installés :");
        add(NuminaConstants.TOOLTIP_MODE, "Mode : ");
    }

    @Override
    public void addModules() {
        add(NuminaItems.BATTERY_1.get(), "Batterie de base");
        addItemDescriptions(NuminaItems.BATTERY_1.get(), "Intégrez une batterie pour permettre à l'objet de stocker de l'énergie.");

        add(NuminaItems.BATTERY_2.get(), "Batterie avancée");
        addItemDescriptions(NuminaItems.BATTERY_2.get(), "Intégrez une batterie pour permettre à l'objet de stocker de l'énergie.");

        add(NuminaItems.BATTERY_3.get(), "Batterie d'élite");
        addItemDescriptions(NuminaItems.BATTERY_3.get(), "Intégrez la batterie la plus avancée pour stocker une grande quantité d'énergie.");

        add(NuminaItems.BATTERY_4.get(), "Batterie ultime");
        addItemDescriptions(NuminaItems.BATTERY_4.get(), "Dispositif expérimental de stockage d'énergie haut de gamme, maintenant presque sans risque d'explosion (du moins on le pense). Malgré les rumeurs, il n'est pas basé sur une technologie extraterrestre volée.");
    }
    @Override
    public void addComponents() {
        add(NuminaItems.ARTIFICIAL_MUSCLE.get(), "Muscle artificiel");
        addItemDescriptions(NuminaItems.ARTIFICIAL_MUSCLE.get(), "Un muscle artificiel électrique avec une amplitude de mouvement moindre qu'un muscle humain, mais des ordres de grandeur plus puissant.");
        add(NuminaItems.CARBON_MYOFIBER.get(), "Myofibre de carbone");
        addItemDescriptions(NuminaItems.CARBON_MYOFIBER.get(), "Un petit faisceau de fibres de carbone, raffiné pour être utilisé dans les muscles artificiels.");
        add(NuminaItems.CAPACITOR_1.get(), "Condensateur Mk1");
        addItemDescriptions(NuminaItems.CAPACITOR_1.get(), "Un condensateur très basique.");
        add(NuminaItems.CAPACITOR_2.get(), "Condensateur Mk2");
        addItemDescriptions(NuminaItems.CAPACITOR_2.get(), "Un condensateur légèrement amélioré.");
        add(NuminaItems.CAPACITOR_3.get(), "Condensateur Mk3");
        addItemDescriptions(NuminaItems.CAPACITOR_3.get(), "Un condensateur nettement amélioré.");
        add(NuminaItems.CAPACITOR_4.get(), "Condensateur Mk4");
        addItemDescriptions(NuminaItems.CAPACITOR_4.get(), "Un condensateur radicalement amélioré et surpuissant.");
        add(NuminaItems.COMPUTER_CHIP.get(), "Puce informatique");
        addItemDescriptions(NuminaItems.COMPUTER_CHIP.get(), "Un circuit de contrôle amélioré contenant un processeur capable de calculs plus avancés.");
        add(NuminaItems.CONTROL_CIRCUIT_1.get(), "Circuit de contrôle primitif");
        addItemDescriptions(NuminaItems.CONTROL_CIRCUIT_1.get(), "Êtes-vous certain que ce truc va vraiment fonctionner? Est-ce normal qu'il fume comme ça?");
        add(NuminaItems.CONTROL_CIRCUIT_2.get(), "Circuit de contrôle prototype");
        addItemDescriptions(NuminaItems.CONTROL_CIRCUIT_2.get(), "Oh, regardez. Ça fonctionne à peu près maintenant.");
        add(NuminaItems.CONTROL_CIRCUIT_3.get(), "Circuit de contrôle prototype Mk2");
        addItemDescriptions(NuminaItems.CONTROL_CIRCUIT_3.get(), "Un microcontrôleur simple connectable en réseau pour coordonner un composant individuel.");
        add(NuminaItems.CONTROL_CIRCUIT_4.get(), "Circuit de contrôle");
        addItemDescriptions(NuminaItems.CONTROL_CIRCUIT_4.get(), "Un microcontrôleur très avancé connectable en réseau.");
        add(NuminaItems.FIELD_EMITTER.get(), "Émetteur de champ de force");
        addItemDescriptions(NuminaItems.FIELD_EMITTER.get(), "Un appareil avancé qui manipule directement les champs électromagnétiques et gravitationnels dans une zone.");
        add(NuminaItems.GLIDER_WING.get(), "Aile de planeur");
        addItemDescriptions(NuminaItems.GLIDER_WING.get(), "Une aile aérodynamique légère dotée d'un électroaimant pour un déploiement et une rétraction rapides.");
        add(NuminaItems.ION_THRUSTER.get(), "Propulseur ionique");
        addItemDescriptions(NuminaItems.ION_THRUSTER.get(), "Essentiellement un accélérateur de particules miniature. Accélère les ions presque à la vitesse de la lumière pour produire une poussée.");
        add(NuminaItems.LASER_EMITTER.get(), "Émetteur d'hologramme");
        addItemDescriptions(NuminaItems.LASER_EMITTER.get(), "Un réseau laser multicolore capable de modifier à faible coût l'apparence d'un objet.");
        add(NuminaItems.MAGNET.get(), "Aimant");
        addItemDescriptions(NuminaItems.MAGNET.get(), "Un dispositif métallique générant un champ magnétique qui attire les objets vers le joueur.");
        add(NuminaItems.MYOFIBER_GEL.get(), "Gel de myofibre");
        addItemDescriptions(NuminaItems.MYOFIBER_GEL.get(), "Une pâte conductrice épaisse, parfaite pour combler l'espace entre les myofibres d'un muscle artificiel.");
        add(NuminaItems.PLATING_IRON.get(), "Plaque de fer");
        addItemDescriptions(NuminaItems.PLATING_IRON.get(), "Composant de fabrication structurel en fer utilisé pour créer certains modules.");
        add(NuminaItems.PLATING_DIAMOND.get(), "Plaque de diamant");
        addItemDescriptions(NuminaItems.PLATING_DIAMOND.get(), "Composant de fabrication structurel en diamant utilisé pour créer certains modules.");
        add(NuminaItems.PLATING_NETHERITE.get(), "Plaque de Netherite");
        addItemDescriptions(NuminaItems.PLATING_NETHERITE.get(), "Composant de fabrication structurel en Netherite utilisé pour créer certains modules.");
        add(NuminaItems.PARACHUTE.get(), "Parachute");
        addItemDescriptions(NuminaItems.PARACHUTE.get(), "Un simple parachute réutilisable pouvant être déployé et récupéré en plein vol.");
        add(NuminaItems.RUBBER_HOSE.get(), "Tuyau en caoutchouc isolé");
        addItemDescriptions(NuminaItems.RUBBER_HOSE.get(), "Un tuyau en caoutchouc fortement isolé capable de résister à une chaleur ou un froid extrême.");
        add(NuminaItems.SERVO.get(), "Servomoteur");
        addItemDescriptions(NuminaItems.SERVO.get(), "Un type spécial de moteur utilisant un signal modulé par impulsions pour effectuer des mouvements très précis.");
        add(NuminaItems.SOLAR_PANEL.get(), "Panneau solaire");
        addItemDescriptions(NuminaItems.SOLAR_PANEL.get(), "Un dispositif photosensible qui produit de l'électricité à partir du soleil.");
        add(NuminaItems.SOLENOID.get(), "Solénoïde");
        addItemDescriptions(NuminaItems.SOLENOID.get(), "Des fils enroulés autour d'un noyau ferromagnétique produisent un électroaimant de base.");
        add(NuminaItems.WIRING_COPPER.get(), "Filage en cuivre");
        addItemDescriptions(NuminaItems.WIRING_COPPER.get(), "Un filage spécial à haute capacité voltaïque et grande précision, nécessaire pour l'électronique sensible des armures énergétiques.");
        add(NuminaItems.WIRING_GOLD.get(), "Filage en or");
        addItemDescriptions(NuminaItems.WIRING_GOLD.get(), "Un filage très spécial à haute capacité voltaïque et grande précision, nécessaire pour l'électronique sensible des armures énergétiques.");
    }
    @Override
    public void addItemUpgrades() {
        add(NuminaItems.TIER_2_SMITHING_UPGRADE_TEMPLATE.get(), "Amélioration de forge niveau 2");
        addItemDescriptions(NuminaItems.TIER_2_SMITHING_UPGRADE_TEMPLATE.get(), "Utilisée pour améliorer certains modules et objets modulaires du niveau 1 au niveau 2.");
        add(NuminaItems.TIER_3_SMITHING_UPGRADE_TEMPLATE.get(), "Amélioration de forge niveau 3");
        addItemDescriptions(NuminaItems.TIER_3_SMITHING_UPGRADE_TEMPLATE.get(), "Utilisée pour améliorer certains modules et objets modulaires du niveau 2 au niveau 3.");
        add(NuminaItems.TIER_4_SMITHING_UPGRADE_TEMPLATE.get(), "Amélioration de forge niveau 4");
        addItemDescriptions(NuminaItems.TIER_4_SMITHING_UPGRADE_TEMPLATE.get(), "Utilisée pour améliorer certains modules et objets modulaires du niveau 3 au niveau 4.");
    }
    @Override
    public void addModuleCategories() {
        add(ModuleCategory.NONE.getTranslationKey(), "Aucun");
        add(ModuleCategory.DEBUG.getTranslationKey(), "Modules de débogage");
        add(ModuleCategory.ARMOR.getTranslationKey(), "Modules d'armure");
        add(ModuleCategory.ENERGY_STORAGE.getTranslationKey(), "Stockage d'énergie");
        add(ModuleCategory.ENERGY_GENERATION.getTranslationKey(), "Production d'énergie");
        add(ModuleCategory.FLUID_STORAGE.getTranslationKey(), "Stockage de fluides");
        add(ModuleCategory.TOOL.getTranslationKey(), "Outil");
        add(ModuleCategory.AXE.getTranslationKey(), "Hache");
        add(ModuleCategory.HOE.getTranslationKey(), "Houe");
        add(ModuleCategory.PICKAXE.getTranslationKey(), "Pioche");
        add(ModuleCategory.SHOVEL.getTranslationKey(), "Pelle");
        add(ModuleCategory.WEAPON.getTranslationKey(), "Arme");
        add(ModuleCategory.MOVEMENT.getTranslationKey(), "Mouvement");
        add(ModuleCategory.COSMETIC.getTranslationKey(), "Cosmétique");
        add(ModuleCategory.VISION.getTranslationKey(), "Vision");
        add(ModuleCategory.ENVIRONMENTAL.getTranslationKey(), "Environnement");
        add(ModuleCategory.SPECIAL.getTranslationKey(), "Spécial");
        add(ModuleCategory.MINING_ENHANCEMENT.getTranslationKey(), "Amélioration de minage");
        add(ModuleCategory.MINING_ENCHANTMENT.getTranslationKey(), "Enchantement de minage");
    }
    @Override
    public void addConfig() {
        add(NuminaConstants.CONFIG_USE_FOV_FIX, "Utiliser la correction du champ de vision");
        add(NuminaConstants.CONFIG_USE_FOV_NORMALIZE, "Normaliser le champ de vision");
        add(NuminaConstants.CONFIG_FOV_FIX_DEAULT_STATE, "État par défaut de la correction du champ de vision");
        add(NuminaConstants.CONFIG_USE_SOUNDS, "Utiliser les sons");
        add(NuminaConstants.CONFIG_DEBUGGING_INFO, "Activer les informations de débogage");
    }
}
