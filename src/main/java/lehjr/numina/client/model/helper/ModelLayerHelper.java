package lehjr.numina.client.model.helper;

import lehjr.numina.client.render.item.NuminaArmorLayer;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.HumanoidArmorLayer;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;

import java.util.ArrayList;
import java.util.List;

public class ModelLayerHelper {
    @SuppressWarnings({ "unchecked", "rawtypes" })
    public static <T extends LivingEntity, S extends LivingEntityRenderState, M extends EntityModel<? super S>> void addCustomLayers(EntityType<?> type,
        LivingEntityRenderer<T, S, M> renderer, EntityRendererProvider.Context context) {
        if (!(renderer.getModel() instanceof HumanoidModel<?>)) {
            return;
        }

        List<RenderLayer<S, M>> layersToAdd = new ArrayList<>();
        for (RenderLayer<S, M> layerRenderer : renderer.layers) {
            if (layerRenderer != null && layerRenderer.getClass() == HumanoidArmorLayer.class) {
                layersToAdd.add((RenderLayer<S, M>) new NuminaArmorLayer<>((RenderLayerParent) renderer, context.getModelSet()));
                break;
            }
        }

        for (RenderLayer<S, M> layer : layersToAdd) {
            renderer.addLayer(layer);
        }
    }
}

