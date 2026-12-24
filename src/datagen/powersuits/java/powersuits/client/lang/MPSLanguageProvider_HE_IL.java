package powersuits.client.lang;

import lehjr.powersuits.common.constants.MPSConstants;
import lehjr.powersuits.common.registration.MPSBlocks;
import lehjr.powersuits.common.registration.MPSItems;
import net.minecraft.data.PackOutput;

public class MPSLanguageProvider_HE_IL extends AbstractLangageProviderMPS {
    public MPSLanguageProvider_HE_IL(PackOutput output) {
        super(output, MPSConstants.MOD_ID, "he_il");
    }

    @Override
    public void addItemGroup() {
        add(MPSConstants.CREATIVE_TAB_TRANSLATION_KEY, "Modular Powersuits");
    }

    @Override
    public void addModularItems() {
        add(MPSItems.POWER_ARMOR_HELMET_1.get(), "קסדת שריון כוח 1");
        add(MPSItems.POWER_ARMOR_HELMET_2.get(), "קסדת שריון כוח 2");
        add(MPSItems.POWER_ARMOR_HELMET_3.get(), "קסדת שריון כוח 3");
        add(MPSItems.POWER_ARMOR_HELMET_4.get(), "קסדת שריון כוח 4");

        add(MPSItems.POWER_ARMOR_CHESTPLATE_1.get(), "שריון חזה כוח 1");
        add(MPSItems.POWER_ARMOR_CHESTPLATE_2.get(), "שריון חזה כוח 2");
        add(MPSItems.POWER_ARMOR_CHESTPLATE_3.get(), "שריון חזה כוח 3");
        add(MPSItems.POWER_ARMOR_CHESTPLATE_4.get(), "שריון חזה כוח 4");

        add(MPSItems.POWER_ARMOR_LEGGINGS_1.get(), "מכנסי שריון כוח 1");
        add(MPSItems.POWER_ARMOR_LEGGINGS_2.get(), "מכנסי שריון כוח 2");
        add(MPSItems.POWER_ARMOR_LEGGINGS_3.get(), "מכנסי שריון כוח 3");
        add(MPSItems.POWER_ARMOR_LEGGINGS_4.get(), "מכנסי שריון כוח 4");

        add(MPSItems.POWER_ARMOR_BOOTS_1.get(), "מגפי שריון כוח 1");
        add(MPSItems.POWER_ARMOR_BOOTS_2.get(), "מגפי שריון כוח 2");
        add(MPSItems.POWER_ARMOR_BOOTS_3.get(), "מגפי שריון כוח 3");
        add(MPSItems.POWER_ARMOR_BOOTS_4.get(), "מגפי שריון כוח 4");

        add(MPSItems.POWER_FIST_1.get(), "אגרוף כוח 1");
        add(MPSItems.POWER_FIST_2.get(), "אגרוף כוח 2");
        add(MPSItems.POWER_FIST_3.get(), "אגרוף כוח 3");
        add(MPSItems.POWER_FIST_4.get(), "אגרוף כוח 4");
    }

    @Override
    public void addModules() {
        // Armor =======================================================================================
        add(MPSItems.IRON_PLATING_MODULE.get(), "ציפוי ברזל");
        addItemDescriptions(MPSItems.IRON_PLATING_MODULE.get(), "ציפוי ברזל הוא כבד אך מספק מעט יותר הגנה.");

        add(MPSItems.DIAMOND_PLATING_MODULE.get(), "ציפוי יהלום");
        addItemDescriptions(MPSItems.DIAMOND_PLATING_MODULE.get(), "ציפוי יהלום קשה ויקר יותר לייצור, אך מספק הגנה טובה יותר.");

        add(MPSItems.NETHERITE_PLATING_MODULE.get(), "ציפוי נדרייט");
        addItemDescriptions(MPSItems.NETHERITE_PLATING_MODULE.get(), "ציפוי שריון עשוי מנדרייט.");

        add(MPSItems.ENERGY_SHIELD_MODULE.get(), "מגן אנרגיה");
        addItemDescriptions(MPSItems.ENERGY_SHIELD_MODULE.get(), "מגני אנרגיה קלים בהרבה מציפוי, אך צורכים אנרגיה.");

        // Cosmetic ====================================================================================
        add(MPSItems.TRANSPARENT_ARMOR_MODULE.get(), "שריון שקוף");
        addItemDescriptions(MPSItems.TRANSPARENT_ARMOR_MODULE.get(), "הופך את הפריט לשקוף, כך שתוכל להציג את הסקין שלך מבלי לאבד הגנת שריון.");

        // Energy Generation ===========================================================================
        add(MPSItems.COMBUSTION_GENERATOR_MODULE.get(), "גנרטור פחם");
        addItemDescriptions(MPSItems.COMBUSTION_GENERATOR_MODULE.get(), "מייצר אנרגיה מדלקים מוצקים.");

        add(MPSItems.SOLAR_GENERATOR_MODULE_1.get(), "גנרטור סולארי 1");
        addItemDescriptions(MPSItems.SOLAR_GENERATOR_MODULE_1.get(), "תן לשמש להניע את ההרפתקאות שלך.");

        add(MPSItems.SOLAR_GENERATOR_MODULE_2.get(), "גנרטור סולארי 2");
        addItemDescriptions(MPSItems.SOLAR_GENERATOR_MODULE_2.get(), "תן לשמש להניע את ההרפתקאות שלך.");

        add(MPSItems.SOLAR_GENERATOR_MODULE_3.get(), "גנרטור סולארי 3");
        addItemDescriptions(MPSItems.SOLAR_GENERATOR_MODULE_3.get(), "תן לשמש להניע את ההרפתקאות שלך.");

        add(MPSItems.SOLAR_GENERATOR_MODULE_4.get(), "גנרטור סולארי 4");
        addItemDescriptions(MPSItems.SOLAR_GENERATOR_MODULE_4.get(), "תן לשמש להניע את ההרפתקאות שלך.");

        add(MPSItems.KINETIC_GENERATOR_MODULE.get(), "גנרטור קינטי");
        addItemDescriptions(MPSItems.KINETIC_GENERATOR_MODULE.get(), "מייצר אנרגיה מהתנועה שלך.");

        add(MPSItems.THERMAL_GENERATOR_MODULE_1.get(), "גנרטור תרמי 1");
        addItemDescriptions(MPSItems.THERMAL_GENERATOR_MODULE_1.get(), "מייצר אנרגיה מכמויות חום קיצוניות.");

        add(MPSItems.THERMAL_GENERATOR_MODULE_2.get(), "גנרטור תרמי 2");
        addItemDescriptions(MPSItems.THERMAL_GENERATOR_MODULE_2.get(), "מייצר אנרגיה מכמויות חום קיצוניות.");

        add(MPSItems.THERMAL_GENERATOR_MODULE_3.get(), "גנרטור תרמי 3");
        addItemDescriptions(MPSItems.THERMAL_GENERATOR_MODULE_3.get(), "מייצר אנרגיה מכמויות חום קיצוניות.");

        add(MPSItems.THERMAL_GENERATOR_MODULE_4.get(), "גנרטור תרמי 4");
        addItemDescriptions(MPSItems.THERMAL_GENERATOR_MODULE_4.get(), "מייצר אנרגיה מכמויות חום קיצוניות.");

        // Environmental ===============================================================================
        add(MPSItems.AUTO_FEEDER_MODULE.get(), "מזין אוטומטי");
        addItemDescriptions(MPSItems.AUTO_FEEDER_MODULE.get(), "בכל פעם שתהיה רעב, מודול זה ייקח את פריט המזון השמאלי-תחתון ביותר מהמלאי שלך, יאכיל אותך וישמור את השאר להמשך.");

        add(MPSItems.COOLANT_TANK_MODULE_1.get(), "מיכל נוזל קירור 1");
        addItemDescriptions(MPSItems.COOLANT_TANK_MODULE_1.get(), "מגביר את תפוקת הגנרטורים התרמיים ומספק קירור חירום.");

        add(MPSItems.COOLANT_TANK_MODULE_2.get(), "מיכל נוזל קירור 2");
        addItemDescriptions(MPSItems.COOLANT_TANK_MODULE_2.get(), "מגביר את תפוקת הגנרטורים התרמיים ומספק קירור חירום.");

        add(MPSItems.COOLANT_TANK_MODULE_3.get(), "מיכל נוזל קירור 3");
        addItemDescriptions(MPSItems.COOLANT_TANK_MODULE_3.get(), "מגביר את תפוקת הגנרטורים התרמיים ומספק קירור חירום.");

        add(MPSItems.COOLANT_TANK_MODULE_4.get(), "מיכל נוזל קירור 4");
        addItemDescriptions(MPSItems.COOLANT_TANK_MODULE_4.get(), "מגביר את תפוקת הגנרטורים התרמיים ומספק קירור חירום.");

        add(MPSItems.MOB_REPULSOR_MODULE.get(), "דוחה יצורים");
        addItemDescriptions(MPSItems.MOB_REPULSOR_MODULE.get(), "דוחף יצורים הרחק ממך כשהוא מופעל, אך צורך אנרגיה ברציפות. מומלץ מאוד להגדיר למודול זה מקש קיצור בגלל צריכת האנרגיה הגבוהה.");

        add(MPSItems.WATER_ELECTROLYZER_MODULE.get(), "מפרק מים באלקטרוליזה");
        addItemDescriptions(MPSItems.WATER_ELECTROLYZER_MODULE.get(), "כאשר נגמר לך האוויר, מודול זה יחשמל את המים סביבך וייצור בועת אוויר קטנה לנשימה.");

        // Mining Enchantments =========================================================================
        add(MPSItems.AQUA_AFFINITY_MODULE.get(), "זיקה למים");
        addItemDescriptions(MPSItems.AQUA_AFFINITY_MODULE.get(), "מפחית את עונש המהירות בעת שימוש בכלי שלך מתחת למים.");

        add(MPSItems.SILK_TOUCH_MODULE.get(), "כישוף מגע משי");
        addItemDescriptions(MPSItems.SILK_TOUCH_MODULE.get(), "מודול המעניק את כישוף מגע משי.");

        add(MPSItems.FORTUNE_MODULE.get(), "כישוף מזל");
        addItemDescriptions(MPSItems.FORTUNE_MODULE.get(), "מודול המעניק את כישוף המזל.");

        // Mining Enhancements =========================================================================
        add(MPSItems.VEIN_MINER_MODULE.get(), "כורה עורקים");
        addItemDescriptions(MPSItems.VEIN_MINER_MODULE.get(), "מודול לכריית עורקי עפרות.");

        add(MPSItems.TUNNEL_BORE_MODULE.get(), "מקדח מנהרות");
        addItemDescriptions(MPSItems.TUNNEL_BORE_MODULE.get(), "מודול המאפשר למודול המכוש לכרות אזור של 5x5 בלוקים בו-זמנית.");

        add(MPSItems.SELECTIVE_MINER_MODULE.get(), "כורה סלקטיבי");
        addItemDescriptions(MPSItems.SELECTIVE_MINER_MODULE.get(), "שובר בלוקים בדומה לכורה העורקים, אך באופן סלקטיבי. לחץ Shift וקליק לבחירת סוג הבלוק.");

        // Movement ====================================================================================
        add(MPSItems.BLINK_DRIVE_MODULE.get(), "מנוע הבזק");
        addItemDescriptions(MPSItems.BLINK_DRIVE_MODULE.get(), "הגע מנקודה א' לנקודה ג' דרך נקודה ב', כאשר נקודה ב' היא קיפול במרחב ובזמן.");

        add(MPSItems.CLIMB_ASSIST_MODULE.get(), "סיוע בטיפוס");
        addItemDescriptions(MPSItems.CLIMB_ASSIST_MODULE.get(), "זוג מנועי סרוו ייעודיים המאפשרים לך לטפס בקלות מדרגות בגובה מטר אחד.");

        add(MPSItems.DIMENSIONAL_RIFT_MODULE.get(), "מחולל קרע בין-ממדי");
        addItemDescriptions(MPSItems.DIMENSIONAL_RIFT_MODULE.get(), "יוצר קרע ברצף המרחב-זמן שישגר את השחקן לקואורדינטות היחסיות שלו בנת'ר או בעולם העליון.");

        add(MPSItems.FLIGHT_CONTROL_MODULE.get(), "בקרת טיסה");
        addItemDescriptions(MPSItems.FLIGHT_CONTROL_MODULE.get(), "מעגל בקרה משולב שיעזור לך לעוף טוב יותר. לחץ Z כדי לרדת.");

        add(MPSItems.GLIDER_MODULE.get(), "דאון");
        addItemDescriptions(MPSItems.GLIDER_MODULE.get(), "חבר כנפיים כדי להפוך נפילה לתנופה קדימה. לחץ התגנבות + קדימה בזמן נפילה להפעלה.");

        add(MPSItems.JET_BOOTS_MODULE.get(), "מגפי סילון");
        addItemDescriptions(MPSItems.JET_BOOTS_MODULE.get(), "מגפי סילון אינם חזקים כמו תרמיל ריחוף, אך הם חזקים מספיק כדי להתגבר על כוח הכבידה.");

        add(MPSItems.JETPACK_MODULE.get(), "תרמיל ריחוף");
        addItemDescriptions(MPSItems.JETPACK_MODULE.get(), "תרמיל ריחוף מאפשר לך לקפוץ ללא הגבלה, או לפחות עד שתיגמר לך האנרגיה.");

        add(MPSItems.JUMP_ASSIST_MODULE.get(), "סיוע בקפיצה");
        addItemDescriptions(MPSItems.JUMP_ASSIST_MODULE.get(), "סט נוסף של מנועי סרוו שיעזור לך לקפוץ גבוה יותר.");

        add(MPSItems.PARACHUTE_MODULE.get(), "מצנח");
        addItemDescriptions(MPSItems.PARACHUTE_MODULE.get(), "הוסף מצנח כדי להאט את הירידה שלך. הפעל על ידי לחיצה על התגנבות (ברירת מחדל Shift) באוויר.");

        add(MPSItems.SHOCK_ABSORBER_MODULE.get(), "בולם זעזועים");

        addItemDescriptions(MPSItems.SHOCK_ABSORBER_MODULE.get(), "בעזרת מנועי סרוו, קפיצים וריפוד, תוכל לבטל חלק מנזקי הנפילה.");
        add(MPSItems.SPRINT_ASSIST_MODULE.get(), "סיוע בריצה");
        addItemDescriptions(MPSItems.SPRINT_ASSIST_MODULE.get(), "סט מנועי סרוו שיעזור לך לרוץ מהר יותר (לחיצה כפולה קדימה) וללכת מהר יותר.");
        add(MPSItems.SWIM_ASSIST_MODULE.get(), "האצת שחייה");
        addItemDescriptions(MPSItems.SWIM_ASSIST_MODULE.get(), "על ידי התאמת מנוע יונים לשימוש תת-ימי, תוכל להוסיף דחף קדימה (או אחורה) מתחת למים.");
        // Special =====================================================================================
        add(MPSItems.ACTIVE_CAMOUFLAGE_MODULE.get(), "הסוואה פעילה");
        addItemDescriptions(MPSItems.ACTIVE_CAMOUFLAGE_MODULE.get(), "פולט הולוגרמה של סביבתך כדי להפוך אותך לכמעט בלתי נראה.");
        add(MPSItems.MAGNET_MODULE.get(), "מגנט");
        addItemDescriptions(MPSItems.MAGNET_MODULE.get(), "יוצר שדה מגנטי חזק מספיק כדי למשוך פריטים אל השחקן. אזהרה: מודול זה צורך אנרגיה ברציפות. כבה אותו כשאינו בשימוש.");
        add(MPSItems.PIGLIN_PACIFICATION_MODULE.get(), "מודול הרגעת פיגלינים");
        addItemDescriptions(MPSItems.PIGLIN_PACIFICATION_MODULE.get(), "מודול פשוט שהופך פיגלינים לנייטרליים כאילו אתה לובש שריון זהב.");
        // Vision ======================================================================================
        add(MPSItems.BINOCULARS_MODULE.get(), "משקפת");
        addItemDescriptions(MPSItems.BINOCULARS_MODULE.get(), "עם כל הבעיות שפקדו את OptiFine לאחרונה, החלטת לקחת את יכולת הזום לידיים שלך.");
        add(MPSItems.NIGHTVISION_MODULE.get(), "ראיית לילה");
        addItemDescriptions(MPSItems.NIGHTVISION_MODULE.get(), "משקפי ראייה מוגברת שיעזרו לך לראות בלילה ומתחת למים.");
        // Tools =======================================================================================
        add(MPSItems.STONE_AXE_MODULE.get(), "מודול גרזן אבן");
        addItemDescriptions(MPSItems.STONE_AXE_MODULE.get(), "פרימיטיבי, אבל עושה את העבודה.");
        add(MPSItems.IRON_AXE_MODULE.get(), "מודול גרזן ברזל");
        addItemDescriptions(MPSItems.IRON_AXE_MODULE.get(), "שיפור לעומת אבן.");
        add(MPSItems.DIAMOND_AXE_MODULE.get(), "מודול גרזן יהלום");
        addItemDescriptions(MPSItems.DIAMOND_AXE_MODULE.get(), "שיפור לעומת ברזל.");
        add(MPSItems.NETHERITE_AXE_MODULE.get(), "מודול גרזן נדרייט");
        addItemDescriptions(MPSItems.NETHERITE_AXE_MODULE.get(), "הכי טוב שיש.");
        add(MPSItems.FLINT_AND_STEEL_MODULE.get(), "מצית צור ופלדה");
        addItemDescriptions(MPSItems.FLINT_AND_STEEL_MODULE.get(), "מצית נייד היוצר אש באמצעות כוח האנרגיה.");
        add(MPSItems.STONE_ROTOTILLER_MODULE.get(), "מודול מעדר אבן");
        addItemDescriptions(MPSItems.STONE_ROTOTILLER_MODULE.get(), "תוסף חרישה אוטומטי המקל על עיבוד שטחי אדמה נרחבים בבת אחת.");
        add(MPSItems.IRON_ROTOTILLER_MODULE.get(), "מודול מעדר ברזל");
        addItemDescriptions(MPSItems.IRON_ROTOTILLER_MODULE.get(), "תוסף חרישה אוטומטי המקל על עיבוד שטחי אדמה נרחבים בבת אחת.");
        add(MPSItems.DIAMOND_ROTOTILLER_MODULE.get(), "מודול מעדר יהלום");
        addItemDescriptions(MPSItems.DIAMOND_ROTOTILLER_MODULE.get(), "תוסף חרישה אוטומטי המקל על עיבוד שטחי אדמה נרחבים בבת אחת.");
        add(MPSItems.NETHERITE_ROTOTILLER_MODULE.get(), "מודול מעדר נדרייט");
        addItemDescriptions(MPSItems.NETHERITE_ROTOTILLER_MODULE.get(), "תוסף חרישה אוטומטי המקל על עיבוד שטחי אדמה נרחבים בבת אחת.");
        add(MPSItems.LEAF_BLOWER_MODULE.get(), "מפוח עלים");
        addItemDescriptions(MPSItems.LEAF_BLOWER_MODULE.get(), "יוצר זרם אוויר חזק כדי להעיף צמחים מהקרקע ועלים מעצים.");
        add(MPSItems.LUX_CAPACITOR_MODULE.get(), "קבל לוקס");
        addItemDescriptions(MPSItems.LUX_CAPACITOR_MODULE.get(), "שגר מספר כמעט בלתי מוגבל של מקורות אור אטרקטיביים אל הקיר.");
        add(MPSItems.STONE_PICKAXE_MODULE.get(), "מודול מכוש אבן");
        addItemDescriptions(MPSItems.STONE_PICKAXE_MODULE.get(), "מודול הכרייה הבסיסי ביותר שתוכל לייצר.");
        add(MPSItems.IRON_PICKAXE_MODULE.get(), "מודול מכוש ברזל");
        addItemDescriptions(MPSItems.IRON_PICKAXE_MODULE.get(), "מודול כרייה מתקדם מעט יותר.");
        add(MPSItems.DIAMOND_PICKAXE_MODULE.get(), "מודול מכוש יהלום");
        addItemDescriptions(MPSItems.DIAMOND_PICKAXE_MODULE.get(), "מודול כרייה מתקדם מאוד.");
        add(MPSItems.NETHERITE_PICKAXE_MODULE.get(), "מודול מכוש נדרייט");
        addItemDescriptions(MPSItems.NETHERITE_PICKAXE_MODULE.get(), "מודול כרייה מהדרגה הגבוהה ביותר.");
        add(MPSItems.SHEARS_MODULE.get(), "מספריים");
        addItemDescriptions(MPSItems.SHEARS_MODULE.get(), "חותך דרך עלים, צמר וקריפרים כאחד.");
        add(MPSItems.STONE_SHOVEL_MODULE.get(), "מודול את חפירה מאבן");
        addItemDescriptions(MPSItems.STONE_SHOVEL_MODULE.get(), "אתי חפירה טובים לחומרים רכים כמו עפר וחול.");
        add(MPSItems.IRON_SHOVEL_MODULE.get(), "מודול את חפירה מברזל");
        addItemDescriptions(MPSItems.IRON_SHOVEL_MODULE.get(), "אתי חפירה טובים לחומרים רכים כמו עפר וחול.");
        add(MPSItems.DIAMOND_SHOVEL_MODULE.get(), "מודול את חפירה מיהלום");
        addItemDescriptions(MPSItems.DIAMOND_SHOVEL_MODULE.get(), "אתי חפירה טובים לחומרים רכים כמו עפר וחול.");
        add(MPSItems.NETHERITE_SHOVEL_MODULE.get(), "מודול את חפירה מנדרייט");
        addItemDescriptions(MPSItems.NETHERITE_SHOVEL_MODULE.get(), "אתי חפירה טובים לחומרים רכים כמו עפר וחול.");
        // Weapons =====================================================================================
        add(MPSItems.BLADE_LAUNCHER_MODULE.get(), "משגר להבים");
        addItemDescriptions(MPSItems.BLADE_LAUNCHER_MODULE.get(), "משגר להב מסתובב קטלני (או לגזיזה).");
        add(MPSItems.LIGHTNING_SUMMONER_MODULE.get(), "מזמן ברקים");
        addItemDescriptions(MPSItems.LIGHTNING_SUMMONER_MODULE.get(), "מאפשר לך לזמן ברקים תמורת עלות אנרגיה גבוהה.");
        add(MPSItems.MELEE_ASSIST_MODULE.get(), "סיוע קפא\"פ");
        addItemDescriptions(MPSItems.MELEE_ASSIST_MODULE.get(), "תוסף פשוט בהרבה שהופך את מכות כלי הכוח שלך לחזקות יותר.");
        add(MPSItems.PLASMA_CANNON_MODULE.get(), "תותח פלזמה");
        addItemDescriptions(MPSItems.PLASMA_CANNON_MODULE.get(), "משתמש בקשתות חשמליות בשדה בלימה כדי לחמם אוויר לפלזמה ולשגר אותו לעבר אויבים.");
        add(MPSItems.RAILGUN_MODULE.get(), "תותח מסילה");
        addItemDescriptions(MPSItems.RAILGUN_MODULE.get(), "מכלול המאיץ קליע למהירויות על-קוליות באמצעות כוח מגנטי. רתע כבד.");
        add(MPSItems.SONIC_WEAPON_MODULE.get(), "נשק קולי");
        addItemDescriptions(MPSItems.SONIC_WEAPON_MODULE.get(), "הכוח של שומר המקדש בכף ידך.");
    }
    @Override
    public void addBlocks() {
        add(MPSBlocks.LUX_CAPACITOR_BLOCK.get(), "קבל לוקס");
        add(MPSBlocks.TINKER_TABLE_BLOCK.get(), "שולחן שיפורים לשריון כוח");
    }
    @Override
    public void addGui() {
        add(MPSConstants.GUI_ARMOR, "שריון");
        add(MPSConstants.GUI_COLOR_PREFIX, "צבע:");
        add(MPSConstants.GUI_COMPATIBLE_MODULES, "מודולים תואמים");
        add(MPSConstants.GUI_ENERGY_STORAGE, "אחסון אנרגיה");
        add(MPSConstants.GUI_EQUIPPED_TOTALS, "סיכום ציוד");
        add(MPSConstants.GUI_INSTALL, "התקן");
        add(MPSConstants.GUI_INSTALL_DESC, "מתקין את המודול בפריט הנבחר");
        add("gui." + MPSConstants.MOD_ID + ".installed.modules", "מודולים מותקנים");
        add("gui." + MPSConstants.MOD_ID + ".line1", "לא נמצאו פריטי Modular Powersuit \n במלאי. צור כמה!");
        add("gui." + MPSConstants.MOD_ID + ".showOnHud", "הצג על המסך:");
        add(MPSConstants.GUI_INSTALL_SALVAGE, "התקנה/פירוק");
        add("gui." + MPSConstants.MOD_ID + ".tab.keybinds", "מקשי קיצור");
        add("gui." + MPSConstants.MOD_ID + ".tab.module.tweak", "כוונון מודולים");
        add("gui." + MPSConstants.MOD_ID + ".tab.visual", "מראה");
        add("gui." + MPSConstants.MOD_ID + ".tinker", "שיפורים");
        add("gui." + MPSConstants.MOD_ID + ".modularitem.inventory", "מלאי פריט מודולרי");
    }
    @Override
    public void addKeybinds() {
        add("key.categories.powersuits.general", "Modular Powersuits כללי");
        addKeybinding("goDownKey", "רד למטה");
        addKeybinding("cycleToolBackward", "החלף כלי אחורה (MPS)");
        addKeybinding("cycleToolForward", "החלף כלי קדימה (MPS)");
        addKeybinding("toggleModule", "הפעל/כבה %s");
        addKeybinding("openKeybindGUI", "פתח ממשק מקשי קיצור");
        addKeybinding("openCosmeticGUI", "פתח ממשק קוסמטיקה");
        addKeybinding("openModuleTweakGUI", "פתח ממשק כוונון מודולים");
        addKeybinding("openInstallSalvageGUI", "פתח ממשק התקנה/פירוק");
    }
    void addKeybinding(String name, String description) {
        add("keybinding." + MPSConstants.MOD_ID + "." + name, description);
    }
    @Override
    public void addModels() {
        add("javaModel.head.Head.partName", "ראש");
        add("javaModel.chest.Body.partName", "גוף");
        add("javaModel.chest.partName.partName", "חזה");
        add("javaModel.chest.LeftArm.partName", "זרוע שמאל");
        add("javaModel.chest.RightArm.partName", "זרוע ימין");
        add("javaModel.legs.partName", "רגליים");
        add("javaModel.legs.LeftLeg.partName", "רגל שמאל");
        add("javaModel.legs.RightLeg.partName", "רגל ימין");
        add("javaModel.feet.partName", "כפות רגליים");
        add("javaModel.feet.LeftFoot.partName", "כף רגל שמאל");
        add("javaModel.feet.RightFoot.partName", "כף רגל ימין");
        add("javaModel.citizenjoe_armorskin.specName", "סקין שריון Citizen Joe");
        add("javaModel.default_armorskin.specName", "סקין שריון ברירת מחדל");
        add("javaModel.powerfist.specName", "אגרוף כוח");
        addPowerfistPart("mainarm", "זרוע ראשית");
        addPowerfistPart("armorright", "שריון ימין");
        addPowerfistPart("armorleft", "שריון שמאל");
        addPowerfistPart("wristtopright", "פרק יד עליון ימין");
        addPowerfistPart("wristtopleft", "פרק יד עליון שמאל");
        addPowerfistPart("wristbottomright", "פרק יד תחתון ימין");
        addPowerfistPart("wristbottomleft", "פרק יד תחתון שמאל");
        addPowerfistPart("fingerguard", "מגן אצבעות");
        addPowerfistPart("crystalholder", "מחזיק קריסטל");
        addPowerfistPart("crystal", "קריסטל");
        addPowerfistPart("supportright1", "תמיכה ימין 1");
        addPowerfistPart("supportright2", "תמיכה ימין 2");
        addPowerfistPart("supportright3", "תמיכה ימין 3");
        addPowerfistPart("supportright4", "תמיכה ימין 4");
        addPowerfistPart("supportright5", "תמיכה ימין 5");
        addPowerfistPart("supportbaseright", "בסיס תמיכה ימין");
        addPowerfistPart("supportrightfront", "תמיכה קדמית ימין");
        addPowerfistPart("supportbaseleft", "בסיס תמיכה שמאל");
        addPowerfistPart("supportleftfront", "תמיכה קדמית שמאל");
        addPowerfistPart("supportleft1", "תמיכה שמאל 1");
        addPowerfistPart("supportleft2", "תמיכה שמאל 2");
        addPowerfistPart("supportleft3", "תמיכה שמאל 3");
        addPowerfistPart("supportleft4", "תמיכה שמאל 4");
        addPowerfistPart("supportleft5", "תמיכה שמאל 5");
        addPowerfistPart("palm", "כף יד");
        addPowerfistPart("palm.index1", "אצבע מורה 1");
        addPowerfistPart("palm.index1.index2", "אצבע מורה 2");
        addPowerfistPart("palm.middlefinger1", "אמה 1");
        addPowerfistPart("palm.middlefinger1.middlefinger2", "אמה 2");
        addPowerfistPart("palm.ringfinger1", "קמיצה 1");
        addPowerfistPart("palm.ringfinger1.ringfinger2", "קמיצה 2");
        addPowerfistPart("palm.pinky1", "זרת 1");
        addPowerfistPart("palm.pinky1.pinky2", "זרת 2");
        addPowerfistPart("palm.thumb1", "אגודל 1");
        addPowerfistPart("palm.thumb1.thumb2", "אגודל 2");
        add("model.mps_helm.modelName", "קסדת MPS");
        add("model.mps_helm.helm_main.partName", "קסדה");
        add("model.mps_helm.helm_tubes.partName", "צינורות");
        add("model.mps_helm.helm_tube_entry1.partName", "כניסת צינור שמאל");
        add("model.mps_helm.helm_tube_entry2.partName", "כניסת צינור ימין");
        add("model.mps_helm.visor.partName", "מגן פנים");
        add("model.mps_chest.modelName", "שריון חזה MPS");
        add("model.mps_chest.chest_main.partName", "ציפוי חזה");
        add("model.mps_chest.chest_padding.partName", "ריפוד חזה");
        add("model.mps_chest.crystal_belt.partName", "קריסטל חגורה");
        add("model.mps_chest.backpack.partName", "תרמיל גב");
        add("model.mps_chest.belt.partName", "חגורה");
        add("model.mps_chest.polySurface36.partName", "אביזר");
        add("model.mps_arms.modelName", "זרועות MPS");
        add("model.mps_arms.arms2.partName", "זרוע שמאל");
        add("model.mps_arms.arms3.partName", "זרוע ימין");
        add("model.mps_arms.crystal_shoulder_1.partName", "קריסטל כתף שמאל");
        add("model.mps_arms.crystal_shoulder_2.partName", "קריסטל כתף ימין");
        add("model.jetpack.modelName", "תרמיל ריחוף MPS");
        add("model.jetpack.default.partName", "ראשי");
        add("model.jetpack.jetpack5.partName", "משני");
        add("model.jetpack.jetpack_glow.partName", "אורות");
        add("model.mps_pantaloons.modelName", "מכנסי MPS");
        add("model.mps_pantaloons.leg1.partName", "רגל ימין");
        add("model.mps_pantaloons.leg2.partName", "רגל שמאל");
        add("model.mps_boots.modelName", "מגפי MPS");
        add("model.mps_boots.boots1.partName", "מגף ימין");
        add("model.mps_boots.boots2.partName", "מגף שמאל");
        add("model.armor2.modelName", "שריון 2");
        addModel2Part("helmetmain", "קסדה");
        addModel2Part("helmetglow1", "צינורות ומגן פנים של הקסדה");
        addModel2Part("chestmain", "הגנת חזה קדמית");
        addModel2Part("chestgray", "בסיס חזה");
        addModel2Part("chestback1", "הגנת חזה אחורית");
        addModel2Part("chestglowback", "קריסטלי אנרגיה בגב");
        addModel2Part("chestglowfront", "קריסטל אנרגיה קדמי");
        addModel2Part("armmain", "הגנת זרוע וכתף");
        addModel2Part("armmain1", "הגנת זרוע וכתף");
        addModel2Part("bootglow", "זוהר מגף שמאל");
        addModel2Part("bootglow1", "זוהר מגף ימין");
        addModel2Part("bootmain", "מגף שמאל");
        addModel2Part("bootmain1", "מגף ימין");
        addModel2Part("armglow", "תאורת כתף");
        addModel2Part("armglow1", "תאורת כתף");
        addModel2Part("armgray", "בסיס זרוע");
        addModel2Part("armgray1", "בסיס זרוע");
        addModel2Part("leggray", "בסיס רגל שמאל");
        addModel2Part("leggray1", "בסיס רגל ימין");
        addModel2Part("legbit", "הגנת רגל שמאל");
        addModel2Part("legbit1", "הגנת רגל ימין");
        addModel2Part("legglow", "תאורת רגל שמאל");
        addModel2Part("legglow1", "תאורת רגל ימין");
    }
}
