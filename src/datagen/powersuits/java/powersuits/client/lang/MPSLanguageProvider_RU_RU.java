package powersuits.client.lang;

import lehjr.powersuits.common.constants.MPSConstants;
import lehjr.powersuits.common.registration.MPSBlocks;
import lehjr.powersuits.common.registration.MPSItems;
import net.minecraft.data.PackOutput;

public class MPSLanguageProvider_RU_RU extends AbstractLangageProviderMPS {
    public MPSLanguageProvider_RU_RU(PackOutput output) {
        super(output, MPSConstants.MOD_ID, "ru_ru");
    }

    @Override
    public void addItemGroup() {
        add(MPSConstants.CREATIVE_TAB_TRANSLATION_KEY, "Modular Powersuits");
    }

    @Override
    public void addModularItems() {
        add(MPSItems.POWER_ARMOR_HELMET_1.get(), "Шлем силовой брони 1");
        add(MPSItems.POWER_ARMOR_HELMET_2.get(), "Шлем силовой брони 2");
        add(MPSItems.POWER_ARMOR_HELMET_3.get(), "Шлем силовой брони 3");
        add(MPSItems.POWER_ARMOR_HELMET_4.get(), "Шлем силовой брони 4");

        add(MPSItems.POWER_ARMOR_CHESTPLATE_1.get(), "Нагрудник силовой брони 1");
        add(MPSItems.POWER_ARMOR_CHESTPLATE_2.get(), "Нагрудник силовой брони 2");
        add(MPSItems.POWER_ARMOR_CHESTPLATE_3.get(), "Нагрудник силовой брони 3");
        add(MPSItems.POWER_ARMOR_CHESTPLATE_4.get(), "Нагрудник силовой брони 4");

        add(MPSItems.POWER_ARMOR_LEGGINGS_1.get(), "Поножи силовой брони 1");
        add(MPSItems.POWER_ARMOR_LEGGINGS_2.get(), "Поножи силовой брони 2");
        add(MPSItems.POWER_ARMOR_LEGGINGS_3.get(), "Поножи силовой брони 3");
        add(MPSItems.POWER_ARMOR_LEGGINGS_4.get(), "Поножи силовой брони 4");

        add(MPSItems.POWER_ARMOR_BOOTS_1.get(), "Ботинки силовой брони 1");
        add(MPSItems.POWER_ARMOR_BOOTS_2.get(), "Ботинки силовой брони 2");
        add(MPSItems.POWER_ARMOR_BOOTS_3.get(), "Ботинки силовой брони 3");
        add(MPSItems.POWER_ARMOR_BOOTS_4.get(), "Ботинки силовой брони 4");

        add(MPSItems.POWER_FIST_1.get(), "Силовой кулак 1");
        add(MPSItems.POWER_FIST_2.get(), "Силовой кулак 2");
        add(MPSItems.POWER_FIST_3.get(), "Силовой кулак 3");
        add(MPSItems.POWER_FIST_4.get(), "Силовой кулак 4");
    }

    @Override
    public void addModules() {
        // Armor =======================================================================================
        add(MPSItems.IRON_PLATING_MODULE.get(), "Железная обшивка");
        addItemDescriptions(MPSItems.IRON_PLATING_MODULE.get(), "Железная обшивка тяжёлая, но обеспечивает немного больше защиты.");

        add(MPSItems.DIAMOND_PLATING_MODULE.get(), "Алмазная обшивка");
        addItemDescriptions(MPSItems.DIAMOND_PLATING_MODULE.get(), "Алмазная обшивка прочнее и дороже в изготовлении, но обеспечивает лучшую защиту.");

        add(MPSItems.NETHERITE_PLATING_MODULE.get(), "Незеритовая обшивка");
        addItemDescriptions(MPSItems.NETHERITE_PLATING_MODULE.get(), "Броневая обшивка из незерита.");

        add(MPSItems.ENERGY_SHIELD_MODULE.get(), "Энергетический щит");
        addItemDescriptions(MPSItems.ENERGY_SHIELD_MODULE.get(), "Энергетические щиты намного легче обшивки, но потребляют энергию.");

        // Cosmetic ====================================================================================
        add(MPSItems.TRANSPARENT_ARMOR_MODULE.get(), "Прозрачная броня");
        addItemDescriptions(MPSItems.TRANSPARENT_ARMOR_MODULE.get(), "Делает предмет прозрачным, позволяя показать ваш скин без потери защиты брони.");

        // Energy Generation ===========================================================================
        add(MPSItems.COMBUSTION_GENERATOR_MODULE.get(), "Угольный генератор");
        addItemDescriptions(MPSItems.COMBUSTION_GENERATOR_MODULE.get(), "Вырабатывает энергию из твёрдого топлива.");

        add(MPSItems.SOLAR_GENERATOR_MODULE_1.get(), "Солнечный генератор 1");
        addItemDescriptions(MPSItems.SOLAR_GENERATOR_MODULE_1.get(), "Пусть солнце питает ваши приключения.");

        add(MPSItems.SOLAR_GENERATOR_MODULE_2.get(), "Солнечный генератор 2");
        addItemDescriptions(MPSItems.SOLAR_GENERATOR_MODULE_2.get(), "Пусть солнце питает ваши приключения.");

        add(MPSItems.SOLAR_GENERATOR_MODULE_3.get(), "Солнечный генератор 3");
        addItemDescriptions(MPSItems.SOLAR_GENERATOR_MODULE_3.get(), "Пусть солнце питает ваши приключения.");

        add(MPSItems.SOLAR_GENERATOR_MODULE_4.get(), "Солнечный генератор 4");
        addItemDescriptions(MPSItems.SOLAR_GENERATOR_MODULE_4.get(), "Пусть солнце питает ваши приключения.");

        add(MPSItems.KINETIC_GENERATOR_MODULE.get(), "Кинетический генератор");
        addItemDescriptions(MPSItems.KINETIC_GENERATOR_MODULE.get(), "Вырабатывает энергию за счёт вашего движения.");

        add(MPSItems.THERMAL_GENERATOR_MODULE_1.get(), "Термальный генератор 1");
        addItemDescriptions(MPSItems.THERMAL_GENERATOR_MODULE_1.get(), "Вырабатывает энергию из экстремально высокой температуры.");

        add(MPSItems.THERMAL_GENERATOR_MODULE_2.get(), "Термальный генератор 2");
        addItemDescriptions(MPSItems.THERMAL_GENERATOR_MODULE_2.get(), "Вырабатывает энергию из экстремально высокой температуры.");

        add(MPSItems.THERMAL_GENERATOR_MODULE_3.get(), "Термальный генератор 3");
        addItemDescriptions(MPSItems.THERMAL_GENERATOR_MODULE_3.get(), "Вырабатывает энергию из экстремально высокой температуры.");

        add(MPSItems.THERMAL_GENERATOR_MODULE_4.get(), "Термальный генератор 4");
        addItemDescriptions(MPSItems.THERMAL_GENERATOR_MODULE_4.get(), "Вырабатывает энергию из экстремально высокой температуры.");

        // Environmental ===============================================================================
        add(MPSItems.AUTO_FEEDER_MODULE.get(), "Автокормушка");
        addItemDescriptions(MPSItems.AUTO_FEEDER_MODULE.get(), "Когда вы проголодаетесь, этот модуль возьмёт еду из самого нижнего левого слота инвентаря, покормит вас и сохранит остальное на потом.");

        add(MPSItems.COOLANT_TANK_MODULE_1.get(), "Бак с хладагентом 1");
        addItemDescriptions(MPSItems.COOLANT_TANK_MODULE_1.get(), "Повышает выходную мощность термальных генераторов и обеспечивает аварийное охлаждение.");

        add(MPSItems.COOLANT_TANK_MODULE_2.get(), "Бак с хладагентом 2");
        addItemDescriptions(MPSItems.COOLANT_TANK_MODULE_2.get(), "Повышает выходную мощность термальных генераторов и обеспечивает аварийное охлаждение.");

        add(MPSItems.COOLANT_TANK_MODULE_3.get(), "Бак с хладагентом 3");
        addItemDescriptions(MPSItems.COOLANT_TANK_MODULE_3.get(), "Повышает выходную мощность термальных генераторов и обеспечивает аварийное охлаждение.");

        add(MPSItems.COOLANT_TANK_MODULE_4.get(), "Бак с хладагентом 4");
        addItemDescriptions(MPSItems.COOLANT_TANK_MODULE_4.get(), "Повышает выходную мощность термальных генераторов и обеспечивает аварийное охлаждение.");

        add(MPSItems.MOB_REPULSOR_MODULE.get(), "Отталкиватель мобов");
        addItemDescriptions(MPSItems.MOB_REPULSOR_MODULE.get(), "Отталкивает мобов от вас при активации, но постоянно расходует энергию. Настоятельно рекомендуется назначить этот модуль на горячую клавишу из-за высокого энергопотребления.");

        add(MPSItems.WATER_ELECTROLYZER_MODULE.get(), "Электролизёр воды");
        addItemDescriptions(MPSItems.WATER_ELECTROLYZER_MODULE.get(), "Когда у вас заканчивается воздух, этот модуль пропускает разряд через воду вокруг вас, создавая небольшой пузырёк для дыхания.");

        // Mining Enchantments =========================================================================
        add(MPSItems.AQUA_AFFINITY_MODULE.get(), "Подводник");
        addItemDescriptions(MPSItems.AQUA_AFFINITY_MODULE.get(), "Снижает штраф к скорости при использовании инструмента под водой.");

        add(MPSItems.SILK_TOUCH_MODULE.get(), "Зачарование Шёлковое касание");
        addItemDescriptions(MPSItems.SILK_TOUCH_MODULE.get(), "Модуль, дающий зачарование Шёлковое касание.");

        add(MPSItems.FORTUNE_MODULE.get(), "Зачарование Удача");
        addItemDescriptions(MPSItems.FORTUNE_MODULE.get(), "Модуль, дающий зачарование Удача.");

        // Mining Enhancements =========================================================================
        add(MPSItems.VEIN_MINER_MODULE.get(), "Жилокопатель");
        addItemDescriptions(MPSItems.VEIN_MINER_MODULE.get(), "Модуль для добычи целых рудных жил.");

        add(MPSItems.TUNNEL_BORE_MODULE.get(), "Тоннельный бур");
        addItemDescriptions(MPSItems.TUNNEL_BORE_MODULE.get(), "Модуль, позволяющий модулю кирки добывать область 5x5 блоков одновременно.");

        add(MPSItems.SELECTIVE_MINER_MODULE.get(), "Выборочный шахтёр");
        addItemDescriptions(MPSItems.SELECTIVE_MINER_MODULE.get(), "Ломает блоки подобно жилокопателю, но выборочно. Удерживайте Shift и нажмите, чтобы выбрать тип блока.");

        // Movement ====================================================================================
        add(MPSItems.BLINK_DRIVE_MODULE.get(), "Блинк-привод");
        addItemDescriptions(MPSItems.BLINK_DRIVE_MODULE.get(), "Попадите из точки А в точку В через точку Б, где точка Б — складка пространства и времени.");

        add(MPSItems.CLIMB_ASSIST_MODULE.get(), "Помощь при подъёме");
        addItemDescriptions(MPSItems.CLIMB_ASSIST_MODULE.get(), "Пара выделенных сервоприводов позволяет легко взбираться на уступы высотой в 1 метр.");

        add(MPSItems.DIMENSIONAL_RIFT_MODULE.get(), "Генератор пространственного разлома");
        addItemDescriptions(MPSItems.DIMENSIONAL_RIFT_MODULE.get(), "Создаёт разлом в пространственно-временном континууме, телепортирующий игрока в соответствующие координаты в Нижнем или Верхнем мире.");

        add(MPSItems.FLIGHT_CONTROL_MODULE.get(), "Управление полётом");
        addItemDescriptions(MPSItems.FLIGHT_CONTROL_MODULE.get(), "Встроенная схема управления, помогающая лучше летать. Нажмите Z, чтобы снижаться.");

        add(MPSItems.GLIDER_MODULE.get(), "Планер");

        addItemDescriptions(MPSItems.GLIDER_MODULE.get(), "Добавьте крылья, чтобы превращать падение в движение вперёд. Нажмите Присесть + Вперёд во время падения для активации.");
        add(MPSItems.JET_BOOTS_MODULE.get(), "Реактивные ботинки");
        addItemDescriptions(MPSItems.JET_BOOTS_MODULE.get(), "Реактивные ботинки не так мощны, как реактивный ранец, но их силы достаточно, чтобы противодействовать гравитации.");
        add(MPSItems.JETPACK_MODULE.get(), "Реактивный ранец");
        addItemDescriptions(MPSItems.JETPACK_MODULE.get(), "Реактивный ранец позволяет подпрыгивать бесконечно — или, по крайней мере, пока не закончится энергия.");
        add(MPSItems.JUMP_ASSIST_MODULE.get(), "Усилитель прыжка");
        addItemDescriptions(MPSItems.JUMP_ASSIST_MODULE.get(), "Ещё один набор сервоприводов, помогающий прыгать выше.");
        add(MPSItems.PARACHUTE_MODULE.get(), "Парашют");
        addItemDescriptions(MPSItems.PARACHUTE_MODULE.get(), "Добавьте парашют, чтобы замедлить падение. Активируется нажатием клавиши приседания (по умолчанию Shift) в воздухе.");
        add(MPSItems.SHOCK_ABSORBER_MODULE.get(), "Амортизатор");
        addItemDescriptions(MPSItems.SHOCK_ABSORBER_MODULE.get(), "С помощью сервоприводов, пружин и амортизирующей прокладки вы сможете поглотить часть урона от падения.");
        add(MPSItems.SPRINT_ASSIST_MODULE.get(), "Помощь при беге");
        addItemDescriptions(MPSItems.SPRINT_ASSIST_MODULE.get(), "Набор сервоприводов, помогающий быстрее бегать (двойное нажатие вперёд) и ходить.");
        add(MPSItems.SWIM_ASSIST_MODULE.get(), "Ускорение плавания");
        addItemDescriptions(MPSItems.SWIM_ASSIST_MODULE.get(), "Переоборудовав ионный двигатель для работы под водой, можно получить дополнительную тягу вперёд (или назад) при плавании.");
        // Special =====================================================================================
        add(MPSItems.ACTIVE_CAMOUFLAGE_MODULE.get(), "Активный камуфляж");
        addItemDescriptions(MPSItems.ACTIVE_CAMOUFLAGE_MODULE.get(), "Проецирует голограмму окружения, делая вас почти незаметным.");
        add(MPSItems.MAGNET_MODULE.get(), "Магнит");
        addItemDescriptions(MPSItems.MAGNET_MODULE.get(), "Создаёт магнитное поле, достаточно сильное, чтобы притягивать предметы к игроку. ВНИМАНИЕ: этот модуль постоянно потребляет энергию. Отключайте его, когда он не нужен.");
        add(MPSItems.PIGLIN_PACIFICATION_MODULE.get(), "Модуль умиротворения пиглинов");
        addItemDescriptions(MPSItems.PIGLIN_PACIFICATION_MODULE.get(), "Простой модуль, делающий пиглинов нейтральными, как при ношении золотой брони.");
        // Vision ======================================================================================
        add(MPSItems.BINOCULARS_MODULE.get(), "Бинокль");
        addItemDescriptions(MPSItems.BINOCULARS_MODULE.get(), "Учитывая проблемы, преследующие OptiFine в последнее время, вы решили взять функцию приближения в свои руки.");
        add(MPSItems.NIGHTVISION_MODULE.get(), "Ночное зрение");
        addItemDescriptions(MPSItems.NIGHTVISION_MODULE.get(), "Очки дополненного зрения, помогающие видеть в темноте и под водой.");
        // Tools =======================================================================================
        add(MPSItems.STONE_AXE_MODULE.get(), "Модуль каменного топора");
        addItemDescriptions(MPSItems.STONE_AXE_MODULE.get(), "Примитивно, но со своей задачей справляется.");
        add(MPSItems.IRON_AXE_MODULE.get(), "Модуль железного топора");
        addItemDescriptions(MPSItems.IRON_AXE_MODULE.get(), "Улучшение по сравнению с камнем.");
        add(MPSItems.DIAMOND_AXE_MODULE.get(), "Модуль алмазного топора");
        addItemDescriptions(MPSItems.DIAMOND_AXE_MODULE.get(), "Улучшение по сравнению с железом.");
        add(MPSItems.NETHERITE_AXE_MODULE.get(), "Модуль незеритового топора");
        addItemDescriptions(MPSItems.NETHERITE_AXE_MODULE.get(), "Лучше уже некуда.");
        add(MPSItems.FLINT_AND_STEEL_MODULE.get(), "Огниво");
        addItemDescriptions(MPSItems.FLINT_AND_STEEL_MODULE.get(), "Портативный воспламенитель, создающий огонь с помощью энергии.");
        add(MPSItems.STONE_ROTOTILLER_MODULE.get(), "Модуль каменной мотыги");
        addItemDescriptions(MPSItems.STONE_ROTOTILLER_MODULE.get(), "Автоматизированная насадка для вспашки, позволяющая легко обрабатывать большие участки земли за раз.");
        add(MPSItems.IRON_ROTOTILLER_MODULE.get(), "Модуль железной мотыги");
        addItemDescriptions(MPSItems.IRON_ROTOTILLER_MODULE.get(), "Автоматизированная насадка для вспашки, позволяющая легко обрабатывать большие участки земли за раз.");
        add(MPSItems.DIAMOND_ROTOTILLER_MODULE.get(), "Модуль алмазной мотыги");
        addItemDescriptions(MPSItems.DIAMOND_ROTOTILLER_MODULE.get(), "Автоматизированная насадка для вспашки, позволяющая легко обрабатывать большие участки земли за раз.");
        add(MPSItems.NETHERITE_ROTOTILLER_MODULE.get(), "Модуль незеритовой мотыги");
        addItemDescriptions(MPSItems.NETHERITE_ROTOTILLER_MODULE.get(), "Автоматизированная насадка для вспашки, позволяющая легко обрабатывать большие участки земли за раз.");
        add(MPSItems.LEAF_BLOWER_MODULE.get(), "Воздуходувка для листьев");
        addItemDescriptions(MPSItems.LEAF_BLOWER_MODULE.get(), "Создаёт мощный поток воздуха, вырывающий растения из земли и сдувающий листву с деревьев.");
        add(MPSItems.LUX_CAPACITOR_MODULE.get(), "Люкс-конденсатор");
        addItemDescriptions(MPSItems.LUX_CAPACITOR_MODULE.get(), "Запускайте практически бесконечное количество красивых источников света на стены.");
        add(MPSItems.STONE_PICKAXE_MODULE.get(), "Модуль каменной кирки");
        addItemDescriptions(MPSItems.STONE_PICKAXE_MODULE.get(), "Самый базовый шахтёрский модуль, который можно сделать.");
        add(MPSItems.IRON_PICKAXE_MODULE.get(), "Модуль железной кирки");
        addItemDescriptions(MPSItems.IRON_PICKAXE_MODULE.get(), "Чуть более продвинутый шахтёрский модуль.");
        add(MPSItems.DIAMOND_PICKAXE_MODULE.get(), "Модуль алмазной кирки");
        addItemDescriptions(MPSItems.DIAMOND_PICKAXE_MODULE.get(), "Очень продвинутый шахтёрский модуль.");
        add(MPSItems.NETHERITE_PICKAXE_MODULE.get(), "Модуль незеритовой кирки");
        addItemDescriptions(MPSItems.NETHERITE_PICKAXE_MODULE.get(), "Шахтёрский модуль высшего уровня.");
        add(MPSItems.SHEARS_MODULE.get(), "Ножницы");
        addItemDescriptions(MPSItems.SHEARS_MODULE.get(), "С лёгкостью режут листву, шерсть и криперов.");
        add(MPSItems.STONE_SHOVEL_MODULE.get(), "Модуль каменной лопаты");
        addItemDescriptions(MPSItems.STONE_SHOVEL_MODULE.get(), "Лопаты хороши для мягких материалов вроде земли и песка.");
        add(MPSItems.IRON_SHOVEL_MODULE.get(), "Модуль железной лопаты");
        addItemDescriptions(MPSItems.IRON_SHOVEL_MODULE.get(), "Лопаты хороши для мягких материалов вроде земли и песка.");
        add(MPSItems.DIAMOND_SHOVEL_MODULE.get(), "Модуль алмазной лопаты");
        addItemDescriptions(MPSItems.DIAMOND_SHOVEL_MODULE.get(), "Лопаты хороши для мягких материалов вроде земли и песка.");
        add(MPSItems.NETHERITE_SHOVEL_MODULE.get(), "Модуль незеритовой лопаты");
        addItemDescriptions(MPSItems.NETHERITE_SHOVEL_MODULE.get(), "Лопаты хороши для мягких материалов вроде земли и песка.");
        // Weapons =====================================================================================
        add(MPSItems.BLADE_LAUNCHER_MODULE.get(), "Метатель лезвий");
        addItemDescriptions(MPSItems.BLADE_LAUNCHER_MODULE.get(), "Запускает вращающееся лезвие смерти (или стрижки).");
        add(MPSItems.LIGHTNING_SUMMONER_MODULE.get(), "Призыватель молний");
        addItemDescriptions(MPSItems.LIGHTNING_SUMMONER_MODULE.get(), "Позволяет призывать молнии за большую плату энергией.");
        add(MPSItems.MELEE_ASSIST_MODULE.get(), "Усилитель ближнего боя");
        addItemDescriptions(MPSItems.MELEE_ASSIST_MODULE.get(), "Гораздо более простое дополнение, делающее удары вашего энергоинструмента сильнее.");
        add(MPSItems.PLASMA_CANNON_MODULE.get(), "Плазменная пушка");
        addItemDescriptions(MPSItems.PLASMA_CANNON_MODULE.get(), "Использует электрические дуги в удерживающем поле для перегрева воздуха в плазму и запуска её во врагов.");
        add(MPSItems.RAILGUN_MODULE.get(), "Рельсотрон");
        addItemDescriptions(MPSItems.RAILGUN_MODULE.get(), "Установка, разгоняющая снаряд до сверхзвуковой скорости с помощью магнитной силы. Сильная отдача.");
        add(MPSItems.SONIC_WEAPON_MODULE.get(), "Звуковое оружие");
        addItemDescriptions(MPSItems.SONIC_WEAPON_MODULE.get(), "Сила храмового стража в вашей руке.");
    }
    @Override
    public void addBlocks() {
        add(MPSBlocks.LUX_CAPACITOR_BLOCK.get(), "Люкс-конденсатор");
        add(MPSBlocks.TINKER_TABLE_BLOCK.get(), "Верстак для силовой брони");
    }
    @Override
    public void addGui() {
        add(MPSConstants.GUI_ARMOR, "Броня");
        add(MPSConstants.GUI_COLOR_PREFIX, "Цвет:");
        add(MPSConstants.GUI_COMPATIBLE_MODULES, "Совместимые модули");
        add(MPSConstants.GUI_ENERGY_STORAGE, "Хранение энергии");
        add(MPSConstants.GUI_EQUIPPED_TOTALS, "Итого экипировано");
        add(MPSConstants.GUI_INSTALL, "Установить");
        add(MPSConstants.GUI_INSTALL_DESC, "Устанавливает модуль в выбранный предмет");
        add("gui." + MPSConstants.MOD_ID + ".installed.modules", "Установленные модули");
        add("gui." + MPSConstants.MOD_ID + ".line1", "В инвентаре не найдено предметов \n Modular Powersuit. Сделайте их!");
        add("gui." + MPSConstants.MOD_ID + ".showOnHud", "Показывать на HUD:");
        add(MPSConstants.GUI_INSTALL_SALVAGE, "Установка/Демонтаж");
        add("gui." + MPSConstants.MOD_ID + ".tab.keybinds", "Клавиши");
        add("gui." + MPSConstants.MOD_ID + ".tab.module.tweak", "Настройка модулей");
        add("gui." + MPSConstants.MOD_ID + ".tab.visual", "Внешний вид");
        add("gui." + MPSConstants.MOD_ID + ".tinker", "Модификация");
        add("gui." + MPSConstants.MOD_ID + ".modularitem.inventory", "Инвентарь модульного предмета");
    }
    @Override
    public void addKeybinds() {
        add("key.categories.powersuits.general", "Modular Powersuits — Общие");
        addKeybinding("goDownKey", "Снизиться");
        addKeybinding("cycleToolBackward", "Предыдущий инструмент (MPS)");
        addKeybinding("cycleToolForward", "Следующий инструмент (MPS)");
        addKeybinding("toggleModule", "Переключить %s");
        addKeybinding("openKeybindGUI", "Открыть меню клавиш");
        addKeybinding("openCosmeticGUI", "Открыть меню косметики");
        addKeybinding("openModuleTweakGUI", "Открыть меню настройки модулей");
        addKeybinding("openInstallSalvageGUI", "Открыть меню установки/демонтажа");
    }
    void addKeybinding(String name, String description) {
        add("keybinding." + MPSConstants.MOD_ID + "." + name, description);
    }
    @Override
    public void addModels() {
        add("javaModel.head.Head.partName", "Голова");
        add("javaModel.chest.Body.partName", "Туловище");
        add("javaModel.chest.partName.partName", "Грудь");
        add("javaModel.chest.LeftArm.partName", "Левая рука");
        add("javaModel.chest.RightArm.partName", "Правая рука");
        add("javaModel.legs.partName", "Ноги");
        add("javaModel.legs.LeftLeg.partName", "Левая нога");
        add("javaModel.legs.RightLeg.partName", "Правая нога");
        add("javaModel.feet.partName", "Ступни");
        add("javaModel.feet.LeftFoot.partName", "Левая ступня");
        add("javaModel.feet.RightFoot.partName", "Правая ступня");
        add("javaModel.citizenjoe_armorskin.specName", "Скин брони Citizen Joe");
        add("javaModel.default_armorskin.specName", "Стандартный скин брони");
        add("javaModel.powerfist.specName", "Силовой кулак");
        addPowerfistPart("mainarm", "Основная рука");
        addPowerfistPart("armorright", "Правая броня");
        addPowerfistPart("armorleft", "Левая броня");
        addPowerfistPart("wristtopright", "Верхнее правое запястье");
        addPowerfistPart("wristtopleft", "Верхнее левое запястье");
        addPowerfistPart("wristbottomright", "Нижнее правое запястье");
        addPowerfistPart("wristbottomleft", "Нижнее левое запястье");
        addPowerfistPart("fingerguard", "Защита пальцев");
        addPowerfistPart("crystalholder", "Держатель кристалла");
        addPowerfistPart("crystal", "Кристалл");
        addPowerfistPart("supportright1", "Правая опора 1");
        addPowerfistPart("supportright2", "Правая опора 2");
        addPowerfistPart("supportright3", "Правая опора 3");
        addPowerfistPart("supportright4", "Правая опора 4");
        addPowerfistPart("supportright5", "Правая опора 5");
        addPowerfistPart("supportbaseright", "Правое основание опоры");
        addPowerfistPart("supportrightfront", "Передняя правая опора");
        addPowerfistPart("supportbaseleft", "Левое основание опоры");
        addPowerfistPart("supportleftfront", "Передняя левая опора");
        addPowerfistPart("supportleft1", "Левая опора 1");
        addPowerfistPart("supportleft2", "Левая опора 2");
        addPowerfistPart("supportleft3", "Левая опора 3");
        addPowerfistPart("supportleft4", "Левая опора 4");
        addPowerfistPart("supportleft5", "Левая опора 5");
        addPowerfistPart("palm", "Ладонь");
        addPowerfistPart("palm.index1", "Указательный палец 1");
        addPowerfistPart("palm.index1.index2", "Указательный палец 2");
        addPowerfistPart("palm.middlefinger1", "Средний палец 1");
        addPowerfistPart("palm.middlefinger1.middlefinger2", "Средний палец 2");
        addPowerfistPart("palm.ringfinger1", "Безымянный палец 1");
        addPowerfistPart("palm.ringfinger1.ringfinger2", "Безымянный палец 2");
        addPowerfistPart("palm.pinky1", "Мизинец 1");
        addPowerfistPart("palm.pinky1.pinky2", "Мизинец 2");
        addPowerfistPart("palm.thumb1", "Большой палец 1");
        addPowerfistPart("palm.thumb1.thumb2", "Большой палец 2");
        add("model.mps_helm.modelName", "Шлем MPS");
        add("model.mps_helm.helm_main.partName", "Шлем");
        add("model.mps_helm.helm_tubes.partName", "Трубки");
        add("model.mps_helm.helm_tube_entry1.partName", "Левый вход трубки");
        add("model.mps_helm.helm_tube_entry2.partName", "Правый вход трубки");
        add("model.mps_helm.visor.partName", "Визор");
        add("model.mps_chest.modelName", "Нагрудник MPS");
        add("model.mps_chest.chest_main.partName", "Нагрудная пластина");
        add("model.mps_chest.chest_padding.partName", "Нагрудная подкладка");
        add("model.mps_chest.crystal_belt.partName", "Поясной кристалл");
        add("model.mps_chest.backpack.partName", "Ранец");
        add("model.mps_chest.belt.partName", "Пояс");
        add("model.mps_chest.polySurface36.partName", "Аксессуар");
        add("model.mps_arms.modelName", "Руки MPS");
        add("model.mps_arms.arms2.partName", "Левая рука");
        add("model.mps_arms.arms3.partName", "Правая рука");
        add("model.mps_arms.crystal_shoulder_1.partName", "Левый наплечный кристалл");
        add("model.mps_arms.crystal_shoulder_2.partName", "Правый наплечный кристалл");
        add("model.jetpack.modelName", "Реактивный ранец MPS");
        add("model.jetpack.default.partName", "Основная часть");
        add("model.jetpack.jetpack5.partName", "Вторичная часть");
        add("model.jetpack.jetpack_glow.partName", "Огни");
        add("model.mps_pantaloons.modelName", "Поножи MPS");
        add("model.mps_pantaloons.leg1.partName", "Правая нога");
        add("model.mps_pantaloons.leg2.partName", "Левая нога");
        add("model.mps_boots.modelName", "Ботинки MPS");
        add("model.mps_boots.boots1.partName", "Правый ботинок");
        add("model.mps_boots.boots2.partName", "Левый ботинок");
        add("model.armor2.modelName", "Броня 2");
        addModel2Part("helmetmain", "Шлем");
        addModel2Part("helmetglow1", "Трубки и визор шлема");
        addModel2Part("chestmain", "Передняя защита груди");
        addModel2Part("chestgray", "Основа нагрудника");
        addModel2Part("chestback1", "Задняя защита груди");
        addModel2Part("chestglowback", "Спинные энергокристаллы");
        addModel2Part("chestglowfront", "Передний энергокристалл");
        addModel2Part("armmain", "Защита рук и плеч");
        addModel2Part("armmain1", "Защита рук и плеч");
        addModel2Part("bootglow", "Свечение левого ботинка");
        addModel2Part("bootglow1", "Свечение правого ботинка");
        addModel2Part("bootmain", "Левый ботинок");
        addModel2Part("bootmain1", "Правый ботинок");
        addModel2Part("armglow", "Наплечный фонарь");
        addModel2Part("armglow1", "Наплечный фонарь");
        addModel2Part("armgray", "Основа руки");
        addModel2Part("armgray1", "Основа руки");
        addModel2Part("leggray", "Основа левой ноги");
        addModel2Part("leggray1", "Основа правой ноги");
        addModel2Part("legbit", "Защита левой ноги");
        addModel2Part("legbit1", "Защита правой ноги");
        addModel2Part("legglow", "Подсветка левой ноги");
        addModel2Part("legglow1", "Подсветка правой ноги");
    }
}
