package numina.client.lang;

import lehjr.numina.common.capabilities.module.powermodule.ModuleCategory;
import lehjr.numina.common.constants.ModuleProperties;
import lehjr.numina.common.constants.NuminaConstants;
import lehjr.numina.common.registration.NuminaBlocks;
import lehjr.numina.common.registration.NuminaEntities;
import lehjr.numina.common.registration.NuminaItems;
import net.minecraft.data.PackOutput;

public class NuminaLanguageProvider_HE_IL extends AbstractLanguageProviderNumina {
    public NuminaLanguageProvider_HE_IL(PackOutput output) {
        super(output, NuminaConstants.MOD_ID, "he_il");
    }

    @Override
    public void addItemGroup() {
        add(NuminaConstants.CREATIVE_TAB_TRANSLATION_KEY, "Numina");
    }

    @Override
    public void addGui() {
        add("gui.numina.chargingbase", "בסיס טעינה");
        add(NuminaConstants.TOOLTIP_CHARGING_BASE, "טוען את הפריטים המצוידים של ישות");

        add("numina.energy", "אנרגיה");
        add("key.numina.fovfixtoggle", "החלף תיקון שדה ראייה");
        add("message.numina.fovfixtoggle.enabled", "תיקון שדה ראייה הופעל");
        add("message.numina.fovfixtoggle.disabled", "תיקון שדה ראייה הושבת");

        add(NuminaConstants.GUI_CREATIVE_INSTALL, "התקן");
        add(NuminaConstants.GUI_CREATIVE_INSTALL_DESC, "מתקין מודול בפריט המודולרי הנבחר כאשר השחקן במצב יצירתי");
        add(NuminaConstants.GUI_CREATIVE_INSTALL_ALL, "התקן הכל");
        add(NuminaConstants.GUI_CREATIVE_INSTALL_ALL_DESC, "מתקין את כל המודולים התואמים מהדרגה הגבוהה ביותר בפריט המודולרי הנבחר כאשר השחקן במצב יצירתי");
    }

    @Override
    public void addArmorStand() {
        add(NuminaItems.ARMOR_STAND_ITEM.get(), "מעמד שריון");
        add(NuminaEntities.ARMOR_STAND__ENTITY_TYPE.get(), "מעמד שריון");
    }

    @Override
    public void addModuleTradeoffs() {
        addTradeoff(ModuleProperties.MAX_ENERGY, "אנרגיה מרבית");
        addTradeoff(ModuleProperties.MAX_TRAMSFER, "העברה מרבית לטיק");
        addTradeoff(ModuleProperties.HARVEST_SPEED, "מהירות כרייה");
        addTradeoff(ModuleProperties.ACTIVATION_PERCENT, "אחוז הפעלה");
        addTradeoff(ModuleProperties.ALPHA, "אלפא");
        addTradeoff(ModuleProperties.AMPERAGE, "זרם");
        addTradeoff(ModuleProperties.ARMOR_VALUE_ENERGY, "שריון (אנרגיה)");
        addTradeoff(ModuleProperties.ARMOR_ENERGY_CONSUMPTION, "אנרגיה לכל נזק");
        addTradeoff(ModuleProperties.ARMOR_VALUE_PHYSICAL, "שריון (פיזי)");
        addTradeoff(ModuleProperties.ARMOR_TOUGHNESS, "קשיחות");
        addTradeoff(ModuleProperties.AUTO_FEEDER_EFFICIENCY, "יעילות הזנה אוטומטית");
        addTradeoff(ModuleProperties.SELECTIVE_MINER_LIMIT, "מגבלת בלוקים");
        addTradeoff(ModuleProperties.COOLING_BONUS, "בונוס קירור");
        addTradeoff(ModuleProperties.HEAT_ACTIVATION_PERCENT, "% הפעלת חום");
        addTradeoff(ModuleProperties.MINING_DIAMETER, "קוטר כרייה");
        addTradeoff(ModuleProperties.AQUA_HARVEST_SPEED, "מהירות כרייה");
        addTradeoff(ModuleProperties.ARMOR_POINTS, "נק'");
        addTradeoff(ModuleProperties.BLUE, "כחול");
        addTradeoff(ModuleProperties.BLUE_HUE, "גוון כחול קבל לוקס");
        addTradeoff(ModuleProperties.CARRY_THROUGH, "חדירה");
        addTradeoff(ModuleProperties.COMPENSATION, "פיצוי");
        addTradeoff(ModuleProperties.DIAMETER, "קוטר");
        addTradeoff(ModuleProperties.DISTANCE_REDUCTION, "הפחתת מרחק");
        addTradeoff(ModuleProperties.EFFICIENCY, "יעילות");
        addTradeoff(ModuleProperties.ENCHANTMENT_LEVEL, "רמת כישוף");
        addTradeoff(ModuleProperties.ENERGY_CONSUMPTION, "צריכת אנרגיה");
        addTradeoff(ModuleProperties.ENERGY_GENERATED, "אנרגיה מיוצרת");
        addTradeoff(ModuleProperties.ENERGY_GENERATION_PER_BLOCK, "אנרגיה לבלוק");
        addTradeoff(ModuleProperties.ENERGY_GENERATION_DAY, "ייצור אנרגיה ביום");
        addTradeoff(ModuleProperties.ENERGY_GENERATION_NIGHT, "ייצור אנרגיה בלילה");
        addTradeoff(ModuleProperties.ENERGY_PER_TICK, "אנרגיה לטיק");
        addTradeoff(ModuleProperties.FIELD_OF_VIEW, "מכפיל שדה ראייה");
        addTradeoff(ModuleProperties.FOV, "שדה ראייה");
        addTradeoff(ModuleProperties.MODULE_FIELD_STRENGTH, "עוצמת שדה");
        addTradeoff(ModuleProperties.FORTUNE_ENERGY_CONSUMPTION, "צריכת אנרגיית מזל");
        addTradeoff(ModuleProperties.FORTUNE_ENCHANTMENT_LEVEL, "רמת מזל");
        addTradeoff(ModuleProperties.GREEN, "ירוק");
        addTradeoff(ModuleProperties.GREEN_HUE, "גוון ירוק קבל לוקס");
        addTradeoff(ModuleProperties.MAXIMUM_HEAT, "חום מרבי");
        addTradeoff(ModuleProperties.HEAT_EMISSION, "פליטת חום");
        addTradeoff(ModuleProperties.HEAT_GENERATION, "ייצור חום");
        addTradeoff(ModuleProperties.HEAT_GENERATION_DAY, "ייצור חום ביום");
        addTradeoff(ModuleProperties.HEAT_GENERATION_NIGHT, "ייצור חום בלילה");
        addTradeoff(ModuleProperties.FLUID_TANK_SIZE, "גודל מיכל");
        addTradeoff(ModuleProperties.IMPACT, "פגיעה");
        addTradeoff(ModuleProperties.JUMP_BOOST, "הגברת קפיצה");
        addTradeoff(ModuleProperties.JETBOOTS_THRUST, "דחף מגפי סילון");
        addTradeoff(ModuleProperties.JETPACK_THRUST, "דחף תרמיל ריחוף");
        addTradeoff(ModuleProperties.KNOCKBACK_RESISTANCE, "עמידות להדף");
        addTradeoff(ModuleProperties.PUNCH_DAMAGE, "נזק קפא\"פ");
        addTradeoff(ModuleProperties.PUNCH_KNOCKBACK, "הדף קפא\"פ");
        addTradeoff(ModuleProperties.MOVEMENT_RESISTANCE, "התנגדות לתנועה");
        addTradeoff(ModuleProperties.MULTIPLIER, "מכפיל");
        addTradeoff(ModuleProperties.OPACITY, "אטימות קבל לוקס");
        addTradeoff(ModuleProperties.OVERCLOCK, "המהרה");
        addTradeoff(ModuleProperties.PLASMA_CANNON_DAMAGE_AT_FULL_CHARGE, "נזק פלזמה בטעינה מלאה");
        addTradeoff(ModuleProperties.PLASMA_CANNON_EXPLOSIVENESS, "נפיצות פלזמה");
        addTradeoff(ModuleProperties.POWER, "עוצמה");
        addTradeoff(ModuleProperties.HARVEST_ENERGY_CONSUMPTION, "אנרגיית כרייה");
        addTradeoff(ModuleProperties.ON_USE_ENERGY_CONSUMPTION, "אנרגיית שימוש");
        addTradeoff(ModuleProperties.RADIUS, "רדיוס");
        addTradeoff(ModuleProperties.RANGE, "טווח");
        addTradeoff(ModuleProperties.RED, "אדום");
        addTradeoff(ModuleProperties.RED_HUE, "גוון אדום קבל לוקס");
        addTradeoff(ModuleProperties.SILK_TOUCH_ENERGY_CONSUMPTION, "צריכת אנרגיית מגע משי");
        addTradeoff(ModuleProperties.BLADE_DAMAGE, "נזק להב מסתובב");
        addTradeoff(ModuleProperties.SPRINT_ASSIST, "סיוע בריצה");
        addTradeoff(ModuleProperties.SPRINT_ENERGY_CONSUMPTION, "צריכת אנרגיית ריצה");
        addTradeoff(ModuleProperties.EXHAUSTION_COMPENSATION, "פיצוי תשישות");
        addTradeoff(ModuleProperties.SPRINT_SPEED_MULTIPLIER, "מכפיל מהירות ריצה");
        addTradeoff(ModuleProperties.STEAM_ELECTRIC_ENERGY_GENERATION, "ייצור קיטור");
        addTradeoff(ModuleProperties.STEAM_ELECTRIC_WATER_CONSUMPTION, "צריכת מים");
        addTradeoff(ModuleProperties.THERMOELECTRIC_ENERGY_GENERATION, "ייצור תרמו-אלקטרי");
        addTradeoff(ModuleProperties.THRUST, "דחף");
        addTradeoff(ModuleProperties.SWIM_BOOST_AMOUNT, "הגברת שחייה");
        addTradeoff(ModuleProperties.VERTICALITY, "אנכיות");
        addTradeoff(ModuleProperties.VOLTAGE, "מתח");
        addTradeoff(ModuleProperties.WALKING_ASSISTANCE, "סיוע בהליכה");
        addTradeoff(ModuleProperties.WALKING_ENERGY_CONSUMPTION, "צריכת אנרגיית הליכה");
        addTradeoff(ModuleProperties.WALKING_SPEED_MULTIPLIER, "מכפיל מהירות הליכה");
        addTradeoff(ModuleProperties.FLIGHT_VERTICALITY, "יחס מבט Y");
    }

    @Override
    public void addBlocks() {
        add(NuminaBlocks.CHARGING_BASE_BLOCK.get(), "בסיס טעינה");
    }

    @Override
    public void addToolTips() {
        add(NuminaConstants.TOOLTIP_BATTERY_ENERGY, "%s/%s FE");
        add(NuminaConstants.TOOLTIP_PRESS_SHIFT, "החזק SHIFT למידע נוסף.");
        add(NuminaConstants.TOOLTIP_CHANGE_MODES, "שינוי מצבים: לחץ והחזק את מספר המשבצת בסרגל המהיר שבה נמצא אגרוף הכוח.");
        add(NuminaConstants.TOOLTIP_ENERGY, "אנרגיה: ");
        add(NuminaConstants.TOOLTIP_NO_MODULES, "אין מודולים מותקנים! פריט זה חסר תועלת עד שתוסיף מודולים בשולחן השיפורים.");
        add(NuminaConstants.TOOLTIP_INSTALLED_MODULES, "מודולים מותקנים:");
        add(NuminaConstants.TOOLTIP_MODE, "מצב: ");
    }

    @Override
    public void addModules() {
        add(NuminaItems.BATTERY_1.get(), "סוללה בסיסית");
        addItemDescriptions(NuminaItems.BATTERY_1.get(), "שלב סוללה כדי לאפשר לפריט לאגור אנרגיה.");

        add(NuminaItems.BATTERY_2.get(), "סוללה מתקדמת");
        addItemDescriptions(NuminaItems.BATTERY_2.get(), "שלב סוללה כדי לאפשר לפריט לאגור אנרגיה.");

        add(NuminaItems.BATTERY_3.get(), "סוללת עילית");
        addItemDescriptions(NuminaItems.BATTERY_3.get(), "שלב את הסוללה המתקדמת ביותר לאגירת כמות עצומה של אנרגיה.");

        add(NuminaItems.BATTERY_4.get(), "סוללה אולטימטיבית");
        addItemDescriptions(NuminaItems.BATTERY_4.get(), "מתקן אחסון אנרגיה ניסיוני מתקדם, כעת כמעט ללא סיכוי להתפוצץ (אנחנו חושבים). למרות השמועות, הוא אינו מבוסס על טכנולוגיה חייזרית גנובה.");
    }

    @Override
    public void addComponents() {
        add(NuminaItems.ARTIFICIAL_MUSCLE.get(), "שריר מלאכותי");
        addItemDescriptions(NuminaItems.ARTIFICIAL_MUSCLE.get(), "שריר מלאכותי חשמלי, בעל טווח תנועה קטן יותר משריר אנושי אך חזק ממנו בסדרי גודל.");

        add(NuminaItems.CARBON_MYOFIBER.get(), "מיובסיב פחמן");
        addItemDescriptions(NuminaItems.CARBON_MYOFIBER.get(), "צרור קטן של סיבי פחמן, מזוקק לשימוש בשרירים מלאכותיים.");

        add(NuminaItems.CAPACITOR_1.get(), "קבל Mk1");
        addItemDescriptions(NuminaItems.CAPACITOR_1.get(), "קבל בסיסי ביותר.");

        add(NuminaItems.CAPACITOR_2.get(), "קבל Mk2");
        addItemDescriptions(NuminaItems.CAPACITOR_2.get(), "קבל משופר במקצת.");

        add(NuminaItems.CAPACITOR_3.get(), "קבל Mk3");
        addItemDescriptions(NuminaItems.CAPACITOR_3.get(), "קבל משופר משמעותית.");
        add(NuminaItems.CAPACITOR_4.get(), "קבל Mk4");
        addItemDescriptions(NuminaItems.CAPACITOR_4.get(), "קבל משופר באופן קיצוני וחזק במיוחד.");
        add(NuminaItems.COMPUTER_CHIP.get(), "שבב מחשב");
        addItemDescriptions(NuminaItems.COMPUTER_CHIP.get(), "מעגל בקרה משודרג המכיל מעבד המסוגל לחישובים מתקדמים יותר.");
        add(NuminaItems.CONTROL_CIRCUIT_1.get(), "מעגל בקרה פרימיטיבי");
        addItemDescriptions(NuminaItems.CONTROL_CIRCUIT_1.get(), "אתה בטוח שהדבר הזה באמת יעבוד? זה אמור לעשן ככה?");
        add(NuminaItems.CONTROL_CIRCUIT_2.get(), "מעגל בקרה אב-טיפוס");
        addItemDescriptions(NuminaItems.CONTROL_CIRCUIT_2.get(), "הו, תראה. עכשיו זה בערך עובד.");
        add(NuminaItems.CONTROL_CIRCUIT_3.get(), "מעגל בקרה אב-טיפוס Mk2");
        addItemDescriptions(NuminaItems.CONTROL_CIRCUIT_3.get(), "מיקרו-בקר פשוט הניתן לחיבור לרשת לתיאום רכיב בודד.");
        add(NuminaItems.CONTROL_CIRCUIT_4.get(), "מעגל בקרה");
        addItemDescriptions(NuminaItems.CONTROL_CIRCUIT_4.get(), "מיקרו-בקר מתקדם ביותר הניתן לחיבור לרשת.");
        add(NuminaItems.FIELD_EMITTER.get(), "פולט שדה כוח");
        addItemDescriptions(NuminaItems.FIELD_EMITTER.get(), "מכשיר מתקדם המתמרן ישירות שדות אלקטרומגנטיים וכבידתיים באזור.");
        add(NuminaItems.GLIDER_WING.get(), "כנף דאון");
        addItemDescriptions(NuminaItems.GLIDER_WING.get(), "כנף אווירודינמית קלת משקל עם אלקטרומגנט לפריסה וקיפול מהירים.");
        add(NuminaItems.ION_THRUSTER.get(), "מנוע יונים");
        addItemDescriptions(NuminaItems.ION_THRUSTER.get(), "למעשה מאיץ חלקיקים זעיר. מאיץ יונים לכמעט מהירות האור כדי ליצור דחף.");
        add(NuminaItems.LASER_EMITTER.get(), "פולט הולוגרמה");
        addItemDescriptions(NuminaItems.LASER_EMITTER.get(), "מערך לייזר רב-צבעי שיכול לשנות בזול את המראה של חפצים.");
        add(NuminaItems.MAGNET.get(), "מגנט");
        addItemDescriptions(NuminaItems.MAGNET.get(), "מכשיר מתכתי היוצר שדה מגנטי המושך פריטים לעבר השחקן.");
        add(NuminaItems.MYOFIBER_GEL.get(), "ג'ל מיובסיבים");
        addItemDescriptions(NuminaItems.MYOFIBER_GEL.get(), "משחה מוליכה סמיכה, מושלמת למילוי בין מיובסיבים בשריר מלאכותי.");
        add(NuminaItems.PLATING_IRON.get(), "לוח ברזל");
        addItemDescriptions(NuminaItems.PLATING_IRON.get(), "רכיב יצירה מבני העשוי ברזל ומשמש ליצירת מודולים מסוימים.");
        add(NuminaItems.PLATING_DIAMOND.get(), "לוח יהלום");
        addItemDescriptions(NuminaItems.PLATING_DIAMOND.get(), "רכיב יצירה מבני העשוי יהלום ומשמש ליצירת מודולים מסוימים.");
        add(NuminaItems.PLATING_NETHERITE.get(), "לוח נדרייט");
        addItemDescriptions(NuminaItems.PLATING_NETHERITE.get(), "רכיב יצירה מבני העשוי נדרייט ומשמש ליצירת מודולים מסוימים.");
        add(NuminaItems.PARACHUTE.get(), "מצנח");
        addItemDescriptions(NuminaItems.PARACHUTE.get(), "מצנח פשוט לשימוש חוזר הניתן לפריסה ולאיסוף באוויר.");
        add(NuminaItems.RUBBER_HOSE.get(), "צינור גומי מבודד");
        addItemDescriptions(NuminaItems.RUBBER_HOSE.get(), "צינור גומי מבודד היטב המסוגל לעמוד בחום או קור קיצוניים.");
        add(NuminaItems.SERVO.get(), "מנוע סרוו");
        addItemDescriptions(NuminaItems.SERVO.get(), "סוג מיוחד של מנוע המשתמש באות מאופנן-דופק לביצוע תנועות מדויקות ביותר.");
        add(NuminaItems.SOLAR_PANEL.get(), "פאנל סולארי");
        addItemDescriptions(NuminaItems.SOLAR_PANEL.get(), "מכשיר רגיש לאור המפיק חשמל מהשמש.");
        add(NuminaItems.SOLENOID.get(), "סולנואיד");
        addItemDescriptions(NuminaItems.SOLENOID.get(), "חוטים המלופפים סביב ליבה פרומגנטית יוצרים אלקטרומגנט בסיסי.");
        add(NuminaItems.WIRING_COPPER.get(), "חיווט נחושת");
        addItemDescriptions(NuminaItems.WIRING_COPPER.get(), "חיווט מיוחד בעל קיבולת מתח גבוהה ודיוק רב, הנחוץ לאלקטרוניקה הרגישה בשריון כוח.");
        add(NuminaItems.WIRING_GOLD.get(), "חיווט זהב");
        addItemDescriptions(NuminaItems.WIRING_GOLD.get(), "חיווט מיוחד במינו בעל קיבולת מתח גבוהה ודיוק רב, הנחוץ לאלקטרוניקה הרגישה בשריון כוח.");
    }
    @Override
    public void addItemUpgrades() {
        add(NuminaItems.TIER_2_SMITHING_UPGRADE_TEMPLATE.get(), "שדרוג נפחות דרגה 2");
        addItemDescriptions(NuminaItems.TIER_2_SMITHING_UPGRADE_TEMPLATE.get(), "משמש לשדרוג מודולים ופריטים מודולריים מסוימים מדרגה 1 לדרגה 2.");
        add(NuminaItems.TIER_3_SMITHING_UPGRADE_TEMPLATE.get(), "שדרוג נפחות דרגה 3");
        addItemDescriptions(NuminaItems.TIER_3_SMITHING_UPGRADE_TEMPLATE.get(), "משמש לשדרוג מודולים ופריטים מודולריים מסוימים מדרגה 2 לדרגה 3.");
        add(NuminaItems.TIER_4_SMITHING_UPGRADE_TEMPLATE.get(), "שדרוג נפחות דרגה 4");
        addItemDescriptions(NuminaItems.TIER_4_SMITHING_UPGRADE_TEMPLATE.get(), "משמש לשדרוג מודולים ופריטים מודולריים מסוימים מדרגה 3 לדרגה 4.");
    }
    @Override
    public void addModuleCategories() {
        add(ModuleCategory.NONE.getTranslationKey(), "ללא");
        add(ModuleCategory.DEBUG.getTranslationKey(), "מודולי ניפוי שגיאות");
        add(ModuleCategory.ARMOR.getTranslationKey(), "מודולי שריון");
        add(ModuleCategory.ENERGY_STORAGE.getTranslationKey(), "אחסון אנרגיה");
        add(ModuleCategory.ENERGY_GENERATION.getTranslationKey(), "ייצור אנרגיה");
        add(ModuleCategory.FLUID_STORAGE.getTranslationKey(), "אחסון נוזלים");
        add(ModuleCategory.TOOL.getTranslationKey(), "כלי");
        add(ModuleCategory.AXE.getTranslationKey(), "גרזן");
        add(ModuleCategory.HOE.getTranslationKey(), "מעדר");
        add(ModuleCategory.PICKAXE.getTranslationKey(), "מכוש");
        add(ModuleCategory.SHOVEL.getTranslationKey(), "את חפירה");
        add(ModuleCategory.WEAPON.getTranslationKey(), "נשק");
        add(ModuleCategory.MOVEMENT.getTranslationKey(), "תנועה");
        add(ModuleCategory.COSMETIC.getTranslationKey(), "קוסמטיקה");
        add(ModuleCategory.VISION.getTranslationKey(), "ראייה");
        add(ModuleCategory.ENVIRONMENTAL.getTranslationKey(), "סביבה");
        add(ModuleCategory.SPECIAL.getTranslationKey(), "מיוחד");
        add(ModuleCategory.MINING_ENHANCEMENT.getTranslationKey(), "שיפור כרייה");
        add(ModuleCategory.MINING_ENCHANTMENT.getTranslationKey(), "כישוף כרייה");
    }
    @Override
    public void addConfig() {
        add(NuminaConstants.CONFIG_USE_FOV_FIX, "השתמש בתיקון שדה ראייה");
        add(NuminaConstants.CONFIG_USE_FOV_NORMALIZE, "נרמל שדה ראייה");
        add(NuminaConstants.CONFIG_FOV_FIX_DEAULT_STATE, "מצב ברירת מחדל של תיקון שדה ראייה");
        add(NuminaConstants.CONFIG_USE_SOUNDS, "השתמש בצלילים");
        add(NuminaConstants.CONFIG_DEBUGGING_INFO, "הפעל מידע ניפוי שגיאות");
    }
}
