package powersuits.client.lang;

import lehjr.powersuits.common.constants.MPSConstants;
import lehjr.powersuits.common.registration.MPSBlocks;
import lehjr.powersuits.common.registration.MPSItems;
import net.minecraft.data.PackOutput;

public class MPSLanguageProvider_ZH_CN extends AbstractLangageProviderMPS {
    public MPSLanguageProvider_ZH_CN(PackOutput output) {
        super(output, MPSConstants.MOD_ID, "zh_cn");
    }

    @Override
    public void addItemGroup() {
        add(MPSConstants.CREATIVE_TAB_TRANSLATION_KEY, "Modular Powersuits");
    }

    @Override
    public void addModularItems() {
        add(MPSItems.POWER_ARMOR_HELMET_1.get(), "动力装甲头盔 1");
        add(MPSItems.POWER_ARMOR_HELMET_2.get(), "动力装甲头盔 2");
        add(MPSItems.POWER_ARMOR_HELMET_3.get(), "动力装甲头盔 3");
        add(MPSItems.POWER_ARMOR_HELMET_4.get(), "动力装甲头盔 4");

        add(MPSItems.POWER_ARMOR_CHESTPLATE_1.get(), "动力装甲胸甲 1");
        add(MPSItems.POWER_ARMOR_CHESTPLATE_2.get(), "动力装甲胸甲 2");
        add(MPSItems.POWER_ARMOR_CHESTPLATE_3.get(), "动力装甲胸甲 3");
        add(MPSItems.POWER_ARMOR_CHESTPLATE_4.get(), "动力装甲胸甲 4");

        add(MPSItems.POWER_ARMOR_LEGGINGS_1.get(), "动力装甲护腿 1");
        add(MPSItems.POWER_ARMOR_LEGGINGS_2.get(), "动力装甲护腿 2");
        add(MPSItems.POWER_ARMOR_LEGGINGS_3.get(), "动力装甲护腿 3");
        add(MPSItems.POWER_ARMOR_LEGGINGS_4.get(), "动力装甲护腿 4");

        add(MPSItems.POWER_ARMOR_BOOTS_1.get(), "动力装甲靴子 1");
        add(MPSItems.POWER_ARMOR_BOOTS_2.get(), "动力装甲靴子 2");
        add(MPSItems.POWER_ARMOR_BOOTS_3.get(), "动力装甲靴子 3");
        add(MPSItems.POWER_ARMOR_BOOTS_4.get(), "动力装甲靴子 4");

        add(MPSItems.POWER_FIST_1.get(), "动力拳套 1");
        add(MPSItems.POWER_FIST_2.get(), "动力拳套 2");
        add(MPSItems.POWER_FIST_3.get(), "动力拳套 3");
        add(MPSItems.POWER_FIST_4.get(), "动力拳套 4");
    }

    @Override
    public void addModules() {
        // Armor =======================================================================================
        add(MPSItems.IRON_PLATING_MODULE.get(), "铁质装甲板");
        addItemDescriptions(MPSItems.IRON_PLATING_MODULE.get(), "铁质装甲板较重，但能提供多一点的防护。");

        add(MPSItems.DIAMOND_PLATING_MODULE.get(), "钻石装甲板");
        addItemDescriptions(MPSItems.DIAMOND_PLATING_MODULE.get(), "钻石装甲板更坚固且造价更高，但能提供更好的防护。");

        add(MPSItems.NETHERITE_PLATING_MODULE.get(), "下界合金装甲板");
        addItemDescriptions(MPSItems.NETHERITE_PLATING_MODULE.get(), "由下界合金制成的装甲板。");

        add(MPSItems.ENERGY_SHIELD_MODULE.get(), "能量护盾");
        addItemDescriptions(MPSItems.ENERGY_SHIELD_MODULE.get(), "能量护盾比装甲板轻得多，但会消耗能量。");

        // Cosmetic ====================================================================================
        add(MPSItems.TRANSPARENT_ARMOR_MODULE.get(), "透明装甲");
        addItemDescriptions(MPSItems.TRANSPARENT_ARMOR_MODULE.get(), "使物品变透明，让你在不损失护甲值的情况下展示自己的皮肤。");

        // Energy Generation ===========================================================================
        add(MPSItems.COMBUSTION_GENERATOR_MODULE.get(), "燃煤发电机");
        addItemDescriptions(MPSItems.COMBUSTION_GENERATOR_MODULE.get(), "使用固体燃料发电。");

        add(MPSItems.SOLAR_GENERATOR_MODULE_1.get(), "太阳能发电机 1");
        addItemDescriptions(MPSItems.SOLAR_GENERATOR_MODULE_1.get(), "让阳光为你的冒险提供动力。");

        add(MPSItems.SOLAR_GENERATOR_MODULE_2.get(), "太阳能发电机 2");
        addItemDescriptions(MPSItems.SOLAR_GENERATOR_MODULE_2.get(), "让阳光为你的冒险提供动力。");

        add(MPSItems.SOLAR_GENERATOR_MODULE_3.get(), "太阳能发电机 3");
        addItemDescriptions(MPSItems.SOLAR_GENERATOR_MODULE_3.get(), "让阳光为你的冒险提供动力。");

        add(MPSItems.SOLAR_GENERATOR_MODULE_4.get(), "太阳能发电机 4");
        addItemDescriptions(MPSItems.SOLAR_GENERATOR_MODULE_4.get(), "让阳光为你的冒险提供动力。");

        add(MPSItems.KINETIC_GENERATOR_MODULE.get(), "动能发电机");
        addItemDescriptions(MPSItems.KINETIC_GENERATOR_MODULE.get(), "通过你的移动来发电。");

        add(MPSItems.THERMAL_GENERATOR_MODULE_1.get(), "热力发电机 1");
        addItemDescriptions(MPSItems.THERMAL_GENERATOR_MODULE_1.get(), "利用极端高温发电。");

        add(MPSItems.THERMAL_GENERATOR_MODULE_2.get(), "热力发电机 2");
        addItemDescriptions(MPSItems.THERMAL_GENERATOR_MODULE_2.get(), "利用极端高温发电。");

        add(MPSItems.THERMAL_GENERATOR_MODULE_3.get(), "热力发电机 3");
        addItemDescriptions(MPSItems.THERMAL_GENERATOR_MODULE_3.get(), "利用极端高温发电。");

        add(MPSItems.THERMAL_GENERATOR_MODULE_4.get(), "热力发电机 4");
        addItemDescriptions(MPSItems.THERMAL_GENERATOR_MODULE_4.get(), "利用极端高温发电。");

        // Environmental ===============================================================================
        add(MPSItems.AUTO_FEEDER_MODULE.get(), "自动喂食器");
        addItemDescriptions(MPSItems.AUTO_FEEDER_MODULE.get(), "每当你饥饿时，此模块会从物品栏最左下角抓取食物喂给你，并将剩余食物储存起来备用。");

        add(MPSItems.COOLANT_TANK_MODULE_1.get(), "冷却液罐 1");
        addItemDescriptions(MPSItems.COOLANT_TANK_MODULE_1.get(), "提高热力发电机的输出并提供紧急冷却。");

        add(MPSItems.COOLANT_TANK_MODULE_2.get(), "冷却液罐 2");
        addItemDescriptions(MPSItems.COOLANT_TANK_MODULE_2.get(), "提高热力发电机的输出并提供紧急冷却。");

        add(MPSItems.COOLANT_TANK_MODULE_3.get(), "冷却液罐 3");
        addItemDescriptions(MPSItems.COOLANT_TANK_MODULE_3.get(), "提高热力发电机的输出并提供紧急冷却。");

        add(MPSItems.COOLANT_TANK_MODULE_4.get(), "冷却液罐 4");
        addItemDescriptions(MPSItems.COOLANT_TANK_MODULE_4.get(), "提高热力发电机的输出并提供紧急冷却。");

        add(MPSItems.MOB_REPULSOR_MODULE.get(), "生物排斥器");
        addItemDescriptions(MPSItems.MOB_REPULSOR_MODULE.get(), "激活时将生物推离你，但会持续消耗能量。由于耗电量极高，强烈建议为此模块设置快捷键。");

        add(MPSItems.WATER_ELECTROLYZER_MODULE.get(), "水电解器");
        addItemDescriptions(MPSItems.WATER_ELECTROLYZER_MODULE.get(), "当你的氧气耗尽时，此模块会电击周围的水体，电解出一个小气泡供你呼吸。");

        // Mining Enchantments =========================================================================
        add(MPSItems.AQUA_AFFINITY_MODULE.get(), "水下速掘");
        addItemDescriptions(MPSItems.AQUA_AFFINITY_MODULE.get(), "减少在水下使用工具时的速度惩罚。");

        add(MPSItems.SILK_TOUCH_MODULE.get(), "精准采集附魔");
        addItemDescriptions(MPSItems.SILK_TOUCH_MODULE.get(), "提供精准采集附魔效果的模块。");

        add(MPSItems.FORTUNE_MODULE.get(), "时运附魔");
        addItemDescriptions(MPSItems.FORTUNE_MODULE.get(), "提供时运附魔效果的模块。");

        // Mining Enhancements =========================================================================
        add(MPSItems.VEIN_MINER_MODULE.get(), "连锁采矿");
        addItemDescriptions(MPSItems.VEIN_MINER_MODULE.get(), "用于开采整条矿脉的模块。");

        add(MPSItems.TUNNEL_BORE_MODULE.get(), "隧道掘进");
        addItemDescriptions(MPSItems.TUNNEL_BORE_MODULE.get(), "使镐模块能够同时挖掘 5x5 范围方块的模块。");

        add(MPSItems.SELECTIVE_MINER_MODULE.get(), "选择性采矿");
        addItemDescriptions(MPSItems.SELECTIVE_MINER_MODULE.get(), "与连锁采矿类似，但可选择性破坏方块。按住潜行并点击以选择方块类型。");

        // Movement ====================================================================================
        add(MPSItems.BLINK_DRIVE_MODULE.get(), "闪现驱动器");
        addItemDescriptions(MPSItems.BLINK_DRIVE_MODULE.get(), "经由 B 点从 A 点到达 C 点，其中 B 点是时空中的一个折叠。");

        add(MPSItems.CLIMB_ASSIST_MODULE.get(), "爬坡辅助");
        addItemDescriptions(MPSItems.CLIMB_ASSIST_MODULE.get(), "一对专用伺服电机让你毫不费力地跨上 1 米高的台阶。");

        add(MPSItems.DIMENSIONAL_RIFT_MODULE.get(), "维度裂隙发生器");
        addItemDescriptions(MPSItems.DIMENSIONAL_RIFT_MODULE.get(), "在时空连续体中撕开一道裂隙，将玩家传送至下界或主世界的对应坐标。");

        add(MPSItems.FLIGHT_CONTROL_MODULE.get(), "飞行控制");
        addItemDescriptions(MPSItems.FLIGHT_CONTROL_MODULE.get(), "集成控制电路，帮助你更好地飞行。按 Z 键下降。");

        add(MPSItems.GLIDER_MODULE.get(), "滑翔翼");
        addItemDescriptions(MPSItems.GLIDER_MODULE.get(), "加装机翼，将下落转化为前进动量。下落时按住潜行 + 前进以激活。");

        add(MPSItems.JET_BOOTS_MODULE.get(), "喷气靴");
        addItemDescriptions(MPSItems.JET_BOOTS_MODULE.get(), "喷气靴不如喷气背包强劲，但至少足以抵消重力。");

        add(MPSItems.JETPACK_MODULE.get(), "喷气背包");
        addItemDescriptions(MPSItems.JETPACK_MODULE.get(), "喷气背包可让你无限跳跃，至少在能量耗尽之前如此。");

        add(MPSItems.JUMP_ASSIST_MODULE.get(), "跳跃辅助");
        addItemDescriptions(MPSItems.JUMP_ASSIST_MODULE.get(), "另一组伺服电机，帮助你跳得更高。");

        add(MPSItems.PARACHUTE_MODULE.get(), "降落伞");
        addItemDescriptions(MPSItems.PARACHUTE_MODULE.get(), "加装降落伞以减缓下落速度。在半空中按潜行键（默认为 Shift）激活。");

        add(MPSItems.SHOCK_ABSORBER_MODULE.get(), "减震器");
        addItemDescriptions(MPSItems.SHOCK_ABSORBER_MODULE.get(), "借助伺服电机、弹簧和缓冲垫，你可以抵消一部分摔落伤害。");

        add(MPSItems.SPRINT_ASSIST_MODULE.get(), "疾跑辅助");
        addItemDescriptions(MPSItems.SPRINT_ASSIST_MODULE.get(), "一组伺服电机，帮助你更快地疾跑（双击前进键）和行走。");

        add(MPSItems.SWIM_ASSIST_MODULE.get(), "游泳推进");
        addItemDescriptions(MPSItems.SWIM_ASSIST_MODULE.get(), "通过改装离子推进器以适应水下使用，你可以在水下获得额外的前进（或后退）推力。");

        // Special =====================================================================================
        add(MPSItems.ACTIVE_CAMOUFLAGE_MODULE.get(), "主动光学迷彩");
        addItemDescriptions(MPSItems.ACTIVE_CAMOUFLAGE_MODULE.get(), "投射周围环境的全息影像，使你几乎无法被察觉。");

        add(MPSItems.MAGNET_MODULE.get(), "磁铁");
        addItemDescriptions(MPSItems.MAGNET_MODULE.get(), "产生足够强大的磁场将物品吸向玩家。警告：此模块会持续消耗能量，不用时请关闭。");

        add(MPSItems.PIGLIN_PACIFICATION_MODULE.get(), "猪灵安抚模块");
        addItemDescriptions(MPSItems.PIGLIN_PACIFICATION_MODULE.get(), "简单的模块，使猪灵保持中立，如同穿着金质盔甲一般。");

        // Vision ======================================================================================
        add(MPSItems.BINOCULARS_MODULE.get(), "双筒望远镜");
        addItemDescriptions(MPSItems.BINOCULARS_MODULE.get(), "鉴于 OptiFine 最近问题频发，你决定自己动手实现缩放功能。");

        add(MPSItems.NIGHTVISION_MODULE.get(), "夜视仪");
        addItemDescriptions(MPSItems.NIGHTVISION_MODULE.get(), "一副增强视觉护目镜，帮助你在夜晚和水下视物。");

        // Tools =======================================================================================
        add(MPSItems.STONE_AXE_MODULE.get(), "石斧模块");
        addItemDescriptions(MPSItems.STONE_AXE_MODULE.get(), "简陋，但能胜任工作。");

        add(MPSItems.IRON_AXE_MODULE.get(), "铁斧模块");
        addItemDescriptions(MPSItems.IRON_AXE_MODULE.get(), "比石制有所改进。");
        add(MPSItems.DIAMOND_AXE_MODULE.get(), "钻石斧模块");
        addItemDescriptions(MPSItems.DIAMOND_AXE_MODULE.get(), "比铁制有所改进。");
        add(MPSItems.NETHERITE_AXE_MODULE.get(), "下界合金斧模块");
        addItemDescriptions(MPSItems.NETHERITE_AXE_MODULE.get(), "已臻完美。");
        add(MPSItems.FLINT_AND_STEEL_MODULE.get(), "打火石");
        addItemDescriptions(MPSItems.FLINT_AND_STEEL_MODULE.get(), "通过能量生火的便携式点火器。");
        add(MPSItems.STONE_ROTOTILLER_MODULE.get(), "石锄模块");
        addItemDescriptions(MPSItems.STONE_ROTOTILLER_MODULE.get(), "自动化耕地插件，轻松一次性开垦大片土地。");
        add(MPSItems.IRON_ROTOTILLER_MODULE.get(), "铁锄模块");
        addItemDescriptions(MPSItems.IRON_ROTOTILLER_MODULE.get(), "自动化耕地插件，轻松一次性开垦大片土地。");
        add(MPSItems.DIAMOND_ROTOTILLER_MODULE.get(), "钻石锄模块");
        addItemDescriptions(MPSItems.DIAMOND_ROTOTILLER_MODULE.get(), "自动化耕地插件，轻松一次性开垦大片土地。");
        add(MPSItems.NETHERITE_ROTOTILLER_MODULE.get(), "下界合金锄模块");
        addItemDescriptions(MPSItems.NETHERITE_ROTOTILLER_MODULE.get(), "自动化耕地插件，轻松一次性开垦大片土地。");
        add(MPSItems.LEAF_BLOWER_MODULE.get(), "吹叶机");
        addItemDescriptions(MPSItems.LEAF_BLOWER_MODULE.get(), "制造强气流将植物吹离地面、将树叶吹落树木。");
        add(MPSItems.LUX_CAPACITOR_MODULE.get(), "流明电容器");
        addItemDescriptions(MPSItems.LUX_CAPACITOR_MODULE.get(), "向墙面发射几乎无限数量的美观光源。");
        add(MPSItems.STONE_PICKAXE_MODULE.get(), "石镐模块");
        addItemDescriptions(MPSItems.STONE_PICKAXE_MODULE.get(), "你能制作的最基础采矿模块。");
        add(MPSItems.IRON_PICKAXE_MODULE.get(), "铁镐模块");
        addItemDescriptions(MPSItems.IRON_PICKAXE_MODULE.get(), "稍微高级一点的采矿模块。");
        add(MPSItems.DIAMOND_PICKAXE_MODULE.get(), "钻石镐模块");
        addItemDescriptions(MPSItems.DIAMOND_PICKAXE_MODULE.get(), "非常高级的采矿模块。");
        add(MPSItems.NETHERITE_PICKAXE_MODULE.get(), "下界合金镐模块");
        addItemDescriptions(MPSItems.NETHERITE_PICKAXE_MODULE.get(), "顶级采矿模块。");
        add(MPSItems.SHEARS_MODULE.get(), "剪刀");
        addItemDescriptions(MPSItems.SHEARS_MODULE.get(), "树叶、羊毛和苦力怕皆可一刀剪断。");
        add(MPSItems.STONE_SHOVEL_MODULE.get(), "石锹模块");
        addItemDescriptions(MPSItems.STONE_SHOVEL_MODULE.get(), "锹适合挖掘泥土和沙子等松软材料。");
        add(MPSItems.IRON_SHOVEL_MODULE.get(), "铁锹模块");
        addItemDescriptions(MPSItems.IRON_SHOVEL_MODULE.get(), "锹适合挖掘泥土和沙子等松软材料。");
        add(MPSItems.DIAMOND_SHOVEL_MODULE.get(), "钻石锹模块");
        addItemDescriptions(MPSItems.DIAMOND_SHOVEL_MODULE.get(), "锹适合挖掘泥土和沙子等松软材料。");
        add(MPSItems.NETHERITE_SHOVEL_MODULE.get(), "下界合金锹模块");
        addItemDescriptions(MPSItems.NETHERITE_SHOVEL_MODULE.get(), "锹适合挖掘泥土和沙子等松软材料。");
        // Weapons =====================================================================================
        add(MPSItems.BLADE_LAUNCHER_MODULE.get(), "刀刃发射器");
        addItemDescriptions(MPSItems.BLADE_LAUNCHER_MODULE.get(), "发射一枚致命（或用于修剪）的旋转刀刃。");
        add(MPSItems.LIGHTNING_SUMMONER_MODULE.get(), "闪电召唤器");
        addItemDescriptions(MPSItems.LIGHTNING_SUMMONER_MODULE.get(), "允许你消耗大量能量召唤闪电。");
        add(MPSItems.MELEE_ASSIST_MODULE.get(), "近战辅助");
        addItemDescriptions(MPSItems.MELEE_ASSIST_MODULE.get(), "更简单的插件，让你的动力工具拳击更具威力。");
        add(MPSItems.PLASMA_CANNON_MODULE.get(), "等离子炮");
        addItemDescriptions(MPSItems.PLASMA_CANNON_MODULE.get(), "利用约束场中的电弧将空气过热为等离子体并射向敌人。");
        add(MPSItems.RAILGUN_MODULE.get(), "磁轨炮");
        addItemDescriptions(MPSItems.RAILGUN_MODULE.get(), "利用磁力将弹丸加速至超音速的装置。后坐力极大。");
        add(MPSItems.SONIC_WEAPON_MODULE.get(), "声波武器");
        addItemDescriptions(MPSItems.SONIC_WEAPON_MODULE.get(), "将海底神殿守卫者的力量握于手中。");
    }
    @Override
    public void addBlocks() {
        add(MPSBlocks.LUX_CAPACITOR_BLOCK.get(), "流明电容器");
        add(MPSBlocks.TINKER_TABLE_BLOCK.get(), "动力装甲工匠台");
    }
    @Override
    public void addGui() {
        add(MPSConstants.GUI_ARMOR, "护甲");
        add(MPSConstants.GUI_COLOR_PREFIX, "颜色：");
        add(MPSConstants.GUI_COMPATIBLE_MODULES, "兼容模块");
        add(MPSConstants.GUI_ENERGY_STORAGE, "能量存储");
        add(MPSConstants.GUI_EQUIPPED_TOTALS, "已装备总计");
        add(MPSConstants.GUI_INSTALL, "安装");
        add(MPSConstants.GUI_INSTALL_DESC, "将模块安装到所选物品中");
        add("gui." + MPSConstants.MOD_ID + ".installed.modules", "已安装模块");
        add("gui." + MPSConstants.MOD_ID + ".line1", "物品栏中未找到 Modular Powersuit \n 物品。快去制作一些吧！");
        add("gui." + MPSConstants.MOD_ID + ".showOnHud", "在 HUD 上显示：");
        add(MPSConstants.GUI_INSTALL_SALVAGE, "安装/拆卸");
        add("gui." + MPSConstants.MOD_ID + ".tab.keybinds", "按键绑定");
        add("gui." + MPSConstants.MOD_ID + ".tab.module.tweak", "模块微调");
        add("gui." + MPSConstants.MOD_ID + ".tab.visual", "外观");
        add("gui." + MPSConstants.MOD_ID + ".tinker", "改装");
        add("gui." + MPSConstants.MOD_ID + ".modularitem.inventory", "模块化物品栏");
    }
    @Override
    public void addKeybinds() {
        add("key.categories.powersuits.general", "Modular Powersuits 常规");
        addKeybinding("goDownKey", "下降");
        addKeybinding("cycleToolBackward", "向后切换工具 (MPS)");
        addKeybinding("cycleToolForward", "向前切换工具 (MPS)");
        addKeybinding("toggleModule", "切换 %s");
        addKeybinding("openKeybindGUI", "打开按键绑定界面");
        addKeybinding("openCosmeticGUI", "打开外观定制界面");
        addKeybinding("openModuleTweakGUI", "打开模块微调界面");
        addKeybinding("openInstallSalvageGUI", "打开安装/拆卸界面");
    }
    void addKeybinding(String name, String description) {
        add("keybinding." + MPSConstants.MOD_ID + "." + name, description);
    }
    @Override
    public void addModels() {
        add("javaModel.head.Head.partName", "头部");
        add("javaModel.chest.Body.partName", "躯干");
        add("javaModel.chest.partName.partName", "胸部");
        add("javaModel.chest.LeftArm.partName", "左臂");
        add("javaModel.chest.RightArm.partName", "右臂");
        add("javaModel.legs.partName", "腿部");
        add("javaModel.legs.LeftLeg.partName", "左腿");
        add("javaModel.legs.RightLeg.partName", "右腿");
        add("javaModel.feet.partName", "足部");
        add("javaModel.feet.LeftFoot.partName", "左脚");
        add("javaModel.feet.RightFoot.partName", "右脚");
        add("javaModel.citizenjoe_armorskin.specName", "Citizen Joe 装甲皮肤");
        add("javaModel.default_armorskin.specName", "默认装甲皮肤");
        add("javaModel.powerfist.specName", "动力拳套");
        addPowerfistPart("mainarm", "主臂");
        addPowerfistPart("armorright", "右侧装甲");
        addPowerfistPart("armorleft", "左侧装甲");
        addPowerfistPart("wristtopright", "右上腕");
        addPowerfistPart("wristtopleft", "左上腕");
        addPowerfistPart("wristbottomright", "右下腕");
        addPowerfistPart("wristbottomleft", "左下腕");
        addPowerfistPart("fingerguard", "护指");
        addPowerfistPart("crystalholder", "水晶支架");
        addPowerfistPart("crystal", "水晶");
        addPowerfistPart("supportright1", "右侧支架 1");
        addPowerfistPart("supportright2", "右侧支架 2");
        addPowerfistPart("supportright3", "右侧支架 3");
        addPowerfistPart("supportright4", "右侧支架 4");
        addPowerfistPart("supportright5", "右侧支架 5");
        addPowerfistPart("supportbaseright", "右侧支架底座");
        addPowerfistPart("supportrightfront", "右前支架");
        addPowerfistPart("supportbaseleft", "左侧支架底座");
        addPowerfistPart("supportleftfront", "左前支架");
        addPowerfistPart("supportleft1", "左侧支架 1");
        addPowerfistPart("supportleft2", "左侧支架 2");
        addPowerfistPart("supportleft3", "左侧支架 3");
        addPowerfistPart("supportleft4", "左侧支架 4");
        addPowerfistPart("supportleft5", "左侧支架 5");
        addPowerfistPart("palm", "手掌");
        addPowerfistPart("palm.index1", "食指 1");
        addPowerfistPart("palm.index1.index2", "食指 2");
        addPowerfistPart("palm.middlefinger1", "中指 1");
        addPowerfistPart("palm.middlefinger1.middlefinger2", "中指 2");
        addPowerfistPart("palm.ringfinger1", "无名指 1");
        addPowerfistPart("palm.ringfinger1.ringfinger2", "无名指 2");
        addPowerfistPart("palm.pinky1", "小指 1");
        addPowerfistPart("palm.pinky1.pinky2", "小指 2");
        addPowerfistPart("palm.thumb1", "拇指 1");
        addPowerfistPart("palm.thumb1.thumb2", "拇指 2");
        add("model.mps_helm.modelName", "MPS 头盔");
        add("model.mps_helm.helm_main.partName", "头盔");
        add("model.mps_helm.helm_tubes.partName", "导管");
        add("model.mps_helm.helm_tube_entry1.partName", "左侧导管接口");
        add("model.mps_helm.helm_tube_entry2.partName", "右侧导管接口");
        add("model.mps_helm.visor.partName", "面甲");
        add("model.mps_chest.modelName", "MPS 胸甲");
        add("model.mps_chest.chest_main.partName", "胸部护板");
        add("model.mps_chest.chest_padding.partName", "胸部衬垫");
        add("model.mps_chest.crystal_belt.partName", "腰带水晶");
        add("model.mps_chest.backpack.partName", "背包");
        add("model.mps_chest.belt.partName", "腰带");
        add("model.mps_chest.polySurface36.partName", "配件");
        add("model.mps_arms.modelName", "MPS 臂甲");
        add("model.mps_arms.arms2.partName", "左臂");
        add("model.mps_arms.arms3.partName", "右臂");
        add("model.mps_arms.crystal_shoulder_1.partName", "左肩水晶");
        add("model.mps_arms.crystal_shoulder_2.partName", "右肩水晶");
        add("model.jetpack.modelName", "MPS 喷气背包");
        add("model.jetpack.default.partName", "主体");
        add("model.jetpack.jetpack5.partName", "副体");
        add("model.jetpack.jetpack_glow.partName", "指示灯");
        add("model.mps_pantaloons.modelName", "MPS 护腿");
        add("model.mps_pantaloons.leg1.partName", "右腿");
        add("model.mps_pantaloons.leg2.partName", "左腿");
        add("model.mps_boots.modelName", "MPS 靴子");
        add("model.mps_boots.boots1.partName", "右靴");
        add("model.mps_boots.boots2.partName", "左靴");
        add("model.armor2.modelName", "装甲 2");
        addModel2Part("helmetmain", "头盔");
        addModel2Part("helmetglow1", "头盔导管与面甲");
        addModel2Part("chestmain", "前胸防护");
        addModel2Part("chestgray", "胸甲基底");
        addModel2Part("chestback1", "背部防护");
        addModel2Part("chestglowback", "脊椎能量水晶");
        addModel2Part("chestglowfront", "前置能量水晶");
        addModel2Part("armmain", "手臂与肩部防护");
        addModel2Part("armmain1", "手臂与肩部防护");
        addModel2Part("bootglow", "左靴发光体");
        addModel2Part("bootglow1", "右靴发光体");
        addModel2Part("bootmain", "左靴");
        addModel2Part("bootmain1", "右靴");
        addModel2Part("armglow", "肩部照明灯");
        addModel2Part("armglow1", "肩部照明灯");
        addModel2Part("armgray", "臂甲基底");
        addModel2Part("armgray1", "臂甲基底");
        addModel2Part("leggray", "左腿基底");
        addModel2Part("leggray1", "右腿基底");
        addModel2Part("legbit", "左腿防护");
        addModel2Part("legbit1", "右腿防护");
        addModel2Part("legglow", "左腿指示灯");
        addModel2Part("legglow1", "右腿指示灯");
    }
}
