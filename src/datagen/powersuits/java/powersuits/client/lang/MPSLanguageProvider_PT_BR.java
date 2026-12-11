package powersuits.client.lang;

import lehjr.powersuits.common.constants.MPSConstants;
import lehjr.powersuits.common.registration.MPSBlocks;
import lehjr.powersuits.common.registration.MPSItems;
import net.minecraft.data.PackOutput;

public class MPSLanguageProvider_PT_BR extends AbstractLangageProviderMPS {
    public MPSLanguageProvider_PT_BR(PackOutput output) {
        super(output, MPSConstants.MOD_ID, "pt_br");
    }

    @Override
    public void addItemGroup() {
        add(MPSConstants.CREATIVE_TAB_TRANSLATION_KEY, "Modular Powersuits");
    }

    @Override
    public void addModularItems() {
        add(MPSItems.POWER_ARMOR_HELMET_1.get(), "Capacete de Armadura Energética 1");
        add(MPSItems.POWER_ARMOR_HELMET_2.get(), "Capacete de Armadura Energética 2");
        add(MPSItems.POWER_ARMOR_HELMET_3.get(), "Capacete de Armadura Energética 3");
        add(MPSItems.POWER_ARMOR_HELMET_4.get(), "Capacete de Armadura Energética 4");

        add(MPSItems.POWER_ARMOR_CHESTPLATE_1.get(), "Peitoral de Armadura Energética 1");
        add(MPSItems.POWER_ARMOR_CHESTPLATE_2.get(), "Peitoral de Armadura Energética 2");
        add(MPSItems.POWER_ARMOR_CHESTPLATE_3.get(), "Peitoral de Armadura Energética 3");
        add(MPSItems.POWER_ARMOR_CHESTPLATE_4.get(), "Peitoral de Armadura Energética 4");

        add(MPSItems.POWER_ARMOR_LEGGINGS_1.get(), "Calças de Armadura Energética 1");
        add(MPSItems.POWER_ARMOR_LEGGINGS_2.get(), "Calças de Armadura Energética 2");
        add(MPSItems.POWER_ARMOR_LEGGINGS_3.get(), "Calças de Armadura Energética 3");
        add(MPSItems.POWER_ARMOR_LEGGINGS_4.get(), "Calças de Armadura Energética 4");

        add(MPSItems.POWER_ARMOR_BOOTS_1.get(), "Botas de Armadura Energética 1");
        add(MPSItems.POWER_ARMOR_BOOTS_2.get(), "Botas de Armadura Energética 2");
        add(MPSItems.POWER_ARMOR_BOOTS_3.get(), "Botas de Armadura Energética 3");
        add(MPSItems.POWER_ARMOR_BOOTS_4.get(), "Botas de Armadura Energética 4");

        add(MPSItems.POWER_FIST_1.get(), "Punho Energético 1");
        add(MPSItems.POWER_FIST_2.get(), "Punho Energético 2");
        add(MPSItems.POWER_FIST_3.get(), "Punho Energético 3");
        add(MPSItems.POWER_FIST_4.get(), "Punho Energético 4");
    }

    @Override
    public void addModules() {
        // Armor =======================================================================================
        add(MPSItems.IRON_PLATING_MODULE.get(), "Blindagem de Ferro");
        addItemDescriptions(MPSItems.IRON_PLATING_MODULE.get(), "A blindagem de ferro é pesada, mas oferece um pouco mais de proteção.");

        add(MPSItems.DIAMOND_PLATING_MODULE.get(), "Blindagem de Diamante");
        addItemDescriptions(MPSItems.DIAMOND_PLATING_MODULE.get(), "A blindagem de diamante é mais resistente e cara de fazer, mas oferece melhor proteção.");

        add(MPSItems.NETHERITE_PLATING_MODULE.get(), "Blindagem de Netherita");
        addItemDescriptions(MPSItems.NETHERITE_PLATING_MODULE.get(), "Blindagem de armadura feita de Netherita.");

        add(MPSItems.ENERGY_SHIELD_MODULE.get(), "Escudo de Energia");
        addItemDescriptions(MPSItems.ENERGY_SHIELD_MODULE.get(), "Escudos de energia são muito mais leves que blindagem, mas consomem energia.");

        // Cosmetic ====================================================================================
        add(MPSItems.TRANSPARENT_ARMOR_MODULE.get(), "Armadura Transparente");
        addItemDescriptions(MPSItems.TRANSPARENT_ARMOR_MODULE.get(), "Torna o item transparente para que você possa exibir sua skin sem perder armadura.");

        // Energy Generation ===========================================================================
        add(MPSItems.COMBUSTION_GENERATOR_MODULE.get(), "Gerador a Carvão");
        addItemDescriptions(MPSItems.COMBUSTION_GENERATOR_MODULE.get(), "Gera energia usando combustíveis sólidos.");

        add(MPSItems.SOLAR_GENERATOR_MODULE_1.get(), "Gerador Solar 1");
        addItemDescriptions(MPSItems.SOLAR_GENERATOR_MODULE_1.get(), "Deixe o sol alimentar suas aventuras.");

        add(MPSItems.SOLAR_GENERATOR_MODULE_2.get(), "Gerador Solar 2");
        addItemDescriptions(MPSItems.SOLAR_GENERATOR_MODULE_2.get(), "Deixe o sol alimentar suas aventuras.");

        add(MPSItems.SOLAR_GENERATOR_MODULE_3.get(), "Gerador Solar 3");
        addItemDescriptions(MPSItems.SOLAR_GENERATOR_MODULE_3.get(), "Deixe o sol alimentar suas aventuras.");

        add(MPSItems.SOLAR_GENERATOR_MODULE_4.get(), "Gerador Solar 4");
        addItemDescriptions(MPSItems.SOLAR_GENERATOR_MODULE_4.get(), "Deixe o sol alimentar suas aventuras.");

        add(MPSItems.KINETIC_GENERATOR_MODULE.get(), "Gerador Cinético");
        addItemDescriptions(MPSItems.KINETIC_GENERATOR_MODULE.get(), "Gera energia com o seu movimento.");

        add(MPSItems.THERMAL_GENERATOR_MODULE_1.get(), "Gerador Térmico 1");
        addItemDescriptions(MPSItems.THERMAL_GENERATOR_MODULE_1.get(), "Gera energia a partir de quantidades extremas de calor.");

        add(MPSItems.THERMAL_GENERATOR_MODULE_2.get(), "Gerador Térmico 2");
        addItemDescriptions(MPSItems.THERMAL_GENERATOR_MODULE_2.get(), "Gera energia a partir de quantidades extremas de calor.");

        add(MPSItems.THERMAL_GENERATOR_MODULE_3.get(), "Gerador Térmico 3");
        addItemDescriptions(MPSItems.THERMAL_GENERATOR_MODULE_3.get(), "Gera energia a partir de quantidades extremas de calor.");

        add(MPSItems.THERMAL_GENERATOR_MODULE_4.get(), "Gerador Térmico 4");
        addItemDescriptions(MPSItems.THERMAL_GENERATOR_MODULE_4.get(), "Gera energia a partir de quantidades extremas de calor.");

        // Environmental ===============================================================================
        add(MPSItems.AUTO_FEEDER_MODULE.get(), "Alimentador Automático");
        addItemDescriptions(MPSItems.AUTO_FEEDER_MODULE.get(), "Sempre que você estiver com fome, este módulo pegará a comida mais abaixo à esquerda do seu inventário, alimentará você e guardará o restante para depois.");

        add(MPSItems.COOLANT_TANK_MODULE_1.get(), "Tanque de Refrigerante 1");
        addItemDescriptions(MPSItems.COOLANT_TANK_MODULE_1.get(), "Aumenta a produção dos geradores térmicos e fornece resfriamento de emergência.");

        add(MPSItems.COOLANT_TANK_MODULE_2.get(), "Tanque de Refrigerante 2");
        addItemDescriptions(MPSItems.COOLANT_TANK_MODULE_2.get(), "Aumenta a produção dos geradores térmicos e fornece resfriamento de emergência.");

        add(MPSItems.COOLANT_TANK_MODULE_3.get(), "Tanque de Refrigerante 3");
        addItemDescriptions(MPSItems.COOLANT_TANK_MODULE_3.get(), "Aumenta a produção dos geradores térmicos e fornece resfriamento de emergência.");

        add(MPSItems.COOLANT_TANK_MODULE_4.get(), "Tanque de Refrigerante 4");
        addItemDescriptions(MPSItems.COOLANT_TANK_MODULE_4.get(), "Aumenta a produção dos geradores térmicos e fornece resfriamento de emergência.");

        add(MPSItems.MOB_REPULSOR_MODULE.get(), "Repulsor de Criaturas");
        addItemDescriptions(MPSItems.MOB_REPULSOR_MODULE.get(), "Afasta criaturas de você quando ativado, mas consome energia continuamente. É altamente recomendável definir um atalho de tecla para este módulo devido ao alto consumo de energia.");

        add(MPSItems.WATER_ELECTROLYZER_MODULE.get(), "Eletrolisador de Água");
        addItemDescriptions(MPSItems.WATER_ELECTROLYZER_MODULE.get(), "Quando você ficar sem ar, este módulo dará uma descarga elétrica na água ao seu redor, criando uma pequena bolha para respirar.");

        // Mining Enchantments =========================================================================
        add(MPSItems.AQUA_AFFINITY_MODULE.get(), "Afinidade Aquática");
        addItemDescriptions(MPSItems.AQUA_AFFINITY_MODULE.get(), "Reduz a penalidade de velocidade ao usar sua ferramenta debaixo d'água.");

        add(MPSItems.SILK_TOUCH_MODULE.get(), "Encantamento Toque Suave");
        addItemDescriptions(MPSItems.SILK_TOUCH_MODULE.get(), "Um módulo que fornece o encantamento Toque Suave.");

        add(MPSItems.FORTUNE_MODULE.get(), "Encantamento Fortuna");
        addItemDescriptions(MPSItems.FORTUNE_MODULE.get(), "Um módulo que fornece o encantamento Fortuna.");

        // Mining Enhancements =========================================================================
        add(MPSItems.VEIN_MINER_MODULE.get(), "Minerador de Veios");
        addItemDescriptions(MPSItems.VEIN_MINER_MODULE.get(), "Um módulo para minerar veios de minério inteiros.");

        add(MPSItems.TUNNEL_BORE_MODULE.get(), "Perfurador de Túneis");
        addItemDescriptions(MPSItems.TUNNEL_BORE_MODULE.get(), "Um módulo que permite ao módulo de picareta minerar uma área de 5x5 blocos simultaneamente.");

        add(MPSItems.SELECTIVE_MINER_MODULE.get(), "Minerador Seletivo");
        addItemDescriptions(MPSItems.SELECTIVE_MINER_MODULE.get(), "Quebra blocos de forma semelhante ao minerador de veios, mas seletivamente. Segure Shift e clique para selecionar o tipo de bloco.");

        // Movement ====================================================================================
        add(MPSItems.BLINK_DRIVE_MODULE.get(), "Propulsor de Teleporte");
        addItemDescriptions(MPSItems.BLINK_DRIVE_MODULE.get(), "Vá do ponto A ao ponto C passando pelo ponto B, onde o ponto B é uma dobra no espaço-tempo.");

        add(MPSItems.CLIMB_ASSIST_MODULE.get(), "Assistência de Escalada");
        addItemDescriptions(MPSItems.CLIMB_ASSIST_MODULE.get(), "Um par de servomotores dedicados permite subir degraus de 1m de altura sem esforço.");

        add(MPSItems.DIMENSIONAL_RIFT_MODULE.get(), "Gerador de Fenda Dimensional");
        addItemDescriptions(MPSItems.DIMENSIONAL_RIFT_MODULE.get(), "Gera uma fenda no contínuo espaço-tempo que teleportará o jogador para suas coordenadas relativas no Nether ou na Superfície.");

        add(MPSItems.FLIGHT_CONTROL_MODULE.get(), "Controle de Voo");
        addItemDescriptions(MPSItems.FLIGHT_CONTROL_MODULE.get(), "Um circuito de controle integrado para ajudar você a voar melhor. Pressione Z para descer.");
        add(MPSItems.GLIDER_MODULE.get(), "Planador");
        addItemDescriptions(MPSItems.GLIDER_MODULE.get(), "Adicione asas para converter a queda em impulso para frente. Pressione Agachar + Frente enquanto cai para ativar.");
        add(MPSItems.JET_BOOTS_MODULE.get(), "Botas a Jato");
        addItemDescriptions(MPSItems.JET_BOOTS_MODULE.get(), "Botas a jato não são tão fortes quanto um jetpack, mas devem ser fortes o suficiente para neutralizar a gravidade.");
        add(MPSItems.JETPACK_MODULE.get(), "Jetpack");
        addItemDescriptions(MPSItems.JETPACK_MODULE.get(), "Um jetpack deve permitir que você pule indefinidamente, ou pelo menos até acabar a energia.");
        add(MPSItems.JUMP_ASSIST_MODULE.get(), "Assistência de Salto");
        addItemDescriptions(MPSItems.JUMP_ASSIST_MODULE.get(), "Outro conjunto de servomotores para ajudar você a pular mais alto.");
        add(MPSItems.PARACHUTE_MODULE.get(), "Paraquedas");
        addItemDescriptions(MPSItems.PARACHUTE_MODULE.get(), "Adicione um paraquedas para diminuir sua descida. Ative pressionando Agachar (Shift por padrão) no ar.");
        add(MPSItems.SHOCK_ABSORBER_MODULE.get(), "Amortecedor de Impacto");
        addItemDescriptions(MPSItems.SHOCK_ABSORBER_MODULE.get(), "Com alguns servos, molas e acolchoamento, você deve conseguir anular parte do dano de queda.");
        add(MPSItems.SPRINT_ASSIST_MODULE.get(), "Assistência de Corrida");
        addItemDescriptions(MPSItems.SPRINT_ASSIST_MODULE.get(), "Um conjunto de servomotores para ajudar você a correr (toque duas vezes para frente) e andar mais rápido.");
        add(MPSItems.SWIM_ASSIST_MODULE.get(), "Impulso de Nado");
        addItemDescriptions(MPSItems.SWIM_ASSIST_MODULE.get(), "Ao adaptar um propulsor iônico para uso subaquático, você pode adicionar empuxo extra para frente (ou para trás) debaixo d'água.");
        // Special =====================================================================================
        add(MPSItems.ACTIVE_CAMOUFLAGE_MODULE.get(), "Camuflagem Ativa");
        addItemDescriptions(MPSItems.ACTIVE_CAMOUFLAGE_MODULE.get(), "Emite um holograma dos arredores para tornar você quase imperceptível.");
        add(MPSItems.MAGNET_MODULE.get(), "Ímã");
        addItemDescriptions(MPSItems.MAGNET_MODULE.get(), "Gera um campo magnético forte o suficiente para atrair itens até o jogador. AVISO: este módulo consome energia continuamente. Desligue-o quando não estiver em uso.");
        add(MPSItems.PIGLIN_PACIFICATION_MODULE.get(), "Módulo de Pacificação de Piglins");
        addItemDescriptions(MPSItems.PIGLIN_PACIFICATION_MODULE.get(), "Módulo simples que deixa os Piglins neutros como se você estivesse usando armadura de ouro.");
        // Vision ======================================================================================
        add(MPSItems.BINOCULARS_MODULE.get(), "Binóculos");
        addItemDescriptions(MPSItems.BINOCULARS_MODULE.get(), "Com os problemas que têm afetado o OptiFine ultimamente, você decidiu assumir essa função de zoom com as próprias mãos.");
        add(MPSItems.NIGHTVISION_MODULE.get(), "Visão Noturna");
        addItemDescriptions(MPSItems.NIGHTVISION_MODULE.get(), "Um par de óculos de visão aumentada para ajudar você a enxergar à noite e debaixo d'água.");
        // Tools =======================================================================================
        add(MPSItems.STONE_AXE_MODULE.get(), "Módulo Machado de Pedra");
        addItemDescriptions(MPSItems.STONE_AXE_MODULE.get(), "Primitivo, mas dá conta do recado.");
        add(MPSItems.IRON_AXE_MODULE.get(), "Módulo Machado de Ferro");
        addItemDescriptions(MPSItems.IRON_AXE_MODULE.get(), "Uma melhoria em relação à pedra.");
        add(MPSItems.DIAMOND_AXE_MODULE.get(), "Módulo Machado de Diamante");
        addItemDescriptions(MPSItems.DIAMOND_AXE_MODULE.get(), "Uma melhoria em relação ao ferro.");
        add(MPSItems.NETHERITE_AXE_MODULE.get(), "Módulo Machado de Netherita");
        addItemDescriptions(MPSItems.NETHERITE_AXE_MODULE.get(), "O melhor que existe.");
        add(MPSItems.FLINT_AND_STEEL_MODULE.get(), "Pederneira");
        addItemDescriptions(MPSItems.FLINT_AND_STEEL_MODULE.get(), "Um acendedor portátil que cria fogo usando energia.");
        add(MPSItems.STONE_ROTOTILLER_MODULE.get(), "Módulo Enxada de Pedra");
        addItemDescriptions(MPSItems.STONE_ROTOTILLER_MODULE.get(), "Um acessório de aragem automatizado para facilitar o cultivo de grandes áreas de terra de uma só vez.");
        add(MPSItems.IRON_ROTOTILLER_MODULE.get(), "Módulo Enxada de Ferro");
        addItemDescriptions(MPSItems.IRON_ROTOTILLER_MODULE.get(), "Um acessório de aragem automatizado para facilitar o cultivo de grandes áreas de terra de uma só vez.");
        add(MPSItems.DIAMOND_ROTOTILLER_MODULE.get(), "Módulo Enxada de Diamante");
        addItemDescriptions(MPSItems.DIAMOND_ROTOTILLER_MODULE.get(), "Um acessório de aragem automatizado para facilitar o cultivo de grandes áreas de terra de uma só vez.");
        add(MPSItems.NETHERITE_ROTOTILLER_MODULE.get(), "Módulo Enxada de Netherita");
        addItemDescriptions(MPSItems.NETHERITE_ROTOTILLER_MODULE.get(), "Um acessório de aragem automatizado para facilitar o cultivo de grandes áreas de terra de uma só vez.");
        add(MPSItems.LEAF_BLOWER_MODULE.get(), "Soprador de Folhas");
        addItemDescriptions(MPSItems.LEAF_BLOWER_MODULE.get(), "Cria uma torrente de ar para arrancar plantas do chão e derrubar folhas das árvores.");
        add(MPSItems.LUX_CAPACITOR_MODULE.get(), "Capacitor Lux");
        addItemDescriptions(MPSItems.LUX_CAPACITOR_MODULE.get(), "Dispare um número praticamente infinito de fontes de luz atraentes na parede.");
        add(MPSItems.STONE_PICKAXE_MODULE.get(), "Módulo Picareta de Pedra");
        addItemDescriptions(MPSItems.STONE_PICKAXE_MODULE.get(), "O módulo de mineração mais básico que você pode fazer.");
        add(MPSItems.IRON_PICKAXE_MODULE.get(), "Módulo Picareta de Ferro");
        addItemDescriptions(MPSItems.IRON_PICKAXE_MODULE.get(), "Módulo de mineração um pouco mais avançado.");
        add(MPSItems.DIAMOND_PICKAXE_MODULE.get(), "Módulo Picareta de Diamante");
        addItemDescriptions(MPSItems.DIAMOND_PICKAXE_MODULE.get(), "Módulo de mineração muito avançado.");
        add(MPSItems.NETHERITE_PICKAXE_MODULE.get(), "Módulo Picareta de Netherita");
        addItemDescriptions(MPSItems.NETHERITE_PICKAXE_MODULE.get(), "Módulo de mineração de nível máximo.");
        add(MPSItems.SHEARS_MODULE.get(), "Tesoura");
        addItemDescriptions(MPSItems.SHEARS_MODULE.get(), "Corta folhas, lã e Creepers com facilidade.");
        add(MPSItems.STONE_SHOVEL_MODULE.get(), "Módulo Pá de Pedra");
        addItemDescriptions(MPSItems.STONE_SHOVEL_MODULE.get(), "Pás são boas para materiais macios como terra e areia.");
        add(MPSItems.IRON_SHOVEL_MODULE.get(), "Módulo Pá de Ferro");
        addItemDescriptions(MPSItems.IRON_SHOVEL_MODULE.get(), "Pás são boas para materiais macios como terra e areia.");
        add(MPSItems.DIAMOND_SHOVEL_MODULE.get(), "Módulo Pá de Diamante");
        addItemDescriptions(MPSItems.DIAMOND_SHOVEL_MODULE.get(), "Pás são boas para materiais macios como terra e areia.");
        add(MPSItems.NETHERITE_SHOVEL_MODULE.get(), "Módulo Pá de Netherita");
        addItemDescriptions(MPSItems.NETHERITE_SHOVEL_MODULE.get(), "Pás são boas para materiais macios como terra e areia.");
        // Weapons =====================================================================================
        add(MPSItems.BLADE_LAUNCHER_MODULE.get(), "Lançador de Lâminas");
        addItemDescriptions(MPSItems.BLADE_LAUNCHER_MODULE.get(), "Lança uma lâmina giratória mortal (ou para tosquiar).");
        add(MPSItems.LIGHTNING_SUMMONER_MODULE.get(), "Invocador de Raios");
        addItemDescriptions(MPSItems.LIGHTNING_SUMMONER_MODULE.get(), "Permite invocar relâmpagos por um alto custo de energia.");
        add(MPSItems.MELEE_ASSIST_MODULE.get(), "Assistência Corpo a Corpo");
        addItemDescriptions(MPSItems.MELEE_ASSIST_MODULE.get(), "Um complemento bem mais simples que deixa os socos da sua ferramenta energética mais fortes.");
        add(MPSItems.PLASMA_CANNON_MODULE.get(), "Canhão de Plasma");
        addItemDescriptions(MPSItems.PLASMA_CANNON_MODULE.get(), "Usa arcos elétricos em um campo de contenção para superaquecer o ar até virar plasma e lançá-lo contra inimigos.");
        add(MPSItems.RAILGUN_MODULE.get(), "Canhão Elétrico");
        addItemDescriptions(MPSItems.RAILGUN_MODULE.get(), "Um conjunto que acelera um projétil a velocidades supersônicas usando força magnética. Recuo pesado.");
        add(MPSItems.SONIC_WEAPON_MODULE.get(), "Arma Sônica");
        addItemDescriptions(MPSItems.SONIC_WEAPON_MODULE.get(), "O poder de um Guardião do Templo na sua mão.");
    }
    @Override
    public void addBlocks() {
        add(MPSBlocks.LUX_CAPACITOR_BLOCK.get(), "Capacitor Lux");
        add(MPSBlocks.TINKER_TABLE_BLOCK.get(), "Mesa de Modificações de Armadura Energética");
    }
    @Override
    public void addGui() {
        add(MPSConstants.GUI_ARMOR, "Armadura");
        add(MPSConstants.GUI_COLOR_PREFIX, "Cor:");
        add(MPSConstants.GUI_COMPATIBLE_MODULES, "Módulos Compatíveis");
        add(MPSConstants.GUI_ENERGY_STORAGE, "Armazenamento de Energia");
        add(MPSConstants.GUI_EQUIPPED_TOTALS, "Totais Equipados");
        add(MPSConstants.GUI_INSTALL, "Instalar");
        add(MPSConstants.GUI_INSTALL_DESC, "Instala o módulo no item selecionado");
        add("gui." + MPSConstants.MOD_ID + ".installed.modules", "Módulos Instalados");
        add("gui." + MPSConstants.MOD_ID + ".line1", "Nenhum item Modular Powersuit \n encontrado no inventário. Crie alguns!");
        add("gui." + MPSConstants.MOD_ID + ".showOnHud", "Mostrar no HUD:");
        add(MPSConstants.GUI_INSTALL_SALVAGE, "Instalar/Recuperar");
        add("gui." + MPSConstants.MOD_ID + ".tab.keybinds", "Teclas");
        add("gui." + MPSConstants.MOD_ID + ".tab.module.tweak", "Ajuste de Módulos");
        add("gui." + MPSConstants.MOD_ID + ".tab.visual", "Visual");
        add("gui." + MPSConstants.MOD_ID + ".tinker", "Modificar");
        add("gui." + MPSConstants.MOD_ID + ".modularitem.inventory", "Inventário do Item Modular");
    }
    @Override
    public void addKeybinds() {
        add("key.categories.powersuits.general", "Modular Powersuits Geral");
        addKeybinding("goDownKey", "Descer");
        addKeybinding("cycleToolBackward", "Alternar Ferramenta para Trás (MPS)");
        addKeybinding("cycleToolForward", "Alternar Ferramenta para Frente (MPS)");
        addKeybinding("toggleModule", "Alternar %s");
        addKeybinding("openKeybindGUI", "Abrir Interface de Teclas");
        addKeybinding("openCosmeticGUI", "Abrir Interface Cosmética");
        addKeybinding("openModuleTweakGUI", "Abrir Interface de Ajuste de Módulos");
        addKeybinding("openInstallSalvageGUI", "Abrir Interface de Instalação/Recuperação");
    }
    void addKeybinding(String name, String description) {
        add("keybinding." + MPSConstants.MOD_ID + "." + name, description);
    }
    @Override
    public void addModels() {
        add("javaModel.head.Head.partName", "Cabeça");
        add("javaModel.chest.Body.partName", "Corpo");
        add("javaModel.chest.partName.partName", "Peito");
        add("javaModel.chest.LeftArm.partName", "Braço Esquerdo");
        add("javaModel.chest.RightArm.partName", "Braço Direito");
        add("javaModel.legs.partName", "Pernas");
        add("javaModel.legs.LeftLeg.partName", "Perna Esquerda");
        add("javaModel.legs.RightLeg.partName", "Perna Direita");
        add("javaModel.feet.partName", "Pés");
        add("javaModel.feet.LeftFoot.partName", "Pé Esquerdo");
        add("javaModel.feet.RightFoot.partName", "Pé Direito");
        add("javaModel.citizenjoe_armorskin.specName", "Skin de Armadura Citizen Joe");
        add("javaModel.default_armorskin.specName", "Skin de Armadura Padrão");
        add("javaModel.powerfist.specName", "Punho Energético");
        addPowerfistPart("mainarm", "Braço Principal");
        addPowerfistPart("armorright", "Blindagem Direita");
        addPowerfistPart("armorleft", "Blindagem Esquerda");
        addPowerfistPart("wristtopright", "Pulso Superior Direito");
        addPowerfistPart("wristtopleft", "Pulso Superior Esquerdo");
        addPowerfistPart("wristbottomright", "Pulso Inferior Direito");
        addPowerfistPart("wristbottomleft", "Pulso Inferior Esquerdo");
        addPowerfistPart("fingerguard", "Protetor de Dedos");
        addPowerfistPart("crystalholder", "Suporte de Cristal");
        addPowerfistPart("crystal", "Cristal");
        addPowerfistPart("supportright1", "Suporte Direito 1");
        addPowerfistPart("supportright2", "Suporte Direito 2");
        addPowerfistPart("supportright3", "Suporte Direito 3");
        addPowerfistPart("supportright4", "Suporte Direito 4");
        addPowerfistPart("supportright5", "Suporte Direito 5");
        addPowerfistPart("supportbaseright", "Base de Suporte Direita");
        addPowerfistPart("supportrightfront", "Suporte Frontal Direito");
        addPowerfistPart("supportbaseleft", "Base de Suporte Esquerda");
        addPowerfistPart("supportleftfront", "Suporte Frontal Esquerdo");
        addPowerfistPart("supportleft1", "Suporte Esquerdo 1");
        addPowerfistPart("supportleft2", "Suporte Esquerdo 2");
        addPowerfistPart("supportleft3", "Suporte Esquerdo 3");
        addPowerfistPart("supportleft4", "Suporte Esquerdo 4");
        addPowerfistPart("supportleft5", "Suporte Esquerdo 5");
        addPowerfistPart("palm", "Palma");
        addPowerfistPart("palm.index1", "Indicador 1");
        addPowerfistPart("palm.index1.index2", "Indicador 2");
        addPowerfistPart("palm.middlefinger1", "Dedo Médio 1");
        addPowerfistPart("palm.middlefinger1.middlefinger2", "Dedo Médio 2");
        addPowerfistPart("palm.ringfinger1", "Anelar 1");
        addPowerfistPart("palm.ringfinger1.ringfinger2", "Anelar 2");
        addPowerfistPart("palm.pinky1", "Mindinho 1");
        addPowerfistPart("palm.pinky1.pinky2", "Mindinho 2");
        addPowerfistPart("palm.thumb1", "Polegar 1");
        addPowerfistPart("palm.thumb1.thumb2", "Polegar 2");
        add("model.mps_helm.modelName", "Capacete MPS");
        add("model.mps_helm.helm_main.partName", "Capacete");
        add("model.mps_helm.helm_tubes.partName", "Tubos");
        add("model.mps_helm.helm_tube_entry1.partName", "Entrada do Tubo Esquerdo");
        add("model.mps_helm.helm_tube_entry2.partName", "Entrada do Tubo Direito");
        add("model.mps_helm.visor.partName", "Visor");
        add("model.mps_chest.modelName", "Peitoral MPS");
        add("model.mps_chest.chest_main.partName", "Blindagem Peitoral");
        add("model.mps_chest.chest_padding.partName", "Acolchoamento Peitoral");
        add("model.mps_chest.crystal_belt.partName", "Cristal do Cinto");
        add("model.mps_chest.backpack.partName", "Mochila");
        add("model.mps_chest.belt.partName", "Cinto");
        add("model.mps_chest.polySurface36.partName", "Acessório");
        add("model.mps_arms.modelName", "Braços MPS");
        add("model.mps_arms.arms2.partName", "Braço Esquerdo");
        add("model.mps_arms.arms3.partName", "Braço Direito");
        add("model.mps_arms.crystal_shoulder_1.partName", "Cristal do Ombro Esquerdo");
        add("model.mps_arms.crystal_shoulder_2.partName", "Cristal do Ombro Direito");
        add("model.jetpack.modelName", "Jetpack MPS");
        add("model.jetpack.default.partName", "Principal");
        add("model.jetpack.jetpack5.partName", "Secundário");
        add("model.jetpack.jetpack_glow.partName", "Luzes");
        add("model.mps_pantaloons.modelName", "Calças MPS");
        add("model.mps_pantaloons.leg1.partName", "Perna Direita");
        add("model.mps_pantaloons.leg2.partName", "Perna Esquerda");
        add("model.mps_boots.modelName", "Botas MPS");
        add("model.mps_boots.boots1.partName", "Bota Direita");
        add("model.mps_boots.boots2.partName", "Bota Esquerda");
        add("model.armor2.modelName", "Armadura 2");
        addModel2Part("helmetmain", "Capacete");
        addModel2Part("helmetglow1", "Tubos e Visor do Capacete");
        addModel2Part("chestmain", "Proteção Peitoral Frontal");
        addModel2Part("chestgray", "Base do Peitoral");
        addModel2Part("chestback1", "Proteção Peitoral Traseira");
        addModel2Part("chestglowback", "Cristais de Energia Espinhais");
        addModel2Part("chestglowfront", "Cristal de Energia Frontal");
        addModel2Part("armmain", "Proteção de Braço e Ombro");
        addModel2Part("armmain1", "Proteção de Braço e Ombro");
        addModel2Part("bootglow", "Brilho da Bota Esquerda");
        addModel2Part("bootglow1", "Brilho da Bota Direita");
        addModel2Part("bootmain", "Bota Esquerda");
        addModel2Part("bootmain1", "Bota Direita");
        addModel2Part("armglow", "Luz do Ombro");
        addModel2Part("armglow1", "Luz do Ombro");
        addModel2Part("armgray", "Base do Braço");
        addModel2Part("armgray1", "Base do Braço");
        addModel2Part("leggray", "Base da Perna Esquerda");
        addModel2Part("leggray1", "Base da Perna Direita");
        addModel2Part("legbit", "Proteção da Perna Esquerda");
        addModel2Part("legbit1", "Proteção da Perna Direita");
        addModel2Part("legglow", "Luz da Perna Esquerda");
        addModel2Part("legglow1", "Luz da Perna Direita");
    }
}
