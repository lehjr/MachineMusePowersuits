package lehjr.powersuits.client.render.entity;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.QuadInstance;
import lehjr.numina.common.base.NuminaLogger;
import lehjr.numina.common.constants.NuminaConstants;
import lehjr.numina.common.math.Color;
import lehjr.powersuits.client.event.MPSModelBakeEventHandler;
import lehjr.powersuits.common.entity.PlasmaBallEntity;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.resources.model.geometry.BakedQuad;
import net.minecraft.client.resources.model.geometry.QuadCollection;

import javax.annotation.Nullable;

public class PlasmaBoltEntityRenderer extends EntityRenderer<PlasmaBallEntity, PlasmaBoltEntityRenderer.PlasmaBoltRenderState> {
    static final Color color1 = new Color(0.3F, 0.3F, 1F, 0.3F);
    static final Color color2 = new Color(0.4F, 0.4F, 1F, 0.5F);
    static final Color color3 = new Color(0.8F, 0.8F, 1F, 0.7F);
    static final Color color4 = new Color(1F, 1F, 1F, 0.9F);
    private static @Nullable QuadCollection modelSphere;

    private static @Nullable QuadCollection getSphereModel() {
        if (modelSphere == null) {
            modelSphere = MPSModelBakeEventHandler.getBakedModel(MPSModelBakeEventHandler.plasmaBall);
        }
        return modelSphere;
    }
    public PlasmaBoltEntityRenderer(EntityRendererProvider.Context context) {
        super(context);
    }

    @Override
    public PlasmaBoltRenderState createRenderState() {
        return new PlasmaBoltRenderState();
    }

    @Override
    public void extractRenderState(PlasmaBallEntity entity, PlasmaBoltRenderState renderState, float partialTick) {
        super.extractRenderState(entity, renderState, partialTick);
        renderState.chargePercent = entity.getChargePercent();
    }

    @Override
    public void submit(
        PlasmaBoltRenderState renderState,
        PoseStack poseStack,
        SubmitNodeCollector submitNodeCollector,
        CameraRenderState cameraRenderState
    ) {
        super.submit(renderState, poseStack, submitNodeCollector, cameraRenderState);
        if (renderState.chargePercent > 0) {
            renderPlasma(poseStack, submitNodeCollector, renderState.chargePercent);
        }
    }

    public static void renderPlasma(PoseStack matrixStackIn, SubmitNodeCollector submitNodeCollector, double size) {
        matrixStackIn.pushPose();
        float scaleFactor = 3.0F;
        float scale = (float) (size * 0.0625);
        matrixStackIn.scale(scale, scale, scale);

        // Lightning renderer
        for (int i = 0; i != 9; i++) {
            double angle1 = Math.random() * 2 * Math.PI;
            double angle2 = Math.random() * 2 * Math.PI;
            double angle3 = Math.random() * 2 * Math.PI;
            drawLightning(submitNodeCollector, matrixStackIn,
                (float) (Math.cos(angle1) * 0.5), (float) (Math.sin(angle1) * 0.5), (float) (Math.cos(angle3) * 0.5),
                (float) (Math.cos(angle2) * 5), (float) (Math.sin(angle2) * 5), (float) (Math.sin(angle3) * 5),
                new Color(1F, 1F, 1F, 0.9F));
        }

        // Spheres
        int millisPerCycle = 500;
        double timeScale = Math.cos((System.currentTimeMillis() % millisPerCycle) * 2.0 / millisPerCycle - 1.0);
        renderPlasmaBall(matrixStackIn, submitNodeCollector, 4F * scaleFactor, color1.withAlpha(0.15F));
        renderPlasmaBall(matrixStackIn, submitNodeCollector, (float) (3 + timeScale / 2F) * scaleFactor, color2.withAlpha(0.25F));
        renderPlasmaBall(matrixStackIn, submitNodeCollector, (float) (2 + timeScale) * scaleFactor, color3.withAlpha(0.4F));
        renderPlasmaBall(matrixStackIn, submitNodeCollector, (float) (1 + timeScale) * scaleFactor, color4.withAlpha(0.75F));

        matrixStackIn.popPose();
    }

    static void renderPlasmaBall(PoseStack matrixStackIn, SubmitNodeCollector submitNodeCollector, float scale, Color color) {
        matrixStackIn.pushPose();
        matrixStackIn.translate(0.5, 0.5, 0.5);
        matrixStackIn.scale(scale, scale, scale);
        renderSphere(submitNodeCollector, getSphereRenderType(), matrixStackIn, 0x00F000F0, color);
        matrixStackIn.popPose();
    }

    private static RenderType getSphereRenderType() {
        return RenderTypes.entityTranslucentCull(NuminaConstants.TEXTURE_WHITE);
    }

    public static void renderSphere(SubmitNodeCollector submitNodeCollector, RenderType rt, PoseStack matrixStackIn, int packedLightIn, Color color) {
        renderSphere(submitNodeCollector, rt, matrixStackIn, packedLightIn, OverlayTexture.NO_OVERLAY, color);
    }

    public static void renderSphere(SubmitNodeCollector submitNodeCollector, RenderType rt, PoseStack matrixStackIn, int packedLightIn, int overlay, Color color) {
        QuadCollection sphere = getSphereModel();
        if (sphere == null) {
            NuminaLogger.logError("PlasmaBoltRenderer Render Sphere quads not yet loaded");
            return;
        }
        submitNodeCollector.submitCustomGeometry(matrixStackIn, rt, (pose, vertexConsumer) -> {
            QuadInstance instance = new QuadInstance();
            instance.setColor(color.getARGBInt());
            instance.setLightCoords(packedLightIn);
            instance.setOverlayCoords(overlay);
            for (BakedQuad quad : sphere.getAll()) {
                vertexConsumer.putBakedQuad(pose, quad, instance);
            }
        });
    }

    public static void drawLightning(
        SubmitNodeCollector submitNodeCollector,
        PoseStack poseStack,
        float x1, float y1, float z1,
        float x2, float y2, float z2,
        Color color
    ) {
        int segments = 6;
        float[] px = new float[segments + 1];
        float[] py = new float[segments + 1];
        float[] pz = new float[segments + 1];

        px[0] = x1;
        py[0] = y1;
        pz[0] = z1;
        px[segments] = x2;
        py[segments] = y2;
        pz[segments] = z2;

        float jitter = 0.25F;
        for (int i = 1; i != segments; i++) {
            float t = (float) i / segments;
            px[i] = x1 + (x2 - x1) * t + (float) ((Math.random() - 0.5) * jitter);
            py[i] = y1 + (y2 - y1) * t + (float) ((Math.random() - 0.5) * jitter);
            pz[i] = z1 + (z2 - z1) * t + (float) ((Math.random() - 0.5) * jitter);
        }

        int argb = color.getARGBInt();
        float halfWidth = 0.04F;

        submitNodeCollector.submitCustomGeometry(poseStack, RenderTypes.lightning(), (pose, vertexConsumer) -> {
            for (int i = 0; i != segments; i++) {
                float ax = px[i], ay = py[i], az = pz[i];
                float bx = px[i + 1], by = py[i + 1], bz = pz[i + 1];

                // Perpendicular ribbon quad in XY and XZ so the bolt has thickness from any angle
                vertexConsumer.addVertex(pose, ax - halfWidth, ay, az).setColor(argb);
                vertexConsumer.addVertex(pose, ax + halfWidth, ay, az).setColor(argb);
                vertexConsumer.addVertex(pose, bx + halfWidth, by, bz).setColor(argb);
                vertexConsumer.addVertex(pose, bx - halfWidth, by, bz).setColor(argb);

                vertexConsumer.addVertex(pose, ax, ay - halfWidth, az).setColor(argb);
                vertexConsumer.addVertex(pose, ax, ay + halfWidth, az).setColor(argb);
                vertexConsumer.addVertex(pose, bx, by + halfWidth, bz).setColor(argb);
                vertexConsumer.addVertex(pose, bx, by - halfWidth, bz).setColor(argb);
            }
        });
    }

    public static class PlasmaBoltRenderState extends EntityRenderState {
        public float chargePercent;
    }
}
