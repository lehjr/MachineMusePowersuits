package powersuits.client.lang;

import lehjr.powersuits.common.constants.MPSConstants;
import lehjr.powersuits.common.registration.MPSBlocks;
import lehjr.powersuits.common.registration.MPSItems;
import net.minecraft.data.PackOutput;

public class MPSLanguageProvider_ZH_TW extends AbstractLangageProviderMPS {
    public MPSLanguageProvider_ZH_TW(PackOutput output) {
        super(output, MPSConstants.MOD_ID, "zh_tw");
    }

    @Override
    public void addItemGroup() {
        add(MPSConstants.CREATIVE_TAB_TRANSLATION_KEY, "Modular Powersuits");
    }

    @Override
    public void addModularItems() {
        add(MPSItems.POWER_ARMOR_HELMET_1.get(), "動力裝甲頭盔 1");
        add(MPSItems.POWER_ARMOR_HELMET_2.get(), "動力裝甲頭盔 2");
        add(MPSItems.POWER_ARMOR_HELMET_3.get(), "動力裝甲頭盔 3");
        add(MPSItems.POWER_ARMOR_HELMET_4.get(), "動力裝甲頭盔 4");

        add(MPSItems.POWER_ARMOR_CHESTPLATE_1.get(), "動力裝甲胸甲 1");
        add(MPSItems.POWER_ARMOR_CHESTPLATE_2.get(), "動力裝甲胸甲 2");
        add(MPSItems.POWER_ARMOR_CHESTPLATE_3.get(), "動力裝甲胸甲 3");
        add(MPSItems.POWER_ARMOR_CHESTPLATE_4.get(), "動力裝甲胸甲 4");

        add(MPSItems.POWER_ARMOR_LEGGINGS_1.get(), "動力裝甲護腿 1");
        add(MPSItems.POWER_ARMOR_LEGGINGS_2.get(), "動力裝甲護腿 2");
        add(MPSItems.POWER_ARMOR_LEGGINGS_3.get(), "動力裝甲護腿 3");
        add(MPSItems.POWER_ARMOR_LEGGINGS_4.get(), "動力裝甲護腿 4");

        add(MPSItems.POWER_ARMOR_BOOTS_1.get(), "動力裝甲靴子");
        add(MPSItems.POWER_ARMOR_BOOTS_2.get(), "動力裝甲靴子 2");
        add(MPSItems.POWER_ARMOR_BOOTS_3.get(), "動力裝甲靴子 3");
        add(MPSItems.POWER_ARMOR_BOOTS_4.get(), "動力裝甲靴子 4");

        add(MPSItems.POWER_FIST_1.get(), "動力拳套 1");
        add(MPSItems.POWER_FIST_2.get(), "動力拳套 2");
        add(MPSItems.POWER_FIST_3.get(), "動力拳套 3");
        add(MPSItems.POWER_FIST_4.get(), "動力拳套 4");
    }

    @Override
    public void addModules() {
        // Armor =======================================================================================
        add(MPSItems.IRON_PLATING_MODULE.get(), "鐵質裝甲板");
        addItemDescriptions(MPSItems.IRON_PLATING_MODULE.get(), "鐵質裝甲板較重，但能提供更多防護。");

        add(MPSItems.DIAMOND_PLATING_MODULE.get(), "鑽石裝甲板");
        addItemDescriptions(MPSItems.DIAMOND_PLATING_MODULE.get(), "鑽石裝甲板更堅固且造價更高，但能提供更佳防護。");

        add(MPSItems.NETHERITE_PLATING_MODULE.get(), "獄髓裝甲板");
        addItemDescriptions(MPSItems.NETHERITE_PLATING_MODULE.get(), "由獄髓製成的裝甲板。");

        add(MPSItems.ENERGY_SHIELD_MODULE.get(), "能量護盾");
        addItemDescriptions(MPSItems.ENERGY_SHIELD_MODULE.get(), "能量護盾比裝甲板輕得多，但會消耗能量。");

        // Cosmetic ====================================================================================
        add(MPSItems.TRANSPARENT_ARMOR_MODULE.get(), "透明裝甲");
        addItemDescriptions(MPSItems.TRANSPARENT_ARMOR_MODULE.get(), "使物品變為透明，讓你在不損失防禦力的情況下展示外觀。");

        // Energy Generation ===========================================================================
        add(MPSItems.COMBUSTION_GENERATOR_MODULE.get(), "燃煤發電機");
        addItemDescriptions(MPSItems.COMBUSTION_GENERATOR_MODULE.get(), "使用固體燃料發電。");

        add(MPSItems.SOLAR_GENERATOR_MODULE_1.get(), "太陽能發電機 1");
        addItemDescriptions(MPSItems.SOLAR_GENERATOR_MODULE_1.get(), "讓陽光為你的冒險提供動力。");

        add(MPSItems.SOLAR_GENERATOR_MODULE_2.get(), "太陽能發電機 2");
        addItemDescriptions(MPSItems.SOLAR_GENERATOR_MODULE_2.get(), "讓陽光為你的冒險提供動力。");

        add(MPSItems.SOLAR_GENERATOR_MODULE_3.get(), "太陽能發電機 3");
        addItemDescriptions(MPSItems.SOLAR_GENERATOR_MODULE_3.get(), "讓陽光為你的冒險提供動力。");

        add(MPSItems.SOLAR_GENERATOR_MODULE_4.get(), "太陽能發電機 4");
        addItemDescriptions(MPSItems.SOLAR_GENERATOR_MODULE_4.get(), "讓陽光為你的冒險提供動力。");

        add(MPSItems.KINETIC_GENERATOR_MODULE.get(), "動能發電機");
        addItemDescriptions(MPSItems.KINETIC_GENERATOR_MODULE.get(), "透過你的移動來產生電力。");

        add(MPSItems.THERMAL_GENERATOR_MODULE_1.get(), "熱能發電機 1");
        addItemDescriptions(MPSItems.THERMAL_GENERATOR_MODULE_1.get(), "從極端高溫中產生電力。");

        add(MPSItems.THERMAL_GENERATOR_MODULE_2.get(), "熱能發電機 2");
        addItemDescriptions(MPSItems.THERMAL_GENERATOR_MODULE_2.get(), "從極端高溫中產生電力。");

        add(MPSItems.THERMAL_GENERATOR_MODULE_3.get(), "熱能發電機 3");
        addItemDescriptions(MPSItems.THERMAL_GENERATOR_MODULE_3.get(), "從極端高溫中產生電力。");

        add(MPSItems.THERMAL_GENERATOR_MODULE_4.get(), "熱能發電機 4");
        addItemDescriptions(MPSItems.THERMAL_GENERATOR_MODULE_4.get(), "從極端高溫中產生電力。");

        // Environmental ===============================================================================
        add(MPSItems.AUTO_FEEDER_MODULE.get(), "自動餵食器");
        addItemDescriptions(MPSItems.AUTO_FEEDER_MODULE.get(), "當你飢餓時，此模組會從背包最左下角抓取食物餵食你，並將剩餘部分儲存起來備用。");

        add(MPSItems.COOLANT_TANK_MODULE_1.get(), "冷卻液儲槽 1");
        addItemDescriptions(MPSItems.COOLANT_TANK_MODULE_1.get(), "提升熱能發電機的輸出並提供緊急冷卻。");

        add(MPSItems.COOLANT_TANK_MODULE_2.get(), "冷卻液儲槽 2");
        addItemDescriptions(MPSItems.COOLANT_TANK_MODULE_2.get(), "提升熱能發電機的輸出並提供緊急冷卻。");

        add(MPSItems.COOLANT_TANK_MODULE_3.get(), "冷卻液儲槽 3");
        addItemDescriptions(MPSItems.COOLANT_TANK_MODULE_3.get(), "提升熱能發電機的輸出並提供緊急冷卻。");

        add(MPSItems.COOLANT_TANK_MODULE_4.get(), "冷卻液儲槽 4");
        addItemDescriptions(MPSItems.COOLANT_TANK_MODULE_4.get(), "提升熱能發電機的輸出並提供緊急冷卻。");

        add(MPSItems.MOB_REPULSOR_MODULE.get(), "生物擊退器");
        addItemDescriptions(MPSItems.MOB_REPULSOR_MODULE.get(), "啟動時推開周圍生物，但會持續消耗能量。由於耗電量極高，強烈建議為此模組設定快捷鍵。");

        add(MPSItems.WATER_ELECTROLYZER_MODULE.get(), "水電解器");
        addItemDescriptions(MPSItems.WATER_ELECTROLYZER_MODULE.get(), "當你氧氣耗盡時，此模組會電擊周圍的水體，電解出一個小型氣泡供你呼吸。");

        // Mining Enchantments =========================================================================
        add(MPSItems.AQUA_AFFINITY_MODULE.get(), "親水性");
        addItemDescriptions(MPSItems.AQUA_AFFINITY_MODULE.get(), "減少在水下使用工具時的挖掘速度懲罰。");

        add(MPSItems.SILK_TOUCH_MODULE.get(), "絲綢之觸附魔");
        addItemDescriptions(MPSItems.SILK_TOUCH_MODULE.get(), "提供絲綢之觸附魔效果的模組。");

        add(MPSItems.FORTUNE_MODULE.get(), "幸運附魔");
        addItemDescriptions(MPSItems.FORTUNE_MODULE.get(), "提供幸運附魔效果的模組。");

        // Mining Enhancements =========================================================================
        add(MPSItems.VEIN_MINER_MODULE.get(), "礦脈連鎖開採");
        addItemDescriptions(MPSItems.VEIN_MINER_MODULE.get(), "用於開採整條礦脈的模組。");

        add(MPSItems.TUNNEL_BORE_MODULE.get(), "隧道鑽掘機");
        addItemDescriptions(MPSItems.TUNNEL_BORE_MODULE.get(), "讓鎬模組能夠同時開採 5x5 範圍方塊的模組。");

        add(MPSItems.SELECTIVE_MINER_MODULE.get(), "選擇性採礦器");
        addItemDescriptions(MPSItems.SELECTIVE_MINER_MODULE.get(), "類似礦脈連鎖開採，但可選擇特定方塊。按住 Shift 並點擊以選擇方塊類型。");

        // Movement ====================================================================================
        add(MPSItems.BLINK_DRIVE_MODULE.get(), "瞬移推進器");
        addItemDescriptions(MPSItems.BLINK_DRIVE_MODULE.get(), "經由空間與時間折疊的 B 點，從 A 點瞬間抵達 C 點。");

        add(MPSItems.CLIMB_ASSIST_MODULE.get(), "上坡輔助");
        addItemDescriptions(MPSItems.CLIMB_ASSIST_MODULE.get(), "一對專用伺服馬達讓你輕鬆踏上 1 公尺高的台階。");

        add(MPSItems.DIMENSIONAL_RIFT_MODULE.get(), "維度裂隙產生器");
        addItemDescriptions(MPSItems.DIMENSIONAL_RIFT_MODULE.get(), "在時空連續體中撕開裂隙，將玩家傳送至地獄或主世界的對應座標。");

        add(MPSItems.FLIGHT_CONTROL_MODULE.get(), "飛行控制");
        addItemDescriptions(MPSItems.FLIGHT_CONTROL_MODULE.get(), "整合式控制電路，幫助你更靈活地飛行。按 Z 鍵下降。");

        add(MPSItems.GLIDER_MODULE.get(), "滑翔翼");
        addItemDescriptions(MPSItems.GLIDER_MODULE.get(), "裝上機翼將下墜轉化為前進動能。墜落時按住蹲下+前進即可啟動。");

        add(MPSItems.JET_BOOTS_MODULE.get(), "噴射靴");
        addItemDescriptions(MPSItems.JET_BOOTS_MODULE.get(), "噴射靴雖不如噴射背包強勁，但至少足以抵銷重力。");

        add(MPSItems.JETPACK_MODULE.get(), "噴射背包");
        addItemDescriptions(MPSItems.JETPACK_MODULE.get(), "噴射背包能讓你無限跳躍，至少在能量耗盡之前如此。");

        add(MPSItems.JUMP_ASSIST_MODULE.get(), "跳躍輔助");
        addItemDescriptions(MPSItems.JUMP_ASSIST_MODULE.get(), "另一組伺服馬達，幫助你跳得更高。");

        add(MPSItems.PARACHUTE_MODULE.get(), "降落傘");
        addItemDescriptions(MPSItems.PARACHUTE_MODULE.get(), "加裝降落傘以減緩下墜速度。在半空中按蹲下鍵（預設為 Shift）啟動。");

        add(MPSItems.SHOCK_ABSORBER_MODULE.get(), "減震器");
        addItemDescriptions(MPSItems.SHOCK_ABSORBER_MODULE.get(), "透過伺服馬達、彈簧與緩衝墊，抵銷部分摔落傷害。");

        add(MPSItems.SPRINT_ASSIST_MODULE.get(), "疾跑輔助");
        addItemDescriptions(MPSItems.SPRINT_ASSIST_MODULE.get(), "一組伺服馬達，幫助你更快地疾跑（連按兩次前進鍵）與行走。");

        add(MPSItems.SWIM_ASSIST_MODULE.get(), "游泳推進");
        addItemDescriptions(MPSItems.SWIM_ASSIST_MODULE.get(), "透過改裝離子推進器以適應水下環境，為你在水中提供額外的前進（或後退）推力。");

        // Special =====================================================================================
        add(MPSItems.ACTIVE_CAMOUFLAGE_MODULE.get(), "主動式迷彩");
        addItemDescriptions(MPSItems.ACTIVE_CAMOUFLAGE_MODULE.get(), "投射周圍環境的全像影像，使你幾乎無法被察覺。");

        add(MPSItems.MAGNET_MODULE.get(), "磁鐵");
        addItemDescriptions(MPSItems.MAGNET_MODULE.get(), "產生足以將物品吸向玩家的磁場。警告：此模組會持續消耗能量，不需要時請關閉。");

        add(MPSItems.PIGLIN_PACIFICATION_MODULE.get(), "豬布林安撫模組");
        addItemDescriptions(MPSItems.PIGLIN_PACIFICATION_MODULE.get(), "簡易模組，讓豬布林如同面對穿著金質裝甲般保持中立。");

        // Vision ======================================================================================
        add(MPSItems.BINOCULARS_MODULE.get(), "雙筒望遠鏡");
        addItemDescriptions(MPSItems.BINOCULARS_MODULE.get(), "鑑於近期困擾 OptiFine 的種種問題，你決定親自掌控縮放視野的能力。");

        add(MPSItems.NIGHTVISION_MODULE.get(), "夜視鏡");
        addItemDescriptions(MPSItems.NIGHTVISION_MODULE.get(), "一副增強視覺護目鏡，幫助你在黑夜與水下看清事物。");

        // Tools =======================================================================================
        add(MPSItems.STONE_AXE_MODULE.get(), "石斧模組");
        addItemDescriptions(MPSItems.STONE_AXE_MODULE.get(), "雖然原始，但能完成工作。");
        add(MPSItems.IRON_AXE_MODULE.get(), "鐵斧模組");
        addItemDescriptions(MPSItems.IRON_AXE_MODULE.get(), "比石斧更進一步的改良。");
        add(MPSItems.DIAMOND_AXE_MODULE.get(), "鑽石斧模組");
        addItemDescriptions(MPSItems.DIAMOND_AXE_MODULE.get(), "比鐵斧更進一步的改良。");
        add(MPSItems.NETHERITE_AXE_MODULE.get(), "獄髓斧模組");
        addItemDescriptions(MPSItems.NETHERITE_AXE_MODULE.get(), "無可挑剔的頂級品質。");
        add(MPSItems.FLINT_AND_STEEL_MODULE.get(), "打火石");
        addItemDescriptions(MPSItems.FLINT_AND_STEEL_MODULE.get(), "透過電能生火的攜帶式點火器。");
        add(MPSItems.STONE_ROTOTILLER_MODULE.get(), "石鋤模組");
        addItemDescriptions(MPSItems.STONE_ROTOTILLER_MODULE.get(), "自動化耕地組件，讓你輕鬆一次開墾大片土地。");
        add(MPSItems.IRON_ROTOTILLER_MODULE.get(), "鐵鋤模組");
        addItemDescriptions(MPSItems.IRON_ROTOTILLER_MODULE.get(), "自動化耕地組件，讓你輕鬆一次開墾大片土地。");
        add(MPSItems.DIAMOND_ROTOTILLER_MODULE.get(), "鑽石鋤模組");
        addItemDescriptions(MPSItems.DIAMOND_ROTOTILLER_MODULE.get(), "自動化耕地組件，讓你輕鬆一次開墾大片土地。");
        add(MPSItems.NETHERITE_ROTOTILLER_MODULE.get(), "獄髓鋤模組");
        addItemDescriptions(MPSItems.NETHERITE_ROTOTILLER_MODULE.get(), "自動化耕地組件，讓你輕鬆一次開墾大片土地。");
        add(MPSItems.LEAF_BLOWER_MODULE.get(), "吹葉機");
        addItemDescriptions(MPSItems.LEAF_BLOWER_MODULE.get(), "製造強勁氣流將植物吹離地面並吹落樹葉。");
        add(MPSItems.LUX_CAPACITOR_MODULE.get(), "流明電容器");
        addItemDescriptions(MPSItems.LUX_CAPACITOR_MODULE.get(), "向牆面發射近乎無限的美觀光源。");
        add(MPSItems.STONE_PICKAXE_MODULE.get(), "石鎬模組");
        addItemDescriptions(MPSItems.STONE_PICKAXE_MODULE.get(), "你能製作的最基礎採礦模組。");
        add(MPSItems.IRON_PICKAXE_MODULE.get(), "鐵鎬模組");
        addItemDescriptions(MPSItems.IRON_PICKAXE_MODULE.get(), "稍微進階的採礦模組。");
        add(MPSItems.DIAMOND_PICKAXE_MODULE.get(), "鑽石鎬模組");
        addItemDescriptions(MPSItems.DIAMOND_PICKAXE_MODULE.get(), "非常進階的採礦模組。");
        add(MPSItems.NETHERITE_PICKAXE_MODULE.get(), "獄髓鎬模組");
        addItemDescriptions(MPSItems.NETHERITE_PICKAXE_MODULE.get(), "頂級採礦模組。");
        add(MPSItems.SHEARS_MODULE.get(), "剪刀");
        addItemDescriptions(MPSItems.SHEARS_MODULE.get(), "輕鬆剪開樹葉、羊毛與苦力怕。");
        add(MPSItems.STONE_SHOVEL_MODULE.get(), "石鍬模組");
        addItemDescriptions(MPSItems.STONE_SHOVEL_MODULE.get(), "鍬適合挖掘泥土與沙子等鬆軟材質。");
        add(MPSItems.IRON_SHOVEL_MODULE.get(), "鐵鍬模組");
        addItemDescriptions(MPSItems.IRON_SHOVEL_MODULE.get(), "鍬適合挖掘泥土與沙子等鬆軟材質。");
        add(MPSItems.DIAMOND_SHOVEL_MODULE.get(), "鑽石鍬模組");
        addItemDescriptions(MPSItems.DIAMOND_SHOVEL_MODULE.get(), "鍬適合挖掘泥土與沙子等鬆軟材質。");
        add(MPSItems.NETHERITE_SHOVEL_MODULE.get(), "獄髓鍬模組");
        addItemDescriptions(MPSItems.NETHERITE_SHOVEL_MODULE.get(), "鍬適合挖掘泥土與沙子等鬆軟材質。");
        // Weapons =====================================================================================
        add(MPSItems.BLADE_LAUNCHER_MODULE.get(), "刀刃發射器");
        addItemDescriptions(MPSItems.BLADE_LAUNCHER_MODULE.get(), "發射高速旋轉的致命（或修剪用）刀刃。");
        add(MPSItems.LIGHTNING_SUMMONER_MODULE.get(), "閃電召喚器");
        addItemDescriptions(MPSItems.LIGHTNING_SUMMONER_MODULE.get(), "消耗大量能量以召喚閃電。");
        add(MPSItems.MELEE_ASSIST_MODULE.get(), "近戰輔助");
        addItemDescriptions(MPSItems.MELEE_ASSIST_MODULE.get(), "結構更簡單的組件，讓你的動力工具重擊更具威力。");
        add(MPSItems.PLASMA_CANNON_MODULE.get(), "電漿砲");
        addItemDescriptions(MPSItems.PLASMA_CANNON_MODULE.get(), "在約束力場中使用電弧將空氣過熱為電漿並射向敵人。");
        add(MPSItems.RAILGUN_MODULE.get(), "磁軌砲");
        addItemDescriptions(MPSItems.RAILGUN_MODULE.get(), "利用磁力將彈體加速至超音速的裝置。後座力極強。");
        add(MPSItems.SONIC_WEAPON_MODULE.get(), "音波武器");
        addItemDescriptions(MPSItems.SONIC_WEAPON_MODULE.get(), "將神殿深海守衛的力量掌握在手中。");
    }
    @Override
    public void addBlocks() {
        add(MPSBlocks.LUX_CAPACITOR_BLOCK.get(), "流明電容器");
        add(MPSBlocks.TINKER_TABLE_BLOCK.get(), "動力裝甲工匠台");
    }
    @Override
    public void addGui() {
        add(MPSConstants.GUI_ARMOR, "護甲");
        add(MPSConstants.GUI_COLOR_PREFIX, "顏色：");
        add(MPSConstants.GUI_COMPATIBLE_MODULES, "相容模組");
        add(MPSConstants.GUI_ENERGY_STORAGE, "能量儲存");
        add(MPSConstants.GUI_EQUIPPED_TOTALS, "已裝備總計");
        add(MPSConstants.GUI_INSTALL, "安裝");
        add(MPSConstants.GUI_INSTALL_DESC, "將模組安裝至選定的物品中");
        add("gui." + MPSConstants.MOD_ID + ".installed.modules", "已安裝模組");
        add("gui." + MPSConstants.MOD_ID + ".line1", "背包中找不到 Modular Powersuit 物品。\n快去製作一些吧！");
        add("gui." + MPSConstants.MOD_ID + ".showOnHud", "顯示於 HUD：");
        add(MPSConstants.GUI_INSTALL_SALVAGE, "安裝/拆卸");
        add("gui." + MPSConstants.MOD_ID + ".tab.keybinds", "按鍵綁定");
        add("gui." + MPSConstants.MOD_ID + ".tab.module.tweak", "模組微調");
        add("gui." + MPSConstants.MOD_ID + ".tab.visual", "外觀");
        add("gui." + MPSConstants.MOD_ID + ".tinker", "工匠");
        add("gui." + MPSConstants.MOD_ID + ".modularitem.inventory", "模組化物品欄");
    }
    @Override
    public void addKeybinds() {
        add("key.categories.powersuits.general", "Modular Powersuits 一般");
        addKeybinding("goDownKey", "下降");
        addKeybinding("cycleToolBackward", "向後切換工具 (MPS)");
        addKeybinding("cycleToolForward", "向前切換工具 (MPS)");
        addKeybinding("toggleModule", "切換 %s");
        addKeybinding("openKeybindGUI", "開啟按鍵綁定介面");
        addKeybinding("openCosmeticGUI", "開啟外觀介面");
        addKeybinding("openModuleTweakGUI", "開啟模組微調介面");
        addKeybinding("openInstallSalvageGUI", "開啟安裝/拆卸介面");
    }
    void addKeybinding(String name, String description) {
        add("keybinding." + MPSConstants.MOD_ID + "." + name, description);
    }
    @Override
    public void addModels() {
        add("javaModel.head.Head.partName", "頭部");
        add("javaModel.chest.Body.partName", "身體");
        add("javaModel.chest.partName.partName", "胸部");
        add("javaModel.chest.LeftArm.partName", "左臂");
        add("javaModel.chest.RightArm.partName", "右臂");
        add("javaModel.legs.partName", "腿部");
        add("javaModel.legs.LeftLeg.partName", "左腿");
        add("javaModel.legs.RightLeg.partName", "右腿");
        add("javaModel.feet.partName", "足部");
        add("javaModel.feet.LeftFoot.partName", "左腳");
        add("javaModel.feet.RightFoot.partName", "右腳");
        add("javaModel.citizenjoe_armorskin.specName", "Citizen Joe 裝甲外觀");
        add("javaModel.default_armorskin.specName", "預設裝甲外觀");
        add("javaModel.powerfist.specName", "動力拳套");
        addPowerfistPart("mainarm", "主臂");
        addPowerfistPart("armorright", "右側裝甲");
        addPowerfistPart("armorleft", "左側裝甲");
        addPowerfistPart("wristtopright", "右上腕部");
        addPowerfistPart("wristtopleft", "左上腕部");
        addPowerfistPart("wristbottomright", "右下腕部");
        addPowerfistPart("wristbottomleft", "左下腕部");
        addPowerfistPart("fingerguard", "護指");
        addPowerfistPart("crystalholder", "水晶座");
        addPowerfistPart("crystal", "水晶");
        addPowerfistPart("supportright1", "右側支架 1");
        addPowerfistPart("supportright2", "右側支架 2");
        addPowerfistPart("supportright3", "右側支架 3");
        addPowerfistPart("supportright4", "右側支架 4");
        addPowerfistPart("supportright5", "右側支架 5");
        addPowerfistPart("supportbaseright", "右側支架底座");
        addPowerfistPart("supportrightfront", "右前支架");
        addPowerfistPart("supportbaseleft", "左側支架底座");
        addPowerfistPart("supportleftfront", "左前支架");
        addPowerfistPart("supportleft1", "左側支架 1");
        addPowerfistPart("supportleft2", "左側支架 2");
        addPowerfistPart("supportleft3", "左側支架 3");
        addPowerfistPart("supportleft4", "左側支架 4");
        addPowerfistPart("supportleft5", "左側支架 5");
        addPowerfistPart("palm", "手掌");
        addPowerfistPart("palm.index1", "食指 1");
        addPowerfistPart("palm.index1.index2", "食指 2");
        addPowerfistPart("palm.middlefinger1", "中指 1");
        addPowerfistPart("palm.middlefinger1.middlefinger2", "中指 2");
        addPowerfistPart("palm.ringfinger1", "無名指 1");
        addPowerfistPart("palm.ringfinger1.ringfinger2", "無名指 2");
        addPowerfistPart("palm.pinky1", "小指 1");
        addPowerfistPart("palm.pinky1.pinky2", "小指 2");
        addPowerfistPart("palm.thumb1", "拇指 1");
        addPowerfistPart("palm.thumb1.thumb2", "拇指 2");
        add("model.mps_helm.modelName", "MPS 頭盔");
        add("model.mps_helm.helm_main.partName", "頭盔");
        add("model.mps_helm.helm_tubes.partName", "導管");
        add("model.mps_helm.helm_tube_entry1.partName", "左側導管接口");
        add("model.mps_helm.helm_tube_entry2.partName", "右側導管接口");
        add("model.mps_helm.visor.partName", "護目鏡");
        add("model.mps_chest.modelName", "MPS 胸甲");
        add("model.mps_chest.chest_main.partName", "胸部裝甲板");
        add("model.mps_chest.chest_padding.partName", "胸部襯墊");
        add("model.mps_chest.crystal_belt.partName", "腰帶水晶");
        add("model.mps_chest.backpack.partName", "背包");
        add("model.mps_chest.belt.partName", "腰帶");
        add("model.mps_chest.polySurface36.partName", "配件");
        add("model.mps_arms.modelName", "MPS 臂甲");
        add("model.mps_arms.arms2.partName", "左臂");
        add("model.mps_arms.arms3.partName", "右臂");
        add("model.mps_arms.crystal_shoulder_1.partName", "左肩水晶");
        add("model.mps_arms.crystal_shoulder_2.partName", "右肩水晶");
        add("model.jetpack.modelName", "MPS 噴射背包");
        add("model.jetpack.default.partName", "主體");
        add("model.jetpack.jetpack5.partName", "次要組件");
        add("model.jetpack.jetpack_glow.partName", "指示燈");
        add("model.mps_pantaloons.modelName", "MPS 護腿");
        add("model.mps_pantaloons.leg1.partName", "右腿");
        add("model.mps_pantaloons.leg2.partName", "左腿");
        add("model.mps_boots.modelName", "MPS 靴子");
        add("model.mps_boots.boots1.partName", "右靴");
        add("model.mps_boots.boots2.partName", "左靴");
        add("model.armor2.modelName", "裝甲 2");
        addModel2Part("helmetmain", "頭盔");
        addModel2Part("helmetglow1", "頭盔導管與護目鏡");
        addModel2Part("chestmain", "前胸防護");
        addModel2Part("chestgray", "胸甲基底");
        addModel2Part("chestback1", "後背防護");
        addModel2Part("chestglowback", "背部能量水晶");
        addModel2Part("chestglowfront", "前胸能量水晶");
        addModel2Part("armmain", "手臂與肩部防護");
        addModel2Part("armmain1", "手臂與肩部防護");
        addModel2Part("bootglow", "左靴發光");
        addModel2Part("bootglow1", "右靴發光");
        addModel2Part("bootmain", "左靴");
        addModel2Part("bootmain1", "右靴");
        addModel2Part("armglow", "肩燈");
        addModel2Part("armglow1", "肩燈");
        addModel2Part("armgray", "手臂基底");
        addModel2Part("armgray1", "手臂基底");
        addModel2Part("leggray", "左腿基底");
        addModel2Part("leggray1", "右腿基底");
        addModel2Part("legbit", "左腿防護");
        addModel2Part("legbit1", "右腿防護");
        addModel2Part("legglow", "左腿發光");
        addModel2Part("legglow1", "右腿發光");
    }
}
