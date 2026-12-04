package lehjr.numina.client.model.obj;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.resources.model.cuboid.ItemTransforms;
import net.minecraft.client.resources.model.geometry.BakedQuad;
import org.jspecify.annotations.Nullable;

import java.util.List;

public class OBJBakedCompositeModel {
    private final ImmutableMap<String, OBJBakedPart> bakedParts;
    private final TextureAtlasSprite particle;
    private final ItemTransforms transforms;

    public OBJBakedCompositeModel(
        TextureAtlasSprite particle,
        ImmutableMap<String, OBJBakedPart> bakedParts,
        ItemTransforms transforms) {
        this.bakedParts = bakedParts;
        this.particle = particle;
        this.transforms = transforms;
    }

    public List<BakedQuad> getAllQuads() {
        ImmutableList.Builder<BakedQuad> builder = ImmutableList.builder();
        for (OBJBakedPart part : bakedParts.values()) {
            builder.addAll(part.getQuads());
        }
        return builder.build();
    }

    public ItemTransforms getTransforms() {
        return transforms;
    }

    public TextureAtlasSprite getParticleIcon() {
        return particle;
    }

    @Nullable
    public OBJBakedPart getPart(String name) {
        return bakedParts.get(name);
    }
}
