package lehjr.powersuits.client.render.entity;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import lehjr.numina.common.base.NuminaLogger;
import lehjr.numina.common.constants.NuminaConstants;
import lehjr.numina.common.math.Color;
import lehjr.powersuits.client.event.ModelBakeEventHandler;
import lehjr.powersuits.common.entity.PlasmaBallEntity;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.RandomSource;
import net.neoforged.neoforge.common.util.Lazy;

import java.util.stream.IntStream;

public class PlasmaBoltEntityRenderer extends EntityRenderer<PlasmaBallEntity> {
    static final Color color1 = new Color(0.3F, 0.3F, 1F, 0.3F);
    static final Color color2 = new Color(0.4F, 0.4F, 1F, 0.5F);
    static final Color color3 = new Color(0.8F, 0.8F, 1F, 0.7F);
    static final Color color4 = new Color(1F, 1F, 1F, 0.9F);
    public static final Lazy<BakedModel> modelSphere = Lazy.of(() -> ModelBakeEventHandler.INSTANCE.getBakedItemModel(ModelBakeEventHandler.plasmaBall));
    protected static final RandomSource rand = RandomSource.create(42L);

    public PlasmaBoltEntityRenderer(EntityRendererProvider.Context renderManager) {
        super(renderManager);
    }

    @Override
    public void render(PlasmaBallEntity entityIn, float entityYaw, float partialTicks, PoseStack matrixStackIn, MultiBufferSource bufferIn, int packedLightIn) {
        super.render(entityIn, entityYaw, partialTicks, matrixStackIn, bufferIn, packedLightIn);
        float size = entityIn.getChargePercent();
        if (Float.compare(size, 0.0F) == 1) {
            renderPlasma(matrixStackIn, bufferIn, size);
        }
    }

    @Override
    public ResourceLocation getTextureLocation(PlasmaBallEntity entity) {
        return NuminaConstants.TEXTURE_WHITE;
    }

    public static void renderPlasma(PoseStack matrixStackIn, MultiBufferSource bufferIn, double size) {
        matrixStackIn.pushPose();
        float scalFactor = 3;
        float scale = (float) (size * 0.0625);
        matrixStackIn.scale(scale, scale, scale);

        for (int i : IntStream.range(0, 9).toArray()) {
            double angle1 = Math.random() * 2 * Math.PI;
            double angle2 = Math.random() * 2 * Math.PI;
            double angle3 = Math.random() * 2 * Math.PI;
            drawLightning(bufferIn, matrixStackIn,
                (float) (Math.cos(angle1) * 0.5), (float) (Math.sin(angle1) * 0.5), (float) (Math.cos(angle3) * 0.5),
                (float) (Math.cos(angle2) * 5), (float) (Math.sin(angle2) * 5), (float) (Math.sin(angle3) * 5),
                new Color(1F, 1F, 1F, 0.9F));
        }

        int millisPerCycle = 500;
        double timeScale = Math.cos((System.currentTimeMillis() % millisPerCycle) * 2.0 / millisPerCycle - 1.0);
        renderPlasmaBall(matrixStackIn, bufferIn, 4F * scalFactor, color1.withAlpha(0.15F));
        renderPlasmaBall(matrixStackIn, bufferIn, (float) (3 + timeScale / 2F) * scalFactor, color2.withAlpha(0.25F));
        renderPlasmaBall(matrixStackIn, bufferIn, (float) (2 + timeScale) * scalFactor, color3.withAlpha(0.4F));
        renderPlasmaBall(matrixStackIn, bufferIn, (float) (1 + timeScale) * scalFactor, color4.withAlpha(0.75F));

        matrixStackIn.popPose();
    }

    public static void drawLightning(
        MultiBufferSource bufferIn,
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
        for (int i : IntStream.range(1, segments).toArray()) {
            float t = (float) i / segments;
            px[i] = x1 + (x2 - x1) * t + (float) ((Math.random() - 0.5) * jitter);
            py[i] = y1 + (y2 - y1) * t + (float) ((Math.random() - 0.5) * jitter);
            pz[i] = z1 + (z2 - z1) * t + (float) ((Math.random() - 0.5) * jitter);
        }

        int argb = color.getARGBInt();
        float halfWidth = 0.04F;
        var matrix = poseStack.last().pose();
        VertexConsumer vertexConsumer = bufferIn.getBuffer(RenderType.lightning());

        for (int i : IntStream.range(0, segments).toArray()) {
            float ax = px[i], ay = py[i], az = pz[i];
            float bx = px[i + 1], by = py[i + 1], bz = pz[i + 1];

            vertexConsumer.addVertex(matrix, ax - halfWidth, ay, az).setColor(argb);
            vertexConsumer.addVertex(matrix, ax + halfWidth, ay, az).setColor(argb);
            vertexConsumer.addVertex(matrix, bx + halfWidth, by, bz).setColor(argb);
            vertexConsumer.addVertex(matrix, bx - halfWidth, by, bz).setColor(argb);

            vertexConsumer.addVertex(matrix, ax, ay - halfWidth, az).setColor(argb);
            vertexConsumer.addVertex(matrix, ax, ay + halfWidth, az).setColor(argb);
            vertexConsumer.addVertex(matrix, bx, by + halfWidth, bz).setColor(argb);
            vertexConsumer.addVertex(matrix, bx, by - halfWidth, bz).setColor(argb);
        }
    }

    static void renderPlasmaBall(PoseStack matrixStackIn, MultiBufferSource bufferIn, float scale, Color color) {
        matrixStackIn.pushPose();
        matrixStackIn.translate(0.5, 0.5, 0.5);
        matrixStackIn.scale(scale, scale, scale);
        renderSphere(bufferIn, getSphereRenderType(), matrixStackIn, 0x00F000F0, color);
        matrixStackIn.popPose();
    }

    private static RenderType getSphereRenderType() {
        return RenderType.entityTranslucentCull(NuminaConstants.TEXTURE_WHITE);
    }

    public static void renderSphere(MultiBufferSource bufferIn, RenderType rt, PoseStack matrixStackIn, int packedLightIn, Color color) {
        renderSphere(bufferIn, rt, matrixStackIn, packedLightIn, OverlayTexture.NO_OVERLAY, color);
    }

    public static void renderSphere(MultiBufferSource bufferIn, RenderType rt, PoseStack matrixStackIn, int packedLightIn, int overlay, Color color) {
        VertexConsumer bb = bufferIn.getBuffer(rt);
        BakedModel bakedModel = modelSphere.get();
        if (bakedModel == null) {
            NuminaLogger.logError("PlasmaBoltRenderer Render Sphere quads not yet implemented");
            return;
        }

        for (BakedQuad quad : bakedModel.getQuads(null, null, rand)) {
            bb.putBulkData(matrixStackIn.last(), quad, color.r, color.g, color.b, color.a, packedLightIn, overlay, true);
        }
    }
}
