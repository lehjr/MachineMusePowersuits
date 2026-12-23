/*
 * Copyright (c) 2021. MachineMuse, Lehjr
 *  All rights reserved.
 *
 * Redistribution and use in source and binary forms, with or without
 * modification, are permitted provided that the following conditions are met:
 *
 *      Redistributions of source code must retain the above copyright notice, this
 *      list of conditions and the following disclaimer.
 *
 *     Redistributions in binary form must reproduce the above copyright notice,
 *     this list of conditions and the following disclaimer in the documentation
 *     and/or other materials provided with the distribution.
 *
 *  THIS SOFTWARE IS PROVIDED BY THE COPYRIGHT HOLDERS AND CONTRIBUTORS "AS IS" AND
 *  ANY EXPRESS OR IMPLIED WARRANTIES, INCLUDING, BUT NOT LIMITED TO, THE IMPLIED
 *  WARRANTIES OF MERCHANTABILITY AND FITNESS FOR A PARTICULAR PURPOSE ARE
 *  DISCLAIMED. IN NO EVENT SHALL THE COPYRIGHT OWNER OR CONTRIBUTORS BE LIABLE FOR
 *  ANY DIRECT, INDIRECT, INCIDENTAL, SPECIAL, EXEMPLARY, OR CONSEQUENTIAL DAMAGES
 *  (INCLUDING, BUT NOT LIMITED TO, PROCUREMENT OF SUBSTITUTE GOODS OR SERVICES;
 *  LOSS OF USE, DATA, OR PROFITS; OR BUSINESS INTERRUPTION) HOWEVER CAUSED AND
 *  ON ANY THEORY OF LIABILITY, WHETHER IN CONTRACT, STRICT LIABILITY, OR TORT
 *  (INCLUDING NEGLIGENCE OR OTHERWISE) ARISING IN ANY WAY OUT OF THE USE OF THIS
 *  SOFTWARE, EVEN IF ADVISED OF THE POSSIBILITY OF SUCH DAMAGE.
 */

package lehjr.powersuits.common.constants;

import net.minecraft.resources.ResourceLocation;

public class MPSRegistryNames {
    // Entities -------------------------------------------------------------------------------------------------------
    public static final ResourceLocation SPINNING_BLADE = getRegName("spinning_blade");
    public static final ResourceLocation PLASMA_BALL = getRegName("plasma_ball");
    public static final ResourceLocation RAILGUN_BOLT = getRegName("railgun_bolt");

    // Blocks ---------------------------------------------------------------------------------------------------------
    public static final ResourceLocation TINKER_TABLE = getRegName("tinkertable");
    public static final ResourceLocation LUX_CAPACITOR = getRegName("luxcapacitor");

    // Armor ----------------------------------------------------------------------------------------------------------
    // Helmet
    public static final ResourceLocation POWER_ARMOR_HELMET_1 = getRegName("powerarmor_head1");
    public static final ResourceLocation POWER_ARMOR_HELMET_2 = getRegName("powerarmor_head2");
    public static final ResourceLocation POWER_ARMOR_HELMET_3 = getRegName("powerarmor_head3");
    public static final ResourceLocation POWER_ARMOR_HELMET_4 = getRegName("powerarmor_head4");

    // ChestPlate
    public static final ResourceLocation POWER_ARMOR_CHESTPLATE_1 = getRegName("powerarmor_torso1");
    public static final ResourceLocation POWER_ARMOR_CHESTPLATE_2 = getRegName("powerarmor_torso2");
    public static final ResourceLocation POWER_ARMOR_CHESTPLATE_3 = getRegName("powerarmor_torso3");
    public static final ResourceLocation POWER_ARMOR_CHESTPLATE_4 = getRegName("powerarmor_torso4");

    // Leggings
    public static final ResourceLocation POWER_ARMOR_LEGGINGS_1 = getRegName("powerarmor_legs1");
    public static final ResourceLocation POWER_ARMOR_LEGGINGS_2 = getRegName("powerarmor_legs2");
    public static final ResourceLocation POWER_ARMOR_LEGGINGS_3 = getRegName("powerarmor_legs3");
    public static final ResourceLocation POWER_ARMOR_LEGGINGS_4 = getRegName("powerarmor_legs4");

    // Boots
    public static final ResourceLocation POWER_ARMOR_BOOTS_1 = getRegName("powerarmor_feet1");
    public static final ResourceLocation POWER_ARMOR_BOOTS_2 = getRegName("powerarmor_feet2");
    public static final ResourceLocation POWER_ARMOR_BOOTS_3 = getRegName("powerarmor_feet3");
    public static final ResourceLocation POWER_ARMOR_BOOTS_4 = getRegName("powerarmor_feet4");

    // HandHeld -------------------------------------------------------------------------------------------------------
    public static final ResourceLocation POWER_FIST_1 = getRegName("powerfist1");
    public static final ResourceLocation POWER_FIST_2 = getRegName("powerfist2");
    public static final ResourceLocation POWER_FIST_3 = getRegName("powerfist3");
    public static final ResourceLocation POWER_FIST_4 = getRegName("powerfist4");

    // Modules --------------------------------------------------------------------------------------------------------
    // Armor
    public static final ResourceLocation IRON_PLATING_MODULE = getRegName("plating_iron");
    public static final ResourceLocation DIAMOND_PLATING_MODULE = getRegName("plating_diamond");
    public static final ResourceLocation NETHERITE_PLATING_MODULE = getRegName("plating_netherite");
    public static final ResourceLocation ENERGY_SHIELD_MODULE = getRegName("energy_shield");

    // Cosmetic
    public static final ResourceLocation TRANSPARENT_ARMOR_MODULE = getRegName("transparent_armor");

    // Energy Generation ----------------------------------------------------------------------------------------------
    // Combustion
    public static final ResourceLocation COMBUSTION_GENERATOR_MODULE = getRegName("generator_combustion");

    // Thermal
    public static final ResourceLocation THERMAL_GENERATOR_MODULE_1 = getRegName("generator_thermal1");
    public static final ResourceLocation THERMAL_GENERATOR_MODULE_2 = getRegName("generator_thermal2");
    public static final ResourceLocation THERMAL_GENERATOR_MODULE_3 = getRegName("generator_thermal3");
    public static final ResourceLocation THERMAL_GENERATOR_MODULE_4 = getRegName("generator_thermal4");

    // Solar
    public static final ResourceLocation SOLAR_GENERATOR_MODULE_1 = getRegName("generator_solar1");
    public static final ResourceLocation SOLAR_GENERATOR_MODULE_2 = getRegName("generator_solar2");
    public static final ResourceLocation SOLAR_GENERATOR_MODULE_3 = getRegName("generator_solar3");
    public static final ResourceLocation SOLAR_GENERATOR_MODULE_4 = getRegName("generator_solar4");

    // Kinetic
    public static final ResourceLocation KINETIC_GENERATOR_MODULE_1 = getRegName("generator_kinetic1");
    public static final ResourceLocation KINETIC_GENERATOR_MODULE_2 = getRegName("generator_kinetic2");
    public static final ResourceLocation KINETIC_GENERATOR_MODULE_3 = getRegName("generator_kinetic3");
    public static final ResourceLocation KINETIC_GENERATOR_MODULE_4 = getRegName("generator_kinetic4");

    public static final ResourceLocation FISSION_REACTOR_MODULE_1 = getRegName("fission_reactor1");
    public static final ResourceLocation FISSION_REACTOR_MODULE_2 = getRegName("fission_reactor2");
    public static final ResourceLocation FUSION_REACTOR_MODULE_3 = getRegName("fusion_reactor3");
    public static final ResourceLocation FUSION_REACTOR_MODULE_4 = getRegName("fusion_reactor4");;

    // Environmental ------------------------------------------------------------------------------
    public static final ResourceLocation ACTIVE_CAMOUFLAGE_MODULE = getRegName("invisibility");
    public static final ResourceLocation AUTO_FEEDER_MODULE = getRegName("auto_feeder");
    public static final ResourceLocation COOLANT_TANK_MODULE_1 = getRegName("coolant_tank1");
    public static final ResourceLocation COOLANT_TANK_MODULE_2 = getRegName("coolant_tank2");
    public static final ResourceLocation COOLANT_TANK_MODULE_3 = getRegName("coolant_tank3");
    public static final ResourceLocation COOLANT_TANK_MODULE_4 = getRegName("coolant_tank4");
    public static final ResourceLocation MAGNET_MODULE = getRegName("magnet");
    public static final ResourceLocation PIGLIN_PACIFICATION_MODULE = getRegName("piglin_pacification_module");
    public static final ResourceLocation MOB_REPULSOR_MODULE = getRegName("mob_repulsor");
    public static final ResourceLocation WATER_ELECTROLYZER_MODULE = getRegName("water_electrolyzer");

    // Special ------------------------------------------------------------------------------------
    public static final ResourceLocation CLOCK_MODULE = getRegName("clock"); // using vanilla item as module (this is for capability name)
    public static final ResourceLocation COMPASS_MODULE = getRegName("compass"); // using vanilla item as module (this is for capability name)

    public static final ResourceLocation RECOVERY_COMPASS = getRegName("recovery_compass");

    // Mining Enhancements ------------------------------------------------------------------------
    public static final ResourceLocation VEIN_MINER_MODULE = getRegName("vein_miner");
    public static final ResourceLocation TUNNEL_BORE_MODULE = getRegName("tunnel_bore");
    public static final ResourceLocation SELECTIVE_MINER_MODULE = getRegName("selective_miner");

    // Mining Enchantments ------------------------------------------------------------------------
    public static final ResourceLocation AQUA_AFFINITY_MODULE = getRegName("aqua_affinity");
    public static final ResourceLocation SILK_TOUCH_MODULE = getRegName("silk_touch");
    public static final ResourceLocation FORTUNE_MODULE = getRegName("fortune");

    // Movement -----------------------------------------------------------------------------------
    public static final ResourceLocation BLINK_DRIVE_MODULE = getRegName("blink_drive");
    public static final ResourceLocation CLIMB_ASSIST_MODULE = getRegName("climb_assist");
    public static final ResourceLocation DIMENSIONAL_RIFT_MODULE = getRegName("dim_rift_gen");
    public static final ResourceLocation FLIGHT_CONTROL_MODULE = getRegName("flight_control");
    public static final ResourceLocation GLIDER_MODULE = getRegName("glider");
    public static final ResourceLocation JETBOOTS_MODULE = getRegName("jet_boots");
    public static final ResourceLocation JETPACK_MODULE = getRegName("jetpack");
    public static final ResourceLocation JUMP_ASSIST_MODULE = getRegName("jump_assist");
    public static final ResourceLocation PARACHUTE_MODULE = getRegName("parachute");
    public static final ResourceLocation SHOCK_ABSORBER_MODULE = getRegName("shock_absorber");
    public static final ResourceLocation SPRINT_ASSIST_MODULE = getRegName("sprint_assist");
    public static final ResourceLocation SWIM_BOOST_MODULE = getRegName("swim_assist");

    // Special ------------------------------------------------------------------------------------
    public static final ResourceLocation AE2_METEOR_COMPASS = ResourceLocation.fromNamespaceAndPath("ae2", "meteorite_compass");

    // Tools --------------------------------------------------------------------------------------
    // Axe
    public static final ResourceLocation STONE_AXE_MODULE = getRegName("axe1");
    public static final ResourceLocation IRON_AXE_MODULE = getRegName("axe2");
    public static final ResourceLocation DIAMOND_AXE_MODULE = getRegName("axe3");
    public static final ResourceLocation NETHERITE_AXE_MODULE = getRegName("axe4");
    // Pickaxe
    public static final ResourceLocation STONE_PICKAXE_MODULE = getRegName("pickaxe1");
    public static final ResourceLocation IRON_PICKAXE_MODULE = getRegName("pickaxe2");
    public static final ResourceLocation DIAMOND_PICKAXE_MODULE = getRegName("pickaxe3");
    public static final ResourceLocation NETHERITE_PICKAXE_MODULE = getRegName("pickaxe4");
    // Shovel
    public static final ResourceLocation STONE_SHOVEL_MODULE = getRegName("shovel1");
    public static final ResourceLocation IRON_SHOVEL_MODULE = getRegName("shovel2");
    public static final ResourceLocation DIAMOND_SHOVEL_MODULE = getRegName("shovel3");
    public static final ResourceLocation NETHERITE_SHOVEL_MODULE = getRegName("shovel4");
    // Rototiller
    public static final ResourceLocation ROTOTILLER_MODULE_1 = getRegName("rototiller1");
    public static final ResourceLocation ROTOTILLER_MODULE_2 = getRegName("rototiller2");
    public static final ResourceLocation ROTOTILLER_MODULE_3 = getRegName("rototiller3");
    public static final ResourceLocation ROTOTILLER_MODULE_4 = getRegName("rototiller4");

    public static final ResourceLocation SHEARS_MODULE = getRegName("shears");
    public static final ResourceLocation PORTABLE_WORKBENCH_MODULE = getRegName("portable_tinkertable");
    public static final ResourceLocation FLINT_AND_STEEL_MODULE = getRegName("flint_and_steel");
    public static final ResourceLocation LEAF_BLOWER_MODULE = getRegName("leaf_blower"); //FIXME: fix or forget
    public static final ResourceLocation LUX_CAPACITOR_MODULE = getRegName("luxcapacitor_module");

    // Vision -------------------------------------------------------------------------------------
    public static final ResourceLocation BINOCULARS_MODULE = getRegName("binoculars");
    public static final ResourceLocation NIGHT_VISION_MODULE = getRegName("night_vision");

    // Weapons ------------------------------------------------------------------------------------
    public static final ResourceLocation BLADE_LAUNCHER_MODULE = getRegName("blade_launcher");
    public static final ResourceLocation LIGHTNING_MODULE = getRegName("lightning_summoner");
    public static final ResourceLocation MELEE_ASSIST_MODULE = getRegName("melee_assist");
    public static final ResourceLocation PLASMA_CANNON_MODULE = getRegName("plasma_cannon");
    public static final ResourceLocation RAILGUN_MODULE = getRegName("railgun");
    public static final ResourceLocation SONIC_WEAPON_MODULE = getRegName("sonic_weapon");

    /**
     * AbstractContainerMenu ----------------------------------------------------------------------------------
     */
    public static final String MPS_CRAFTING_CONTAINER_TYPE = "mps_crafting_container";
    public static final String TINKERTABLE_CONTAINER_TYPE = "tinkertable_container_type";

    public static final String INSTALL_SALVAGE_CRAFT_CONTAINER_TYPE = "install_salvage_craft_container_type";
    public static final String INSTALL_SALVAGE_CONTAINER_TYPE = "install_salvage_container_type";
    public static final String MODULE_TWEAK_CONTAINER_TYPE = "module_tweak_container_type";

    public static ResourceLocation getRegName(String regNameString) {
        return ResourceLocation.fromNamespaceAndPath(MPSConstants.MOD_ID, regNameString);
    }
}
