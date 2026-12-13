package numina.client.model;

import lehjr.numina.client.render.item.NuminaArmorStandItemRenderer;
import lehjr.numina.common.constants.NuminaConstants;
import lehjr.numina.common.registration.NuminaBlocks;
import lehjr.numina.common.registration.NuminaItems;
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
import net.minecraft.client.resources.model.sprite.Material;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;

public class NuminaModelProvider extends ModelProvider {

    public NuminaModelProvider(PackOutput output) {
        super(output, NuminaConstants.MOD_ID);
    }

    @Override
    protected void registerModels(BlockModelGenerators blockModels, ItemModelGenerators itemModels) {
        registerChargingBaseAndArmorStand(blockModels, itemModels);

        // Batteries ----------------------------------------------------------------------------------------
        batteryItem(itemModels, NuminaItems.BATTERY_1.get(), "basic");
        batteryItem(itemModels, NuminaItems.BATTERY_2.get(), "advanced");
        batteryItem(itemModels, NuminaItems.BATTERY_3.get(), "elite");
        batteryItem(itemModels, NuminaItems.BATTERY_4.get(), "ultimate");

        // Components ---------------------------------------------------------------------------------------
        componentItem(itemModels, NuminaItems.ARTIFICIAL_MUSCLE.get(), "artificialmuscle");
        componentItem(itemModels, NuminaItems.CAPACITOR_1.get(), "capacitor_1");
        componentItem(itemModels, NuminaItems.CAPACITOR_2.get(), "capacitor_2");
        componentItem(itemModels, NuminaItems.CAPACITOR_3.get(), "capacitor_3");
        componentItem(itemModels, NuminaItems.CAPACITOR_4.get(), "capacitor_4");
        componentItem(itemModels, NuminaItems.CARBON_MYOFIBER.get(), "myofiber");
        componentItem(itemModels, NuminaItems.COMPUTER_CHIP.get(), "computerchip");
        componentItem(itemModels, NuminaItems.CONTROL_CIRCUIT_1.get(), "controlcircuit_1");
        componentItem(itemModels, NuminaItems.CONTROL_CIRCUIT_2.get(), "controlcircuit_2");
        componentItem(itemModels, NuminaItems.CONTROL_CIRCUIT_3.get(), "controlcircuit_3");
        componentItem(itemModels, NuminaItems.CONTROL_CIRCUIT_4.get(), "controlcircuit_4");
        componentItem(itemModels, NuminaItems.FIELD_EMITTER.get(), "fieldemitter");
        componentItem(itemModels, NuminaItems.GLIDER_WING.get(), "gliderwing");
        componentItem(itemModels, NuminaItems.ION_THRUSTER.get(), "ionthruster");
        componentItem(itemModels, NuminaItems.LASER_EMITTER.get(), "hologramemitter");
        componentItem(itemModels, NuminaItems.MAGNET.get(), "magnetb");
        componentItem(itemModels, NuminaItems.MYOFIBER_GEL.get(), "paste");
        componentItem(itemModels, NuminaItems.PARACHUTE.get(), "parachuteitem");
        componentItem(itemModels, NuminaItems.PLATING_DIAMOND.get(), "diamond_plate");
        componentItem(itemModels, NuminaItems.PLATING_IRON.get(), "iron_plate");
        componentItem(itemModels, NuminaItems.PLATING_NETHERITE.get(), "netherite_plate");
        componentItem(itemModels, NuminaItems.RUBBER_HOSE.get(), "rubberhose");
        componentItem(itemModels, NuminaItems.SERVO.get(), "servo");
        componentItem(itemModels, NuminaItems.SOLAR_PANEL.get(), "solarpanel");
        componentItem(itemModels, NuminaItems.SOLENOID.get(), "solenoid");
        componentItem(itemModels, NuminaItems.WIRING_COPPER.get(), "wiring_copper");
        componentItem(itemModels, NuminaItems.WIRING_GOLD.get(), "wiring_gold");

        // Smithing Templates -------------------------------------------------------------------------------
        upgrade(itemModels, NuminaItems.TIER_2_SMITHING_UPGRADE_TEMPLATE.get(), "tier_2_smithing_template");
        upgrade(itemModels, NuminaItems.TIER_3_SMITHING_UPGRADE_TEMPLATE.get(), "tier_3_smithing_template");
        upgrade(itemModels, NuminaItems.TIER_4_SMITHING_UPGRADE_TEMPLATE.get(), "tier_4_smithing_template");
    }

    private void registerChargingBaseAndArmorStand(BlockModelGenerators blockModels, ItemModelGenerators itemModels) {
        Block chargingBase = NuminaBlocks.CHARGING_BASE_BLOCK.get();
        Identifier offId = Identifier.fromNamespaceAndPath(NuminaConstants.MOD_ID, "block/base_unpowered");
        Identifier onId = Identifier.fromNamespaceAndPath(NuminaConstants.MOD_ID, "block/base_powered");

        blockModels.modelOutput.accept(offId, () -> buildChargingBaseModel(NuminaConstants.MOD_ID + ":block/base_unpowered", false));
        blockModels.modelOutput.accept(onId, () -> buildChargingBaseModel(NuminaConstants.MOD_ID + ":block/base_powered", true));

        MultiVariant modelOff = BlockModelGenerators.plainVariant(offId);
        MultiVariant modelOn = BlockModelGenerators.plainVariant(onId);

        blockModels.blockStateOutput.accept(
            MultiVariantGenerator.dispatch(chargingBase)
                .with(
                    PropertyDispatch.initial(BlockStateProperties.POWERED, BlockStateProperties.WATERLOGGED)
                        .select(false, false, modelOff)
                        .select(false, true, modelOff)
                        .select(true, false, modelOn)
                        .select(true, true, modelOn)
                )
        );

        // Armor Stand Item (models/item/armor_stand.json + items/armor_stand.json)
        Item armorStandItem = NuminaItems.ARMOR_STAND_ITEM.get();
        Identifier armorStandItemModelId = ModelLocationUtils.getModelLocation(armorStandItem);
        itemModels.modelOutput.accept(armorStandItemModelId, () -> {
            JsonObject json = new JsonObject();
            json.addProperty("parent", "minecraft:block/block");
            json.addProperty("gui_light", "front");
            JsonObject textures = new JsonObject();
            textures.addProperty("particle", "minecraft:block/iron_block");
            json.add("textures", textures);

            JsonObject display = new JsonObject();
            addTransform(display, "firstperson_lefthand", 0, 0, 352, 3.75F, 11.5F, 0, 0.42F, 0.4F, 0.4F);
            addTransform(display, "firstperson_righthand", 0, 0, 352, 11.5F, 11.5F, 0, 0.42F, 0.4F, 0.4F);
            addTransform(display, "fixed", 0, 180, 0, -6.25F, 17.75F, -6.5F, 0.75F, 0.75F, 0.75F);
            addTransform(display, "ground", 0, 0, 0, 0, 18.75F, 0, 0.62F, 0.62F, 0.62F);
            addTransform(display, "gui", 0, 0, 316, 9.25F, 3.75F, 0, 0.45F, 0.45F, 0.45F);
            addTransform(display, "thirdperson_lefthand", 70, 0, 0, -50.5F, 1, 18.25F, 0.62F, 0.62F, 0.62F);
            addTransform(display, "thirdperson_righthand", 70, 0, 0, 4.25F, 1, 18.25F, 0.62F, 0.62F, 0.62F);
            json.add("display", display);
            return json;
        });
        itemModels.itemModelOutput.accept(
            armorStandItem,
            ItemModelUtils.specialModel(armorStandItemModelId, new NuminaArmorStandItemRenderer.Unbaked())
        );

        // Charging Base Item (models/item/chargingbase.json + items/chargingbase.json)
        Item chargingBaseItem = NuminaItems.CHARGING_BASE_ITEM.get();
        Identifier chargingBaseItemModelId = ModelLocationUtils.getModelLocation(chargingBaseItem);
        itemModels.modelOutput.accept(chargingBaseItemModelId, () -> {
            JsonObject json = new JsonObject();
            json.addProperty("parent", NuminaConstants.MOD_ID + ":block/base_unpowered");
            return json;
        });
        itemModels.itemModelOutput.accept(chargingBaseItem, ItemModelUtils.plainModel(chargingBaseItemModelId));
    }

    private static void addTransform(
        JsonObject display,
        String context,
        float rotX, float rotY, float rotZ,
        float transX, float transY, float transZ,
        float scaleX, float scaleY, float scaleZ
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
        scaleArr.add(scaleX);
        scaleArr.add(scaleY);
        scaleArr.add(scaleZ);
        entry.add("scale", scaleArr);
        display.add(context, entry);
    }


    private static JsonObject buildChargingBaseModel(String texture, boolean emissiveTop) {
        JsonObject json = new JsonObject();
        json.addProperty("parent", "minecraft:block/block");
        json.addProperty("ambientocclusion", false);
        JsonObject textures = new JsonObject();
        textures.addProperty("particle", texture);
        json.add("textures", textures);

        JsonArray elements = new JsonArray();
        JsonObject element = new JsonObject();
        element.add("from", intArray(0, 0, 0));
        element.add("to", intArray(16, 1, 16));

        JsonObject faces = new JsonObject();
        faces.add("north", faceObj(0, 0, 16, 1, false));
        faces.add("east", faceObj(0, 0, 16, 1, false));
        faces.add("south", faceObj(0, 0, 16, 1, false));
        faces.add("west", faceObj(0, 0, 16, 1, false));
        faces.add("up", faceObj(0, 0, 16, 16, emissiveTop));
        faces.add("down", faceObj(0, 0, 16, 16, false));
        element.add("faces", faces);

        elements.add(element);
        json.add("elements", elements);
        return json;
    }

    private static JsonObject faceObj(int u1, int v1, int u2, int v2, boolean emissive) {
        JsonObject face = new JsonObject();
        face.addProperty("texture", "#particle");
        face.add("uv", intArray(u1, v1, u2, v2));
        if (emissive) {
            face.addProperty("light_emission", 15);
        }
        return face;
    }

    private static JsonArray intArray(int... values) {
        JsonArray arr = new JsonArray();
        for (int v : values) {
            arr.add(v);
        }
        return arr;
    }

    private void registerChargingBase(BlockModelGenerators blockModels, ItemModelGenerators itemModels, Block block) {
        MultiVariant modelOff = BlockModelGenerators.plainVariant(
            Identifier.fromNamespaceAndPath(NuminaConstants.MOD_ID, "block/base_unpowered")
        );
        MultiVariant modelOn = BlockModelGenerators.plainVariant(
            Identifier.fromNamespaceAndPath(NuminaConstants.MOD_ID, "block/base_powered")
        );

        blockModels.blockStateOutput.accept(
            MultiVariantGenerator.dispatch(block)
                .with(
                    PropertyDispatch.initial(BlockStateProperties.POWERED, BlockStateProperties.WATERLOGGED)
                        .select(false, false, modelOff)
                        .select(false, true, modelOff)
                        .select(true, false, modelOn)
                        .select(true, true, modelOn)
                )
        );

        // Points assets/numina/items/charging_base.json to your existing models/item/charging_base.json (which parents block/base_unpowered + display transforms)
        itemModels.itemModelOutput.accept(
            NuminaItems.CHARGING_BASE_ITEM.get(),
            ItemModelUtils.plainModel(ModelLocationUtils.getModelLocation(NuminaItems.CHARGING_BASE_ITEM.get()))
        );
    }

    private void basicItem(ItemModelGenerators itemModels, Item item, String texturePath) {
        Identifier modelLocation = ModelLocationUtils.getModelLocation(item);
        Identifier textureLocation = Identifier.fromNamespaceAndPath(NuminaConstants.MOD_ID, texturePath);
        ModelTemplates.FLAT_ITEM.create(
            modelLocation,
            TextureMapping.layer0(new Material(textureLocation, false)),
            itemModels.modelOutput
        );
        itemModels.itemModelOutput.accept(item, ItemModelUtils.plainModel(modelLocation));
    }

    private void batteryItem(ItemModelGenerators itemModels, Item item, String textureName) {
        basicItem(itemModels, item, "item/battery/" + textureName);
    }

    private void componentItem(ItemModelGenerators itemModels, Item item, String textureName) {
        basicItem(itemModels, item, "item/component/" + textureName);
    }

    private void upgrade(ItemModelGenerators itemModels, Item item, String textureName) {
        basicItem(itemModels, item, "item/upgrade/" + textureName);
    }
}
