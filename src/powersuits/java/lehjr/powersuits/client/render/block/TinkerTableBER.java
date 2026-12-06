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

        // Periodic electric lightning arcs around the floating cube
        long timeBucket = System.currentTimeMillis() / 120L;
        java.util.Random arcRandom = new java.util.Random(timeBucket ^ renderState.blockPos.asLong());
        if (arcRandom.nextInt(3) != 0) {
            submitNodeCollector.submitCustomGeometry(
                poseStack,
                RenderTypes.lightning(),
                (pose, consumer) -> renderCubeLightning(pose, consumer, arcRandom)
            );
        }
        poseStack.popPose();
    }

    private static void renderCubeLightning(PoseStack.Pose pose, com.mojang.blaze3d.vertex.VertexConsumer consumer, java.util.Random random) {
        int boltCount = 1 + random.nextInt(2);
        for (int b = 0; b < boltCount; b++) {
            // Start near the cube center and arc outward toward the holographic screens/frame
            float x1 = 0.5F + (random.nextFloat() - 0.5F) * 0.14F;
            float y1 = 1.05F + (random.nextFloat() - 0.5F) * 0.14F;
            float z1 = 0.5F + (random.nextFloat() - 0.5F) * 0.14F;

            float x2 = 0.5F + (random.nextFloat() - 0.5F) * 0.55F;
            float y2 = 0.95F + (random.nextFloat() - 0.35F) * 0.45F;
            float z2 = 0.5F + (random.nextFloat() - 0.5F) * 0.55F;

            drawLightningBolt(pose, consumer, x1, y1, z1, x2, y2, z2, 5, 0.045F, 0.012F, random);
        }
    }

    private static void drawLightningBolt(
        PoseStack.Pose pose,
        com.mojang.blaze3d.vertex.VertexConsumer consumer,
        float x1, float y1, float z1,
        float x2, float y2, float z2,
        int segments,
        float jitter,
        float halfWidth,
        java.util.Random random
    ) {
        float prevX = x1;
        float prevY = y1;
        float prevZ = z1;

        for (int i = 1; i <= segments; i++) {
            float t = (float) i / segments;
            float nextX = x1 + (x2 - x1) * t;
            float nextY = y1 + (y2 - y1) * t;
            float nextZ = z1 + (z2 - z1) * t;

            if (i < segments) {
                nextX += (random.nextFloat() - 0.5F) * jitter;
                nextY += (random.nextFloat() - 0.5F) * jitter;
                nextZ += (random.nextFloat() - 0.5F) * jitter;
            }

            // Two crossed ribbon quads per segment so the bolt is visible from every angle
            // Cyan-green MachineMuse energy tint (R=90, G=255, B=210, A=210)
            emitRibbonSegment(pose, consumer, prevX, prevY, prevZ, nextX, nextY, nextZ, halfWidth, 0.0F, 90, 255, 210, 210);
            emitRibbonSegment(pose, consumer, prevX, prevY, prevZ, nextX, nextY, nextZ, 0.0F, halfWidth, 90, 255, 210, 210);

            prevX = nextX;
            prevY = nextY;
            prevZ = nextZ;
        }
    }

    private static void emitRibbonSegment(
        PoseStack.Pose pose,
        com.mojang.blaze3d.vertex.VertexConsumer consumer,
        float x1, float y1, float z1,
        float x2, float y2, float z2,
        float ox, float oz,
        int r, int g, int b, int a
    ) {
        consumer.addVertex(pose, x1 - ox, y1, z1 - oz).setColor(r, g, b, a);
        consumer.addVertex(pose, x1 + ox, y1, z1 + oz).setColor(r, g, b, a);
        consumer.addVertex(pose, x2 + ox, y2, z2 + oz).setColor(r, g, b, a);
        consumer.addVertex(pose, x2 - ox, y2, z2 - oz).setColor(r, g, b, a);
    }

    public static class TinkerTableRenderState extends BlockEntityRenderState {
        public Direction facing = Direction.WEST;
    }
}
