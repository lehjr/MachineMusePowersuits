package lehjr.powersuits.common.registration;

import lehjr.powersuits.common.constants.MPSConstants;
import lehjr.powersuits.common.item.block.TinkerTableItem;
import lehjr.powersuits.common.item.electric.armor.PowerArmorItem;
import lehjr.powersuits.common.item.electric.tool.PowerFist;
import lehjr.powersuits.common.item.module.armor.ArmorPlatingModule;
import lehjr.powersuits.common.item.module.armor.EnergyShieldModule;
import lehjr.powersuits.common.item.module.cosmetic.TransparentArmorModule;
import lehjr.powersuits.common.item.module.energygeneration.combustion.CoalGeneratorModule;
import lehjr.powersuits.common.item.module.energygeneration.heat.ThermalGeneratorModule;
import lehjr.powersuits.common.item.module.energygeneration.solar.SolarGeneratorModule;
import lehjr.powersuits.common.item.module.environmental.ActiveCamouflageModule;
import lehjr.powersuits.common.item.module.environmental.AutoFeederModule;
import lehjr.powersuits.common.item.module.environmental.MagnetModule;
import lehjr.powersuits.common.item.module.environmental.MobRepulsorModule;
import lehjr.powersuits.common.item.module.environmental.PiglinPacificationModule;
import lehjr.powersuits.common.item.module.environmental.WaterElectrolyzerModule;
import lehjr.powersuits.common.item.module.fluidstorage.CoolantTankModule;
import lehjr.powersuits.common.item.module.miningenchantment.AquaAffinityModule;
import lehjr.powersuits.common.item.module.miningenchantment.FortuneModule;
import lehjr.powersuits.common.item.module.miningenchantment.SilkTouchModule;
import lehjr.powersuits.common.item.module.miningenhancement.SelectiveMiner;
import lehjr.powersuits.common.item.module.miningenhancement.TunnelBoreModule;
import lehjr.powersuits.common.item.module.miningenhancement.VeinMinerModule;
import lehjr.powersuits.common.item.module.movement.BlinkDriveModule;
import lehjr.powersuits.common.item.module.movement.ClimbAssistModule;
import lehjr.powersuits.common.item.module.movement.DimensionalRiftModule;
import lehjr.powersuits.common.item.module.movement.FlightControlModule;
import lehjr.powersuits.common.item.module.movement.GliderModule;
import lehjr.powersuits.common.item.module.movement.JetBootsModule;
import lehjr.powersuits.common.item.module.movement.JetPackModule;
import lehjr.powersuits.common.item.module.movement.JumpAssistModule;
import lehjr.powersuits.common.item.module.movement.ParachuteModule;
import lehjr.powersuits.common.item.module.movement.ShockAbsorberModule;
import lehjr.powersuits.common.item.module.movement.SprintAssistModule;
import lehjr.powersuits.common.item.module.movement.SwimAssistModule;
import lehjr.powersuits.common.item.module.tool.blockbreaking.AxeModule;
import lehjr.powersuits.common.item.module.tool.blockbreaking.HoeModule;
import lehjr.powersuits.common.item.module.tool.blockbreaking.PickaxeModule;
import lehjr.powersuits.common.item.module.tool.blockbreaking.ShearsModule;
import lehjr.powersuits.common.item.module.tool.blockbreaking.ShovelModule;
import lehjr.powersuits.common.item.module.tool.misc.FlintAndSteelModule;
import lehjr.powersuits.common.item.module.tool.misc.LeafBlowerModule;
import lehjr.powersuits.common.item.module.tool.misc.LuxCapacitorModule;
import lehjr.powersuits.common.item.module.vision.BinocularsModule;
import lehjr.powersuits.common.item.module.vision.NightVisionModule;
import lehjr.powersuits.common.item.module.weapon.BladeLauncherModule;
import lehjr.powersuits.common.item.module.weapon.LightningModule;
import lehjr.powersuits.common.item.module.weapon.MeleeAssistModule;
import lehjr.powersuits.common.item.module.weapon.PlasmaCannonModule;
import lehjr.powersuits.common.item.module.weapon.RailgunModule;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class MPSItems {
    public static final DeferredRegister.Items MPS_ITEMS = DeferredRegister.createItems(MPSConstants.MOD_ID);

    // Block Items ====================================================================================================
    // use directly as a module
    public static final DeferredItem<BlockItem> TINKER_TABLE_ITEM = MPS_ITEMS.registerItem(
        MPSConstants.TINKER_TABLE.getPath(),
        props -> new TinkerTableItem(MPSBlocks.TINKER_TABLE_BLOCK.get(), props.useBlockDescriptionPrefix())
    );

    public static final DeferredItem<BlockItem> LUX_CAPACITOR_ITEM = MPS_ITEMS.registerItem(
        MPSConstants.LUX_CAPACITOR.getPath(),
        props -> new BlockItem(MPSBlocks.LUX_CAPACITOR_BLOCK.get(), props
            .stacksTo(64)
            .useBlockDescriptionPrefix())
    );

    // Tools ==========================================================================================================
    public static final DeferredItem<PowerFist> POWER_FIST_1 = MPS_ITEMS.registerItem(
        MPSConstants.POWER_FIST_1.getPath(), PowerFist::new);

    public static final DeferredItem<PowerFist> POWER_FIST_2 = MPS_ITEMS.registerItem(
        MPSConstants.POWER_FIST_2.getPath(), PowerFist::new);

    public static final DeferredItem<PowerFist> POWER_FIST_3 = MPS_ITEMS.registerItem(
        MPSConstants.POWER_FIST_3.getPath(), PowerFist::new);

    public static final DeferredItem<PowerFist> POWER_FIST_4 = MPS_ITEMS.registerItem(
        MPSConstants.POWER_FIST_4.getPath(), PowerFist::new);

    // Armor ==========================================================================================================
    // Helmet
    public static final DeferredItem<PowerArmorItem> POWER_ARMOR_HELMET_1 = MPS_ITEMS.registerItem(
        MPSConstants.POWER_ARMOR_HELMET_1.getPath(), props -> new PowerArmorItem(EquipmentSlot.HEAD, props));
    public static final DeferredItem<PowerArmorItem> POWER_ARMOR_HELMET_2 = MPS_ITEMS.registerItem(
        MPSConstants.POWER_ARMOR_HELMET_2.getPath(), props -> new PowerArmorItem(EquipmentSlot.HEAD, props));
    public static final DeferredItem<PowerArmorItem> POWER_ARMOR_HELMET_3 = MPS_ITEMS.registerItem(
        MPSConstants.POWER_ARMOR_HELMET_3.getPath(), props -> new PowerArmorItem(EquipmentSlot.HEAD, props));
    public static final DeferredItem<PowerArmorItem> POWER_ARMOR_HELMET_4 = MPS_ITEMS.registerItem(
        MPSConstants.POWER_ARMOR_HELMET_4.getPath(), props -> new PowerArmorItem(EquipmentSlot.HEAD, props));

    public static final DeferredItem<PowerArmorItem> POWER_ARMOR_CHESTPLATE_1 = MPS_ITEMS.registerItem(
        MPSConstants.POWER_ARMOR_CHESTPLATE_1.getPath(), props -> new PowerArmorItem(EquipmentSlot.CHEST, props));
    public static final DeferredItem<PowerArmorItem> POWER_ARMOR_CHESTPLATE_2 = MPS_ITEMS.registerItem(
        MPSConstants.POWER_ARMOR_CHESTPLATE_2.getPath(), props -> new PowerArmorItem(EquipmentSlot.CHEST, props));
    public static final DeferredItem<PowerArmorItem> POWER_ARMOR_CHESTPLATE_3 = MPS_ITEMS.registerItem(
        MPSConstants.POWER_ARMOR_CHESTPLATE_3.getPath(), props -> new PowerArmorItem(EquipmentSlot.CHEST, props));
    public static final DeferredItem<PowerArmorItem> POWER_ARMOR_CHESTPLATE_4 = MPS_ITEMS.registerItem(
        MPSConstants.POWER_ARMOR_CHESTPLATE_4.getPath(), props -> new PowerArmorItem(EquipmentSlot.CHEST, props));

    public static final DeferredItem<PowerArmorItem> POWER_ARMOR_LEGGINGS_1 = MPS_ITEMS.registerItem(
        MPSConstants.POWER_ARMOR_LEGGINGS_1.getPath(), props -> new PowerArmorItem(EquipmentSlot.LEGS, props));
    public static final DeferredItem<PowerArmorItem> POWER_ARMOR_LEGGINGS_2 = MPS_ITEMS.registerItem(
        MPSConstants.POWER_ARMOR_LEGGINGS_2.getPath(), props -> new PowerArmorItem(EquipmentSlot.LEGS, props));
    public static final DeferredItem<PowerArmorItem> POWER_ARMOR_LEGGINGS_3 = MPS_ITEMS.registerItem(
        MPSConstants.POWER_ARMOR_LEGGINGS_3.getPath(), props -> new PowerArmorItem(EquipmentSlot.LEGS, props));
    public static final DeferredItem<PowerArmorItem> POWER_ARMOR_LEGGINGS_4 = MPS_ITEMS.registerItem(
        MPSConstants.POWER_ARMOR_LEGGINGS_4.getPath(), props -> new PowerArmorItem(EquipmentSlot.LEGS, props));

    public static final DeferredItem<PowerArmorItem> POWER_ARMOR_BOOTS_1 = MPS_ITEMS.registerItem(
        MPSConstants.POWER_ARMOR_BOOTS_1.getPath(), props -> new PowerArmorItem(EquipmentSlot.FEET, props));
    public static final DeferredItem<PowerArmorItem> POWER_ARMOR_BOOTS_2 = MPS_ITEMS.registerItem(
        MPSConstants.POWER_ARMOR_BOOTS_2.getPath(), props -> new PowerArmorItem(EquipmentSlot.FEET, props));
    public static final DeferredItem<PowerArmorItem> POWER_ARMOR_BOOTS_3 = MPS_ITEMS.registerItem(
        MPSConstants.POWER_ARMOR_BOOTS_3.getPath(), props -> new PowerArmorItem(EquipmentSlot.FEET, props));
    public static final DeferredItem<PowerArmorItem> POWER_ARMOR_BOOTS_4 = MPS_ITEMS.registerItem(
        MPSConstants.POWER_ARMOR_BOOTS_4.getPath(), props -> new PowerArmorItem(EquipmentSlot.FEET, props));

    // Modules ========================================================================================================
    // Armor --------------------------------------------------------------------------------------
    public static final DeferredItem<ArmorPlatingModule> IRON_PLATING_MODULE = MPS_ITEMS.registerItem(
        MPSConstants.IRON_PLATING_MODULE.getPath(), ArmorPlatingModule::new);
    public static final DeferredItem<ArmorPlatingModule> DIAMOND_PLATING_MODULE = MPS_ITEMS.registerItem(
        MPSConstants.DIAMOND_PLATING_MODULE.getPath(), ArmorPlatingModule::new);
    public static final DeferredItem<ArmorPlatingModule> NETHERITE_PLATING_MODULE = MPS_ITEMS.registerItem(
        MPSConstants.NETHERITE_PLATING_MODULE.getPath(), ArmorPlatingModule::new);
    public static final DeferredItem<EnergyShieldModule> ENERGY_SHIELD_MODULE = MPS_ITEMS.registerItem(
        MPSConstants.ENERGY_SHIELD_MODULE.getPath(), EnergyShieldModule::new);

    // Cosmetic -----------------------------------------------------------------------------------
    public static final DeferredItem<TransparentArmorModule> TRANSPARENT_ARMOR_MODULE = MPS_ITEMS.registerItem(
        MPSConstants.TRANSPARENT_ARMOR_MODULE.getPath(),
        TransparentArmorModule::new
    );

    // Debug --------------------------------------------------------------------------------------
//    public static final DeferredItem<DebugModule> DEBUG_MODULE = MPS_ITEMS.register("debugmodule", DebugModule::new);
//

    // Energy Generation --------------------------------------------------------------------------

    // Combustion
    public static DeferredItem<CoalGeneratorModule> COMBUSTION_GENERATOR_MODULE = MPS_ITEMS.registerItem(MPSConstants.COMBUSTION_GENERATOR_MODULE.getPath(), CoalGeneratorModule::new);

    // Thermal Generators
    public static DeferredItem<ThermalGeneratorModule> THERMAL_GENERATOR_MODULE_1 = MPS_ITEMS.registerItem(MPSConstants.THERMAL_GENERATOR_MODULE_1.getPath(), ThermalGeneratorModule::new);
    public static DeferredItem<ThermalGeneratorModule> THERMAL_GENERATOR_MODULE_2 = MPS_ITEMS.registerItem(MPSConstants.THERMAL_GENERATOR_MODULE_2.getPath(), ThermalGeneratorModule::new);
    public static DeferredItem<ThermalGeneratorModule> THERMAL_GENERATOR_MODULE_3 = MPS_ITEMS.registerItem(MPSConstants.THERMAL_GENERATOR_MODULE_3.getPath(), ThermalGeneratorModule::new);
    public static DeferredItem<ThermalGeneratorModule> THERMAL_GENERATOR_MODULE_4 = MPS_ITEMS.registerItem(MPSConstants.THERMAL_GENERATOR_MODULE_4.getPath(), ThermalGeneratorModule::new);

    // Solar
    public static DeferredItem<SolarGeneratorModule> SOLAR_GENERATOR_MODULE_1 = MPS_ITEMS.registerItem(MPSConstants.SOLAR_GENERATOR_MODULE_1.getPath(), SolarGeneratorModule::new);
    public static DeferredItem<SolarGeneratorModule> SOLAR_GENERATOR_MODULE_2 = MPS_ITEMS.registerItem(MPSConstants.SOLAR_GENERATOR_MODULE_2.getPath(), SolarGeneratorModule::new);
    public static DeferredItem<SolarGeneratorModule> SOLAR_GENERATOR_MODULE_3 = MPS_ITEMS.registerItem(MPSConstants.SOLAR_GENERATOR_MODULE_3.getPath(), SolarGeneratorModule::new);
    public static DeferredItem<SolarGeneratorModule> SOLAR_GENERATOR_MODULE_4 = MPS_ITEMS.registerItem(MPSConstants.SOLAR_GENERATOR_MODULE_4.getPath(), SolarGeneratorModule::new);




    // TODO
    // Trying to come up with ideas that make sense and fit, not just with this mod, but other mods


    // Environmental ------------------------------------------------------------------------------
    public static DeferredItem<ActiveCamouflageModule> ACTIVE_CAMOUFLAGE_MODULE = MPS_ITEMS.registerItem(MPSConstants.ACTIVE_CAMOUFLAGE_MODULE.getPath(), ActiveCamouflageModule::new);
    public static DeferredItem<AutoFeederModule> AUTO_FEEDER_MODULE = MPS_ITEMS.registerItem(MPSConstants.AUTO_FEEDER_MODULE.getPath(), AutoFeederModule::new);

    public static DeferredItem<CoolantTankModule> COOLANT_TANK_MODULE_1 = MPS_ITEMS.registerItem(MPSConstants.COOLANT_TANK_MODULE_1.getPath(), CoolantTankModule::new);
    public static DeferredItem<CoolantTankModule> COOLANT_TANK_MODULE_2 = MPS_ITEMS.registerItem(MPSConstants.COOLANT_TANK_MODULE_2.getPath(), CoolantTankModule::new);
    public static DeferredItem<CoolantTankModule> COOLANT_TANK_MODULE_3 = MPS_ITEMS.registerItem(MPSConstants.COOLANT_TANK_MODULE_3.getPath(), CoolantTankModule::new);
    public static DeferredItem<CoolantTankModule> COOLANT_TANK_MODULE_4 = MPS_ITEMS.registerItem(MPSConstants.COOLANT_TANK_MODULE_4.getPath(), CoolantTankModule::new);

    public static DeferredItem<MagnetModule> MAGNET_MODULE = MPS_ITEMS.registerItem(MPSConstants.MAGNET_MODULE.getPath(), MagnetModule::new);
    public static DeferredItem<MobRepulsorModule> MOB_REPULSOR_MODULE = MPS_ITEMS.registerItem(MPSConstants.MOB_REPULSOR_MODULE.getPath(), MobRepulsorModule::new);
    public static DeferredItem<PiglinPacificationModule> PIGLIN_PACIFICATION_MODULE = MPS_ITEMS.registerItem(MPSConstants.PIGLIN_PACIFICATION_MODULE.getPath(), PiglinPacificationModule::new);
    public static DeferredItem<WaterElectrolyzerModule> WATER_ELECTROLYZER_MODULE = MPS_ITEMS.registerItem(MPSConstants.WATER_ELECTROLYZER_MODULE.getPath(), WaterElectrolyzerModule::new);

    // Mining Enchantments ------------------------------------------------------------------------
    public static DeferredItem<AquaAffinityModule> AQUA_AFFINITY_MODULE = MPS_ITEMS.registerItem(MPSConstants.AQUA_AFFINITY_MODULE.getPath(), AquaAffinityModule::new);
    public static DeferredItem<FortuneModule> FORTUNE_MODULE = MPS_ITEMS.registerItem(MPSConstants.FORTUNE_MODULE.getPath(), FortuneModule::new);
    public static DeferredItem<SilkTouchModule> SILK_TOUCH_MODULE = MPS_ITEMS.registerItem(MPSConstants.SILK_TOUCH_MODULE.getPath(), SilkTouchModule::new);

    // Mining Enhancements ------------------------------------------------------------------------
    public static DeferredItem<TunnelBoreModule> TUNNEL_BORE_MODULE = MPS_ITEMS.registerItem(MPSConstants.TUNNEL_BORE_MODULE.getPath(), TunnelBoreModule::new);
    public static DeferredItem<VeinMinerModule> VEIN_MINER_MODULE = MPS_ITEMS.registerItem(MPSConstants.VEIN_MINER_MODULE.getPath(), VeinMinerModule::new);
    public static DeferredItem<SelectiveMiner> SELECTIVE_MINER_MODULE = MPS_ITEMS.registerItem(MPSConstants.SELECTIVE_MINER_MODULE.getPath(), SelectiveMiner::new);

    // Movement -----------------------------------------------------------------------------------
    public static DeferredItem<BlinkDriveModule> BLINK_DRIVE_MODULE = MPS_ITEMS.registerItem(MPSConstants.BLINK_DRIVE_MODULE.getPath(), BlinkDriveModule::new);
    public static DeferredItem<ClimbAssistModule> CLIMB_ASSIST_MODULE = MPS_ITEMS.registerItem(MPSConstants.CLIMB_ASSIST_MODULE.getPath(), ClimbAssistModule::new);
    public static DeferredItem<DimensionalRiftModule> DIMENSIONAL_RIFT_MODULE = MPS_ITEMS.registerItem(MPSConstants.DIMENSIONAL_RIFT_MODULE.getPath(), DimensionalRiftModule::new);
    public static DeferredItem<FlightControlModule> FLIGHT_CONTROL_MODULE = MPS_ITEMS.registerItem(MPSConstants.FLIGHT_CONTROL_MODULE.getPath(), FlightControlModule::new);
    public static DeferredItem<GliderModule> GLIDER_MODULE = MPS_ITEMS.registerItem(MPSConstants.GLIDER_MODULE.getPath(), GliderModule::new);
    public static DeferredItem<JetBootsModule> JET_BOOTS_MODULE = MPS_ITEMS.registerItem(MPSConstants.JETBOOTS_MODULE.getPath(), JetBootsModule::new);
    public static DeferredItem<JetPackModule> JETPACK_MODULE = MPS_ITEMS.registerItem(MPSConstants.JETPACK_MODULE.getPath(), JetPackModule::new);
    public static DeferredItem<JumpAssistModule> JUMP_ASSIST_MODULE = MPS_ITEMS.registerItem(MPSConstants.JUMP_ASSIST_MODULE.getPath(), JumpAssistModule::new);
    public static DeferredItem<ParachuteModule> PARACHUTE_MODULE = MPS_ITEMS.registerItem(MPSConstants.PARACHUTE_MODULE.getPath(), ParachuteModule::new);
    public static DeferredItem<ShockAbsorberModule> SHOCK_ABSORBER_MODULE = MPS_ITEMS.registerItem(MPSConstants.SHOCK_ABSORBER_MODULE.getPath(), ShockAbsorberModule::new);
    public static DeferredItem<SprintAssistModule> SPRINT_ASSIST_MODULE = MPS_ITEMS.registerItem(MPSConstants.SPRINT_ASSIST_MODULE.getPath(), SprintAssistModule::new);
    public static DeferredItem<SwimAssistModule> SWIM_ASSIST_MODULE = MPS_ITEMS.registerItem(MPSConstants.SWIM_BOOST_MODULE.getPath(), SwimAssistModule::new);

    // Tools --------------------------------------------------------------------------------------
    // Axe
    public static final DeferredItem<AxeModule> STONE_AXE_MODULE = MPS_ITEMS.registerItem(MPSConstants.STONE_AXE_MODULE.getPath(),
        AxeModule::new);

    public static final DeferredItem<AxeModule> IRON_AXE_MODULE = MPS_ITEMS.registerItem(MPSConstants.IRON_AXE_MODULE.getPath(),
        AxeModule::new);

    public static final DeferredItem<AxeModule> DIAMOND_AXE_MODULE = MPS_ITEMS.registerItem(MPSConstants.DIAMOND_AXE_MODULE.getPath(),
        AxeModule::new);

    public static final DeferredItem<AxeModule> NETHERITE_AXE_MODULE = MPS_ITEMS.registerItem(MPSConstants.NETHERITE_AXE_MODULE.getPath(),
        AxeModule::new);

    // Pickaxe
    public static final DeferredItem<PickaxeModule> STONE_PICKAXE_MODULE = MPS_ITEMS.registerItem(MPSConstants.STONE_PICKAXE_MODULE.getPath(),
        PickaxeModule::new);

    public static final DeferredItem<PickaxeModule> IRON_PICKAXE_MODULE = MPS_ITEMS.registerItem(MPSConstants.IRON_PICKAXE_MODULE.getPath(),
        PickaxeModule::new);

    public static final DeferredItem<PickaxeModule> DIAMOND_PICKAXE_MODULE = MPS_ITEMS.registerItem(MPSConstants.DIAMOND_PICKAXE_MODULE.getPath(),
        PickaxeModule::new);

    public static final DeferredItem<PickaxeModule> NETHERITE_PICKAXE_MODULE = MPS_ITEMS.registerItem(MPSConstants.NETHERITE_PICKAXE_MODULE.getPath(),
        PickaxeModule::new);

    // Shovel
    public static final DeferredItem<ShovelModule> STONE_SHOVEL_MODULE = MPS_ITEMS.registerItem(MPSConstants.STONE_SHOVEL_MODULE.getPath(),
        ShovelModule::new);

    public static final DeferredItem<ShovelModule> IRON_SHOVEL_MODULE = MPS_ITEMS.registerItem(MPSConstants.IRON_SHOVEL_MODULE.getPath(),
        ShovelModule::new);

    public static final DeferredItem<ShovelModule> DIAMOND_SHOVEL_MODULE = MPS_ITEMS.registerItem(MPSConstants.DIAMOND_SHOVEL_MODULE.getPath(),
        ShovelModule::new);

    public static final DeferredItem<ShovelModule> NETHERITE_SHOVEL_MODULE = MPS_ITEMS.registerItem(MPSConstants.NETHERITE_SHOVEL_MODULE.getPath(),
        ShovelModule::new);

    // Farming
    public static final DeferredItem<HoeModule> STONE_ROTOTILLER_MODULE = MPS_ITEMS.registerItem(MPSConstants.ROTOTILLER_MODULE_1.getPath(), HoeModule::new);
    public static final DeferredItem<HoeModule> IRON_ROTOTILLER_MODULE = MPS_ITEMS.registerItem(MPSConstants.ROTOTILLER_MODULE_2.getPath(), HoeModule::new);
    public static final DeferredItem<HoeModule> DIAMOND_ROTOTILLER_MODULE = MPS_ITEMS.registerItem(MPSConstants.ROTOTILLER_MODULE_3.getPath(), HoeModule::new);
    public static final DeferredItem<HoeModule> NETHERITE_ROTOTILLER_MODULE = MPS_ITEMS.registerItem(MPSConstants.ROTOTILLER_MODULE_4.getPath(), HoeModule::new);

    public static final DeferredItem<ShearsModule> SHEARS_MODULE = MPS_ITEMS.registerItem(MPSConstants.SHEARS_MODULE.getPath(), ShearsModule::new);

    // Misc
    public static final DeferredItem<FlintAndSteelModule> FLINT_AND_STEEL_MODULE = MPS_ITEMS.registerItem(MPSConstants.FLINT_AND_STEEL_MODULE.getPath(),
        FlintAndSteelModule::new);
    public static final DeferredItem<LeafBlowerModule> LEAF_BLOWER_MODULE = MPS_ITEMS.registerItem(MPSConstants.LEAF_BLOWER_MODULE.getPath(),
        LeafBlowerModule::new);
    public static final DeferredItem<LuxCapacitorModule> LUX_CAPACITOR_MODULE = MPS_ITEMS.registerItem(MPSConstants.LUX_CAPACITOR_MODULE.getPath(),
        LuxCapacitorModule::new);

    // Vision ------------------------------------------------------------------------------------
    public static final DeferredItem<BinocularsModule> BINOCULARS_MODULE = MPS_ITEMS.registerItem(MPSConstants.BINOCULARS_MODULE.getPath(),
        BinocularsModule::new);

    public static final DeferredItem<NightVisionModule> NIGHTVISION_MODULE = MPS_ITEMS.registerItem(MPSConstants.NIGHT_VISION_MODULE.getPath(),
        NightVisionModule::new);

    // Weapons ------------------------------------------------------------------------------------
    public static final DeferredItem<BladeLauncherModule> BLADE_LAUNCHER_MODULE = MPS_ITEMS.registerItem(MPSConstants.BLADE_LAUNCHER_MODULE.getPath(),
        BladeLauncherModule::new);

    public static final DeferredItem<LightningModule> LIGHTNING_SUMMONER_MODULE = MPS_ITEMS.registerItem(MPSConstants.LIGHTNING_MODULE.getPath(),
        LightningModule::new);

    public static final DeferredItem<MeleeAssistModule> MELEE_ASSIST_MODULE = MPS_ITEMS.registerItem(MPSConstants.MELEE_ASSIST_MODULE.getPath(),
        MeleeAssistModule::new);

    public static final DeferredItem<PlasmaCannonModule> PLASMA_CANNON_MODULE = MPS_ITEMS.registerItem(MPSConstants.PLASMA_CANNON_MODULE.getPath(),
        PlasmaCannonModule::new);

    public static final DeferredItem<RailgunModule> RAILGUN_MODULE = MPS_ITEMS.registerItem(MPSConstants.RAILGUN_MODULE.getPath(),
        RailgunModule::new);

    //    public static final DeferredItem<SonicWeaponModule> SONIC_WEAPON_MODULE = MPS_ITEMS.registerItem(MPSConstants.SONIC_WEAPON_MODULE.getPath(),
    //            SonicWeaponModule::new);

    // Creative Mode Tab --------------------------------------------------------------------------
    public static final DeferredRegister<CreativeModeTab> MPS_CREATIVE_MODE_TAB = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MPSConstants.MOD_ID);


    public static final Supplier<CreativeModeTab> MPS_TAB = MPS_CREATIVE_MODE_TAB.register("creative.mode.tab",
        ()-> CreativeModeTab.builder().icon(()->new ItemStack(POWER_ARMOR_HELMET_1.get()))
            .title(Component.translatable(MPSConstants.CREATIVE_TAB_TRANSLATION_KEY))
            .displayItems((parameters, output) -> MPS_ITEMS.getEntries().forEach(item -> output.accept(item.get())))
            .build());
//
//    public static final Supplier<CreativeModeTab> MPS_TAB = MPS_CREATIVE_MODE_TAB.register("creative.mode.tab",
//        ()-> CreativeModeTab.builder().icon(()->new ItemStack(POWER_ARMOR_HELMET_1.get()))
//            .title(Component.translatable(MPSConstants.CREATIVE_TAB_TRANSLATION_KEY))
//            .displayItems((parameters, output) -> {
////                output.accept(DEBUG_ITEM.get());
//                // Block Items ============================================================
//                output.accept(TINKER_TABLE_ITEM.get());
//                output.accept(LUX_CAPACITOR_ITEM.get());
//
//                // Power Fist =============================================================
//                output.accept(POWER_FIST_1.get());
//                output.accept(POWER_FIST_2.get());
//                output.accept(POWER_FIST_3.get());
//                output.accept(POWER_FIST_4.get());
//
//                // Armor ==================================================================
//                output.accept(POWER_ARMOR_HELMET_1.get());
//                output.accept(POWER_ARMOR_CHESTPLATE_1.get());
//                output.accept(POWER_ARMOR_LEGGINGS_1.get());
//                output.accept(POWER_ARMOR_BOOTS_1.get());
//
//                output.accept(POWER_ARMOR_HELMET_2.get());
//                output.accept(POWER_ARMOR_CHESTPLATE_2.get());
//                output.accept(POWER_ARMOR_LEGGINGS_2.get());
//                output.accept(POWER_ARMOR_BOOTS_2.get());
//
//                output.accept(POWER_ARMOR_HELMET_3.get());
//                output.accept(POWER_ARMOR_CHESTPLATE_3.get());
//                output.accept(POWER_ARMOR_LEGGINGS_3.get());
//                output.accept(POWER_ARMOR_HELMET_4.get());
//
//                output.accept(POWER_ARMOR_CHESTPLATE_4.get());
//                output.accept(POWER_ARMOR_LEGGINGS_4.get());
//                output.accept(POWER_ARMOR_BOOTS_3.get());
//                output.accept(POWER_ARMOR_BOOTS_4.get());
//
//                // Modules ================================================================
//                // Armor ----------------------------------------------
//                output.accept(IRON_PLATING_MODULE.get());
//                output.accept(DIAMOND_PLATING_MODULE.get());
//                output.accept(NETHERITE_PLATING_MODULE.get());
//                output.accept(ENERGY_SHIELD_MODULE.get());
//
//                //Cosmetic --------------------------------------------
//                output.accept(TRANSPARENT_ARMOR_MODULE.get());
//
//                // Debug ----------------------------------------------
////                output.accept(DEBUG_MODULE.get());
//
//                // Energy Generation ----------------------------------
//                // Energy Generation --------------------------------------------------------------------------
//                // Thermal
//                output.accept(THERMAL_GENERATOR_MODULE_1.get());
//                output.accept(THERMAL_GENERATOR_MODULE_2.get());
//                output.accept(THERMAL_GENERATOR_MODULE_3.get());
//                output.accept(THERMAL_GENERATOR_MODULE_4.get());
//
//                // Solar
//                output.accept(SOLAR_GENERATOR_MODULE_1.get());
//                output.accept(SOLAR_GENERATOR_MODULE_2.get());
//                output.accept(SOLAR_GENERATOR_MODULE_3.get());
//                output.accept(SOLAR_GENERATOR_MODULE_4.get());
//
//
//
//
//                // Environmental --------------------------------------
//                output.accept(ACTIVE_CAMOUFLAGE_MODULE.get());
//                output.accept(AUTO_FEEDER_MODULE.get());
//
//                output.accept(COOLANT_TANK_MODULE_1.get());
//                output.accept(COOLANT_TANK_MODULE_2.get());
//                output.accept(COOLANT_TANK_MODULE_3.get());
//                output.accept(COOLANT_TANK_MODULE_4.get());
//
//                output.accept(MAGNET_MODULE.get());
//                output.accept(MOB_REPULSOR_MODULE.get());
//                output.accept(PIGLIN_PACIFICATION_MODULE.get());
//                output.accept(WATER_ELECTROLYZER_MODULE.get());
//
//                // Mining Enchantment ---------------------------------
//                output.accept(AQUA_AFFINITY_MODULE.get());
//                output.accept(FORTUNE_MODULE.get());
//                output.accept(SILK_TOUCH_MODULE.get());
//
//                // Mining Enhancement ---------------------------------
//                output.accept(TUNNEL_BORE_MODULE.get());
//                output.accept(VEIN_MINER_MODULE.get());
//                output.accept(SELECTIVE_MINER_MODULE.get());
//
//                // Movement -------------------------------------------
//                output.accept(BLINK_DRIVE_MODULE.get());
//                output.accept(CLIMB_ASSIST_MODULE.get());
//                output.accept(DIMENSIONAL_RIFT_MODULE.get());
//                output.accept(FLIGHT_CONTROL_MODULE.get());
//                output.accept(GLIDER_MODULE.get());
//                output.accept(JET_BOOTS_MODULE.get());
//                output.accept(JETPACK_MODULE.get());
//                output.accept(JUMP_ASSIST_MODULE.get());
//                output.accept(PARACHUTE_MODULE.get());
//                output.accept(SHOCK_ABSORBER_MODULE.get());
//                output.accept(SPRINT_ASSIST_MODULE.get());
//                output.accept(SWIM_ASSIST_MODULE.get());
//
//
//                // Tools ----------------------------------------------
//                // Axe
//                output.accept(STONE_AXE_MODULE.get());
//                output.accept(IRON_AXE_MODULE.get());
//                output.accept(DIAMOND_AXE_MODULE.get());
//                output.accept(NETHERITE_AXE_MODULE.get());
//
//                // Shovel
//                output.accept(STONE_SHOVEL_MODULE.get());
//                output.accept(IRON_SHOVEL_MODULE.get());
//                output.accept(DIAMOND_SHOVEL_MODULE.get());
//                output.accept(NETHERITE_SHOVEL_MODULE.get());
//
//                // Farming --------------------------------------------
//                output.accept(STONE_ROTOTILLER_MODULE.get());
//                output.accept(IRON_ROTOTILLER_MODULE.get());
//                output.accept(DIAMOND_ROTOTILLER_MODULE.get());
//                output.accept(NETHERITE_ROTOTILLER_MODULE.get());
//
//                // shears
//                output.accept(SHEARS_MODULE.get());
//
//                // PickAxe --------------------------------------------
//                output.accept(STONE_PICKAXE_MODULE.get());
//                output.accept(IRON_PICKAXE_MODULE.get());
//                output.accept(DIAMOND_PICKAXE_MODULE.get());
//                output.accept(NETHERITE_PICKAXE_MODULE.get());
//
//                // Misc -----------------------------------------------
//                output.accept(FLINT_AND_STEEL_MODULE.get());
//                output.accept(LEAF_BLOWER_MODULE.get());
//                output.accept(LUX_CAPACITOR_MODULE.get());
//
//                // Vision ---------------------------------------------
//                output.accept(BINOCULARS_MODULE.get());
//                output.accept(NIGHTVISION_MODULE.get());
//
//                // Weapon ---------------------------------------------
//                output.accept(BLADE_LAUNCHER_MODULE.get());
//                output.accept(LIGHTNING_SUMMONER_MODULE.get());
//                output.accept(MELEE_ASSIST_MODULE.get());
//                output.accept(PLASMA_CANNON_MODULE.get());
//                output.accept(RAILGUN_MODULE.get());
//                //                        output.accept(SONIC_WEAPON_MODULE.get());
//            })
//            .build());
}
