package numina.client.lang;

import lehjr.numina.common.capabilities.module.powermodule.ModuleCategory;
import lehjr.numina.common.constants.ModuleProperties;
import lehjr.numina.common.constants.NuminaConstants;
import lehjr.numina.common.registration.NuminaBlocks;
import lehjr.numina.common.registration.NuminaEntities;
import lehjr.numina.common.registration.NuminaItems;
import net.minecraft.data.PackOutput;

public class NuminaLanguageProvider_ZH_CN extends AbstractLanguageProviderNumina {
    public NuminaLanguageProvider_ZH_CN(PackOutput output) {
        super(output, NuminaConstants.MOD_ID, "zh_cn");
    }

    @Override
    public void addItemGroup() {
        add(NuminaConstants.CREATIVE_TAB_TRANSLATION_KEY, "Numina");
    }

    @Override
    public void addGui() {
        add("gui.numina.chargingbase", "充电底座");
        add(NuminaConstants.TOOLTIP_CHARGING_BASE, "为实体的已装备物品充电");

        add("numina.energy", "能量");
        add("key.numina.fovfixtoggle", "切换视场角修正");
        add("message.numina.fovfixtoggle.enabled", "视场角修正已启用");
        add("message.numina.fovfixtoggle.disabled", "视场角修正已禁用");

        add(NuminaConstants.GUI_CREATIVE_INSTALL, "安装");
        add(NuminaConstants.GUI_CREATIVE_INSTALL_DESC, "当玩家处于创造模式时，将模块安装到选定的模块化物品中");
        add(NuminaConstants.GUI_CREATIVE_INSTALL_ALL, "全部安装");
        add(NuminaConstants.GUI_CREATIVE_INSTALL_ALL_DESC, "当玩家处于创造模式时，将所有兼容的最高级模块安装到选定的模块化物品中");
    }

    @Override
    public void addArmorStand() {
        add(NuminaItems.ARMOR_STAND_ITEM.get(), "盔甲架");
        add(NuminaEntities.ARMOR_STAND__ENTITY_TYPE.get(), "盔甲架");
    }

    @Override
    public void addModuleTradeoffs() {
        addTradeoff(ModuleProperties.MAX_ENERGY, "最大能量");
        addTradeoff(ModuleProperties.MAX_TRAMSFER, "每刻最大传输量");
        addTradeoff(ModuleProperties.HARVEST_SPEED, "挖掘速度");
        addTradeoff(ModuleProperties.ACTIVATION_PERCENT, "激活百分比");
        addTradeoff(ModuleProperties.ALPHA, "透明度");
        addTradeoff(ModuleProperties.AMPERAGE, "电流");
        addTradeoff(ModuleProperties.ARMOR_VALUE_ENERGY, "护甲（能量）");
        addTradeoff(ModuleProperties.ARMOR_ENERGY_CONSUMPTION, "每点伤害耗能");
        addTradeoff(ModuleProperties.ARMOR_VALUE_PHYSICAL, "护甲（物理）");
        addTradeoff(ModuleProperties.ARMOR_TOUGHNESS, "韧性");
        addTradeoff(ModuleProperties.AUTO_FEEDER_EFFICIENCY, "自动喂食效率");
        addTradeoff(ModuleProperties.SELECTIVE_MINER_LIMIT, "方块上限");
        addTradeoff(ModuleProperties.COOLING_BONUS, "冷却加成");
        addTradeoff(ModuleProperties.HEAT_ACTIVATION_PERCENT, "热量激活 %");
        addTradeoff(ModuleProperties.MINING_DIAMETER, "挖掘直径");
        addTradeoff(ModuleProperties.AQUA_HARVEST_SPEED, "挖掘速度");
        addTradeoff(ModuleProperties.ARMOR_POINTS, "点");
        addTradeoff(ModuleProperties.BLUE, "蓝色");
        addTradeoff(ModuleProperties.BLUE_HUE, "流明电容器蓝色色调");
        addTradeoff(ModuleProperties.CARRY_THROUGH, "穿透力");
        addTradeoff(ModuleProperties.COMPENSATION, "补偿");
        addTradeoff(ModuleProperties.DIAMETER, "直径");
        addTradeoff(ModuleProperties.DISTANCE_REDUCTION, "距离衰减");
        addTradeoff(ModuleProperties.EFFICIENCY, "效率");
        addTradeoff(ModuleProperties.ENCHANTMENT_LEVEL, "附魔等级");
        addTradeoff(ModuleProperties.ENERGY_CONSUMPTION, "能量消耗");
        addTradeoff(ModuleProperties.ENERGY_GENERATED, "产生能量");
        addTradeoff(ModuleProperties.ENERGY_GENERATION_PER_BLOCK, "每方块产能");
        addTradeoff(ModuleProperties.ENERGY_GENERATION_DAY, "白天能量产生");
        addTradeoff(ModuleProperties.ENERGY_GENERATION_NIGHT, "夜间能量产生");
        addTradeoff(ModuleProperties.ENERGY_PER_TICK, "每刻耗能");
        addTradeoff(ModuleProperties.FIELD_OF_VIEW, "视场角倍率");
        addTradeoff(ModuleProperties.FOV, "视场角");
        addTradeoff(ModuleProperties.MODULE_FIELD_STRENGTH, "力场强度");
        addTradeoff(ModuleProperties.FORTUNE_ENERGY_CONSUMPTION, "时运能量消耗");
        addTradeoff(ModuleProperties.FORTUNE_ENCHANTMENT_LEVEL, "时运等级");
        addTradeoff(ModuleProperties.GREEN, "绿色");
        addTradeoff(ModuleProperties.GREEN_HUE, "流明电容器绿色色调");
        addTradeoff(ModuleProperties.MAXIMUM_HEAT, "最大热量");
        addTradeoff(ModuleProperties.HEAT_EMISSION, "热量散发");
        addTradeoff(ModuleProperties.HEAT_GENERATION, "热量产生");
        addTradeoff(ModuleProperties.HEAT_GENERATION_DAY, "白天热量产生");
        addTradeoff(ModuleProperties.HEAT_GENERATION_NIGHT, "夜间热量产生");
        addTradeoff(ModuleProperties.FLUID_TANK_SIZE, "储罐容量");
        addTradeoff(ModuleProperties.IMPACT, "冲击力");
        addTradeoff(ModuleProperties.JUMP_BOOST, "跳跃增强");
        addTradeoff(ModuleProperties.JETBOOTS_THRUST, "喷气靴推力");
        addTradeoff(ModuleProperties.JETPACK_THRUST, "喷气背包推力");
        addTradeoff(ModuleProperties.KNOCKBACK_RESISTANCE, "击退抗性");
        addTradeoff(ModuleProperties.PUNCH_DAMAGE, "近战伤害");
        addTradeoff(ModuleProperties.PUNCH_KNOCKBACK, "近战击退");
        addTradeoff(ModuleProperties.MOVEMENT_RESISTANCE, "移动阻力");
        addTradeoff(ModuleProperties.MULTIPLIER, "倍率");
        addTradeoff(ModuleProperties.OPACITY, "流明电容器不透明度");
        addTradeoff(ModuleProperties.OVERCLOCK, "超频");
        addTradeoff(ModuleProperties.PLASMA_CANNON_DAMAGE_AT_FULL_CHARGE, "满充能等离子伤害");
        addTradeoff(ModuleProperties.PLASMA_CANNON_EXPLOSIVENESS, "等离子爆炸性");
        addTradeoff(ModuleProperties.POWER, "功率");
        addTradeoff(ModuleProperties.HARVEST_ENERGY_CONSUMPTION, "挖掘耗能");
        addTradeoff(ModuleProperties.ON_USE_ENERGY_CONSUMPTION, "使用耗能");
        addTradeoff(ModuleProperties.RADIUS, "半径");
        addTradeoff(ModuleProperties.RANGE, "射程");
        addTradeoff(ModuleProperties.RED, "红色");
        addTradeoff(ModuleProperties.RED_HUE, "流明电容器红色色调");
        addTradeoff(ModuleProperties.SILK_TOUCH_ENERGY_CONSUMPTION, "精准采集能量消耗");
        addTradeoff(ModuleProperties.BLADE_DAMAGE, "旋转刀刃伤害");
        addTradeoff(ModuleProperties.SPRINT_ASSIST, "疾跑辅助");
        addTradeoff(ModuleProperties.SPRINT_ENERGY_CONSUMPTION, "疾跑能量消耗");
        addTradeoff(ModuleProperties.EXHAUSTION_COMPENSATION, "疲劳度补偿");
        addTradeoff(ModuleProperties.SPRINT_SPEED_MULTIPLIER, "疾跑速度倍率");
        addTradeoff(ModuleProperties.STEAM_ELECTRIC_ENERGY_GENERATION, "蒸汽发电");
        addTradeoff(ModuleProperties.STEAM_ELECTRIC_WATER_CONSUMPTION, "耗水量");
        addTradeoff(ModuleProperties.THERMOELECTRIC_ENERGY_GENERATION, "热电发电");
        addTradeoff(ModuleProperties.THRUST, "推力");
        addTradeoff(ModuleProperties.SWIM_BOOST_AMOUNT, "游泳加速");
        addTradeoff(ModuleProperties.VERTICALITY, "垂直度");
        addTradeoff(ModuleProperties.VOLTAGE, "电压");
        addTradeoff(ModuleProperties.WALKING_ASSISTANCE, "步行辅助");
        addTradeoff(ModuleProperties.WALKING_ENERGY_CONSUMPTION, "步行能量消耗");
        addTradeoff(ModuleProperties.WALKING_SPEED_MULTIPLIER, "步行速度倍率");
        addTradeoff(ModuleProperties.FLIGHT_VERTICALITY, "Y轴视角比例");
    }

    @Override
    public void addBlocks() {
        add(NuminaBlocks.CHARGING_BASE_BLOCK.get(), "充电底座");
    }

    @Override
    public void addToolTips() {
        add(NuminaConstants.TOOLTIP_BATTERY_ENERGY, "%s/%s FE");
        add(NuminaConstants.TOOLTIP_PRESS_SHIFT, "按住 SHIFT 键查看更多信息。");
        add(NuminaConstants.TOOLTIP_CHANGE_MODES, "切换模式：按住动力拳所在快捷栏槽位对应的数字键。");
        add(NuminaConstants.TOOLTIP_ENERGY, "能量：");
        add(NuminaConstants.TOOLTIP_NO_MODULES, "未安装模块！在工匠台添加模块之前，此物品毫无用处。");
        add(NuminaConstants.TOOLTIP_INSTALLED_MODULES, "已安装模块：");
        add(NuminaConstants.TOOLTIP_MODE, "模式：");
    }

    @Override
    public void addModules() {
        add(NuminaItems.BATTERY_1.get(), "基础电池");
        addItemDescriptions(NuminaItems.BATTERY_1.get(), "集成一块电池，使物品能够储存能量。");

        add(NuminaItems.BATTERY_2.get(), "高级电池");
        addItemDescriptions(NuminaItems.BATTERY_2.get(), "集成一块电池，使物品能够储存能量。");

        add(NuminaItems.BATTERY_3.get(), "精英电池");
        addItemDescriptions(NuminaItems.BATTERY_3.get(), "集成最先进的电池以储存海量能量。");

        add(NuminaItems.BATTERY_4.get(), "终极电池");
        addItemDescriptions(NuminaItems.BATTERY_4.get(), "实验性高端储能装置，现在几乎不会爆炸了（我们觉得）。尽管有恶意的谣言，但它并非基于偷来的外星科技。");
    }

    @Override
    public void addComponents() {
        add(NuminaItems.ARTIFICIAL_MUSCLE.get(), "人造肌肉");
        addItemDescriptions(NuminaItems.ARTIFICIAL_MUSCLE.get(), "一种电动人造肌肉，活动范围小于人类肌肉，但力量强出数个数量级。");

        add(NuminaItems.CARBON_MYOFIBER.get(), "碳肌纤维");
        addItemDescriptions(NuminaItems.CARBON_MYOFIBER.get(), "一小束经过精炼的碳纤维，用于制造人造肌肉。");

        add(NuminaItems.CAPACITOR_1.get(), "电容器 Mk1");
        addItemDescriptions(NuminaItems.CAPACITOR_1.get(), "一个非常基础的电容器。");

        add(NuminaItems.CAPACITOR_2.get(), "电容器 Mk2");
        addItemDescriptions(NuminaItems.CAPACITOR_2.get(), "一个略微改进的电容器。");

        add(NuminaItems.CAPACITOR_3.get(), "电容器 Mk3");
        addItemDescriptions(NuminaItems.CAPACITOR_3.get(), "一个大幅改进的电容器。");

        add(NuminaItems.CAPACITOR_4.get(), "电容器 Mk4");
        addItemDescriptions(NuminaItems.CAPACITOR_4.get(), "一个经过彻底改进、极其强大的电容器。");

        add(NuminaItems.COMPUTER_CHIP.get(), "计算机芯片");
        addItemDescriptions(NuminaItems.COMPUTER_CHIP.get(), "升级版控制电路，内置能够进行更复杂运算的处理器。");

        add(NuminaItems.CONTROL_CIRCUIT_1.get(), "简陋控制电路");
        addItemDescriptions(NuminaItems.CONTROL_CIRCUIT_1.get(), "你确定这玩意儿真的能用吗？它就应该这样冒烟吗？");

        add(NuminaItems.CONTROL_CIRCUIT_2.get(), "原型控制电路");
        addItemDescriptions(NuminaItems.CONTROL_CIRCUIT_2.get(), "哦，看哪，现在它勉强能工作了。");

        add(NuminaItems.CONTROL_CIRCUIT_3.get(), "原型控制电路 Mk2");
        addItemDescriptions(NuminaItems.CONTROL_CIRCUIT_3.get(), "一种用于协调单个组件的简易联网微控制器。");

        add(NuminaItems.CONTROL_CIRCUIT_4.get(), "控制电路");
        addItemDescriptions(NuminaItems.CONTROL_CIRCUIT_4.get(), "一种高度先进的联网微控制器。");

        add(NuminaItems.FIELD_EMITTER.get(), "力场发生器");
        addItemDescriptions(NuminaItems.FIELD_EMITTER.get(), "一种直接操控区域内电磁场与引力场的先进装置。");

        add(NuminaItems.GLIDER_WING.get(), "滑翔翼");
        addItemDescriptions(NuminaItems.GLIDER_WING.get(), "轻量化空气动力学机翼，配有电磁铁以便快速展开和收回。");
        add(NuminaItems.ION_THRUSTER.get(), "离子推进器");
        addItemDescriptions(NuminaItems.ION_THRUSTER.get(), "本质上是一个微型粒子加速器。将离子加速至接近光速以产生推力。");
        add(NuminaItems.LASER_EMITTER.get(), "全息发射器");
        addItemDescriptions(NuminaItems.LASER_EMITTER.get(), "一套多色激光阵列，能够低成本地改变物体的外观。");
        add(NuminaItems.MAGNET.get(), "磁铁");
        addItemDescriptions(NuminaItems.MAGNET.get(), "一种金属装置，能产生将物品吸向玩家的磁场。");
        add(NuminaItems.MYOFIBER_GEL.get(), "肌纤维凝胶");
        addItemDescriptions(NuminaItems.MYOFIBER_GEL.get(), "一种浓稠的导电膏体，非常适合填充人造肌肉中肌纤维之间的空隙。");
        add(NuminaItems.PLATING_IRON.get(), "铁板");
        addItemDescriptions(NuminaItems.PLATING_IRON.get(), "由铁制成的结构合成组件，用于制作某些模块。");
        add(NuminaItems.PLATING_DIAMOND.get(), "钻石板");
        addItemDescriptions(NuminaItems.PLATING_DIAMOND.get(), "由钻石制成的结构合成组件，用于制作某些模块。");
        add(NuminaItems.PLATING_NETHERITE.get(), "下界合金板");
        addItemDescriptions(NuminaItems.PLATING_NETHERITE.get(), "由下界合金制成的结构合成组件，用于制作某些模块。");
        add(NuminaItems.PARACHUTE.get(), "降落伞");
        addItemDescriptions(NuminaItems.PARACHUTE.get(), "一种可在半空中展开和回收的简易可重复使用降落伞。");
        add(NuminaItems.RUBBER_HOSE.get(), "绝缘橡胶软管");
        addItemDescriptions(NuminaItems.RUBBER_HOSE.get(), "能够承受极端高温或严寒的重度绝缘橡胶软管。");
        add(NuminaItems.SERVO.get(), "伺服电机");
        addItemDescriptions(NuminaItems.SERVO.get(), "一种使用脉冲调制信号执行极高精度动作的特殊电机。");
        add(NuminaItems.SOLAR_PANEL.get(), "太阳能板");
        addItemDescriptions(NuminaItems.SOLAR_PANEL.get(), "一种利用阳光发电的光敏装置。");
        add(NuminaItems.SOLENOID.get(), "螺线管");
        addItemDescriptions(NuminaItems.SOLENOID.get(), "缠绕在铁磁芯上的导线构成了一个基础电磁铁。");
        add(NuminaItems.WIRING_COPPER.get(), "铜导线");
        addItemDescriptions(NuminaItems.WIRING_COPPER.get(), "一种具有高电压容量和高精度的特殊导线，为动力装甲的精密电子设备所必需。");
        add(NuminaItems.WIRING_GOLD.get(), "金导线");
        addItemDescriptions(NuminaItems.WIRING_GOLD.get(), "一种极其特殊的导线，具有高电压容量和高精度，为动力装甲的精密电子设备所必需。");
    }
    @Override
    public void addItemUpgrades() {
        add(NuminaItems.TIER_2_SMITHING_UPGRADE_TEMPLATE.get(), "2级锻造升级");
        addItemDescriptions(NuminaItems.TIER_2_SMITHING_UPGRADE_TEMPLATE.get(), "用于将某些模块和模块化物品从1级升级到2级。");
        add(NuminaItems.TIER_3_SMITHING_UPGRADE_TEMPLATE.get(), "3级锻造升级");
        addItemDescriptions(NuminaItems.TIER_3_SMITHING_UPGRADE_TEMPLATE.get(), "用于将某些模块和模块化物品从2级升级到3级。");
        add(NuminaItems.TIER_4_SMITHING_UPGRADE_TEMPLATE.get(), "4级锻造升级");
        addItemDescriptions(NuminaItems.TIER_4_SMITHING_UPGRADE_TEMPLATE.get(), "用于将某些模块和模块化物品从3级升级到4级。");
    }
    @Override
    public void addModuleCategories() {
        add(ModuleCategory.NONE.getTranslationKey(), "无");
        add(ModuleCategory.DEBUG.getTranslationKey(), "调试模块");
        add(ModuleCategory.ARMOR.getTranslationKey(), "装甲模块");
        add(ModuleCategory.ENERGY_STORAGE.getTranslationKey(), "能量存储");
        add(ModuleCategory.ENERGY_GENERATION.getTranslationKey(), "能量生产");
        add(ModuleCategory.FLUID_STORAGE.getTranslationKey(), "流体存储");
        add(ModuleCategory.TOOL.getTranslationKey(), "工具");
        add(ModuleCategory.AXE.getTranslationKey(), "斧");
        add(ModuleCategory.HOE.getTranslationKey(), "锄");
        add(ModuleCategory.PICKAXE.getTranslationKey(), "镐");
        add(ModuleCategory.SHOVEL.getTranslationKey(), "锹");
        add(ModuleCategory.WEAPON.getTranslationKey(), "武器");
        add(ModuleCategory.MOVEMENT.getTranslationKey(), "移动");
        add(ModuleCategory.COSMETIC.getTranslationKey(), "装饰");
        add(ModuleCategory.VISION.getTranslationKey(), "视觉");
        add(ModuleCategory.ENVIRONMENTAL.getTranslationKey(), "环境");
        add(ModuleCategory.SPECIAL.getTranslationKey(), "特殊");
        add(ModuleCategory.MINING_ENHANCEMENT.getTranslationKey(), "采矿增强");
        add(ModuleCategory.MINING_ENCHANTMENT.getTranslationKey(), "采矿附魔");
    }
    @Override
    public void addConfig() {
        add(NuminaConstants.CONFIG_USE_FOV_FIX, "使用视场角修正");
        add(NuminaConstants.CONFIG_USE_FOV_NORMALIZE, "标准化视场角");
        add(NuminaConstants.CONFIG_FOV_FIX_DEAULT_STATE, "视场角修正默认状态");
        add(NuminaConstants.CONFIG_USE_SOUNDS, "使用音效");
        add(NuminaConstants.CONFIG_DEBUGGING_INFO, "启用调试信息");
    }
}
