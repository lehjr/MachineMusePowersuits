package numina.client.lang;

import lehjr.numina.common.capabilities.module.powermodule.ModuleCategory;
import lehjr.numina.common.constants.ModuleProperties;
import lehjr.numina.common.constants.NuminaConstants;
import lehjr.numina.common.registration.NuminaBlocks;
import lehjr.numina.common.registration.NuminaEntities;
import lehjr.numina.common.registration.NuminaItems;
import net.minecraft.data.PackOutput;

public class NuminaLanguageProvider_RU_RU extends AbstractLanguageProviderNumina {
    public NuminaLanguageProvider_RU_RU(PackOutput output) {
        super(output, NuminaConstants.MOD_ID, "ru_ru");
    }

    @Override
    public void addItemGroup() {
        add(NuminaConstants.CREATIVE_TAB_TRANSLATION_KEY, "Numina");
    }

    @Override
    public void addGui() {
        add("gui.numina.chargingbase", "Зарядная станция");
        add(NuminaConstants.TOOLTIP_CHARGING_BASE, "Заряжает надетые предметы сущности");

        add("numina.energy", "Энергия");
        add("key.numina.fovfixtoggle", "Переключить исправление поля зрения");
        add("message.numina.fovfixtoggle.enabled", "Исправление поля зрения включено");
        add("message.numina.fovfixtoggle.disabled", "Исправление поля зрения отключено");

        add(NuminaConstants.GUI_CREATIVE_INSTALL, "Установить");
        add(NuminaConstants.GUI_CREATIVE_INSTALL_DESC, "Устанавливает модуль в выбранный модульный предмет, когда игрок находится в творческом режиме");
        add(NuminaConstants.GUI_CREATIVE_INSTALL_ALL, "Установить всё");
        add(NuminaConstants.GUI_CREATIVE_INSTALL_ALL_DESC, "Устанавливает все совместимые модули максимального уровня в выбранный модульный предмет, когда игрок находится в творческом режиме");
    }

    @Override
    public void addArmorStand() {
        add(NuminaItems.ARMOR_STAND_ITEM.get(), "Стойка для брони");
        add(NuminaEntities.ARMOR_STAND__ENTITY_TYPE.get(), "Стойка для брони");
    }

    @Override
    public void addModuleTradeoffs() {
        addTradeoff(ModuleProperties.MAX_ENERGY, "Максимальная энергия");
        addTradeoff(ModuleProperties.MAX_TRAMSFER, "Максимальная передача за тик");
        addTradeoff(ModuleProperties.HARVEST_SPEED, "Скорость добычи");
        addTradeoff(ModuleProperties.ACTIVATION_PERCENT, "Процент активации");
        addTradeoff(ModuleProperties.ALPHA, "Альфа");
        addTradeoff(ModuleProperties.AMPERAGE, "Сила тока");
        addTradeoff(ModuleProperties.ARMOR_VALUE_ENERGY, "Броня (энергетическая)");
        addTradeoff(ModuleProperties.ARMOR_ENERGY_CONSUMPTION, "Энергия за единицу урона");
        addTradeoff(ModuleProperties.ARMOR_VALUE_PHYSICAL, "Броня (физическая)");
        addTradeoff(ModuleProperties.ARMOR_TOUGHNESS, "Твёрдость брони");
        addTradeoff(ModuleProperties.AUTO_FEEDER_EFFICIENCY, "Эффективность автокормушки");
        addTradeoff(ModuleProperties.SELECTIVE_MINER_LIMIT, "Лимит блоков");
        addTradeoff(ModuleProperties.COOLING_BONUS, "Бонус охлаждения");
        addTradeoff(ModuleProperties.HEAT_ACTIVATION_PERCENT, "% тепловой активации");
        addTradeoff(ModuleProperties.MINING_DIAMETER, "Диаметр добычи");
        addTradeoff(ModuleProperties.AQUA_HARVEST_SPEED, "Скорость добычи");
        addTradeoff(ModuleProperties.ARMOR_POINTS, "ед.");
        addTradeoff(ModuleProperties.BLUE, "Синий");
        addTradeoff(ModuleProperties.BLUE_HUE, "Синий оттенок люкс-конденсатора");
        addTradeoff(ModuleProperties.CARRY_THROUGH, "Пробитие");
        addTradeoff(ModuleProperties.COMPENSATION, "Компенсация");
        addTradeoff(ModuleProperties.DIAMETER, "Диаметр");
        addTradeoff(ModuleProperties.DISTANCE_REDUCTION, "Сокращение дистанции");
        addTradeoff(ModuleProperties.EFFICIENCY, "Эффективность");
        addTradeoff(ModuleProperties.ENCHANTMENT_LEVEL, "Уровень зачарования");
        addTradeoff(ModuleProperties.ENERGY_CONSUMPTION, "Потребление энергии");
        addTradeoff(ModuleProperties.ENERGY_GENERATED, "Выработанная энергия");
        addTradeoff(ModuleProperties.ENERGY_GENERATION_PER_BLOCK, "Энергия за блок");
        addTradeoff(ModuleProperties.ENERGY_GENERATION_DAY, "Дневная выработка энергии");
        addTradeoff(ModuleProperties.ENERGY_GENERATION_NIGHT, "Ночная выработка энергии");
        addTradeoff(ModuleProperties.ENERGY_PER_TICK, "Энергия за тик");
        addTradeoff(ModuleProperties.FIELD_OF_VIEW, "Множитель поля зрения");
        addTradeoff(ModuleProperties.FOV, "Поле зрения");
        addTradeoff(ModuleProperties.MODULE_FIELD_STRENGTH, "Сила поля");
        addTradeoff(ModuleProperties.FORTUNE_ENERGY_CONSUMPTION, "Энергопотребление Удачи");
        addTradeoff(ModuleProperties.FORTUNE_ENCHANTMENT_LEVEL, "Уровень Удачи");
        addTradeoff(ModuleProperties.GREEN, "Зелёный");
        addTradeoff(ModuleProperties.GREEN_HUE, "Зелёный оттенок люкс-конденсатора");
        addTradeoff(ModuleProperties.MAXIMUM_HEAT, "Максимальный нагрев");
        addTradeoff(ModuleProperties.HEAT_EMISSION, "Тепловыделение");
        addTradeoff(ModuleProperties.HEAT_GENERATION, "Генерация тепла");
        addTradeoff(ModuleProperties.HEAT_GENERATION_DAY, "Дневная генерация тепла");
        addTradeoff(ModuleProperties.HEAT_GENERATION_NIGHT, "Ночная генерация тепла");
        addTradeoff(ModuleProperties.FLUID_TANK_SIZE, "Объём бака");
        addTradeoff(ModuleProperties.IMPACT, "Сила удара");
        addTradeoff(ModuleProperties.JUMP_BOOST, "Усиление прыжка");
        addTradeoff(ModuleProperties.JETBOOTS_THRUST, "Тяга реактивных ботинок");
        addTradeoff(ModuleProperties.JETPACK_THRUST, "Тяга реактивного ранца");
        addTradeoff(ModuleProperties.KNOCKBACK_RESISTANCE, "Сопротивление отбрасыванию");
        addTradeoff(ModuleProperties.PUNCH_DAMAGE, "Урон в ближнем бою");
        addTradeoff(ModuleProperties.PUNCH_KNOCKBACK, "Отбрасывание в ближнем бою");
        addTradeoff(ModuleProperties.MOVEMENT_RESISTANCE, "Сопротивление движению");
        addTradeoff(ModuleProperties.MULTIPLIER, "Множитель");
        addTradeoff(ModuleProperties.OPACITY, "Непрозрачность люкс-конденсатора");
        addTradeoff(ModuleProperties.OVERCLOCK, "Разгон");
        addTradeoff(ModuleProperties.PLASMA_CANNON_DAMAGE_AT_FULL_CHARGE, "Урон плазмы при полном заряде");
        addTradeoff(ModuleProperties.PLASMA_CANNON_EXPLOSIVENESS, "Взрывоопасность плазмы");
        addTradeoff(ModuleProperties.POWER, "Мощность");
        addTradeoff(ModuleProperties.HARVEST_ENERGY_CONSUMPTION, "Энергия добычи");
        addTradeoff(ModuleProperties.ON_USE_ENERGY_CONSUMPTION, "Энергия использования");
        addTradeoff(ModuleProperties.RADIUS, "Радиус");
        addTradeoff(ModuleProperties.RANGE, "Дальность");
        addTradeoff(ModuleProperties.RED, "Красный");
        addTradeoff(ModuleProperties.RED_HUE, "Красный оттенок люкс-конденсатора");
        addTradeoff(ModuleProperties.SILK_TOUCH_ENERGY_CONSUMPTION, "Энергопотребление Шёлкового касания");
        addTradeoff(ModuleProperties.BLADE_DAMAGE, "Урон вращающегося лезвия");
        addTradeoff(ModuleProperties.SPRINT_ASSIST, "Помощь при беге");
        addTradeoff(ModuleProperties.SPRINT_ENERGY_CONSUMPTION, "Расход энергии при беге");
        addTradeoff(ModuleProperties.EXHAUSTION_COMPENSATION, "Компенсация истощения");
        addTradeoff(ModuleProperties.SPRINT_SPEED_MULTIPLIER, "Множитель скорости бега");
        addTradeoff(ModuleProperties.STEAM_ELECTRIC_ENERGY_GENERATION, "Паровая генерация");
        addTradeoff(ModuleProperties.STEAM_ELECTRIC_WATER_CONSUMPTION, "Расход воды");
        addTradeoff(ModuleProperties.THERMOELECTRIC_ENERGY_GENERATION, "Термоэлектрическая генерация");
        addTradeoff(ModuleProperties.THRUST, "Тяга");
        addTradeoff(ModuleProperties.SWIM_BOOST_AMOUNT, "Ускорение плавания");
        addTradeoff(ModuleProperties.VERTICALITY, "Вертикальность");
        addTradeoff(ModuleProperties.VOLTAGE, "Напряжение");
        addTradeoff(ModuleProperties.WALKING_ASSISTANCE, "Помощь при ходьбе");
        addTradeoff(ModuleProperties.WALKING_ENERGY_CONSUMPTION, "Расход энергии при ходьбе");
        addTradeoff(ModuleProperties.WALKING_SPEED_MULTIPLIER, "Множитель скорости ходьбы");
        addTradeoff(ModuleProperties.FLIGHT_VERTICALITY, "Коэффициент угла взгляда по Y");
    }

    @Override
    public void addBlocks() {
        add(NuminaBlocks.CHARGING_BASE_BLOCK.get(), "Зарядная станция");
    }

    @Override
    public void addToolTips() {
        add(NuminaConstants.TOOLTIP_BATTERY_ENERGY, "%s/%s FE");
        add(NuminaConstants.TOOLTIP_PRESS_SHIFT, "Удерживайте SHIFT для получения дополнительной информации.");
        add(NuminaConstants.TOOLTIP_CHANGE_MODES, "Смена режимов: нажмите и удерживайте цифру слота панели быстрого доступа, в котором находится Силовой кулак.");
        add(NuminaConstants.TOOLTIP_ENERGY, "Энергия: ");
        add(NuminaConstants.TOOLTIP_NO_MODULES, "Модули не установлены! Этот предмет бесполезен, пока вы не добавите модули на Верстаке изобретателя.");
        add(NuminaConstants.TOOLTIP_INSTALLED_MODULES, "Установленные модули:");
        add(NuminaConstants.TOOLTIP_MODE, "Режим: ");
    }

    @Override
    public void addModules() {
        add(NuminaItems.BATTERY_1.get(), "Базовая батарея");
        addItemDescriptions(NuminaItems.BATTERY_1.get(), "Встройте батарею, чтобы предмет мог накапливать энергию.");

        add(NuminaItems.BATTERY_2.get(), "Продвинутая батарея");
        addItemDescriptions(NuminaItems.BATTERY_2.get(), "Встройте батарею, чтобы предмет мог накапливать энергию.");

        add(NuminaItems.BATTERY_3.get(), "Элитная батарея");
        addItemDescriptions(NuminaItems.BATTERY_3.get(), "Встройте самую совершенную батарею для хранения огромного количества энергии.");

        add(NuminaItems.BATTERY_4.get(), "Совершенная батарея");
        addItemDescriptions(NuminaItems.BATTERY_4.get(), "Экспериментальное высокотехнологичное хранилище энергии, теперь почти без шанса взорваться (мы так думаем). Несмотря на злые слухи, оно не основано на украденных инопланетных технологиях.");
    }
    @Override
    public void addComponents() {
        add(NuminaItems.ARTIFICIAL_MUSCLE.get(), "Искусственная мышца");
        addItemDescriptions(NuminaItems.ARTIFICIAL_MUSCLE.get(), "Электрическая искусственная мышца с меньшей амплитудой движения, чем у человеческой мышцы, но на порядки сильнее.");
        add(NuminaItems.CARBON_MYOFIBER.get(), "Углеродное миоволокно");
        addItemDescriptions(NuminaItems.CARBON_MYOFIBER.get(), "Небольшой пучок углеродных волокон, очищенный для использования в искусственных мышцах.");
        add(NuminaItems.CAPACITOR_1.get(), "Конденсатор Mk1");
        addItemDescriptions(NuminaItems.CAPACITOR_1.get(), "Очень простой конденсатор.");
        add(NuminaItems.CAPACITOR_2.get(), "Конденсатор Mk2");
        addItemDescriptions(NuminaItems.CAPACITOR_2.get(), "Слегка улучшенный конденсатор.");
        add(NuminaItems.CAPACITOR_3.get(), "Конденсатор Mk3");
        addItemDescriptions(NuminaItems.CAPACITOR_3.get(), "Значительно улучшенный конденсатор.");
        add(NuminaItems.CAPACITOR_4.get(), "Конденсатор Mk4");
        addItemDescriptions(NuminaItems.CAPACITOR_4.get(), "Радикально улучшенный, сверхмощный конденсатор.");
        add(NuminaItems.COMPUTER_CHIP.get(), "Компьютерный чип");
        addItemDescriptions(NuminaItems.COMPUTER_CHIP.get(), "Улучшенная схема управления с процессором, способным выполнять более сложные вычисления.");
        add(NuminaItems.CONTROL_CIRCUIT_1.get(), "Примитивная схема управления");
        addItemDescriptions(NuminaItems.CONTROL_CIRCUIT_1.get(), "Вы уверены, что эта штука вообще заработает? Она и должна так дымить?");
        add(NuminaItems.CONTROL_CIRCUIT_2.get(), "Прототип схемы управления");
        addItemDescriptions(NuminaItems.CONTROL_CIRCUIT_2.get(), "О, смотрите. Теперь она вроде как работает.");
        add(NuminaItems.CONTROL_CIRCUIT_3.get(), "Прототип схемы управления Mk2");
        addItemDescriptions(NuminaItems.CONTROL_CIRCUIT_3.get(), "Простой сетевой микроконтроллер для координации отдельного компонента.");
        add(NuminaItems.CONTROL_CIRCUIT_4.get(), "Схема управления");
        addItemDescriptions(NuminaItems.CONTROL_CIRCUIT_4.get(), "Высокотехнологичный сетевой микроконтроллер.");
        add(NuminaItems.FIELD_EMITTER.get(), "Излучатель силового поля");
        addItemDescriptions(NuminaItems.FIELD_EMITTER.get(), "Продвинутое устройство, напрямую управляющее электромагнитными и гравитационными полями в области.");
        add(NuminaItems.GLIDER_WING.get(), "Крыло планера");
        addItemDescriptions(NuminaItems.GLIDER_WING.get(), "Лёгкое аэродинамическое крыло с электромагнитом для быстрого раскрытия и складывания.");
        add(NuminaItems.ION_THRUSTER.get(), "Ионный двигатель");
        addItemDescriptions(NuminaItems.ION_THRUSTER.get(), "По сути, миниатюрный ускоритель частиц. Разгоняет ионы почти до скорости света для создания тяги.");
        add(NuminaItems.LASER_EMITTER.get(), "Голографический излучатель");
        addItemDescriptions(NuminaItems.LASER_EMITTER.get(), "Многоцветная лазерная матрица, способная дёшево изменять внешний вид объекта.");
        add(NuminaItems.MAGNET.get(), "Магнит");
        addItemDescriptions(NuminaItems.MAGNET.get(), "Металлическое устройство, создающее магнитное поле, притягивающее предметы к игроку.");
        add(NuminaItems.MYOFIBER_GEL.get(), "Миоволоконный гель");
        addItemDescriptions(NuminaItems.MYOFIBER_GEL.get(), "Густая токопроводящая паста, идеально подходящая для заполнения пространства между миоволокнами в искусственной мышце.");
        add(NuminaItems.PLATING_IRON.get(), "Железная пластина");
        addItemDescriptions(NuminaItems.PLATING_IRON.get(), "Конструкционный компонент из железа, используемый для создания некоторых модулей.");
        add(NuminaItems.PLATING_DIAMOND.get(), "Алмазная пластина");
        addItemDescriptions(NuminaItems.PLATING_DIAMOND.get(), "Конструкционный компонент из алмаза, используемый для создания некоторых модулей.");
        add(NuminaItems.PLATING_NETHERITE.get(), "Незеритовая пластина");
        addItemDescriptions(NuminaItems.PLATING_NETHERITE.get(), "Конструкционный компонент из незерита, используемый для создания некоторых модулей.");
        add(NuminaItems.PARACHUTE.get(), "Парашют");
        addItemDescriptions(NuminaItems.PARACHUTE.get(), "Простой многоразовый парашют, который можно раскрыть и убрать прямо в воздухе.");
        add(NuminaItems.RUBBER_HOSE.get(), "Изолированный резиновый шланг");
        addItemDescriptions(NuminaItems.RUBBER_HOSE.get(), "Хорошо изолированный резиновый шланг, способный выдерживать экстремальную жару или холод.");
        add(NuminaItems.SERVO.get(), "Сервопривод");
        addItemDescriptions(NuminaItems.SERVO.get(), "Особый тип двигателя, использующий импульсно-модулированный сигнал для выполнения очень точных движений.");
        add(NuminaItems.SOLAR_PANEL.get(), "Солнечная панель");
        addItemDescriptions(NuminaItems.SOLAR_PANEL.get(), "Светочувствительное устройство, вырабатывающее электричество от солнечного света.");
        add(NuminaItems.SOLENOID.get(), "Соленоид");
        addItemDescriptions(NuminaItems.SOLENOID.get(), "Провода, намотанные вокруг ферромагнитного сердечника, образуют простейший электромагнит.");
        add(NuminaItems.WIRING_COPPER.get(), "Медная проводка");
        addItemDescriptions(NuminaItems.WIRING_COPPER.get(), "Особый тип проводки с высокой вольтовой ёмкостью и точностью, необходимый для чувствительной электроники силовой брони.");
        add(NuminaItems.WIRING_GOLD.get(), "Золотая проводка");
        addItemDescriptions(NuminaItems.WIRING_GOLD.get(), "Совершенно особый тип проводки с высокой вольтовой ёмкостью и точностью, необходимый для чувствительной электроники силовой брони.");
    }
    @Override
    public void addItemUpgrades() {
        add(NuminaItems.TIER_2_SMITHING_UPGRADE_TEMPLATE.get(), "Кузнечное улучшение 2-го уровня");
        addItemDescriptions(NuminaItems.TIER_2_SMITHING_UPGRADE_TEMPLATE.get(), "Используется для улучшения некоторых модулей и модульных предметов с 1-го уровня до 2-го.");
        add(NuminaItems.TIER_3_SMITHING_UPGRADE_TEMPLATE.get(), "Кузнечное улучшение 3-го уровня");
        addItemDescriptions(NuminaItems.TIER_3_SMITHING_UPGRADE_TEMPLATE.get(), "Используется для улучшения некоторых модулей и модульных предметов со 2-го уровня до 3-го.");
        add(NuminaItems.TIER_4_SMITHING_UPGRADE_TEMPLATE.get(), "Кузнечное улучшение 4-го уровня");
        addItemDescriptions(NuminaItems.TIER_4_SMITHING_UPGRADE_TEMPLATE.get(), "Используется для улучшения некоторых модулей и модульных предметов с 3-го уровня до 4-го.");
    }
    @Override
    public void addModuleCategories() {
        add(ModuleCategory.NONE.getTranslationKey(), "Нет");
        add(ModuleCategory.DEBUG.getTranslationKey(), "Отладочные модули");
        add(ModuleCategory.ARMOR.getTranslationKey(), "Модули брони");
        add(ModuleCategory.ENERGY_STORAGE.getTranslationKey(), "Хранение энергии");
        add(ModuleCategory.ENERGY_GENERATION.getTranslationKey(), "Выработка энергии");
        add(ModuleCategory.FLUID_STORAGE.getTranslationKey(), "Хранение жидкостей");
        add(ModuleCategory.TOOL.getTranslationKey(), "Инструмент");
        add(ModuleCategory.AXE.getTranslationKey(), "Топор");
        add(ModuleCategory.HOE.getTranslationKey(), "Мотыга");
        add(ModuleCategory.PICKAXE.getTranslationKey(), "Кирка");
        add(ModuleCategory.SHOVEL.getTranslationKey(), "Лопата");
        add(ModuleCategory.WEAPON.getTranslationKey(), "Оружие");
        add(ModuleCategory.MOVEMENT.getTranslationKey(), "Движение");
        add(ModuleCategory.COSMETIC.getTranslationKey(), "Косметика");
        add(ModuleCategory.VISION.getTranslationKey(), "Зрение");
        add(ModuleCategory.ENVIRONMENTAL.getTranslationKey(), "Окружающая среда");
        add(ModuleCategory.SPECIAL.getTranslationKey(), "Особое");
        add(ModuleCategory.MINING_ENHANCEMENT.getTranslationKey(), "Улучшение добычи");
        add(ModuleCategory.MINING_ENCHANTMENT.getTranslationKey(), "Зачарование добычи");
    }
    @Override
    public void addConfig() {
        add(NuminaConstants.CONFIG_USE_FOV_FIX, "Использовать исправление поля зрения");
        add(NuminaConstants.CONFIG_USE_FOV_NORMALIZE, "Нормализовать поле зрения");
        add(NuminaConstants.CONFIG_FOV_FIX_DEAULT_STATE, "Состояние исправления поля зрения по умолчанию");
        add(NuminaConstants.CONFIG_USE_SOUNDS, "Использовать звуки");
        add(NuminaConstants.CONFIG_DEBUGGING_INFO, "Включить отладочную информацию");
    }
}
