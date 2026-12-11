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
package lehjr.numina.client.model.helper;

import com.google.common.collect.ImmutableMap;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.mojang.math.Transformation;
import lehjr.numina.client.event.NuminaModelBakeEventHandler;
import lehjr.numina.common.base.NuminaLogger;
import lehjr.numina.common.capabilities.render.modelspec.JavaModelSpec;
import lehjr.numina.common.capabilities.render.modelspec.JavaPartSpec;
import lehjr.numina.common.capabilities.render.modelspec.MorphTarget;
import lehjr.numina.common.capabilities.render.modelspec.NuminaModelSpecRegistry;
import lehjr.numina.common.capabilities.render.modelspec.ObjModelSpec;
import lehjr.numina.common.capabilities.render.modelspec.ObjPartSpec;
import lehjr.numina.common.capabilities.render.modelspec.SpecBinding;
import lehjr.numina.common.capabilities.render.modelspec.SpecType;
import lehjr.numina.common.constants.NuminaConstants;
import lehjr.numina.common.math.Color;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.model.cuboid.ItemTransform;
import net.minecraft.client.resources.model.cuboid.ItemTransforms;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.resources.Resource;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemDisplayContext;
import org.joml.Quaternionf;
import org.joml.Vector3f;

import org.jspecify.annotations.Nullable;
import java.io.BufferedReader;
import java.util.HashMap;
import java.util.Map;

/**
 * Loads model settings into a common registry and queues Obj models for baking. These settings are beyond that of what Forge or vanilla Minecraft use.
 * Settings can include part settings, (color, visibility, rotation, scale, glow)
 *
 */
public enum ModelSpecLoader {
    INSTANCE;
    ResourceManager getManager() {
        return Minecraft.getInstance().getResourceManager();
    }

    // call from .... maybe in model bake event?
    public void parse() {
        NuminaLogger.logDebug("Parsing ModelSpec");

        ResourceManager manager = getManager();
        try {
            Map<Identifier, Resource> modelSpecFiles = manager.listResources("modelspec", (Identifier) -> Identifier.getPath().endsWith(".json"));
            for (Map.Entry<Identifier, Resource> entry : modelSpecFiles.entrySet()) {
                BufferedReader reader = entry.getValue().openAsReader();
                Object object = JsonParser.parseReader(reader);
                if (object instanceof JsonObject && ((JsonObject) object).has(NuminaConstants.MODEL_SPEC)) {
                    parseFile(((JsonObject) object).getAsJsonObject(NuminaConstants.MODEL_SPEC));
                } else {
                    NuminaLogger.logError(entry.getKey().toString() + " not a valid ModelSpec file");
                }
                reader.close();
            }
        } catch (Exception e) {
            NuminaLogger.logException("failed to load ModelSpec", e);
        }
        NuminaLogger.logDebug("Finished loading model specs");
    }

    void parseFile(JsonObject json) {
        String specName = json.getAsJsonPrimitive(NuminaConstants.SPEC_NAME).getAsString();
        String specTypeString = json.getAsJsonPrimitive(NuminaConstants.TYPE).getAsString();
        SpecType specType = SpecType.getTypeFromName(specTypeString);
        boolean isDefault = json.has(NuminaConstants.DEFAULT) && json.get(NuminaConstants.DEFAULT).getAsBoolean();
        if (specType == null) {
            NuminaLogger.logDebug("model spec loader spec type: NULL " + json);
            return;
        }

        switch (specType) {
        case HANDHELD_OBJ_MODEL -> {
                            NuminaLogger.logDebug("model spec loader spec type: HANDHELD_OBJ_MODEL " + json);
            if (json.has(NuminaConstants.MODELS) && json.get(NuminaConstants.MODELS).isJsonArray()) {
                json.getAsJsonArray(NuminaConstants.MODELS).iterator().forEachRemaining(jsonElement -> {
                    parseObjModelSpec(jsonElement.getAsJsonObject(), SpecType.HANDHELD_OBJ_MODEL, specName, isDefault, false);
                });
            } else if (json.has(NuminaConstants.MODEL)) {
                parseObjModelSpec(json.get(NuminaConstants.MODEL).getAsJsonObject(), SpecType.HANDHELD_OBJ_MODEL, specName, isDefault, true);
            }
        }
        case ARMOR_SKIN -> {
            //                NuminaLogger.logDebug("model spec loader spec type: ARMOR_SKIN " + json);
            JavaModelSpec javaModel = new JavaModelSpec(specName, isDefault);
            parseArmorJavaModelSpec(json, javaModel);
        }
        case ARMOR_OBJ_MODEL -> {
            //                NuminaLogger.logDebug("model spec loader spec type: ARMOR_OBJ_MODEL " + json);
            if (json.has(NuminaConstants.MODELS) && json.get(NuminaConstants.MODELS).isJsonArray()) {
                json.getAsJsonArray(NuminaConstants.MODELS).iterator().forEachRemaining(jsonElement -> {
                    // multiple models, a "model spec" for each
                    parseObjModelSpec(jsonElement.getAsJsonObject(), SpecType.ARMOR_OBJ_MODEL, specName, isDefault, false);
                });
            } else if (json.has(NuminaConstants.MODEL)) {
                // a single model, possibly spread out among different body parts
                parseObjModelSpec(json.get(NuminaConstants.MODEL).getAsJsonObject(), SpecType.ARMOR_OBJ_MODEL, specName, isDefault, true);
            }
        }
        case HANDHELD_JAVA_MODEL -> {
            //                NuminaLogger.logDebug("model spec loader spec type: HANDHELD_JAVA_MODEL " + json);
            JavaModelSpec javaModel = new JavaModelSpec(specName, isDefault);
            parseHandHeldJavaModel(javaModel, json);
        }
        case NONE -> {
            //                NuminaLogger.logDebug("model spec loader found NONE");
        }
        }
    }

    /**
     * Biggest difference between the ModelSpec for Armor vs PowerFistModel2 is that the armor models don't need item camera transforms
     */
    void parseObjModelSpec(JsonObject modelJson, SpecType specType, String specName, boolean isDefault, boolean isSingle) {
        // Load model location
        Identifier modelLocation = Identifier.parse(modelJson.get(NuminaConstants.FILE).getAsString());
//        ModelIdentifier modelIdentifier = new ModelIdentifier(modelLocation, "standalone");

        NuminaModelBakeEventHandler.addLocation(modelLocation);
        if (!isSingle) {
            specName = specName(modelLocation);
        }

        parseObjModelSpec(modelJson, specType, specName, isDefault, modelLocation);
    }

    void parseObjModelSpec(JsonObject modelJson, SpecType specType, String specName, boolean isDefault, Identifier modelLocation) {
        Transformation modelTransform = Transformation.IDENTITY;
        ItemTransforms itemTransforms = ItemTransforms.NO_TRANSFORMS;

        // check for item camera transforms
        if (modelJson.has(NuminaConstants.DISPLAY) && modelJson.get(NuminaConstants.DISPLAY) instanceof JsonObject) {
            itemTransforms = parseItemTransforms(modelJson.getAsJsonObject(NuminaConstants.DISPLAY));
        } else {
            // Get the transform for the model and add to the registry
            if (modelJson.has(NuminaConstants.TRANSFORMATION_MATRIX)) {
                modelTransform = getTransform(modelJson.getAsJsonObject(NuminaConstants.TRANSFORMATION_MATRIX));
            }
        }

        ObjModelSpec modelspec = new ObjModelSpec(modelLocation, itemTransforms, specName, isDefault, specType);
        modelspec.setModelTransform(modelTransform);
        getReg().put(modelspec.getName(), modelspec);

        if (modelJson.has(NuminaConstants.BINDINGS) && modelJson.get(NuminaConstants.BINDINGS) instanceof JsonArray) {
            modelJson.getAsJsonArray(NuminaConstants.BINDINGS).iterator().forEachRemaining(jsonElement -> {
                parseObjModelBinding(specName, jsonElement.getAsJsonObject());
            });

        } else if (modelJson.has(NuminaConstants.BINDING) && modelJson.get(NuminaConstants.BINDING) instanceof JsonObject) {
            parseObjModelBinding(specName, modelJson.get(NuminaConstants.BINDING).getAsJsonObject());
        }
    }

    static void parseObjModelBinding(String specName, JsonObject bindingJson) {
        SpecBinding binding = getBinding(bindingJson);
        if (bindingJson.has(NuminaConstants.PARTS) && bindingJson.get(NuminaConstants.PARTS).isJsonArray()) {
            bindingJson.getAsJsonArray(NuminaConstants.PARTS).iterator().forEachRemaining(jsonElement -> {
                parseObjModelPart(specName, jsonElement.getAsJsonObject(), binding);
            });
        } else if (bindingJson.has(NuminaConstants.PART)) {
            parseObjModelPart(specName, bindingJson.get(NuminaConstants.PART).getAsJsonObject(), binding);
        }
    }

    static void parseObjModelPart(String specName, JsonObject partJson, SpecBinding binding) {
        ObjModelSpec objModelSpec = (ObjModelSpec) getReg().get(specName);
        String name = partJson.get(NuminaConstants.NAME).getAsString();
        boolean glow = partJson.has(NuminaConstants.GLOW) && partJson.get(NuminaConstants.GLOW).getAsBoolean();
        Color color = partJson.has(NuminaConstants.COLOR) ? parseColor(partJson.get(NuminaConstants.COLOR).getAsString()) : Color.WHITE;
        getReg().addPart(new ObjPartSpec(
            objModelSpec,
            binding,
            name,
            color, glow));
    }

    static void parseHandHeldJavaModel(JavaModelSpec javaModel, JsonObject json) {
        JavaModelSpec existingspec = (JavaModelSpec) getReg().put(javaModel.getName(), javaModel);
        if (json.has(NuminaConstants.MODELS) && json.get(NuminaConstants.MODELS).isJsonArray()) {
            json.getAsJsonArray(NuminaConstants.MODELS).iterator().forEachRemaining(jsonElement -> {
                JsonObject modelObject = jsonElement.getAsJsonObject();
                parseJavaModelPartsAndBindings(existingspec, modelObject);
            });
            // single model for both hands
        } else if (json.getAsJsonObject().has(NuminaConstants.MODEL)) {
            JsonObject modelObject = json.get(NuminaConstants.MODEL).getAsJsonObject();
            parseJavaModelPartsAndBindings(existingspec, modelObject);
        }
    }

    static void parseJavaModelPartsAndBindings(JavaModelSpec javaModel, JsonObject modelObject){
        // parts with different bindings
        if (modelObject.getAsJsonObject().has(NuminaConstants.BINDINGS) && modelObject.get(NuminaConstants.BINDINGS).isJsonArray()) {
            modelObject.get(NuminaConstants.BINDINGS).getAsJsonArray().iterator().forEachRemaining(bindingElement ->
                parseJavaModelBinding(javaModel, bindingElement.getAsJsonObject()));
        } else {
            // single binding in the model
            if (modelObject.has(NuminaConstants.BINDING)) {
                parseJavaModelBinding(javaModel, modelObject.get(NuminaConstants.BINDING).getAsJsonObject());
            }
        }
    }

    static void parseJavaModelBinding(JavaModelSpec javaModel, JsonObject bindingJson) {
        SpecBinding binding = getBinding(bindingJson);
        if (bindingJson.has(NuminaConstants.PARTS) && bindingJson.get(NuminaConstants.PARTS).isJsonArray()) {
            bindingJson.getAsJsonArray(NuminaConstants.PARTS).iterator().forEachRemaining(jsonElement -> {
                parseJavaModelPart(javaModel, jsonElement.getAsJsonObject(), binding);
            });
        } else if (bindingJson.has(NuminaConstants.PART)) {
            parseJavaModelPart(javaModel, bindingJson.get(NuminaConstants.PART).getAsJsonObject(), binding);
        }
    }

    static final Identifier ignored = Identifier.fromNamespaceAndPath(NuminaConstants.MOD_ID, "ignored");
    static void parseJavaModelPart(JavaModelSpec javaModel, JsonObject partJson, SpecBinding binding) {
        String name = partJson.get(NuminaConstants.NAME).getAsString();
        boolean glow = partJson.has(NuminaConstants.GLOW) && partJson.get(NuminaConstants.GLOW).getAsBoolean();
        Color color = partJson.has(NuminaConstants.COLOR) ? parseColor(partJson.get(NuminaConstants.COLOR).getAsString()) : Color.WHITE;
        javaModel.put(new JavaPartSpec(javaModel, binding, color, name,  ignored, glow), name);
    }

    /**
     * Populate texture based armor, like vanilla armor models
     * @param json
     * @param javaModelSpec
     */
    public static void parseArmorJavaModelSpec(JsonObject json, JavaModelSpec javaModelSpec) {
        // ModelBase textures are not registered or stored like baked models are.
        JavaModelSpec existingspec = (JavaModelSpec) getReg().put(javaModelSpec.getName(), javaModelSpec);
        JsonObject bodyJson = json.get(NuminaConstants.BODY).getAsJsonObject();
        JsonObject legsJson = json.get(NuminaConstants.LEGS).getAsJsonObject();
        Color bodyColor = bodyJson.has(NuminaConstants.COLOR) ? parseColor(bodyJson.get(NuminaConstants.COLOR).getAsString()) : Color.WHITE;
        Color legsColor = legsJson.has(NuminaConstants.COLOR) ? parseColor(legsJson.get(NuminaConstants.COLOR).getAsString()) : Color.WHITE;

        Identifier bodyTexture = Identifier.parse(bodyJson.get(NuminaConstants.TEXTURE).getAsString());
        Identifier legsTexture = Identifier.parse(legsJson.get(NuminaConstants.TEXTURE).getAsString());

        putJavaModelPartSpecs(false, existingspec, bodyTexture, bodyColor);
        putJavaModelPartSpecs(true, existingspec, legsTexture, legsColor);
    }

    String makeArmorTexturePartSpecName(EquipmentSlot slot, MorphTarget target) {
        return slot.getName() + "." + target.name();
    }

    static void putJavaModelPartSpecs(boolean isLegs, JavaModelSpec javaModelSpec, Identifier textureLocation, Color color) {
        if (isLegs) {
            EquipmentSlot slot = EquipmentSlot.LEGS;
            for (MorphTarget target : MorphTarget.getMorphTargetsFromEquipmentSlot(slot)) {
                String partName = INSTANCE.makeArmorTexturePartSpecName(slot, target);
                javaModelSpec.put(new JavaPartSpec(javaModelSpec, new SpecBinding(target, slot), color, partName,  textureLocation), partName);
            }
        } else {
            for (EquipmentSlot slot : EquipmentSlot.values()) {
                if (slot.equals(EquipmentSlot.LEGS) || slot.getType() != EquipmentSlot.Type.HUMANOID_ARMOR) continue;
                for (MorphTarget target : MorphTarget.getMorphTargetsFromEquipmentSlot(slot)) {
                    String partName = INSTANCE.makeArmorTexturePartSpecName(slot, target);
                    javaModelSpec.put(new JavaPartSpec(javaModelSpec, new SpecBinding(target, slot), color, partName,  textureLocation), partName);
                }
            }
        }
    }

    public static ItemTransforms parseItemTransforms(JsonObject jsonObject) {
        Map<ItemDisplayContext, ItemTransform> itemTransformMap = new HashMap<>();
        for (ItemDisplayContext type : ItemDisplayContext.values()) {
            ItemTransform transform;
            if (jsonObject.has(type.name())) {
                try {
                    transform = getItemTransform(jsonObject.get(type.name()).getAsJsonObject());
                } catch (Exception ignored) {
                    transform = ItemTransform.NO_TRANSFORM;
                }
            } else {
                transform = ItemTransform.NO_TRANSFORM;
            }
            itemTransformMap.put(type, transform);
        }

        return new ItemTransforms(
            itemTransformMap.get(ItemDisplayContext.THIRD_PERSON_LEFT_HAND),
            itemTransformMap.get(ItemDisplayContext.THIRD_PERSON_RIGHT_HAND),
            itemTransformMap.get(ItemDisplayContext.FIRST_PERSON_LEFT_HAND),
            itemTransformMap.get(ItemDisplayContext.FIRST_PERSON_RIGHT_HAND),
            itemTransformMap.get(ItemDisplayContext.HEAD),
            itemTransformMap.get(ItemDisplayContext.GUI),
            itemTransformMap.get(ItemDisplayContext.GROUND),
            itemTransformMap.get(ItemDisplayContext.FIXED),
            itemTransformMap.get(ItemDisplayContext.ON_SHELF),
            ImmutableMap.of()
        );
    }


    /**
     * This gets the transforms for baking the models. Transformation is also used for item camera transforms to alter the
     * position, scale, and translation of a held/dropped/framed item
     *
     * @param transformationJson
     * @return
     */
    static final Vector3f ZERO = new Vector3f(0, 0, 0);
    static final Vector3f ONE = new Vector3f(1, 1, 1);

    public static Transformation getTransform(JsonObject transformationJson) {
        Vector3f translation = parseVector(transformationJson.get(NuminaConstants.TRANSLATION), ZERO);
        Vector3f rotation = parseVector(transformationJson.get(NuminaConstants.ROTATION), ZERO);
        Vector3f scale = parseVector(transformationJson.get(NuminaConstants.SCALE), ONE);
        return new Transformation(
            translation,
            new Quaternionf().rotationXYZ(
                (float) Math.toRadians(rotation.x()),
                (float) Math.toRadians(rotation.y()),
                (float) Math.toRadians(rotation.z())
            ),
            scale,
            null
        );
    }

    /**
     * SpecBinding is a subset if settings for the ModelPartSpec
     */
    public static SpecBinding getBinding(JsonObject bindingJson) {
        //        NuminaLogger.logDebug("bindingJson: " + bindingJson);
        return new SpecBinding(bindingJson.has(NuminaConstants.TARGET) ? MorphTarget.getMorph(bindingJson.get(NuminaConstants.TARGET).getAsString()) : null,
            bindingJson.has(NuminaConstants.ITEM_SLOT) ? EquipmentSlot.byName(bindingJson.get(NuminaConstants.ITEM_SLOT).getAsString().toLowerCase()) : null);
    }

    static ItemTransform getItemTransform(JsonObject transformationJson) {
        Vector3f translation = parseVector(transformationJson.get(NuminaConstants.TRANSLATION), ZERO);
        Vector3f rotation = parseVector(transformationJson.get(NuminaConstants.ROTATION), ZERO);
        Vector3f scale = parseVector(transformationJson.get(NuminaConstants.SCALE), ONE);
        return new ItemTransform(rotation, translation, scale);
    }

    @Nullable
    public static Vector3f parseVector(JsonElement object, Vector3f fallback) {
        try {
            String s = object.getAsString();
            String[] ss = s.split(",");
            float x = Float.parseFloat(ss[0]);
            float y = Float.parseFloat(ss[1]);
            float z = Float.parseFloat(ss[2]);
            return new Vector3f(x, y, z);
        } catch (Exception e) {
            return fallback;
        }
    }

    static Color parseColor(String colorString) {
        return Color.fromARGBHexString(colorString);
    }

    static NuminaModelSpecRegistry getReg() {
        return NuminaModelSpecRegistry.getInstance();
    }

    String specName(Identifier location) {
        String path = location.getPath();
        if (path.contains("/")) {
            path = location.getPath().substring(path.lastIndexOf("/") + 1);
        }
        return path;
    }
}
