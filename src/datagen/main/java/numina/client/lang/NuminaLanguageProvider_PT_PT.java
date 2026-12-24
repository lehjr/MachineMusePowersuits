package numina.client.lang;

import lehjr.numina.common.capabilities.module.powermodule.ModuleCategory;
import lehjr.numina.common.constants.ModuleProperties;
import lehjr.numina.common.constants.NuminaConstants;
import lehjr.numina.common.registration.NuminaBlocks;
import lehjr.numina.common.registration.NuminaEntities;
import lehjr.numina.common.registration.NuminaItems;
import net.minecraft.data.PackOutput;

public class NuminaLanguageProvider_PT_PT extends AbstractLanguageProviderNumina {
    public NuminaLanguageProvider_PT_PT(PackOutput output) {
        super(output, NuminaConstants.MOD_ID, "pt_pt");
    }

    @Override
    public void addItemGroup() {
        add(NuminaConstants.CREATIVE_TAB_TRANSLATION_KEY, "Numina");
    }

    @Override
    public void addGui() {
        add("gui.numina.chargingbase", "Base de Carregamento");
        add(NuminaConstants.TOOLTIP_CHARGING_BASE, "Carrega os itens equipados de uma entidade");

        add("numina.energy", "Energia");
        add("key.numina.fovfixtoggle", "Alternar correção do campo de visão");
        add("message.numina.fovfixtoggle.enabled", "Correção do campo de visão ativada");
        add("message.numina.fovfixtoggle.disabled", "Correção do campo de visão desativada");

        add(NuminaConstants.GUI_CREATIVE_INSTALL, "Instalar");
        add(NuminaConstants.GUI_CREATIVE_INSTALL_DESC, "Instala o módulo no item modular selecionado enquanto o jogador estiver no modo Criativo");
        add(NuminaConstants.GUI_CREATIVE_INSTALL_ALL, "Instalar Tudo");
        add(NuminaConstants.GUI_CREATIVE_INSTALL_ALL_DESC, "Instala todos os módulos compatíveis de nível máximo no item modular selecionado enquanto o jogador estiver no modo Criativo");
    }

    @Override
    public void addArmorStand() {
        add(NuminaItems.ARMOR_STAND_ITEM.get(), "Suporte de Armaduras");
        add(NuminaEntities.ARMOR_STAND__ENTITY_TYPE.get(), "Suporte de Armaduras");
    }

    @Override
    public void addModuleTradeoffs() {
        addTradeoff(ModuleProperties.MAX_ENERGY, "Energia Máxima");
        addTradeoff(ModuleProperties.MAX_TRAMSFER, "Transferência Máxima por Tick");
        addTradeoff(ModuleProperties.HARVEST_SPEED, "Velocidade de Mineração");
        addTradeoff(ModuleProperties.ACTIVATION_PERCENT, "Percentagem de Ativação");
        addTradeoff(ModuleProperties.ALPHA, "Alfa");
        addTradeoff(ModuleProperties.AMPERAGE, "Amperagem");
        addTradeoff(ModuleProperties.ARMOR_VALUE_ENERGY, "Armadura (Energia)");
        addTradeoff(ModuleProperties.ARMOR_ENERGY_CONSUMPTION, "Energia por Dano");
        addTradeoff(ModuleProperties.ARMOR_VALUE_PHYSICAL, "Armadura (Física)");
        addTradeoff(ModuleProperties.ARMOR_TOUGHNESS, "Resistência");
        addTradeoff(ModuleProperties.AUTO_FEEDER_EFFICIENCY, "Eficiência do Alimentador Automático");
        addTradeoff(ModuleProperties.SELECTIVE_MINER_LIMIT, "Limite de Blocos");
        addTradeoff(ModuleProperties.COOLING_BONUS, "Bónus de Arrefecimento");
        addTradeoff(ModuleProperties.HEAT_ACTIVATION_PERCENT, "% de Ativação Térmica");
        addTradeoff(ModuleProperties.MINING_DIAMETER, "Diâmetro de Mineração");
        addTradeoff(ModuleProperties.AQUA_HARVEST_SPEED, "Velocidade de Mineração");
        addTradeoff(ModuleProperties.ARMOR_POINTS, "pts");
        addTradeoff(ModuleProperties.BLUE, "Azul");
        addTradeoff(ModuleProperties.BLUE_HUE, "Tonalidade Azul do Condensador Lux");
        addTradeoff(ModuleProperties.CARRY_THROUGH, "Perfuração");
        addTradeoff(ModuleProperties.COMPENSATION, "Compensação");
        addTradeoff(ModuleProperties.DIAMETER, "Diâmetro");
        addTradeoff(ModuleProperties.DISTANCE_REDUCTION, "Redução de Distância");
        addTradeoff(ModuleProperties.EFFICIENCY, "Eficiência");
        addTradeoff(ModuleProperties.ENCHANTMENT_LEVEL, "Nível de Encantamento");
        addTradeoff(ModuleProperties.ENERGY_CONSUMPTION, "Consumo de Energia");
        addTradeoff(ModuleProperties.ENERGY_GENERATED, "Energia Gerada");
        addTradeoff(ModuleProperties.ENERGY_GENERATION_PER_BLOCK, "Energia por Bloco");
        addTradeoff(ModuleProperties.ENERGY_GENERATION_DAY, "Geração de Energia Diurna");
        addTradeoff(ModuleProperties.ENERGY_GENERATION_NIGHT, "Geração de Energia Noturna");
        addTradeoff(ModuleProperties.ENERGY_PER_TICK, "Energia por Tick");
        addTradeoff(ModuleProperties.FIELD_OF_VIEW, "Multiplicador de Campo de Visão");
        addTradeoff(ModuleProperties.FOV, "Campo de Visão");
        addTradeoff(ModuleProperties.MODULE_FIELD_STRENGTH, "Intensidade do Campo");
        addTradeoff(ModuleProperties.FORTUNE_ENERGY_CONSUMPTION, "Consumo de Energia de Fortuna");
        addTradeoff(ModuleProperties.FORTUNE_ENCHANTMENT_LEVEL, "Nível de Fortuna");
        addTradeoff(ModuleProperties.GREEN, "Verde");
        addTradeoff(ModuleProperties.GREEN_HUE, "Tonalidade Verde do Condensador Lux");
        addTradeoff(ModuleProperties.MAXIMUM_HEAT, "Calor Máximo");
        addTradeoff(ModuleProperties.HEAT_EMISSION, "Emissão de Calor");
        addTradeoff(ModuleProperties.HEAT_GENERATION, "Geração de Calor");
        addTradeoff(ModuleProperties.HEAT_GENERATION_DAY, "Geração de Calor Diurna");
        addTradeoff(ModuleProperties.HEAT_GENERATION_NIGHT, "Geração de Calor Noturna");
        addTradeoff(ModuleProperties.FLUID_TANK_SIZE, "Tamanho do Tanque");
        addTradeoff(ModuleProperties.IMPACT, "Impacto");
        addTradeoff(ModuleProperties.JUMP_BOOST, "Impulso de Salto");
        addTradeoff(ModuleProperties.JETBOOTS_THRUST, "Impulso das Botas a Jato");
        addTradeoff(ModuleProperties.JETPACK_THRUST, "Impulso do Jetpack");
        addTradeoff(ModuleProperties.KNOCKBACK_RESISTANCE, "Resistência à Repulsão");
        addTradeoff(ModuleProperties.PUNCH_DAMAGE, "Dano Corpo a Corpo");
        addTradeoff(ModuleProperties.PUNCH_KNOCKBACK, "Repulsão Corpo a Corpo");
        addTradeoff(ModuleProperties.MOVEMENT_RESISTANCE, "Resistência ao Movimento");
        addTradeoff(ModuleProperties.MULTIPLIER, "Multiplicador");
        addTradeoff(ModuleProperties.OPACITY, "Opacidade do Condensador Lux");
        addTradeoff(ModuleProperties.OVERCLOCK, "Overclock");
        addTradeoff(ModuleProperties.PLASMA_CANNON_DAMAGE_AT_FULL_CHARGE, "Dano de Plasma com Carga Total");
        addTradeoff(ModuleProperties.PLASMA_CANNON_EXPLOSIVENESS, "Explosividade do Plasma");
        addTradeoff(ModuleProperties.POWER, "Potência");
        addTradeoff(ModuleProperties.HARVEST_ENERGY_CONSUMPTION, "Energia de Mineração");
        addTradeoff(ModuleProperties.ON_USE_ENERGY_CONSUMPTION, "Energia de Utilização");
        addTradeoff(ModuleProperties.RADIUS, "Raio");
        addTradeoff(ModuleProperties.RANGE, "Alcance");
        addTradeoff(ModuleProperties.RED, "Vermelho");
        addTradeoff(ModuleProperties.RED_HUE, "Tonalidade Vermelha do Condensador Lux");
        addTradeoff(ModuleProperties.SILK_TOUCH_ENERGY_CONSUMPTION, "Consumo de Energia de Toque Suave");
        addTradeoff(ModuleProperties.BLADE_DAMAGE, "Dano da Lâmina Giratória");
        addTradeoff(ModuleProperties.SPRINT_ASSIST, "Assistência de Corrida");
        addTradeoff(ModuleProperties.SPRINT_ENERGY_CONSUMPTION, "Consumo de Energia na Corrida");
        addTradeoff(ModuleProperties.EXHAUSTION_COMPENSATION, "Compensação de Exaustão");
        addTradeoff(ModuleProperties.SPRINT_SPEED_MULTIPLIER, "Multiplicador de Velocidade de Corrida");
        addTradeoff(ModuleProperties.STEAM_ELECTRIC_ENERGY_GENERATION, "Geração a Vapor");
        addTradeoff(ModuleProperties.STEAM_ELECTRIC_WATER_CONSUMPTION, "Consumo de Água");
        addTradeoff(ModuleProperties.THERMOELECTRIC_ENERGY_GENERATION, "Geração Termoelétrica");
        addTradeoff(ModuleProperties.THRUST, "Impulso");
        addTradeoff(ModuleProperties.SWIM_BOOST_AMOUNT, "Impulso de Nado");
        addTradeoff(ModuleProperties.VERTICALITY, "Verticalidade");
        addTradeoff(ModuleProperties.VOLTAGE, "Voltagem");
        addTradeoff(ModuleProperties.WALKING_ASSISTANCE, "Assistência de Caminhada");
        addTradeoff(ModuleProperties.WALKING_ENERGY_CONSUMPTION, "Consumo de Energia na Caminhada");
        addTradeoff(ModuleProperties.WALKING_SPEED_MULTIPLIER, "Multiplicador de Velocidade de Caminhada");
        addTradeoff(ModuleProperties.FLIGHT_VERTICALITY, "Proporção de Olhar Y");
    }

    @Override
    public void addBlocks() {
        add(NuminaBlocks.CHARGING_BASE_BLOCK.get(), "Base de Carregamento");
    }

    @Override
    public void addToolTips() {
        add(NuminaConstants.TOOLTIP_BATTERY_ENERGY, "%s/%s FE");
        add(NuminaConstants.TOOLTIP_PRESS_SHIFT, "Prime SHIFT para mais informações.");
        add(NuminaConstants.TOOLTIP_CHANGE_MODES, "Mudar modos: prime e mantém o número do espaço da barra rápida onde está o Punho Energético.");
        add(NuminaConstants.TOOLTIP_ENERGY, "Energia: ");
        add(NuminaConstants.TOOLTIP_NO_MODULES, "Nenhum módulo instalado! Este item é inútil até adicionares alguns módulos numa Mesa de Modificações.");
        add(NuminaConstants.TOOLTIP_INSTALLED_MODULES, "Módulos Instalados:");
        add(NuminaConstants.TOOLTIP_MODE, "Modo: ");
    }

    @Override
    public void addModules() {
        add(NuminaItems.BATTERY_1.get(), "Bateria Básica");
        addItemDescriptions(NuminaItems.BATTERY_1.get(), "Integra uma bateria para permitir que o item armazene energia.");

        add(NuminaItems.BATTERY_2.get(), "Bateria Avançada");
        addItemDescriptions(NuminaItems.BATTERY_2.get(), "Integra uma bateria para permitir que o item armazene energia.");

        add(NuminaItems.BATTERY_3.get(), "Bateria de Elite");
        addItemDescriptions(NuminaItems.BATTERY_3.get(), "Integra a bateria mais avançada para armazenar uma grande quantidade de energia.");

        add(NuminaItems.BATTERY_4.get(), "Bateria Suprema");
        addItemDescriptions(NuminaItems.BATTERY_4.get(), "Dispositivo experimental de armazenamento de energia de topo, agora quase sem hipótese de explodir (achamos nós). Apesar dos rumores maldosos, não é baseado em tecnologia alienígena roubada.");
    }
    @Override
    public void addComponents() {
        add(NuminaItems.ARTIFICIAL_MUSCLE.get(), "Músculo Artificial");
        addItemDescriptions(NuminaItems.ARTIFICIAL_MUSCLE.get(), "Um músculo artificial elétrico, com menor amplitude de movimento do que o músculo humano, mas ordens de grandeza mais forte.");
        add(NuminaItems.CARBON_MYOFIBER.get(), "Miofibra de Carbono");
        addItemDescriptions(NuminaItems.CARBON_MYOFIBER.get(), "Um pequeno feixe de fibras de carbono, refinado para utilização em músculos artificiais.");
        add(NuminaItems.CAPACITOR_1.get(), "Condensador Mk1");
        addItemDescriptions(NuminaItems.CAPACITOR_1.get(), "Um condensador muito básico.");
        add(NuminaItems.CAPACITOR_2.get(), "Condensador Mk2");
        addItemDescriptions(NuminaItems.CAPACITOR_2.get(), "Um condensador ligeiramente melhorado.");
        add(NuminaItems.CAPACITOR_3.get(), "Condensador Mk3");
        addItemDescriptions(NuminaItems.CAPACITOR_3.get(), "Um condensador drasticamente melhorado.");
        add(NuminaItems.CAPACITOR_4.get(), "Condensador Mk4");
        addItemDescriptions(NuminaItems.CAPACITOR_4.get(), "Um condensador drasticamente melhorado e extremamente potente.");
        add(NuminaItems.COMPUTER_CHIP.get(), "Chip de Computador");
        addItemDescriptions(NuminaItems.COMPUTER_CHIP.get(), "Um circuito de controlo melhorado que contém uma CPU capaz de efetuar cálculos mais avançados.");
        add(NuminaItems.CONTROL_CIRCUIT_1.get(), "Circuito de Controlo Primitivo");
        addItemDescriptions(NuminaItems.CONTROL_CIRCUIT_1.get(), "Tens a certeza de que isto vai mesmo funcionar? É suposto deitar fumo assim?");
        add(NuminaItems.CONTROL_CIRCUIT_2.get(), "Circuito de Controlo Protótipo");
        addItemDescriptions(NuminaItems.CONTROL_CIRCUIT_2.get(), "Olha, vê lá. Agora até funciona mais ou menos.");
        add(NuminaItems.CONTROL_CIRCUIT_3.get(), "Circuito de Controlo Protótipo Mk2");
        addItemDescriptions(NuminaItems.CONTROL_CIRCUIT_3.get(), "Um microcontrolador simples ligável em rede para coordenar um componente individual.");
        add(NuminaItems.CONTROL_CIRCUIT_4.get(), "Circuito de Controlo");
        addItemDescriptions(NuminaItems.CONTROL_CIRCUIT_4.get(), "Um microcontrolador altamente avançado ligável em rede.");
        add(NuminaItems.FIELD_EMITTER.get(), "Emissor de Campo de Força");
        addItemDescriptions(NuminaItems.FIELD_EMITTER.get(), "Um dispositivo avançado que manipula diretamente campos eletromagnéticos e gravíticos numa área.");
        add(NuminaItems.GLIDER_WING.get(), "Asa Planadora");
        addItemDescriptions(NuminaItems.GLIDER_WING.get(), "Uma asa aerodinâmica leve com um eletroíman para abertura e recolha rápidas.");
        add(NuminaItems.ION_THRUSTER.get(), "Propulsor Iónico");
        addItemDescriptions(NuminaItems.ION_THRUSTER.get(), "Essencialmente um acelerador de partículas em miniatura. Acelera iões quase à velocidade da luz para produzir impulso.");
        add(NuminaItems.LASER_EMITTER.get(), "Emissor de Holograma");
        addItemDescriptions(NuminaItems.LASER_EMITTER.get(), "Um conjunto de lasers multicoloridos que consegue alterar de forma económica a aparência de algo.");
        add(NuminaItems.MAGNET.get(), "Íman");
        addItemDescriptions(NuminaItems.MAGNET.get(), "Um dispositivo metálico que gera um campo magnético que puxa itens na direção do jogador.");
        add(NuminaItems.MYOFIBER_GEL.get(), "Gel de Miofibra");
        addItemDescriptions(NuminaItems.MYOFIBER_GEL.get(), "Uma pasta condutora espessa, perfeita para preencher o espaço entre miofibras num músculo artificial.");
        add(NuminaItems.PLATING_IRON.get(), "Placa de Ferro");
        addItemDescriptions(NuminaItems.PLATING_IRON.get(), "Componente estrutural de fabrico feito de ferro e usado para criar alguns módulos.");
        add(NuminaItems.PLATING_DIAMOND.get(), "Placa de Diamante");
        addItemDescriptions(NuminaItems.PLATING_DIAMOND.get(), "Componente estrutural de fabrico feito de diamante e usado para criar alguns módulos.");
        add(NuminaItems.PLATING_NETHERITE.get(), "Placa de Netherite");
        addItemDescriptions(NuminaItems.PLATING_NETHERITE.get(), "Componente estrutural de fabrico feito de netherite e usado para criar alguns módulos.");
        add(NuminaItems.PARACHUTE.get(), "Paraquedas");
        addItemDescriptions(NuminaItems.PARACHUTE.get(), "Um paraquedas simples e reutilizável que pode ser aberto e recolhido em pleno ar.");
        add(NuminaItems.RUBBER_HOSE.get(), "Mangueira de Borracha Isolada");
        addItemDescriptions(NuminaItems.RUBBER_HOSE.get(), "Uma mangueira de borracha fortemente isolada, capaz de suportar calor ou frio extremos.");
        add(NuminaItems.SERVO.get(), "Servomotor");
        addItemDescriptions(NuminaItems.SERVO.get(), "Um tipo especial de motor que utiliza um sinal modulado por impulsos para executar movimentos muito precisos.");
        add(NuminaItems.SOLAR_PANEL.get(), "Painel Solar");
        addItemDescriptions(NuminaItems.SOLAR_PANEL.get(), "Um dispositivo fotossensível que gera eletricidade a partir da luz solar.");
        add(NuminaItems.SOLENOID.get(), "Solenoide");
        addItemDescriptions(NuminaItems.SOLENOID.get(), "Fios enrolados à volta de um núcleo ferromagnético produzem um eletroíman básico.");
        add(NuminaItems.WIRING_COPPER.get(), "Cablagem de Cobre");
        addItemDescriptions(NuminaItems.WIRING_COPPER.get(), "Um tipo especial de cablagem com elevada capacidade voltaica e precisão, necessária para a eletrónica sensível da armadura energética.");
        add(NuminaItems.WIRING_GOLD.get(), "Cablagem de Ouro");
        addItemDescriptions(NuminaItems.WIRING_GOLD.get(), "Um tipo muito especial de cablagem com elevada capacidade voltaica e precisão, necessária para a eletrónica sensível da armadura energética.");
    }
    @Override
    public void addItemUpgrades() {
        add(NuminaItems.TIER_2_SMITHING_UPGRADE_TEMPLATE.get(), "Melhoria de Ferraria Nível 2");
        addItemDescriptions(NuminaItems.TIER_2_SMITHING_UPGRADE_TEMPLATE.get(), "Usado para melhorar alguns módulos e itens modulares do nível 1 para o nível 2.");
        add(NuminaItems.TIER_3_SMITHING_UPGRADE_TEMPLATE.get(), "Melhoria de Ferraria Nível 3");
        addItemDescriptions(NuminaItems.TIER_3_SMITHING_UPGRADE_TEMPLATE.get(), "Usado para melhorar alguns módulos e itens modulares do nível 2 para o nível 3.");
        add(NuminaItems.TIER_4_SMITHING_UPGRADE_TEMPLATE.get(), "Melhoria de Ferraria Nível 4");
        addItemDescriptions(NuminaItems.TIER_4_SMITHING_UPGRADE_TEMPLATE.get(), "Usado para melhorar alguns módulos e itens modulares do nível 3 para o nível 4.");
    }
    @Override
    public void addModuleCategories() {
        add(ModuleCategory.NONE.getTranslationKey(), "Nenhum");
        add(ModuleCategory.DEBUG.getTranslationKey(), "Módulos de Depuração");
        add(ModuleCategory.ARMOR.getTranslationKey(), "Módulos de Armadura");
        add(ModuleCategory.ENERGY_STORAGE.getTranslationKey(), "Armazenamento de Energia");
        add(ModuleCategory.ENERGY_GENERATION.getTranslationKey(), "Geração de Energia");
        add(ModuleCategory.FLUID_STORAGE.getTranslationKey(), "Armazenamento de Fluidos");
        add(ModuleCategory.TOOL.getTranslationKey(), "Ferramenta");
        add(ModuleCategory.AXE.getTranslationKey(), "Machado");
        add(ModuleCategory.HOE.getTranslationKey(), "Enxada");
        add(ModuleCategory.PICKAXE.getTranslationKey(), "Picareta");
        add(ModuleCategory.SHOVEL.getTranslationKey(), "Pá");
        add(ModuleCategory.WEAPON.getTranslationKey(), "Arma");
        add(ModuleCategory.MOVEMENT.getTranslationKey(), "Movimento");
        add(ModuleCategory.COSMETIC.getTranslationKey(), "Cosmético");
        add(ModuleCategory.VISION.getTranslationKey(), "Visão");
        add(ModuleCategory.ENVIRONMENTAL.getTranslationKey(), "Ambiente");
        add(ModuleCategory.SPECIAL.getTranslationKey(), "Especial");
        add(ModuleCategory.MINING_ENHANCEMENT.getTranslationKey(), "Melhoria de Mineração");
        add(ModuleCategory.MINING_ENCHANTMENT.getTranslationKey(), "Encantamento de Mineração");
    }
    @Override
    public void addConfig() {
        add(NuminaConstants.CONFIG_USE_FOV_FIX, "Usar Correção de Campo de Visão");
        add(NuminaConstants.CONFIG_USE_FOV_NORMALIZE, "Normalizar Campo de Visão");
        add(NuminaConstants.CONFIG_FOV_FIX_DEAULT_STATE, "Estado Predefinido da Correção de Campo de Visão");
        add(NuminaConstants.CONFIG_USE_SOUNDS, "Usar Sons");
        add(NuminaConstants.CONFIG_DEBUGGING_INFO, "Ativar Informações de Depuração");
    }
}
