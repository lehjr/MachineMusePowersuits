package numina.client.lang;

import lehjr.numina.common.capabilities.module.powermodule.ModuleCategory;
import lehjr.numina.common.constants.ModuleProperties;
import lehjr.numina.common.constants.NuminaConstants;
import lehjr.numina.common.registration.NuminaBlocks;
import lehjr.numina.common.registration.NuminaEntities;
import lehjr.numina.common.registration.NuminaItems;
import net.minecraft.data.PackOutput;

public class NuminaLanguageProvider_ZH_TW extends AbstractLanguageProviderNumina {
    public NuminaLanguageProvider_ZH_TW(PackOutput output) {
        super(output, NuminaConstants.MOD_ID, "zh_tw");
    }

    @Override
    public void addItemGroup() {
        add(NuminaConstants.CREATIVE_TAB_TRANSLATION_KEY, "Numina");
    }

    @Override
    public void addGui() {
        add("gui.numina.chargingbase", "充電底座");
        add(NuminaConstants.TOOLTIP_CHARGING_BASE, "為實體已裝備的物品充電");

        add("numina.energy", "能量");
        add("key.numina.fovfixtoggle", "切換視野修正");
        add("message.numina.fovfixtoggle.enabled", "視野修正已啟用");
        add("message.numina.fovfixtoggle.disabled", "視野修正已停用");

        add(NuminaConstants.GUI_CREATIVE_INSTALL, "安裝");
        add(NuminaConstants.GUI_CREATIVE_INSTALL_DESC, "當玩家處於創造模式時，將模組安裝至選定的模組化物品中");
        add(NuminaConstants.GUI_CREATIVE_INSTALL_ALL, "全部安裝");
        add(NuminaConstants.GUI_CREATIVE_INSTALL_ALL_DESC, "當玩家處於創造模式時，將所有相容的最高階模組安裝至選定的模組化物品中");
    }

    @Override
    public void addArmorStand() {
        add(NuminaItems.ARMOR_STAND_ITEM.get(), "盔甲座");
        add(NuminaEntities.ARMOR_STAND__ENTITY_TYPE.get(), "盔甲座");
    }

    @Override
    public void addModuleTradeoffs() {
        addTradeoff(ModuleProperties.MAX_ENERGY, "最大能量");
        addTradeoff(ModuleProperties.MAX_TRAMSFER, "每刻最大傳輸量");
        addTradeoff(ModuleProperties.HARVEST_SPEED, "挖掘速度");
        addTradeoff(ModuleProperties.ACTIVATION_PERCENT, "啟動百分比");
        addTradeoff(ModuleProperties.ALPHA, "透明度");
        addTradeoff(ModuleProperties.AMPERAGE, "電流");
        addTradeoff(ModuleProperties.ARMOR_VALUE_ENERGY, "護甲（能量）");
        addTradeoff(ModuleProperties.ARMOR_ENERGY_CONSUMPTION, "每點傷害耗能");
        addTradeoff(ModuleProperties.ARMOR_VALUE_PHYSICAL, "護甲（物理）");
        addTradeoff(ModuleProperties.ARMOR_TOUGHNESS, "韌性");
        addTradeoff(ModuleProperties.AUTO_FEEDER_EFFICIENCY, "自動餵食效率");
        addTradeoff(ModuleProperties.SELECTIVE_MINER_LIMIT, "方塊上限");
        addTradeoff(ModuleProperties.COOLING_BONUS, "冷卻加成");
        addTradeoff(ModuleProperties.HEAT_ACTIVATION_PERCENT, "熱量啟動 %");
        addTradeoff(ModuleProperties.MINING_DIAMETER, "挖掘直徑");
        addTradeoff(ModuleProperties.AQUA_HARVEST_SPEED, "挖掘速度");
        addTradeoff(ModuleProperties.ARMOR_POINTS, "點");
        addTradeoff(ModuleProperties.BLUE, "藍色");
        addTradeoff(ModuleProperties.BLUE_HUE, "流明電容器藍色色調");
        addTradeoff(ModuleProperties.CARRY_THROUGH, "穿透力");
        addTradeoff(ModuleProperties.COMPENSATION, "補償");
        addTradeoff(ModuleProperties.DIAMETER, "直徑");
        addTradeoff(ModuleProperties.DISTANCE_REDUCTION, "距離衰減");
        addTradeoff(ModuleProperties.EFFICIENCY, "效率");
        addTradeoff(ModuleProperties.ENCHANTMENT_LEVEL, "附魔等級");
        addTradeoff(ModuleProperties.ENERGY_CONSUMPTION, "能量消耗");
        addTradeoff(ModuleProperties.ENERGY_GENERATED, "產生能量");
        addTradeoff(ModuleProperties.ENERGY_GENERATION_PER_BLOCK, "每方塊產能");
        addTradeoff(ModuleProperties.ENERGY_GENERATION_DAY, "日間能量產生");
        addTradeoff(ModuleProperties.ENERGY_GENERATION_NIGHT, "夜間能量產生");
        addTradeoff(ModuleProperties.ENERGY_PER_TICK, "每刻耗能");
        addTradeoff(ModuleProperties.FIELD_OF_VIEW, "視野倍率");
        addTradeoff(ModuleProperties.FOV, "視野");
        addTradeoff(ModuleProperties.MODULE_FIELD_STRENGTH, "力場強度");
        addTradeoff(ModuleProperties.FORTUNE_ENERGY_CONSUMPTION, "幸運能量消耗");
        addTradeoff(ModuleProperties.FORTUNE_ENCHANTMENT_LEVEL, "幸運等級");
        addTradeoff(ModuleProperties.GREEN, "綠色");
        addTradeoff(ModuleProperties.GREEN_HUE, "流明電容器綠色色調");
        addTradeoff(ModuleProperties.MAXIMUM_HEAT, "最大熱量");
        addTradeoff(ModuleProperties.HEAT_EMISSION, "熱量散發");
        addTradeoff(ModuleProperties.HEAT_GENERATION, "熱量產生");
        addTradeoff(ModuleProperties.HEAT_GENERATION_DAY, "日間熱量產生");
        addTradeoff(ModuleProperties.HEAT_GENERATION_NIGHT, "夜間熱量產生");
        addTradeoff(ModuleProperties.FLUID_TANK_SIZE, "儲槽容量");
        addTradeoff(ModuleProperties.IMPACT, "衝擊力");
        addTradeoff(ModuleProperties.JUMP_BOOST, "跳躍增強");
        addTradeoff(ModuleProperties.JETBOOTS_THRUST, "噴射靴推力");
        addTradeoff(ModuleProperties.JETPACK_THRUST, "噴射背包推力");
        addTradeoff(ModuleProperties.KNOCKBACK_RESISTANCE, "擊退抗性");
        addTradeoff(ModuleProperties.PUNCH_DAMAGE, "近戰傷害");
        addTradeoff(ModuleProperties.PUNCH_KNOCKBACK, "近戰擊退");
        addTradeoff(ModuleProperties.MOVEMENT_RESISTANCE, "移動阻力");
        addTradeoff(ModuleProperties.MULTIPLIER, "倍率");
        addTradeoff(ModuleProperties.OPACITY, "流明電容器不透明度");
        addTradeoff(ModuleProperties.OVERCLOCK, "超頻");
        addTradeoff(ModuleProperties.PLASMA_CANNON_DAMAGE_AT_FULL_CHARGE, "滿充能電漿傷害");
        addTradeoff(ModuleProperties.PLASMA_CANNON_EXPLOSIVENESS, "電漿爆炸性");
        addTradeoff(ModuleProperties.POWER, "功率");
        addTradeoff(ModuleProperties.HARVEST_ENERGY_CONSUMPTION, "挖掘耗能");
        addTradeoff(ModuleProperties.ON_USE_ENERGY_CONSUMPTION, "使用耗能");
        addTradeoff(ModuleProperties.RADIUS, "半徑");
        addTradeoff(ModuleProperties.RANGE, "射程");
        addTradeoff(ModuleProperties.RED, "紅色");
        addTradeoff(ModuleProperties.RED_HUE, "流明電容器紅色色調");
        addTradeoff(ModuleProperties.SILK_TOUCH_ENERGY_CONSUMPTION, "絲綢之觸能量消耗");
        addTradeoff(ModuleProperties.BLADE_DAMAGE, "旋轉刀刃傷害");
        addTradeoff(ModuleProperties.SPRINT_ASSIST, "疾跑輔助");
        addTradeoff(ModuleProperties.SPRINT_ENERGY_CONSUMPTION, "疾跑能量消耗");
        addTradeoff(ModuleProperties.EXHAUSTION_COMPENSATION, "疲勞度補償");
        addTradeoff(ModuleProperties.SPRINT_SPEED_MULTIPLIER, "疾跑速度倍率");
        addTradeoff(ModuleProperties.STEAM_ELECTRIC_ENERGY_GENERATION, "蒸汽發電");
        addTradeoff(ModuleProperties.STEAM_ELECTRIC_WATER_CONSUMPTION, "耗水量");
        addTradeoff(ModuleProperties.THERMOELECTRIC_ENERGY_GENERATION, "熱電發電");
        addTradeoff(ModuleProperties.THRUST, "推力");
        addTradeoff(ModuleProperties.SWIM_BOOST_AMOUNT, "游泳加速");
        addTradeoff(ModuleProperties.VERTICALITY, "垂直度");
        addTradeoff(ModuleProperties.VOLTAGE, "電壓");
        addTradeoff(ModuleProperties.WALKING_ASSISTANCE, "步行輔助");
        addTradeoff(ModuleProperties.WALKING_ENERGY_CONSUMPTION, "步行能量消耗");
        addTradeoff(ModuleProperties.WALKING_SPEED_MULTIPLIER, "步行速度倍率");
        addTradeoff(ModuleProperties.FLIGHT_VERTICALITY, "Y軸視角比例");
    }

    @Override
    public void addBlocks() {
        add(NuminaBlocks.CHARGING_BASE_BLOCK.get(), "充電底座");
    }

    @Override
    public void addToolTips() {
        add(NuminaConstants.TOOLTIP_BATTERY_ENERGY, "%s/%s FE");
        add(NuminaConstants.TOOLTIP_PRESS_SHIFT, "按住 SHIFT 鍵檢視更多資訊。");
        add(NuminaConstants.TOOLTIP_CHANGE_MODES, "切換模式：按住動力拳所在快捷欄欄位對應的數字鍵。");
        add(NuminaConstants.TOOLTIP_ENERGY, "能量：");
        add(NuminaConstants.TOOLTIP_NO_MODULES, "未安裝模組！在工匠台新增模組之前，此物品毫無用處。");
        add(NuminaConstants.TOOLTIP_INSTALLED_MODULES, "已安裝模組：");
        add(NuminaConstants.TOOLTIP_MODE, "模式：");
    }

    @Override
    public void addModules() {
        add(NuminaItems.BATTERY_1.get(), "基礎電池");
        addItemDescriptions(NuminaItems.BATTERY_1.get(), "整合一顆電池，使物品能夠儲存能量。");

        add(NuminaItems.BATTERY_2.get(), "進階電池");
        addItemDescriptions(NuminaItems.BATTERY_2.get(), "整合一顆電池，使物品能夠儲存能量。");

        add(NuminaItems.BATTERY_3.get(), "精英電池");
        addItemDescriptions(NuminaItems.BATTERY_3.get(), "整合最先進的電池以儲存海量能量。");

        add(NuminaItems.BATTERY_4.get(), "終極電池");
        addItemDescriptions(NuminaItems.BATTERY_4.get(), "實驗性高階儲能裝置，現在幾乎不會爆炸了（我們覺得）。儘管有惡意謠言，但它並非基於偷來的外星科技。");
    }

    @Override
    public void addComponents() {
        add(NuminaItems.ARTIFICIAL_MUSCLE.get(), "人造肌肉");
        addItemDescriptions(NuminaItems.ARTIFICIAL_MUSCLE.get(), "一種電動人造肌肉，活動範圍小於人類肌肉，但力量強出數個數量級。");

        add(NuminaItems.CARBON_MYOFIBER.get(), "碳肌纖維");
        addItemDescriptions(NuminaItems.CARBON_MYOFIBER.get(), "一小束經過精煉的碳纖維，用於製造人造肌肉。");

        add(NuminaItems.CAPACITOR_1.get(), "電容器 Mk1");
        addItemDescriptions(NuminaItems.CAPACITOR_1.get(), "一個非常基礎的電容器。");

        add(NuminaItems.CAPACITOR_2.get(), "電容器 Mk2");
        addItemDescriptions(NuminaItems.CAPACITOR_2.get(), "一個略微改進的電容器。");

        add(NuminaItems.CAPACITOR_3.get(), "電容器 Mk3");
        addItemDescriptions(NuminaItems.CAPACITOR_3.get(), "一個大幅改進的電容器。");

        add(NuminaItems.CAPACITOR_4.get(), "電容器 Mk4");
        addItemDescriptions(NuminaItems.CAPACITOR_4.get(), "一個經過徹底改進、極其強大的電容器。");

        add(NuminaItems.COMPUTER_CHIP.get(), "電腦晶片");
        addItemDescriptions(NuminaItems.COMPUTER_CHIP.get(), "升級版控制電路，內建能夠進行更複雜運算的處理器。");

        add(NuminaItems.CONTROL_CIRCUIT_1.get(), "簡陋控制電路");
        addItemDescriptions(NuminaItems.CONTROL_CIRCUIT_1.get(), "你確定這玩意兒真的能用嗎？它就應該這樣冒煙嗎？");

        add(NuminaItems.CONTROL_CIRCUIT_2.get(), "原型控制電路");
        addItemDescriptions(NuminaItems.CONTROL_CIRCUIT_2.get(), "哦，看哪，現在它勉強能運作了。");

        add(NuminaItems.CONTROL_CIRCUIT_3.get(), "原型控制電路 Mk2");
        addItemDescriptions(NuminaItems.CONTROL_CIRCUIT_3.get(), "一種用於協調單一組件的簡易聯網微控制器。");

        add(NuminaItems.CONTROL_CIRCUIT_4.get(), "控制電路");
        addItemDescriptions(NuminaItems.CONTROL_CIRCUIT_4.get(), "一種高度先進的聯網微控制器。");

        add(NuminaItems.FIELD_EMITTER.get(), "力場產生器");
        addItemDescriptions(NuminaItems.FIELD_EMITTER.get(), "一種直接操控區域內電磁場與重力場的先進裝置。");

        add(NuminaItems.GLIDER_WING.get(), "滑翔翼");
        addItemDescriptions(NuminaItems.GLIDER_WING.get(), "輕量化空氣動力學機翼，配有電磁鐵以便快速展開與收回。");
        add(NuminaItems.ION_THRUSTER.get(), "離子推進器");
        addItemDescriptions(NuminaItems.ION_THRUSTER.get(), "本質上是一個微型粒子加速器。將離子加速至接近光速以產生推力。");
        add(NuminaItems.LASER_EMITTER.get(), "全像發射器");
        addItemDescriptions(NuminaItems.LASER_EMITTER.get(), "一組多色雷射陣列，能夠低成本地改變物體的外觀。");
        add(NuminaItems.MAGNET.get(), "磁鐵");
        addItemDescriptions(NuminaItems.MAGNET.get(), "一種金屬裝置，能產生將物品吸向玩家的磁場。");
        add(NuminaItems.MYOFIBER_GEL.get(), "肌纖維凝膠");
        addItemDescriptions(NuminaItems.MYOFIBER_GEL.get(), "一種濃稠的導電膏體，非常適合填充人造肌肉中肌纖維之間的空隙。");
        add(NuminaItems.PLATING_IRON.get(), "鐵板");
        addItemDescriptions(NuminaItems.PLATING_IRON.get(), "由鐵製成的結構合成組件，用於製作某些模組。");
        add(NuminaItems.PLATING_DIAMOND.get(), "鑽石板");
        addItemDescriptions(NuminaItems.PLATING_DIAMOND.get(), "由鑽石製成的結構合成組件，用於製作某些模組。");
        add(NuminaItems.PLATING_NETHERITE.get(), "獄髓板");
        addItemDescriptions(NuminaItems.PLATING_NETHERITE.get(), "由獄髓製成的結構合成組件，用於製作某些模組。");
        add(NuminaItems.PARACHUTE.get(), "降落傘");
        addItemDescriptions(NuminaItems.PARACHUTE.get(), "一種可在半空中展開與回收的簡易可重複使用降落傘。");
        add(NuminaItems.RUBBER_HOSE.get(), "絕緣橡膠軟管");
        addItemDescriptions(NuminaItems.RUBBER_HOSE.get(), "能夠承受極端高溫或嚴寒的重度絕緣橡膠軟管。");
        add(NuminaItems.SERVO.get(), "伺服馬達");
        addItemDescriptions(NuminaItems.SERVO.get(), "一種使用脈衝調變訊號執行極高精度動作的特殊馬達。");
        add(NuminaItems.SOLAR_PANEL.get(), "太陽能板");
        addItemDescriptions(NuminaItems.SOLAR_PANEL.get(), "一種利用陽光發電的光敏裝置。");
        add(NuminaItems.SOLENOID.get(), "螺線管");
        addItemDescriptions(NuminaItems.SOLENOID.get(), "纏繞在鐵磁芯上的導線構成了一個基礎電磁鐵。");
        add(NuminaItems.WIRING_COPPER.get(), "銅導線");
        addItemDescriptions(NuminaItems.WIRING_COPPER.get(), "一種具有高電壓容量與高精度的特殊導線，為動力裝甲的精密電子設備所必需。");
        add(NuminaItems.WIRING_GOLD.get(), "金導線");
        addItemDescriptions(NuminaItems.WIRING_GOLD.get(), "一種極其特殊的導線，具有高電壓容量與高精度，為動力裝甲的精密電子設備所必需。");
    }
    @Override
    public void addItemUpgrades() {
        add(NuminaItems.TIER_2_SMITHING_UPGRADE_TEMPLATE.get(), "2階鍛造升級");
        addItemDescriptions(NuminaItems.TIER_2_SMITHING_UPGRADE_TEMPLATE.get(), "用於將某些模組與模組化物品從1階升級至2階。");
        add(NuminaItems.TIER_3_SMITHING_UPGRADE_TEMPLATE.get(), "3階鍛造升級");
        addItemDescriptions(NuminaItems.TIER_3_SMITHING_UPGRADE_TEMPLATE.get(), "用於將某些模組與模組化物品從2階升級至3階。");
        add(NuminaItems.TIER_4_SMITHING_UPGRADE_TEMPLATE.get(), "4階鍛造升級");
        addItemDescriptions(NuminaItems.TIER_4_SMITHING_UPGRADE_TEMPLATE.get(), "用於將某些模組與模組化物品從3階升級至4階。");
    }

    @Override
    public void addModuleCategories() {
        add(ModuleCategory.NONE.getTranslationKey(), "無");
        add(ModuleCategory.DEBUG.getTranslationKey(), "除錯模組");
        add(ModuleCategory.ARMOR.getTranslationKey(), "裝甲模組");
        add(ModuleCategory.ENERGY_STORAGE.getTranslationKey(), "能量儲存");
        add(ModuleCategory.ENERGY_GENERATION.getTranslationKey(), "能量生產");
        add(ModuleCategory.FLUID_STORAGE.getTranslationKey(), "流體儲存");
        add(ModuleCategory.TOOL.getTranslationKey(), "工具");
        add(ModuleCategory.AXE.getTranslationKey(), "斧");
        add(ModuleCategory.HOE.getTranslationKey(), "鋤");
        add(ModuleCategory.PICKAXE.getTranslationKey(), "鎬");
        add(ModuleCategory.SHOVEL.getTranslationKey(), "鍬");
        add(ModuleCategory.WEAPON.getTranslationKey(), "武器");
        add(ModuleCategory.MOVEMENT.getTranslationKey(), "移動");
        add(ModuleCategory.COSMETIC.getTranslationKey(), "裝飾");
        add(ModuleCategory.VISION.getTranslationKey(), "視覺");
        add(ModuleCategory.ENVIRONMENTAL.getTranslationKey(), "環境");
        add(ModuleCategory.SPECIAL.getTranslationKey(), "特殊");
        add(ModuleCategory.MINING_ENHANCEMENT.getTranslationKey(), "採礦增強");
        add(ModuleCategory.MINING_ENCHANTMENT.getTranslationKey(), "採礦附魔");
    }
    @Override
    public void addConfig() {
        add(NuminaConstants.CONFIG_USE_FOV_FIX, "使用視野修正");
        add(NuminaConstants.CONFIG_USE_FOV_NORMALIZE, "標準化視野");
        add(NuminaConstants.CONFIG_FOV_FIX_DEAULT_STATE, "視野修正預設狀態");
        add(NuminaConstants.CONFIG_USE_SOUNDS, "使用音效");
        add(NuminaConstants.CONFIG_DEBUGGING_INFO, "啟用除錯資訊");
    }
}
