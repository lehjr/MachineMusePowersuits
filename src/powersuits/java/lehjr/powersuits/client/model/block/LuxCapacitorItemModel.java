package lehjr.powersuits.client.model.block;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import lehjr.numina.common.capabilities.module.powermodule.IPowerModule;
import lehjr.numina.common.constants.ModuleProperties;
import lehjr.numina.common.math.Color;
import lehjr.numina.common.registration.NuminaCapabilities;
import lehjr.numina.common.utils.TagUtils;
import lehjr.powersuits.common.block.LuxCapacitorBlock;
import lehjr.powersuits.common.constants.MPSConstants;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.block.dispatch.BlockModelRotation;
import net.minecraft.client.renderer.item.ItemModel;
import net.minecraft.client.renderer.item.ItemModelResolver;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.client.renderer.item.ModelRenderProperties;
import net.minecraft.client.resources.model.ModelBaker;
import net.minecraft.client.resources.model.ResolvedModel;
import net.minecraft.client.resources.model.geometry.ItemQuads;
import net.minecraft.client.resources.model.geometry.QuadCollection;
import net.minecraft.client.resources.model.sprite.TextureSlots;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.ItemOwner;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.Nullable;
import org.joml.Matrix4fc;

/**
 * 26.3 ItemModel replacement for LuxCapacitorModelWrapper.
 * Register Unbaked.MAP_CODEC in RegisterItemModelsEvent.
 */
public class LuxCapacitorItemModel implements ItemModel {
    private final ItemQuads quads;
    private final ModelRenderProperties properties;

    public LuxCapacitorItemModel(ItemQuads quads, ModelRenderProperties properties) {
        this.quads = quads;
        this.properties = properties;
    }

    @Override
    public void update(
        ItemStackRenderState state,
        ItemStack stack,
        ItemModelResolver resolver,
        ItemDisplayContext displayContext,
        @Nullable ClientLevel level,
        @Nullable ItemOwner owner,
        int seed
    ) {
        state.appendModelIdentityElement(this);

        Color color;
        IPowerModule pm = stack.getCapability(NuminaCapabilities.Module.POWER_MODULE);
        if (pm != null) {
            float red = (float) pm.applyPropertyModifiers(ModuleProperties.RED_HUE);
            float green = (float) pm.applyPropertyModifiers(ModuleProperties.GREEN_HUE);
            float blue = (float) pm.applyPropertyModifiers(ModuleProperties.BLUE_HUE);
            float alpha = (float) pm.applyPropertyModifiers(ModuleProperties.OPACITY);
            color = new Color(red, green, blue, alpha);
        } else {
            color = TagUtils.getColorOrDefault(stack, LuxCapacitorBlock.defaultColor);
        }
        state.appendModelIdentityElement(color.getARGBInt());

        ItemStackRenderState.LayerRenderState layer = state.newLayer();
        layer.tintLayers().add(color.getARGBInt());
        this.properties.applyToLayer(layer, displayContext);
        layer.setQuads(this.quads);
    }

    public record Unbaked(Identifier model) implements ItemModel.Unbaked {
        public static final MapCodec<Unbaked> MAP_CODEC = RecordCodecBuilder.mapCodec(instance ->
            instance.group(
                Identifier.CODEC.fieldOf("model").forGetter(Unbaked::model)
            ).apply(instance, Unbaked::new)
        );

        @Override
        public MapCodec<? extends ItemModel.Unbaked> type() {
            return MAP_CODEC;
        }

        @Override
        public void resolveDependencies(Resolver resolver) {
            resolver.markDependency(this.model);
        }

        @Override
        public ItemModel bake(BakingContext context, Matrix4fc transformation) {
            ModelBaker baker = context.blockModelBaker();
            ResolvedModel resolved = baker.getModel(this.model);
            TextureSlots textureSlots = resolved.getTopTextureSlots();
            ModelRenderProperties props = ModelRenderProperties.fromResolvedModel(baker, resolved, textureSlots);
            QuadCollection bakedQuads = resolved.bakeTopGeometry(textureSlots, baker, BlockModelRotation.IDENTITY);
            ItemQuads itemQuads = ItemQuads.split(bakedQuads.getAll());
            return new LuxCapacitorItemModel(itemQuads, props);
        }
    }
}
