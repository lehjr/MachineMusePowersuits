package powersuits.client.model;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.mojang.math.Quadrant;
import lehjr.powersuits.client.render.item.LuxCapacitorSpecialRenderer;
import lehjr.powersuits.client.render.item.PowerFistSpecialRenderer;
import lehjr.powersuits.client.render.item.TinkerTableSpecialRenderer;
import lehjr.powersuits.common.constants.MPSConstants;
import lehjr.powersuits.common.registration.MPSBlocks;
import lehjr.powersuits.common.registration.MPSEntities;
import lehjr.powersuits.common.registration.MPSItems;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.ModelProvider;
import net.minecraft.client.data.models.MultiVariant;
import net.minecraft.client.data.models.blockstates.MultiVariantGenerator;
import net.minecraft.client.data.models.blockstates.PropertyDispatch;
import net.minecraft.client.data.models.model.ItemModelUtils;
import net.minecraft.client.data.models.model.ModelLocationUtils;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.client.data.models.model.TextureMapping;
import net.minecraft.client.renderer.block.dispatch.VariantMutator;
import net.minecraft.client.renderer.item.ItemModel;
import net.minecraft.client.renderer.item.SelectItemModel;
import net.minecraft.client.renderer.item.properties.select.DisplayContext;
import net.minecraft.client.resources.model.sprite.Material;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;

import java.util.List;

public class MPSModelProvider extends ModelProvider {

    public MPSModelProvider(PackOutput output) {
        super(output, MPSConstants.MOD_ID);
    }

    @Override
    protected void registerModels(BlockModelGenerators blockModels, ItemModelGenerators itemModels) {
        registerBlocks(blockModels);
        registerBlockItemModels(itemModels);
        registerModularItemModels(itemModels);
        registerModuleModels(itemModels);
    }

    // ============================================================================================
    // Blocks
    // ============================================================================================

    private void registerBlocks(BlockModelGenerators blockModels) {
        // Tinker Table Block
        Block tinkerTable = MPSBlocks.TINKER_TABLE_BLOCK.get();
        Identifier tinkerModelId = ModelLocationUtils.getModelLocation(tinkerTable);
        blockModels.modelOutput.accept(tinkerModelId, () -> {
            JsonObject json = new JsonObject();
            json.addProperty("parent", "minecraft:block/block");
            JsonObject textures = new JsonObject();
            textures.addProperty("particle", "minecraft:block/coal_block");
            json.add("textures", textures);
            return json;
        });

        // Tinker Table Block
        MultiVariant tinkerVariant = BlockModelGenerators.plainVariant(tinkerModelId);
        blockModels.blockStateOutput.accept(
            MultiVariantGenerator.dispatch(tinkerTable)
                .with(
                    PropertyDispatch.initial(BlockStateProperties.HORIZONTAL_FACING, BlockStateProperties.WATERLOGGED)
                        .select(Direction.NORTH, false, tinkerVariant.with(VariantMutator.Y_ROT.withValue(Quadrant.R0)))
                        .select(Direction.NORTH, true, tinkerVariant.with(VariantMutator.Y_ROT.withValue(Quadrant.R0)))
                        .select(Direction.EAST, false, tinkerVariant.with(VariantMutator.Y_ROT.withValue(Quadrant.R90)))
                        .select(Direction.EAST, true, tinkerVariant.with(VariantMutator.Y_ROT.withValue(Quadrant.R90)))
                        .select(Direction.SOUTH, false, tinkerVariant.with(VariantMutator.Y_ROT.withValue(Quadrant.R180)))
                        .select(Direction.SOUTH, true, tinkerVariant.with(VariantMutator.Y_ROT.withValue(Quadrant.R180)))
                        .select(Direction.WEST, false, tinkerVariant.with(VariantMutator.Y_ROT.withValue(Quadrant.R270)))
                        .select(Direction.WEST, true, tinkerVariant.with(VariantMutator.Y_ROT.withValue(Quadrant.R270)))
                )
        );

        // Lux Capacitor Block
        Block luxCap = MPSBlocks.LUX_CAPACITOR_BLOCK.get();
        Identifier luxModelId = ModelLocationUtils.getModelLocation(luxCap);
        blockModels.modelOutput.accept(luxModelId, () -> {
            JsonObject json = new JsonObject();
            json.addProperty("parent", "minecraft:block/block");
            json.addProperty("loader", "neoforge:obj");
            json.addProperty("model", MPSConstants.MOD_ID + ":models/block/luxcapacitor/luxcapacitor.obj");
            json.addProperty("flip_v", true);
            JsonObject textures = new JsonObject();
            textures.addProperty("particle", MPSConstants.MOD_ID + ":block/luxlight");
            textures.addProperty("luxlight", MPSConstants.MOD_ID + ":block/luxlight");
            textures.addProperty("luxdark", MPSConstants.MOD_ID + ":block/luxdark");
            textures.addProperty("white", "numina:block/white");
            json.add("textures", textures);
            JsonObject visibility = new JsonObject();
            visibility.addProperty("lightBaseLower", true);
            visibility.addProperty("lightBaseUpper", true);
            visibility.addProperty("lightlens", false);
            json.add("visibility", visibility);
            return json;
        });

        // Lux Capacitor Block
        MultiVariant luxVariant = BlockModelGenerators.plainVariant(luxModelId);
        blockModels.blockStateOutput.accept(
            MultiVariantGenerator.dispatch(luxCap)
                .with(
                    PropertyDispatch.initial(BlockStateProperties.FACING, BlockStateProperties.WATERLOGGED)
                        .select(Direction.NORTH, false, luxVariant.with(VariantMutator.Y_ROT.withValue(Quadrant.R180)))
                        .select(Direction.NORTH, true, luxVariant.with(VariantMutator.Y_ROT.withValue(Quadrant.R180)))
                        .select(Direction.SOUTH, false, luxVariant.with(VariantMutator.Y_ROT.withValue(Quadrant.R0)))
                        .select(Direction.SOUTH, true, luxVariant.with(VariantMutator.Y_ROT.withValue(Quadrant.R0)))
                        .select(Direction.EAST, false, luxVariant.with(VariantMutator.Y_ROT.withValue(Quadrant.R270)))
                        .select(Direction.EAST, true, luxVariant.with(VariantMutator.Y_ROT.withValue(Quadrant.R270)))
                        .select(Direction.WEST, false, luxVariant.with(VariantMutator.Y_ROT.withValue(Quadrant.R90)))
                        .select(Direction.WEST, true, luxVariant.with(VariantMutator.Y_ROT.withValue(Quadrant.R90)))
                        .select(Direction.UP, false, luxVariant.with(VariantMutator.X_ROT.withValue(Quadrant.R90)))
                        .select(Direction.UP, true, luxVariant.with(VariantMutator.X_ROT.withValue(Quadrant.R90)))
                        .select(Direction.DOWN, false, luxVariant.with(VariantMutator.X_ROT.withValue(Quadrant.R270)))
                        .select(Direction.DOWN, true, luxVariant.with(VariantMutator.X_ROT.withValue(Quadrant.R270)))
                )
        );
    }

    // ============================================================================================
    // Block Items & Entity Models
    // ============================================================================================

    private void registerBlockItemModels(ItemModelGenerators itemModels) {
        // Tinker Table Item
        Item tinkerItem = MPSItems.TINKER_TABLE_ITEM.get();
        Identifier tinkerItemModelId = ModelLocationUtils.getModelLocation(tinkerItem);
        itemModels.modelOutput.accept(tinkerItemModelId, () -> {
            JsonObject json = new JsonObject();
            json.addProperty("parent", "minecraft:block/block");
            json.addProperty("gui_light", "front");
            JsonObject display = new JsonObject();
            addTransform(display, "thirdperson_lefthand", 75, 45, 0, 0, 2.5F, 0, 0.38F);
            addTransform(display, "thirdperson_righthand", 75, 45, 0, 0, 2.5F, 0, 0.38F);
            addTransform(display, "firstperson_lefthand", 0, 225, 0, 0, 0, 0, 0.4F);
            addTransform(display, "firstperson_righthand", 0, 45, 0, 0, 0, 0, 0.4F);
            addTransform(display, "gui", 30, 225, 0, 0, 0, 0, 0.63F);
            addTransform(display, "fixed", 0, 0, 0, 0, 0, 0, 0.5F);
            addTransform(display, "ground", 0, 0, 0, 0, 3, 0, 0.25F);
            json.add("display", display);
            return json;
        });
        itemModels.itemModelOutput.accept(
            tinkerItem,
            ItemModelUtils.specialModel(tinkerItemModelId, new TinkerTableSpecialRenderer.Unbaked(true))
        );

        // Lux Capacitor Item
        Item luxItem = MPSItems.LUX_CAPACITOR_ITEM.get();
        Identifier luxItemModelId = ModelLocationUtils.getModelLocation(luxItem);
        itemModels.modelOutput.accept(luxItemModelId, () -> {
            JsonObject json = new JsonObject();
            json.addProperty("parent", MPSConstants.MOD_ID + ":block/luxcapacitor");
            JsonObject display = new JsonObject();
            addTransform(display, "thirdperson_lefthand", 0, 0, 45, 0, 2, 3, 0.5F);
            addTransform(display, "thirdperson_righthand", 0, 0, 45, 0, 2, 3, 0.5F);
            addTransform(display, "firstperson_lefthand", -25, -90, 0, 1.13F, 3.2F, 1.13F, 0.68F);
            addTransform(display, "firstperson_righthand", 0, -90, 25, 1.13F, 3.2F, 1.13F, 0.68F);
            addTransform(display, "gui", -45, 0, 45, 0, 2.75F, 0, 0.625F);
            addTransform(display, "fixed", 0, 180, 0, 0, 0, 0, 1.0F);
            addTransform(display, "ground", -90, 0, 0, 0, 2, 0, 0.5F);
            json.add("display", display);
            return json;
        });
        itemModels.itemModelOutput.accept(
            MPSItems.LUX_CAPACITOR_ITEM.get(),
            ItemModelUtils.specialModel(luxItemModelId, new LuxCapacitorSpecialRenderer.Unbaked())
        );

        // Plasma Ball Entity OBJ Model
        EntityType<?> plasmaBall = MPSEntities.PLASMA_BALL_ENTITY_TYPE.get();
        Identifier plasmaModelId = Identifier.fromNamespaceAndPath(
            MPSConstants.MOD_ID,
            "item/" + BuiltInRegistries.ENTITY_TYPE.getKey(plasmaBall).getPath()
        );
        itemModels.modelOutput.accept(plasmaModelId, () -> {
            JsonObject json = new JsonObject();
            json.addProperty("parent", "minecraft:block/block");
            json.addProperty("loader", "neoforge:obj");
            json.addProperty("model", MPSConstants.MOD_ID + ":models/entity/obj/sphere.obj");
            json.addProperty("flip_v", true);
            JsonObject textures = new JsonObject();
            textures.addProperty("particle", "numina:block/white");
            json.add("textures", textures);
            return json;
        });
    }

    // ============================================================================================
    // Modular Items (Power Fist & Power Armor)
    // ============================================================================================

    private void registerModularItemModels(ItemModelGenerators itemModels) {
        // Power Fist
        powerFist(itemModels, MPSItems.POWER_FIST_1.get(), "item/tool/handitem");
        powerFist(itemModels, MPSItems.POWER_FIST_2.get(), "item/tool/handitem");
        powerFist(itemModels, MPSItems.POWER_FIST_3.get(), "item/tool/handitem");
        powerFist(itemModels, MPSItems.POWER_FIST_4.get(), "item/tool/handitem");

        // Armor
        this.basicItem(itemModels, MPSItems.POWER_ARMOR_HELMET_1.get(), "item/armor/powerarmor.head");
        this.basicItem(itemModels, MPSItems.POWER_ARMOR_HELMET_2.get(), "item/armor/powerarmor.head");
        this.basicItem(itemModels, MPSItems.POWER_ARMOR_HELMET_3.get(), "item/armor/powerarmor.head");
        this.basicItem(itemModels, MPSItems.POWER_ARMOR_HELMET_4.get(), "item/armor/powerarmor.head");
        this.basicItem(itemModels, MPSItems.POWER_ARMOR_CHESTPLATE_1.get(), "item/armor/powerarmor.torso");
        this.basicItem(itemModels, MPSItems.POWER_ARMOR_CHESTPLATE_2.get(), "item/armor/powerarmor.torso");
        this.basicItem(itemModels, MPSItems.POWER_ARMOR_CHESTPLATE_3.get(), "item/armor/powerarmor.torso");
        this.basicItem(itemModels, MPSItems.POWER_ARMOR_CHESTPLATE_4.get(), "item/armor/powerarmor.torso");
        this.basicItem(itemModels, MPSItems.POWER_ARMOR_LEGGINGS_1.get(), "item/armor/powerarmor.legs");
        this.basicItem(itemModels, MPSItems.POWER_ARMOR_LEGGINGS_2.get(), "item/armor/powerarmor.legs");
        this.basicItem(itemModels, MPSItems.POWER_ARMOR_LEGGINGS_3.get(), "item/armor/powerarmor.legs");
        this.basicItem(itemModels, MPSItems.POWER_ARMOR_LEGGINGS_4.get(), "item/armor/powerarmor.legs");
        this.basicItem(itemModels, MPSItems.POWER_ARMOR_BOOTS_1.get(), "item/armor/powerarmor.feet");
        this.basicItem(itemModels, MPSItems.POWER_ARMOR_BOOTS_2.get(), "item/armor/powerarmor.feet");
        this.basicItem(itemModels, MPSItems.POWER_ARMOR_BOOTS_3.get(), "item/armor/powerarmor.feet");
        this.basicItem(itemModels, MPSItems.POWER_ARMOR_BOOTS_4.get(), "item/armor/powerarmor.feet");
    }
    // ============================================================================================
    // Modules
    // ============================================================================================
    private void registerModuleModels(ItemModelGenerators itemModels) {
        // Armor
        this.basicItem(itemModels, MPSItems.IRON_PLATING_MODULE.get(), "item/module/armor/plating.iron");
        this.basicItem(itemModels, MPSItems.DIAMOND_PLATING_MODULE.get(), "item/module/armor/plating.diamond");
        this.basicItem(itemModels, MPSItems.NETHERITE_PLATING_MODULE.get(), "item/module/armor/plating.netherite");
        this.basicItem(itemModels, MPSItems.ENERGY_SHIELD_MODULE.get(), "item/module/armor/energy_shield");
        // Cosmetic
        this.basicItem(itemModels, MPSItems.TRANSPARENT_ARMOR_MODULE.get(), "item/module/cosmetic/transparent_armor");
        // Energy Generation
        this.basicItem(itemModels, MPSItems.COMBUSTION_GENERATOR_MODULE.get(), "item/module/energy/generation/generator.coal");
        this.basicItem(itemModels, MPSItems.KINETIC_GENERATOR_MODULE.get(), "item/module/energy/generation/generator.kinetic");
        this.basicItem(itemModels, MPSItems.THERMAL_GENERATOR_MODULE_1.get(), "item/module/energy/generation/thermalgenerator1");
        this.basicItem(itemModels, MPSItems.THERMAL_GENERATOR_MODULE_2.get(), "item/module/energy/generation/thermalgenerator2");
        this.basicItem(itemModels, MPSItems.THERMAL_GENERATOR_MODULE_3.get(), "item/module/energy/generation/thermalgenerator3");
        this.basicItem(itemModels, MPSItems.THERMAL_GENERATOR_MODULE_4.get(), "item/module/energy/generation/thermalgenerator4");
        this.basicItem(itemModels, MPSItems.SOLAR_GENERATOR_MODULE_1.get(), "item/module/energy/generation/generator.solar1");
        this.basicItem(itemModels, MPSItems.SOLAR_GENERATOR_MODULE_2.get(), "item/module/energy/generation/generator.solar2");
        this.basicItem(itemModels, MPSItems.SOLAR_GENERATOR_MODULE_3.get(), "item/module/energy/generation/generator.solar3");
        this.basicItem(itemModels, MPSItems.SOLAR_GENERATOR_MODULE_4.get(), "item/module/energy/generation/generator.solar4");
        // Environmental
        this.basicItem(itemModels, MPSItems.ACTIVE_CAMOUFLAGE_MODULE.get(), "item/module/environmental/invisibility");
        this.basicItem(itemModels, MPSItems.AUTO_FEEDER_MODULE.get(), "item/module/environmental/auto_feeder");
        this.basicItemMC(itemModels, MPSItems.COOLANT_TANK_MODULE_1.get(), "item/water_bucket");
        this.basicItemMC(itemModels, MPSItems.COOLANT_TANK_MODULE_2.get(), "item/water_bucket");
        this.basicItemMC(itemModels, MPSItems.COOLANT_TANK_MODULE_3.get(), "item/water_bucket");
        this.basicItemMC(itemModels, MPSItems.COOLANT_TANK_MODULE_4.get(), "item/water_bucket");
        this.basicItem(itemModels, MPSItems.MAGNET_MODULE.get(), "item/module/environmental/magnet");
        this.basicItem(itemModels, MPSItems.MOB_REPULSOR_MODULE.get(), "item/module/environmental/mob_repulsor");
        this.basicItemMC(itemModels, MPSItems.PIGLIN_PACIFICATION_MODULE.get(), "item/gold_nugget");
        this.basicItem(itemModels, MPSItems.WATER_ELECTROLYZER_MODULE.get(), "item/module/environmental/water_electrolyzer");
        // Mining Enchantment
        this.basicItem(itemModels, MPSItems.AQUA_AFFINITY_MODULE.get(), "item/module/mining_enchantment/aqua_affinity");
        this.basicItem(itemModels, MPSItems.FORTUNE_MODULE.get(), "item/module/mining_enchantment/fortune");
        this.basicItem(itemModels, MPSItems.SILK_TOUCH_MODULE.get(), "item/module/mining_enchantment/silk");
        // Mining Enhancement
        this.basicItem(itemModels, MPSItems.TUNNEL_BORE_MODULE.get(), "item/module/mining_enhancement/tunnel_bore");
        this.basicItemMC(itemModels, MPSItems.VEIN_MINER_MODULE.get(), "item/golden_pickaxe");
        this.basicItem(itemModels, MPSItems.SELECTIVE_MINER_MODULE.get(), "item/module/mining_enhancement/selective_miner");
        // Movement
        this.basicItem(itemModels, MPSItems.BLINK_DRIVE_MODULE.get(), "item/module/movement/blink_drive");
        this.basicItem(itemModels, MPSItems.CLIMB_ASSIST_MODULE.get(), "item/module/movement/climb_assist");
        this.basicItem(itemModels, MPSItems.DIMENSIONAL_RIFT_MODULE.get(), "item/module/movement/dim_rift_gen");
        this.basicItem(itemModels, MPSItems.FLIGHT_CONTROL_MODULE.get(), "item/module/movement/flight_control");
        this.basicItem(itemModels, MPSItems.GLIDER_MODULE.get(), "item/module/movement/glider");
        this.basicItem(itemModels, MPSItems.JET_BOOTS_MODULE.get(), "item/module/movement/jet_boots");
        this.basicItem(itemModels, MPSItems.JETPACK_MODULE.get(), "item/module/movement/jetpack");
        this.basicItem(itemModels, MPSItems.JUMP_ASSIST_MODULE.get(), "item/module/movement/jump_assist");
        this.basicItem(itemModels, MPSItems.PARACHUTE_MODULE.get(), "item/module/movement/parachute");
        this.basicItem(itemModels, MPSItems.SHOCK_ABSORBER_MODULE.get(), "item/module/movement/shock_absorber");
        this.basicItem(itemModels, MPSItems.SPRINT_ASSIST_MODULE.get(), "item/module/movement/sprint_assist");
        this.basicItem(itemModels, MPSItems.SWIM_ASSIST_MODULE.get(), "item/module/movement/swim_assist");
        // Tools
        this.basicItemMC(itemModels, MPSItems.STONE_AXE_MODULE.get(), "item/stone_axe");
        this.basicItemMC(itemModels, MPSItems.IRON_AXE_MODULE.get(), "item/iron_axe");
        this.basicItemMC(itemModels, MPSItems.DIAMOND_AXE_MODULE.get(), "item/diamond_axe");
        this.basicItemMC(itemModels, MPSItems.NETHERITE_AXE_MODULE.get(), "item/netherite_axe");
        this.basicItemMC(itemModels, MPSItems.STONE_SHOVEL_MODULE.get(), "item/stone_shovel");
        this.basicItemMC(itemModels, MPSItems.IRON_SHOVEL_MODULE.get(), "item/iron_shovel");
        this.basicItemMC(itemModels, MPSItems.DIAMOND_SHOVEL_MODULE.get(), "item/diamond_shovel");
        this.basicItemMC(itemModels, MPSItems.NETHERITE_SHOVEL_MODULE.get(), "item/netherite_shovel");
        this.basicItemMC(itemModels, MPSItems.STONE_ROTOTILLER_MODULE.get(), "item/stone_hoe");
        this.basicItemMC(itemModels, MPSItems.IRON_ROTOTILLER_MODULE.get(), "item/iron_hoe");
        this.basicItemMC(itemModels, MPSItems.DIAMOND_ROTOTILLER_MODULE.get(), "item/diamond_hoe");
        this.basicItemMC(itemModels, MPSItems.NETHERITE_ROTOTILLER_MODULE.get(), "item/netherite_hoe");
        this.basicItem(itemModels, MPSItems.SHEARS_MODULE.get(), "item/module/tool/shears");
        this.basicItemMC(itemModels, MPSItems.STONE_PICKAXE_MODULE.get(), "item/stone_pickaxe");
        this.basicItemMC(itemModels, MPSItems.IRON_PICKAXE_MODULE.get(), "item/iron_pickaxe");
        this.basicItemMC(itemModels, MPSItems.DIAMOND_PICKAXE_MODULE.get(), "item/diamond_pickaxe");
        this.basicItemMC(itemModels, MPSItems.NETHERITE_PICKAXE_MODULE.get(), "item/netherite_pickaxe");
        // Misc
        this.basicItemMC(itemModels, MPSItems.FLINT_AND_STEEL_MODULE.get(), "item/flint_and_steel");
        this.basicItem(itemModels, MPSItems.LEAF_BLOWER_MODULE.get(), "item/module/tool/leaf_blower");
        // Lux Capacitor Module (parents item/luxcapacitor with block/luxlight layer0)
        Item luxModule = MPSItems.LUX_CAPACITOR_MODULE.get();
        Identifier luxModuleModelId = ModelLocationUtils.getModelLocation(luxModule);
        itemModels.modelOutput.accept(luxModuleModelId, () -> {
            JsonObject json = new JsonObject();
            json.addProperty("parent", MPSConstants.MOD_ID + ":item/luxcapacitor");
            JsonObject textures = new JsonObject();
            textures.addProperty("layer0", MPSConstants.MOD_ID + ":block/luxlight");
            json.add("textures", textures);
            return json;
        });
//        itemModels.itemModelOutput.accept(luxModule, ItemModelUtils.plainModel(luxModuleModelId));
        itemModels.itemModelOutput.accept(
            MPSItems.LUX_CAPACITOR_MODULE.get(),
            ItemModelUtils.specialModel(luxModuleModelId, new LuxCapacitorSpecialRenderer.Unbaked())
        );

        // Vision
        this.basicItem(itemModels, MPSItems.BINOCULARS_MODULE.get(), "item/module/vision/binoculars");
        this.basicItem(itemModels, MPSItems.NIGHTVISION_MODULE.get(), "item/module/vision/night_vision");
        // Weapon
        this.basicItem(itemModels, MPSItems.BLADE_LAUNCHER_MODULE.get(), "item/module/weapon/spinningblade");
        this.basicItem(itemModels, MPSItems.LIGHTNING_SUMMONER_MODULE.get(), "item/module/weapon/lightning");
        this.basicItem(itemModels, MPSItems.MELEE_ASSIST_MODULE.get(), "item/module/weapon/melee_assist");
        this.basicItem(itemModels, MPSItems.PLASMA_CANNON_MODULE.get(), "item/module/weapon/plasma_cannon");
        this.basicItem(itemModels, MPSItems.RAILGUN_MODULE.get(), "item/module/weapon/railgun");
        this.basicItem(itemModels, MPSItems.SONIC_WEAPON_MODULE.get(), "item/module/weapon/sonicweapn");
    }
    // ============================================================================================
    // Helpers
    // ============================================================================================
    private void basicItem(ItemModelGenerators itemModels, Item item, String texturePath) {
        basicItemWithNamespace(itemModels, item, MPSConstants.MOD_ID, texturePath);
    }
    private void basicItemMC(ItemModelGenerators itemModels, Item item, String texturePath) {
        basicItemWithNamespace(itemModels, item, "minecraft", texturePath);
    }
    private void basicItemWithNamespace(ItemModelGenerators itemModels, Item item, String namespace, String texturePath) {
        Identifier modelLocation = ModelLocationUtils.getModelLocation(item);
        Identifier textureLocation = Identifier.fromNamespaceAndPath(namespace, texturePath);
        ModelTemplates.FLAT_ITEM.create(
            modelLocation,
            TextureMapping.layer0(new Material(textureLocation, false)),
            itemModels.modelOutput
        );
        itemModels.itemModelOutput.accept(item, ItemModelUtils.plainModel(modelLocation));
    }

    private void powerFist(ItemModelGenerators itemModels, Item item, String texturePath) {
        Identifier iconModelLocation = ModelLocationUtils.getModelLocation(item);
        Identifier textureLocation = Identifier.fromNamespaceAndPath(MPSConstants.MOD_ID, texturePath);
        ModelTemplates.FLAT_ITEM.create(
            iconModelLocation,
            TextureMapping.layer0(new Material(textureLocation, false)),
            itemModels.modelOutput
        );

        Identifier specialModelLocation = iconModelLocation.withSuffix("_3d");
        itemModels.modelOutput.accept(specialModelLocation, () -> {
            JsonObject json = new JsonObject();
            json.addProperty("parent", "minecraft:block/block");
            json.addProperty("gui_light", "front");
            JsonObject textures = new JsonObject();
            textures.addProperty("particle", MPSConstants.MOD_ID + ":" + texturePath);
            json.add("textures", textures);
            JsonObject display = new JsonObject();
            addTransform(display, "thirdperson_lefthand", 165, 0, 0, -5.36F, -6.56F, -2.46F, 0.67F);
            addTransform(display, "thirdperson_righthand", 165, 0, 0, 5.36F, -6.56F, -2.46F, 0.67F);
            addTransform(display, "firstperson_lefthand", 176, 353, 0, -4.31F, -0.25F, -0.08F, 0.4F);
            addTransform(display, "firstperson_righthand", 176, 353, 0, 1.75F, -0.25F, -0.75F, 0.4F);
            addTransform(display, "gui", 0, 0, 0, 0, 0, 0, 1.0F);
            addTransform(display, "fixed", 105, 180, 0, -5.25F, 0.75F, 3.50F, 0.6F);
            addTransform(display, "ground", 160, 0, 0, 2, 1, -1.75F, 0.25F);
            json.add("display", display);
            return json;
        });

        ItemModel.Unbaked flatIcon = ItemModelUtils.plainModel(iconModelLocation);
        ItemModel.Unbaked fist3d = ItemModelUtils.specialModel(specialModelLocation, new PowerFistSpecialRenderer.Unbaked());

        itemModels.itemModelOutput.accept(
            item,
            ItemModelUtils.select(
                new DisplayContext(),
                fist3d,
                List.of(
                    new SelectItemModel.SwitchCase<>(
                        List.of(ItemDisplayContext.GUI),
                        flatIcon
                    )
                )
            )
        );
    }

    private static void addTransform(
        JsonObject display,
        String context,
        float rotX, float rotY, float rotZ,
        float transX, float transY, float transZ,
        float scale
    ) {
        JsonObject entry = new JsonObject();
        JsonArray rotation = new JsonArray();
        rotation.add(rotX);
        rotation.add(rotY);
        rotation.add(rotZ);
        entry.add("rotation", rotation);
        JsonArray translation = new JsonArray();
        translation.add(transX);
        translation.add(transY);
        translation.add(transZ);
        entry.add("translation", translation);
        JsonArray scaleArr = new JsonArray();
        scaleArr.add(scale);
        scaleArr.add(scale);
        scaleArr.add(scale);
        entry.add("scale", scaleArr);
        display.add(context, entry);
    }
}
