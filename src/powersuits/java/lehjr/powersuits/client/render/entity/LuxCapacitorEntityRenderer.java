package lehjr.powersuits.client.render.entity;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import lehjr.numina.common.math.Color;
import lehjr.numina.common.utils.TagUtils;
import lehjr.powersuits.common.constants.MPSConstants;
import lehjr.powersuits.common.constants.MPSRegistryNames;
import lehjr.powersuits.common.entity.LuxCapacitorEntity;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.item.ItemModelResolver;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import org.joml.Matrix4f;

public class LuxCapacitorEntityRenderer extends EntityRenderer<LuxCapacitorEntity, LuxCapacitorEntityRenderer.LuxCapacitorRenderState> {
    private final ItemModelResolver itemModelResolver;

    public LuxCapacitorEntityRenderer(EntityRendererProvider.Context context) {
        super(context);
        this.itemModelResolver = context.getItemModelResolver();
    }

    private static ItemStack getStack(Color color) {
        ItemStack stack = new ItemStack(BuiltInRegistries.ITEM.getValue(MPSRegistryNames.LUX_CAPACITOR));
        return TagUtils.setColor(stack, color);
    }

    @Override
    public LuxCapacitorRenderState createRenderState() {
        return new LuxCapacitorRenderState();
    }

    @Override
    public void extractRenderState(LuxCapacitorEntity entity, LuxCapacitorRenderState renderState, float partialTick) {
        super.extractRenderState(entity, renderState, partialTick);
        int time = (int) (System.currentTimeMillis() % 360L);
        renderState.spinDegrees = time * 0.5F;

        ItemStack stack = getStack(entity.getColor());
        this.itemModelResolver.updateForNonLiving(renderState.item, stack, ItemDisplayContext.GROUND, entity);
    }

    @Override
    public void submit(
        LuxCapacitorRenderState renderState,
        PoseStack poseStack,
        SubmitNodeCollector submitNodeCollector,
        CameraRenderState cameraRenderState
    ) {
        poseStack.pushPose();
        poseStack.mulPose(Axis.YP.rotationDegrees(renderState.spinDegrees).get(new Matrix4f()));
        poseStack.scale(1.8F, 1.8F, 1.8F);

        renderState.item.submit(
            poseStack,
            submitNodeCollector,
            renderState.lightCoords,
            OverlayTexture.NO_OVERLAY,
            renderState.outlineColor
        );
        poseStack.popPose();
        super.submit(renderState, poseStack, submitNodeCollector, cameraRenderState);
    }

    public static class LuxCapacitorRenderState extends EntityRenderState {
        public float spinDegrees;
        public final ItemStackRenderState item = new ItemStackRenderState();
    }
}
