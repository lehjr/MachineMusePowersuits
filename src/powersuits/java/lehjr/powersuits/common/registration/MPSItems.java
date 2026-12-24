package lehjr.powersuits.common.registration;

import lehjr.powersuits.common.constants.MPSConstants;
import lehjr.powersuits.common.constants.MPSRegistryNames;
import lehjr.powersuits.common.item.block.TinkerTableItem;
import lehjr.powersuits.common.item.electric.armor.AbstractElectricArmor;
import lehjr.powersuits.common.item.electric.tool.PowerFist;
import lehjr.powersuits.common.item.module.armor.ArmorPlatingModule;
import lehjr.powersuits.common.item.module.armor.EnergyShieldModule;
import lehjr.powersuits.common.item.module.cosmetic.TransparentArmorModule;
import lehjr.powersuits.common.item.module.energygeneration.CoalGeneratorModule;
import lehjr.powersuits.common.item.module.energygeneration.KineticGeneratorModule;
import lehjr.powersuits.common.item.module.energygeneration.SolarGeneratorModule;
import lehjr.powersuits.common.item.module.energygeneration.ThermalGeneratorModule;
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
import lehjr.powersuits.common.item.module.tool.blockbreaking.RototllerModule;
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
import lehjr.powersuits.common.item.module.weapon.SonicWeaponModule;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class MPSItems {
    public static final DeferredRegister.Items MPS_ITEMS = DeferredRegister.createItems(MPSConstants.MOD_ID);

    // Block Items ====================================================================================================
    // use directly as a module
    public static final DeferredHolder<Item, BlockItem> TINKER_TABLE_ITEM = MPS_ITEMS.register(MPSRegistryNames.TINKER_TABLE.getPath(),
        () -> new TinkerTableItem(MPSBlocks.TINKER_TABLE_BLOCK.get()));

    public static final DeferredHolder<Item, BlockItem> LUX_CAPACITOR_ITEM = MPS_ITEMS.register(MPSRegistryNames.LUX_CAPACITOR.getPath(),
        () -> new BlockItem(MPSBlocks.LUX_CAPACITOR_BLOCK.get(), new Item.Properties()
            .stacksTo(64)
            .setNoRepair()));

    // Debug Item =====================================================================================================
//    public static final DeferredHolder<Item, MPSDebugItem> DEBUG_ITEM = MPS_ITEMS.register("debugitem", MPSDebugItem::new);

    // Tools ==========================================================================================================
    public static final DeferredHolder<Item, PowerFist> POWER_FIST_1 = MPS_ITEMS.register(MPSRegistryNames.POWER_FIST_1.getPath(),
        PowerFist::new);

    public static final DeferredHolder<Item, PowerFist> POWER_FIST_2 = MPS_ITEMS.register(MPSRegistryNames.POWER_FIST_2.getPath(),
        PowerFist::new);

    public static final DeferredHolder<Item, PowerFist> POWER_FIST_3 = MPS_ITEMS.register(MPSRegistryNames.POWER_FIST_3.getPath(),
        PowerFist::new);

    public static final DeferredHolder<Item, PowerFist> POWER_FIST_4 = MPS_ITEMS.register(MPSRegistryNames.POWER_FIST_4.getPath(),
        PowerFist::new);

    // Armor ==========================================================================================================
    // Prototype Modular Armor
    public static final DeferredHolder<Item, AbstractElectricArmor> POWER_ARMOR_HELMET_1 = MPS_ITEMS.register(MPSRegistryNames.POWER_ARMOR_HELMET_1.getPath(),
        () -> new AbstractElectricArmor(ArmorItem.Type.HELMET));
    public static final DeferredHolder<Item, AbstractElectricArmor> POWER_ARMOR_CHESTPLATE_1 = MPS_ITEMS.register(MPSRegistryNames.POWER_ARMOR_CHESTPLATE_1.getPath(),
        () -> new AbstractElectricArmor(ArmorItem.Type.CHESTPLATE));
    public static final DeferredHolder<Item, AbstractElectricArmor> POWER_ARMOR_LEGGINGS_1 = MPS_ITEMS.register(MPSRegistryNames.POWER_ARMOR_LEGGINGS_1.getPath(),
        () -> new AbstractElectricArmor(ArmorItem.Type.LEGGINGS));
    public static final DeferredHolder<Item, AbstractElectricArmor> POWER_ARMOR_BOOTS_1 = MPS_ITEMS.register(MPSRegistryNames.POWER_ARMOR_BOOTS_1.getPath(),
        () -> new AbstractElectricArmor(ArmorItem.Type.BOOTS));

    // Prototype Power Armor Mk2
    public static final DeferredHolder<Item, AbstractElectricArmor> POWER_ARMOR_HELMET_2 = MPS_ITEMS.register(MPSRegistryNames.POWER_ARMOR_HELMET_2.getPath(),
        () -> new AbstractElectricArmor(ArmorItem.Type.HELMET));
    public static final DeferredHolder<Item, AbstractElectricArmor> POWER_ARMOR_CHESTPLATE_2 = MPS_ITEMS.register(MPSRegistryNames.POWER_ARMOR_CHESTPLATE_2.getPath(),
        () -> new AbstractElectricArmor(ArmorItem.Type.CHESTPLATE));
    public static final DeferredHolder<Item, AbstractElectricArmor> POWER_ARMOR_LEGGINGS_2 = MPS_ITEMS.register(MPSRegistryNames.POWER_ARMOR_LEGGINGS_2.getPath(),
        () -> new AbstractElectricArmor(ArmorItem.Type.LEGGINGS));
    public static final DeferredHolder<Item, AbstractElectricArmor> POWER_ARMOR_BOOTS_2 = MPS_ITEMS.register(MPSRegistryNames.POWER_ARMOR_BOOTS_2.getPath(),
        () -> new AbstractElectricArmor(ArmorItem.Type.BOOTS));

    // Power Armor
    public static final DeferredHolder<Item, AbstractElectricArmor> POWER_ARMOR_HELMET_3 = MPS_ITEMS.register(MPSRegistryNames.POWER_ARMOR_HELMET_3.getPath(),
        () -> new AbstractElectricArmor(ArmorItem.Type.HELMET));
    public static final DeferredHolder<Item, AbstractElectricArmor> POWER_ARMOR_CHESTPLATE_3 = MPS_ITEMS.register(MPSRegistryNames.POWER_ARMOR_CHESTPLATE_3.getPath(),
        () -> new AbstractElectricArmor(ArmorItem.Type.CHESTPLATE));
    public static final DeferredHolder<Item, AbstractElectricArmor> POWER_ARMOR_LEGGINGS_3 = MPS_ITEMS.register(MPSRegistryNames.POWER_ARMOR_LEGGINGS_3.getPath(),
        () -> new AbstractElectricArmor(ArmorItem.Type.LEGGINGS));
    public static final DeferredHolder<Item, AbstractElectricArmor> POWER_ARMOR_BOOTS_3 = MPS_ITEMS.register(MPSRegistryNames.POWER_ARMOR_BOOTS_3.getPath(),
        () -> new AbstractElectricArmor(ArmorItem.Type.BOOTS));

    // Power Armor MK2
    public static final DeferredHolder<Item, AbstractElectricArmor> POWER_ARMOR_HELMET_4 = MPS_ITEMS.register(MPSRegistryNames.POWER_ARMOR_HELMET_4.getPath(),
        () -> new AbstractElectricArmor(ArmorItem.Type.HELMET));
    public static final DeferredHolder<Item, AbstractElectricArmor> POWER_ARMOR_CHESTPLATE_4 = MPS_ITEMS.register(MPSRegistryNames.POWER_ARMOR_CHESTPLATE_4.getPath(),
        () -> new AbstractElectricArmor(ArmorItem.Type.CHESTPLATE));
    public static final DeferredHolder<Item, AbstractElectricArmor> POWER_ARMOR_LEGGINGS_4 = MPS_ITEMS.register(MPSRegistryNames.POWER_ARMOR_LEGGINGS_4.getPath(),
        () -> new AbstractElectricArmor(ArmorItem.Type.LEGGINGS));
    public static final DeferredHolder<Item, AbstractElectricArmor> POWER_ARMOR_BOOTS_4 = MPS_ITEMS.register(MPSRegistryNames.POWER_ARMOR_BOOTS_4.getPath(),
        () -> new AbstractElectricArmor(ArmorItem.Type.BOOTS));

    // Modules ========================================================================================================
    // Armor --------------------------------------------------------------------------------------
    public static final DeferredHolder<Item, ArmorPlatingModule> IRON_PLATING_MODULE = MPS_ITEMS.register(MPSRegistryNames.IRON_PLATING_MODULE.getPath(),
        ArmorPlatingModule::new);
    public static final DeferredHolder<Item, ArmorPlatingModule> DIAMOND_PLATING_MODULE = MPS_ITEMS.register(MPSRegistryNames.DIAMOND_PLATING_MODULE.getPath(),
        ArmorPlatingModule::new);
    public static final DeferredHolder<Item, ArmorPlatingModule> NETHERITE_PLATING_MODULE = MPS_ITEMS.register(MPSRegistryNames.NETHERITE_PLATING_MODULE.getPath(),
        ArmorPlatingModule::new);
    public static final DeferredHolder<Item, EnergyShieldModule> ENERGY_SHIELD_MODULE = MPS_ITEMS.register(MPSRegistryNames.ENERGY_SHIELD_MODULE.getPath(),
        EnergyShieldModule::new);

    // Cosmetic -----------------------------------------------------------------------------------
    public static final DeferredHolder<Item, TransparentArmorModule> TRANSPARENT_ARMOR_MODULE = MPS_ITEMS.register(MPSRegistryNames.TRANSPARENT_ARMOR_MODULE.getPath(),
        TransparentArmorModule::new);

    // Debug --------------------------------------------------------------------------------------
//    public static final DeferredHolder<Item, DebugModule> DEBUG_MODULE = MPS_ITEMS.register("debugmodule", DebugModule::new);
//

    // Energy Generation --------------------------------------------------------------------------
    public static DeferredHolder<Item, CoalGeneratorModule> COMBUSTION_GENERATOR_MODULE = MPS_ITEMS.register(MPSRegistryNames.COMBUSTION_GENERATOR_MODULE.getPath(), CoalGeneratorModule::new);


    // Heat Generators
    public static DeferredHolder<Item, ThermalGeneratorModule> THERMAL_GENERATOR_MODULE_1 = MPS_ITEMS.register(MPSRegistryNames.THERMAL_GENERATOR_MODULE_1.getPath(), ThermalGeneratorModule::new);
    public static DeferredHolder<Item, ThermalGeneratorModule> THERMAL_GENERATOR_MODULE_2 = MPS_ITEMS.register(MPSRegistryNames.THERMAL_GENERATOR_MODULE_2.getPath(), ThermalGeneratorModule::new);
    public static DeferredHolder<Item, ThermalGeneratorModule> THERMAL_GENERATOR_MODULE_3 = MPS_ITEMS.register(MPSRegistryNames.THERMAL_GENERATOR_MODULE_3.getPath(), ThermalGeneratorModule::new);
    public static DeferredHolder<Item, ThermalGeneratorModule> THERMAL_GENERATOR_MODULE_4 = MPS_ITEMS.register(MPSRegistryNames.THERMAL_GENERATOR_MODULE_4.getPath(), ThermalGeneratorModule::new);



    // Solar
    public static DeferredHolder<Item, SolarGeneratorModule> SOLAR_GENERATOR_MODULE_1 = MPS_ITEMS.register(MPSRegistryNames.SOLAR_GENERATOR_MODULE_1.getPath(), SolarGeneratorModule::new);
    public static DeferredHolder<Item, SolarGeneratorModule> SOLAR_GENERATOR_MODULE_2 = MPS_ITEMS.register(MPSRegistryNames.SOLAR_GENERATOR_MODULE_2.getPath(), SolarGeneratorModule::new);
    public static DeferredHolder<Item, SolarGeneratorModule> SOLAR_GENERATOR_MODULE_3 = MPS_ITEMS.register(MPSRegistryNames.SOLAR_GENERATOR_MODULE_3.getPath(), SolarGeneratorModule::new);
    public static DeferredHolder<Item, SolarGeneratorModule> SOLAR_GENERATOR_MODULE_4 = MPS_ITEMS.register(MPSRegistryNames.SOLAR_GENERATOR_MODULE_4.getPath(), SolarGeneratorModule::new);

    // Kinetic
    public static DeferredHolder<Item, KineticGeneratorModule> KINETIC_GENERATOR_MODULE = MPS_ITEMS.register(MPSRegistryNames.KINETIC_GENERATOR_MODULE_1.getPath(), KineticGeneratorModule::new);

    // TODO
    // Trying to come up with ideas that make sense and fit, not just with this mod, but other mods


    // Environmental ------------------------------------------------------------------------------
    public static DeferredHolder<Item, ActiveCamouflageModule> ACTIVE_CAMOUFLAGE_MODULE = MPS_ITEMS.register(MPSRegistryNames.ACTIVE_CAMOUFLAGE_MODULE.getPath(), ActiveCamouflageModule::new);
    public static DeferredHolder<Item, AutoFeederModule> AUTO_FEEDER_MODULE = MPS_ITEMS.register(MPSRegistryNames.AUTO_FEEDER_MODULE.getPath(), AutoFeederModule::new);

    public static DeferredHolder<Item, CoolantTankModule> COOLANT_TANK_MODULE_1 = MPS_ITEMS.register(MPSRegistryNames.COOLANT_TANK_MODULE_1.getPath(), CoolantTankModule::new);
    public static DeferredHolder<Item, CoolantTankModule> COOLANT_TANK_MODULE_2 = MPS_ITEMS.register(MPSRegistryNames.COOLANT_TANK_MODULE_2.getPath(), CoolantTankModule::new);
    public static DeferredHolder<Item, CoolantTankModule> COOLANT_TANK_MODULE_3 = MPS_ITEMS.register(MPSRegistryNames.COOLANT_TANK_MODULE_3.getPath(), CoolantTankModule::new);
    public static DeferredHolder<Item, CoolantTankModule> COOLANT_TANK_MODULE_4 = MPS_ITEMS.register(MPSRegistryNames.COOLANT_TANK_MODULE_4.getPath(), CoolantTankModule::new);

    public static DeferredHolder<Item, MagnetModule> MAGNET_MODULE = MPS_ITEMS.register(MPSRegistryNames.MAGNET_MODULE.getPath(), MagnetModule::new);
    public static DeferredHolder<Item, MobRepulsorModule> MOB_REPULSOR_MODULE = MPS_ITEMS.register(MPSRegistryNames.MOB_REPULSOR_MODULE.getPath(), MobRepulsorModule::new);
    public static DeferredHolder<Item, PiglinPacificationModule> PIGLIN_PACIFICATION_MODULE = MPS_ITEMS.register(MPSRegistryNames.PIGLIN_PACIFICATION_MODULE.getPath(), PiglinPacificationModule::new);
    public static DeferredHolder<Item, WaterElectrolyzerModule> WATER_ELECTROLYZER_MODULE = MPS_ITEMS.register(MPSRegistryNames.WATER_ELECTROLYZER_MODULE.getPath(), WaterElectrolyzerModule::new);

    // Mining Enchantments ------------------------------------------------------------------------
    public static DeferredHolder<Item, AquaAffinityModule> AQUA_AFFINITY_MODULE = MPS_ITEMS.register(MPSRegistryNames.AQUA_AFFINITY_MODULE.getPath(), AquaAffinityModule::new);
    public static DeferredHolder<Item, FortuneModule> FORTUNE_MODULE = MPS_ITEMS.register(MPSRegistryNames.FORTUNE_MODULE.getPath(), FortuneModule::new);
    public static DeferredHolder<Item, SilkTouchModule> SILK_TOUCH_MODULE = MPS_ITEMS.register(MPSRegistryNames.SILK_TOUCH_MODULE.getPath(), SilkTouchModule::new);

    // Mining Enhancements ------------------------------------------------------------------------
    public static DeferredHolder<Item, TunnelBoreModule> TUNNEL_BORE_MODULE = MPS_ITEMS.register(MPSRegistryNames.TUNNEL_BORE_MODULE.getPath(), TunnelBoreModule::new);
    public static DeferredHolder<Item, VeinMinerModule> VEIN_MINER_MODULE = MPS_ITEMS.register(MPSRegistryNames.VEIN_MINER_MODULE.getPath(), VeinMinerModule::new);
    public static DeferredHolder<Item, SelectiveMiner> SELECTIVE_MINER_MODULE = MPS_ITEMS.register(MPSRegistryNames.SELECTIVE_MINER_MODULE.getPath(), SelectiveMiner::new);

    // Movement -----------------------------------------------------------------------------------
    public static DeferredHolder<Item, BlinkDriveModule> BLINK_DRIVE_MODULE = MPS_ITEMS.register(MPSRegistryNames.BLINK_DRIVE_MODULE.getPath(), BlinkDriveModule::new);
    public static DeferredHolder<Item, ClimbAssistModule> CLIMB_ASSIST_MODULE = MPS_ITEMS.register(MPSRegistryNames.CLIMB_ASSIST_MODULE.getPath(), ClimbAssistModule::new);
    public static DeferredHolder<Item, DimensionalRiftModule> DIMENSIONAL_RIFT_MODULE = MPS_ITEMS.register(MPSRegistryNames.DIMENSIONAL_RIFT_MODULE.getPath(), DimensionalRiftModule::new);
    public static DeferredHolder<Item, FlightControlModule> FLIGHT_CONTROL_MODULE = MPS_ITEMS.register(MPSRegistryNames.FLIGHT_CONTROL_MODULE.getPath(), FlightControlModule::new);
    public static DeferredHolder<Item, GliderModule> GLIDER_MODULE = MPS_ITEMS.register(MPSRegistryNames.GLIDER_MODULE.getPath(), GliderModule::new);
    public static DeferredHolder<Item, JetBootsModule> JET_BOOTS_MODULE = MPS_ITEMS.register(MPSRegistryNames.JETBOOTS_MODULE.getPath(), JetBootsModule::new);
    public static DeferredHolder<Item, JetPackModule> JETPACK_MODULE = MPS_ITEMS.register(MPSRegistryNames.JETPACK_MODULE.getPath(), JetPackModule::new);
    public static DeferredHolder<Item, JumpAssistModule> JUMP_ASSIST_MODULE = MPS_ITEMS.register(MPSRegistryNames.JUMP_ASSIST_MODULE.getPath(), JumpAssistModule::new);
    public static DeferredHolder<Item, ParachuteModule> PARACHUTE_MODULE = MPS_ITEMS.register(MPSRegistryNames.PARACHUTE_MODULE.getPath(), ParachuteModule::new);
    public static DeferredHolder<Item, ShockAbsorberModule> SHOCK_ABSORBER_MODULE = MPS_ITEMS.register(MPSRegistryNames.SHOCK_ABSORBER_MODULE.getPath(), ShockAbsorberModule::new);
    public static DeferredHolder<Item, SprintAssistModule> SPRINT_ASSIST_MODULE = MPS_ITEMS.register(MPSRegistryNames.SPRINT_ASSIST_MODULE.getPath(), SprintAssistModule::new);
    public static DeferredHolder<Item, SwimAssistModule> SWIM_ASSIST_MODULE = MPS_ITEMS.register(MPSRegistryNames.SWIM_BOOST_MODULE.getPath(), SwimAssistModule::new);

    // Tools --------------------------------------------------------------------------------------
    // Axe
    public static final DeferredHolder<Item, AxeModule> STONE_AXE_MODULE = MPS_ITEMS.register(MPSRegistryNames.STONE_AXE_MODULE.getPath(),
        AxeModule::new);

    public static final DeferredHolder<Item, AxeModule> IRON_AXE_MODULE = MPS_ITEMS.register(MPSRegistryNames.IRON_AXE_MODULE.getPath(),
        AxeModule::new);

    public static final DeferredHolder<Item, AxeModule> DIAMOND_AXE_MODULE = MPS_ITEMS.register(MPSRegistryNames.DIAMOND_AXE_MODULE.getPath(),
        AxeModule::new);

    public static final DeferredHolder<Item, AxeModule> NETHERITE_AXE_MODULE = MPS_ITEMS.register(MPSRegistryNames.NETHERITE_AXE_MODULE.getPath(),
        AxeModule::new);

    // Pickaxe
    public static final DeferredHolder<Item, PickaxeModule> STONE_PICKAXE_MODULE = MPS_ITEMS.register(MPSRegistryNames.STONE_PICKAXE_MODULE.getPath(),
        PickaxeModule::new);

    public static final DeferredHolder<Item, PickaxeModule> IRON_PICKAXE_MODULE = MPS_ITEMS.register(MPSRegistryNames.IRON_PICKAXE_MODULE.getPath(),
        PickaxeModule::new);

    public static final DeferredHolder<Item, PickaxeModule> DIAMOND_PICKAXE_MODULE = MPS_ITEMS.register(MPSRegistryNames.DIAMOND_PICKAXE_MODULE.getPath(),
        PickaxeModule::new);

    public static final DeferredHolder<Item, PickaxeModule> NETHERITE_PICKAXE_MODULE = MPS_ITEMS.register(MPSRegistryNames.NETHERITE_PICKAXE_MODULE.getPath(),
        PickaxeModule::new);

    // Shovel
    public static final DeferredHolder<Item, ShovelModule> STONE_SHOVEL_MODULE = MPS_ITEMS.register(MPSRegistryNames.STONE_SHOVEL_MODULE.getPath(),
        ShovelModule::new);

    public static final DeferredHolder<Item, ShovelModule> IRON_SHOVEL_MODULE = MPS_ITEMS.register(MPSRegistryNames.IRON_SHOVEL_MODULE.getPath(),
        ShovelModule::new);

    public static final DeferredHolder<Item, ShovelModule> DIAMOND_SHOVEL_MODULE = MPS_ITEMS.register(MPSRegistryNames.DIAMOND_SHOVEL_MODULE.getPath(),
        ShovelModule::new);

    public static final DeferredHolder<Item, ShovelModule> NETHERITE_SHOVEL_MODULE = MPS_ITEMS.register(MPSRegistryNames.NETHERITE_SHOVEL_MODULE.getPath(),
        ShovelModule::new);

    // Farming
    public static final DeferredHolder<Item, RototllerModule> STONE_ROTOTILLER_MODULE = MPS_ITEMS.register(MPSRegistryNames.ROTOTILLER_MODULE_1.getPath(), RototllerModule::new);
    public static final DeferredHolder<Item, RototllerModule> IRON_ROTOTILLER_MODULE = MPS_ITEMS.register(MPSRegistryNames.ROTOTILLER_MODULE_2.getPath(), RototllerModule::new);
    public static final DeferredHolder<Item, RototllerModule> DIAMOND_ROTOTILLER_MODULE = MPS_ITEMS.register(MPSRegistryNames.ROTOTILLER_MODULE_3.getPath(), RototllerModule::new);
    public static final DeferredHolder<Item, RototllerModule> NETHERITE_ROTOTILLER_MODULE = MPS_ITEMS.register(MPSRegistryNames.ROTOTILLER_MODULE_4.getPath(), RototllerModule::new);

    public static final DeferredHolder<Item, ShearsModule> SHEARS_MODULE = MPS_ITEMS.register(MPSRegistryNames.SHEARS_MODULE.getPath(), ShearsModule::new);

    // Misc
    public static final DeferredHolder<Item, FlintAndSteelModule> FLINT_AND_STEEL_MODULE = MPS_ITEMS.register(MPSRegistryNames.FLINT_AND_STEEL_MODULE.getPath(),
        FlintAndSteelModule::new);
    public static final DeferredHolder<Item, LeafBlowerModule> LEAF_BLOWER_MODULE = MPS_ITEMS.register(MPSRegistryNames.LEAF_BLOWER_MODULE.getPath(),
        LeafBlowerModule::new);
    public static final DeferredHolder<Item, LuxCapacitorModule> LUX_CAPACITOR_MODULE = MPS_ITEMS.register(MPSRegistryNames.LUX_CAPACITOR_MODULE.getPath(),
        LuxCapacitorModule::new);

    // Vision ------------------------------------------------------------------------------------
    public static final DeferredHolder<Item, BinocularsModule> BINOCULARS_MODULE = MPS_ITEMS.register(MPSRegistryNames.BINOCULARS_MODULE.getPath(),
        BinocularsModule::new);

    public static final DeferredHolder<Item, NightVisionModule> NIGHTVISION_MODULE = MPS_ITEMS.register(MPSRegistryNames.NIGHT_VISION_MODULE.getPath(),
        NightVisionModule::new);

    // Weapons ------------------------------------------------------------------------------------
    public static final DeferredHolder<Item, BladeLauncherModule> BLADE_LAUNCHER_MODULE = MPS_ITEMS.register(MPSRegistryNames.BLADE_LAUNCHER_MODULE.getPath(),
        BladeLauncherModule::new);

    public static final DeferredHolder<Item, LightningModule> LIGHTNING_SUMMONER_MODULE = MPS_ITEMS.register(MPSRegistryNames.LIGHTNING_MODULE.getPath(),
        LightningModule::new);

    public static final DeferredHolder<Item, MeleeAssistModule> MELEE_ASSIST_MODULE = MPS_ITEMS.register(MPSRegistryNames.MELEE_ASSIST_MODULE.getPath(),
        MeleeAssistModule::new);

    public static final DeferredHolder<Item, PlasmaCannonModule> PLASMA_CANNON_MODULE = MPS_ITEMS.register(MPSRegistryNames.PLASMA_CANNON_MODULE.getPath(),
        PlasmaCannonModule::new);

    public static final DeferredHolder<Item, RailgunModule> RAILGUN_MODULE = MPS_ITEMS.register(MPSRegistryNames.RAILGUN_MODULE.getPath(),
        RailgunModule::new);

    public static final DeferredHolder<Item, SonicWeaponModule> SONIC_WEAPON_MODULE = MPS_ITEMS.register(MPSRegistryNames.SONIC_WEAPON_MODULE.getPath(),
                SonicWeaponModule::new);

    // Creative Mode Tab --------------------------------------------------------------------------
    public static final DeferredRegister<CreativeModeTab> MPS_CREATIVE_MODE_TAB = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MPSConstants.MOD_ID);

    public static final Supplier<CreativeModeTab> MPS_TAB = MPS_CREATIVE_MODE_TAB.register("creative.mode.tab",
        ()-> CreativeModeTab.builder().icon(()->new ItemStack(POWER_ARMOR_HELMET_1.get()))
            .title(Component.translatable(MPSConstants.CREATIVE_TAB_TRANSLATION_KEY))
            .displayItems((parameters, output) -> MPS_ITEMS.getEntries().forEach(item -> output.accept(item.get())))
            .build());
}
