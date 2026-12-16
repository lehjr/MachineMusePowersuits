package lehjr.numina.client.event;

import com.google.common.collect.ImmutableMap;
import lehjr.numina.client.model.helper.ModelSpecLoader;
import lehjr.numina.client.model.obj.OBJBakedCompositeModel;
import lehjr.numina.client.model.obj.OBJBakedPart;
import lehjr.numina.common.constants.NuminaConstants;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.block.dispatch.BlockModelRotation;
import net.minecraft.client.resources.model.ModelBaker;
import net.minecraft.client.resources.model.ModelDebugName;
import net.minecraft.client.resources.model.UnbakedModel;
import net.minecraft.client.resources.model.cuboid.ItemTransforms;
import net.minecraft.client.resources.model.geometry.QuadCollection;
import net.minecraft.client.resources.model.sprite.Material;
import net.minecraft.client.resources.model.sprite.TextureSlots;
import net.minecraft.resources.Identifier;
import net.minecraft.util.context.ContextMap;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ModelEvent;
import net.neoforged.neoforge.client.model.NeoForgeModelProperties;
import net.neoforged.neoforge.client.model.obj.ObjGeometry;
import net.neoforged.neoforge.client.model.obj.ObjLoader;
import net.neoforged.neoforge.client.model.standalone.StandaloneModelKey;
import net.neoforged.neoforge.client.model.standalone.UnbakedStandaloneModel;
import org.jspecify.annotations.Nullable;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

@EventBusSubscriber(modid = NuminaConstants.MOD_ID, value = Dist.CLIENT)
public class NuminaModelBakeEventHandler {
    private static final Set<Identifier> LOCATIONS = new HashSet<>();
    private static final List<Runnable> LOCATION_PROVIDERS = new ArrayList<>();
    private static final Map<Identifier, StandaloneModelKey<OBJBakedCompositeModel>> KEYS = new HashMap<>();

    public static void registerLocationProvider(Runnable provider) {
        LOCATION_PROVIDERS.add(provider);
    }

    @SubscribeEvent
    public static void onRegisterStandalone(ModelEvent.RegisterStandalone event) {
        LOCATIONS.clear();
        KEYS.clear();
        ModelSpecLoader.INSTANCE.parse();
        LOCATION_PROVIDERS.forEach(Runnable::run);

        for (Identifier location : LOCATIONS) {
            StandaloneModelKey<OBJBakedCompositeModel> key = new StandaloneModelKey<>(() -> location.toString());
            KEYS.put(location, key);
            event.register(key, new UnbakedObjCompositeModel(location));
        }
    }


    public static void addLocation(Identifier location) {
        LOCATIONS.add(location);
    }

    @Nullable
    public static OBJBakedCompositeModel getBakedItemModel(Identifier location) {
        StandaloneModelKey<OBJBakedCompositeModel> key = KEYS.get(location);
        if (key == null) {
            return null;
        }
        return Minecraft.getInstance().getModelManager().getStandaloneModel(key);
    }

    private record UnbakedObjCompositeModel(Identifier location) implements UnbakedStandaloneModel<OBJBakedCompositeModel> {
        @Override
        public void resolveDependencies(UnbakedModel.Resolver resolver) {
        }

        @Override
        public OBJBakedCompositeModel bake(ModelBaker baker, ModelDebugName debugName) {
            Identifier objLocation = location;
            boolean flipV = true;
            TextureSlots.Data.Builder slotBuilder = new TextureSlots.Data.Builder();

            if (!location.getPath().endsWith(".obj")) {
                Identifier jsonId = Identifier.fromNamespaceAndPath(
                    location.getNamespace(),
                    "models/" + location.getPath() + ".json"
                );
                try {
                    var resOpt = Minecraft.getInstance().getResourceManager().getResource(jsonId);
                    if (resOpt.isPresent()) {
                        try (var reader = resOpt.get().openAsReader()) {
                            var json = com.google.gson.JsonParser.parseReader(reader).getAsJsonObject();
                            if (json.has("model")) {
                                objLocation = Identifier.parse(json.get("model").getAsString());
                            }
                            if (json.has("flip_v")) {
                                flipV = json.get("flip_v").getAsBoolean();
                            }
                            if (json.has("textures") && json.get("textures").isJsonObject()) {
                                for (var entry : json.getAsJsonObject("textures").entrySet()) {
                                    String val = entry.getValue().getAsString();
                                    if (val.startsWith("#")) {
                                        slotBuilder.addReference(entry.getKey(), val.substring(1));
                                    } else {
                                        slotBuilder.addTexture(entry.getKey(), new Material(Identifier.parse(val), false));
                                    }
                                }
                            }
                        }
                    }
                } catch (Exception e) {
                    throw new RuntimeException("Failed to read OBJ wrapper JSON: " + jsonId, e);
                }
            }

            Identifier mtlLocation = Identifier.fromNamespaceAndPath(
                objLocation.getNamespace(),
                objLocation.getPath().replaceAll("\\.obj$", ".mtl")
            );
            Minecraft.getInstance().getResourceManager().getResource(mtlLocation).ifPresent(mtlRes -> {
                try (var reader = mtlRes.openAsReader()) {
                    String line;
                    while ((line = reader.readLine()) != null) {
                        line = line.trim();
                        if (line.startsWith("map_Kd ")) {
                            String tex = line.substring(7).trim();
                            String cleanTex = tex.startsWith("#") ? tex.substring(1) : tex;
                            if (cleanTex.contains(":")) {
                                slotBuilder.addTexture(cleanTex, new Material(Identifier.parse(cleanTex), false));
                            }
                        }
                    }
                } catch (Exception ignored) {
                }
            });

            TextureSlots slots = new TextureSlots.Resolver()
                .addLast(slotBuilder.build())
                .resolve(debugName);

            ObjGeometry geometry = ObjLoader.INSTANCE.loadGeometry(
                new ObjGeometry.Settings(objLocation, true, flipV, true, false, null)
            );
            ImmutableMap.Builder<String, OBJBakedPart> bakedParts = ImmutableMap.builder();

            Set<String> partNames = geometry.getRootComponentNames();
            for (String partName : partNames) {
                Map<String, Boolean> visibility = new HashMap<>();
                for (String other : partNames) {
                    visibility.put(other, other.equals(partName));
                }
                ContextMap properties = ContextMap.builder()
                    .set(NeoForgeModelProperties.PART_VISIBILITY, visibility)
                    .build();

                QuadCollection quads = geometry.bake(slots, baker, BlockModelRotation.IDENTITY, debugName, properties);
                bakedParts.put(partName, new OBJBakedPart(quads.getAll()));
            }

            var missingSprite = baker.materials().resolveSlot(slots, "particle", debugName).sprite();
            return new OBJBakedCompositeModel(missingSprite, bakedParts.build(), ItemTransforms.NO_TRANSFORMS);
        }
    }
}
