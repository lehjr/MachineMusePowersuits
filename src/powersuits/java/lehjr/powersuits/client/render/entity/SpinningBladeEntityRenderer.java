package lehjr.powersuits.client.render.entity;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import lehjr.powersuits.common.constants.MPSConstants;
import lehjr.powersuits.common.entity.SpinningBladeEntity;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.item.ItemModelResolver;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import org.joml.Matrix4f;

public class SpinningBladeEntityRenderer extends EntityRenderer<SpinningBladeEntity, SpinningBladeEntityRenderer.SpinningBladeRenderState> {
    public static final Identifier textureLocation = Identifier.parse(MPSConstants.TEXTURE_PREFIX + "item/module/weapon/spinningblade.png");
    private final ItemModelResolver itemModelResolver;

    public SpinningBladeEntityRenderer(EntityRendererProvider.Context context) {
        super(context);
        this.itemModelResolver = context.getItemModelResolver();
        this.shadowRadius = 0.15F;
        this.shadowStrength = 0.75F;
    }

    @Override
    public SpinningBladeRenderState createRenderState() {
        return new SpinningBladeRenderState();
    }

    @Override
    public void extractRenderState(SpinningBladeEntity entity, SpinningBladeRenderState renderState, float partialTick) {
        super.extractRenderState(entity, renderState, partialTick);
        renderState.yRot = entity.getYRot(partialTick);
        renderState.xRot = entity.getXRot(partialTick);
        int time = (int) (System.currentTimeMillis() % 360L);
        renderState.spinDegrees = time * -0.5F;

        ItemStack stack = new ItemStack(BuiltInRegistries.ITEM.getValue(MPSConstants.BLADE_LAUNCHER_MODULE));
        this.itemModelResolver.updateForNonLiving(renderState.item, stack, ItemDisplayContext.NONE, entity);
    }

    @Override
    public void submit(
        SpinningBladeRenderState renderState,
        PoseStack poseStack,
        SubmitNodeCollector submitNodeCollector,
        CameraRenderState cameraRenderState
    ) {
        poseStack.pushPose();
        poseStack.mulPose(Axis.YP.rotationDegrees(renderState.yRot - 90.0F).get(new Matrix4f()));
        poseStack.mulPose(Axis.ZP.rotationDegrees(renderState.xRot).get(new Matrix4f()));
        poseStack.mulPose(Axis.YP.rotationDegrees(renderState.spinDegrees).get(new Matrix4f()));
        poseStack.mulPose(Axis.XP.rotationDegrees(90.0F).get(new Matrix4f()));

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

    public static class SpinningBladeRenderState extends EntityRenderState {
        public float yRot;
        public float xRot;
        public float spinDegrees;
        public final ItemStackRenderState item = new ItemStackRenderState();
    }
}
