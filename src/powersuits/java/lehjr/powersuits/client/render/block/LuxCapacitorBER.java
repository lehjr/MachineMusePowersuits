package lehjr.powersuits.client.render.block;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import lehjr.numina.client.event.NuminaModelBakeEventHandler;
import lehjr.numina.client.model.obj.OBJBakedCompositeModel;
import lehjr.powersuits.client.render.item.LuxCapacitorSpecialRenderer;
import lehjr.powersuits.common.block.LuxCapacitorBlock;
import lehjr.powersuits.common.blockentity.LuxCapacitorBlockEntity;
import net.minecraft.client.renderer.Sheets;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.core.Direction;
import net.minecraft.util.LightCoordsUtil;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;

public class LuxCapacitorBER implements BlockEntityRenderer<LuxCapacitorBlockEntity, LuxCapacitorBER.LuxCapacitorRenderState> {

    public LuxCapacitorBER(BlockEntityRendererProvider.Context context) {
    }

    @Override
    public LuxCapacitorRenderState createRenderState() {
        return new LuxCapacitorRenderState();
    }

    @Override
    public void extractRenderState(
        LuxCapacitorBlockEntity blockEntity,
        LuxCapacitorRenderState renderState,
        float partialTick,
        Vec3 cameraPosition,
        ModelFeatureRenderer.CrumblingOverlay breakProgress
    ) {
        BlockEntityRenderer.super.extractRenderState(blockEntity, renderState, partialTick, cameraPosition, breakProgress);
        renderState.facing = blockEntity.getBlockState().getValue(LuxCapacitorBlock.FACING);
        renderState.lensColor = blockEntity.getStoredColor().getARGBInt();
    }

    @Override
    public void submit(
        LuxCapacitorRenderState renderState,
        PoseStack poseStack,
        SubmitNodeCollector submitNodeCollector,
        CameraRenderState cameraRenderState
    ) {
        OBJBakedCompositeModel model = NuminaModelBakeEventHandler.getBakedItemModel(LuxCapacitorSpecialRenderer.MODEL_ID);
        if (model == null) {
            return;
        }

        poseStack.pushPose();
        poseStack.translate(0.5F, 0.5F, 0.5F);
        switch (renderState.facing) {
        case DOWN -> poseStack.mulPose(Axis.XP.rotationDegrees(-270.0F).get(new Matrix4f()));
        case UP -> poseStack.mulPose(Axis.XP.rotationDegrees(-90.0F).get(new Matrix4f()));
        case NORTH -> poseStack.mulPose(Axis.YP.rotationDegrees(-180.0F).get(new Matrix4f()));
        case EAST -> poseStack.mulPose(Axis.YP.rotationDegrees(-270.0F).get(new Matrix4f()));
        case WEST -> poseStack.mulPose(Axis.YP.rotationDegrees(-90.0F).get(new Matrix4f()));
        case SOUTH -> {
        }
        }
        poseStack.translate(-0.5F, -0.5F, -0.5F);

        final int color = renderState.lensColor;
        submitNodeCollector.submitCustomGeometry(poseStack, Sheets.translucentBlockItemSheet(), (pose, consumer) -> {
            LuxCapacitorSpecialRenderer.renderPart(
                model.getPart("lightlens"),
                pose,
                consumer,
                color,
                LightCoordsUtil.FULL_BRIGHT,
                OverlayTexture.NO_OVERLAY
            );
        });
        poseStack.popPose();
    }

    public static class LuxCapacitorRenderState extends BlockEntityRenderState {
        public Direction facing = Direction.UP;
        public int lensColor = LuxCapacitorBlock.defaultColor.getARGBInt();
    }
}
