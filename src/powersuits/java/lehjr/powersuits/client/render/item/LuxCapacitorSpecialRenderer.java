package lehjr.powersuits.client.render.item;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.serialization.MapCodec;
import lehjr.numina.client.event.NuminaModelBakeEventHandler;
import lehjr.numina.client.model.obj.OBJBakedCompositeModel;
import lehjr.numina.client.model.obj.OBJBakedPart;
import lehjr.numina.common.base.NuminaLogger;
import lehjr.numina.common.capabilities.module.powermodule.IPowerModule;
import lehjr.numina.common.constants.ModuleProperties;
import lehjr.numina.common.math.Color;
import lehjr.numina.common.registration.NuminaCapabilities;
import lehjr.numina.common.utils.TagUtils;
import lehjr.powersuits.common.block.LuxCapacitorBlock;
import lehjr.powersuits.common.constants.MPSConstants;
import lehjr.powersuits.common.registration.MPSBlocks;
import net.minecraft.client.data.models.model.ModelLocationUtils;
import net.minecraft.client.model.geom.builders.UVPair;
import net.minecraft.client.renderer.Sheets;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.special.SpecialModelRenderer;
import net.minecraft.client.resources.model.geometry.BakedQuad;
import net.minecraft.resources.Identifier;
import net.minecraft.util.LightCoordsUtil;
import net.minecraft.world.item.ItemStack;
import org.joml.Vector3f;
import org.joml.Vector3fc;
import org.jspecify.annotations.Nullable;

import java.util.function.Consumer;

public class LuxCapacitorSpecialRenderer implements SpecialModelRenderer<Color> {
    public static final Identifier MODEL_ID = ModelLocationUtils.getModelLocation(MPSBlocks.LUX_CAPACITOR_BLOCK.get());

    public LuxCapacitorSpecialRenderer() {
    }

    @Override
    public Color extractArgument(ItemStack stack) {
        IPowerModule pm = NuminaCapabilities.getPowerModuleCapability(stack);
        if (pm != null) {
            float red = (float) pm.applyPropertyModifiers(ModuleProperties.RED_HUE);
            float green = (float) pm.applyPropertyModifiers(ModuleProperties.GREEN_HUE);
            float blue = (float) pm.applyPropertyModifiers(ModuleProperties.BLUE_HUE);
            float alpha = (float) pm.applyPropertyModifiers(ModuleProperties.OPACITY);
            return new Color(red, green, blue, alpha);
        }
        return TagUtils.getColorOrDefault(stack, LuxCapacitorBlock.defaultColor);
    }

    @Override
    public void submit(@Nullable Color lensColor, PoseStack poseStack, SubmitNodeCollector collector, int packedLight, int packedOverlay, boolean hasFoil, int outlineColor) {
        OBJBakedCompositeModel model = NuminaModelBakeEventHandler.getBakedItemModel(MODEL_ID);
        if (model == null) {
            NuminaLogger.logDebug("No model found for " + MODEL_ID);

            return;
        }
        Color color = lensColor != null ? lensColor : LuxCapacitorBlock.defaultColor;

        collector.submitCustomGeometry(poseStack, Sheets.translucentBlockItemSheet(), (pose, consumer) -> {
            renderPart(model.getPart("lightBaseLower"), pose, consumer, -1, packedLight, packedOverlay);
            renderPart(model.getPart("lightBaseUpper"), pose, consumer, -1, packedLight, packedOverlay);
            renderPart(model.getPart("lightlens"), pose, consumer, color.getARGBInt(), LightCoordsUtil.FULL_BRIGHT, packedOverlay);
        });
    }

    public static void renderPart(
        @Nullable OBJBakedPart part,
        PoseStack.Pose pose,
        VertexConsumer consumer,
        int argbColor,
        int light,
        int overlay
    ) {
        if (part == null) {
            return;
        }
        for (BakedQuad quad : part.getQuads()) {
            Vector3fc normal = quad.direction().getUnitVec3f();
            for (int v = 0; v < 4; v++) {
                Vector3fc pos = quad.position(v);
                long uv = quad.packedUV(v);
                consumer.addVertex(pose, pos.x(), pos.y(), pos.z())
                    .setColor(argbColor)
                    .setUv(UVPair.unpackU(uv), UVPair.unpackV(uv))
                    .setOverlay(overlay)
                    .setLight(light)
                    .setNormal(pose, normal.x(), normal.y(), normal.z());
            }
        }
    }

    @Override
    public void getExtents(Consumer<Vector3fc> output) {
        output.accept(new Vector3f(0.0F, 0.0F, 0.0F));
        output.accept(new Vector3f(1.0F, 1.0F, 1.0F));
    }

    public record Unbaked() implements SpecialModelRenderer.Unbaked<Color> {
        public static final MapCodec<Unbaked> MAP_CODEC = MapCodec.unit(Unbaked::new);

        @Override
        public SpecialModelRenderer<Color> bake(BakingContext context) {
            return new LuxCapacitorSpecialRenderer();
        }

        @Override
        public MapCodec<Unbaked> type() {
            return MAP_CODEC;
        }
    }
}
