package lehjr.numina.client.event;

import com.google.common.collect.ImmutableMap;
import lehjr.numina.client.model.helper.ModelSpecLoader;
import lehjr.numina.client.model.obj.OBJBakedCompositeModel;
import lehjr.numina.client.model.obj.OBJBakedPart;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.block.dispatch.BlockModelRotation;
import net.minecraft.client.resources.model.ModelBaker;
import net.minecraft.client.resources.model.ModelDebugName;
import net.minecraft.client.resources.model.UnbakedModel;
import net.minecraft.client.resources.model.cuboid.ItemTransforms;
import net.minecraft.client.resources.model.geometry.QuadCollection;
import net.minecraft.client.resources.model.sprite.TextureSlots;
import net.minecraft.resources.Identifier;
import net.minecraft.util.context.ContextMap;
import net.neoforged.neoforge.client.event.ModelEvent;
import net.neoforged.neoforge.client.model.NeoForgeModelProperties;
import net.neoforged.neoforge.client.model.obj.ObjGeometry;
import net.neoforged.neoforge.client.model.obj.ObjLoader;
import net.neoforged.neoforge.client.model.standalone.StandaloneModelKey;
import net.neoforged.neoforge.client.model.standalone.UnbakedStandaloneModel;
import org.jspecify.annotations.Nullable;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import lehjr.numina.client.model.helper.ModelSpecLoader;
import lehjr.numina.client.model.obj.OBJBakedCompositeModel;
import lehjr.numina.common.constants.NuminaConstants;
import net.minecraft.resources.Identifier;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ModelEvent;
import net.neoforged.neoforge.client.model.standalone.StandaloneModelKey;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

@EventBusSubscriber(modid = NuminaConstants.MOD_ID, value = Dist.CLIENT)
public class ModelBakeEventHandler {
    private static final Set<Identifier> LOCATIONS = new HashSet<>();
    private static final Map<Identifier, StandaloneModelKey<OBJBakedCompositeModel>> KEYS = new HashMap<>();

    @SubscribeEvent
    public static void onRegisterStandalone(ModelEvent.RegisterStandalone event) {
        LOCATIONS.clear();
        KEYS.clear();
        ModelSpecLoader.INSTANCE.parse();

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
            ObjGeometry geometry = ObjLoader.INSTANCE.loadGeometry(
                new ObjGeometry.Settings(location, true, true, true, false, null)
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

                QuadCollection quads = geometry.bake(TextureSlots.EMPTY, baker, BlockModelRotation.IDENTITY, debugName, properties);
                bakedParts.put(partName, new OBJBakedPart(quads.getAll()));
            }

            var missingSprite = baker.materials().resolveSlot(TextureSlots.EMPTY, "particle", debugName).sprite();
            return new OBJBakedCompositeModel(missingSprite, bakedParts.build(), ItemTransforms.NO_TRANSFORMS);
        }
    }
}
