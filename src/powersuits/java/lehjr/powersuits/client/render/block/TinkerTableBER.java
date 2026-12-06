package lehjr.powersuits.client.render.block;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import lehjr.powersuits.client.model.block.TinkerTableModel;
import lehjr.powersuits.common.block.TinkerTable;
import lehjr.powersuits.common.blockentity.TinkerTableBlockEntity;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.core.Direction;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.jspecify.annotations.Nullable;

public class TinkerTableBER implements BlockEntityRenderer<TinkerTableBlockEntity, TinkerTableBER.TinkerTableRenderState> {
    private final TinkerTableModel model;

    public TinkerTableBER(BlockEntityRendererProvider.Context context) {
        this.model = new TinkerTableModel(TinkerTableModel.createLayer().bakeRoot());
    }

    @Override
    public TinkerTableRenderState createRenderState() {
        return new TinkerTableRenderState();
    }

    @Override
    public void extractRenderState(
        TinkerTableBlockEntity blockEntity,
        TinkerTableRenderState renderState,
        float partialTick,
        Vec3 cameraPosition,
        ModelFeatureRenderer.CrumblingOverlay breakProgress
    ) {
        BlockEntityRenderer.super.extractRenderState(blockEntity, renderState, partialTick, cameraPosition, breakProgress);
        renderState.facing = blockEntity.getBlockState().getValue(TinkerTable.FACING);
    }

    @Override
    public void submit(
        TinkerTableRenderState renderState,
        PoseStack poseStack,
        SubmitNodeCollector submitNodeCollector,
        CameraRenderState cameraRenderState
    ) {
        poseStack.pushPose();
        switch (renderState.facing) {
        case EAST -> {
            poseStack.mulPose(Axis.YP.rotationDegrees(180f).get(new Matrix4f()));
            poseStack.translate(-1, 0, -1);
        }
        case SOUTH -> {
            poseStack.mulPose(Axis.YP.rotationDegrees(90f).get(new Matrix4f()));
            poseStack.translate(-1, 0, 0);
        }
        case NORTH -> {
            poseStack.mulPose(Axis.YP.rotationDegrees(270f).get(new Matrix4f()));
            poseStack.translate(0, 0, -1);
        }
        default -> {
        }
        }

        final int packedLight = renderState.lightCoords;
        submitNodeCollector.submitCustomGeometry(
            poseStack,
            RenderTypes.itemTranslucent(TinkerTableModel.TEXTURE),
            (pose, consumer) -> {
                PoseStack customStack = new PoseStack();
                customStack.last().pose().set(pose.pose());
                customStack.last().normal().set(pose.normal());
                this.model.renderModel(customStack, consumer, packedLight, OverlayTexture.NO_OVERLAY, -1);
            }
        );
        poseStack.popPose();
    }

    public static class TinkerTableRenderState extends BlockEntityRenderState {
        public Direction facing = Direction.WEST;
    }
}
