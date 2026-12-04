package lehjr.numina.client.render.item;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.serialization.MapCodec;
import lehjr.numina.common.constants.NuminaConstants;
import net.minecraft.client.model.geom.EntityModelSet;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.model.object.armorstand.ArmorStandArmorModel;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.special.NoDataSpecialModelRenderer;
import net.minecraft.client.renderer.special.SpecialModelRenderer;
import org.joml.Vector3fc;

import java.util.function.Consumer;

public class NuminaArmorStandItemRenderer implements NoDataSpecialModelRenderer {
    private final ArmorStandArmorModel model;

    public NuminaArmorStandItemRenderer(EntityModelSet modelSet) {
        this.model = new ArmorStandArmorModel(modelSet.bakeLayer(ModelLayers.ARMOR_STAND));
    }

    @Override
    public void submit(
        PoseStack poseStack,
        SubmitNodeCollector nodeCollector,
        int packedLight,
        int packedOverlay,
        boolean hasFoil,
        int outlineColor
    ) {
        poseStack.pushPose();
        poseStack.scale(1.0F, -1.0F, -1.0F);
        nodeCollector.submitModelPart(
            model.root(),
            poseStack,
            RenderTypes.entityCutout(NuminaConstants.TEXTURE_ARMOR_STAND),
            packedLight,
            packedOverlay,
            null,
            -1,
            outlineColor
        );
        poseStack.popPose();
    }

    @Override
    public void getExtents(Consumer<Vector3fc> output) {
        PoseStack poseStack = new PoseStack();
        poseStack.scale(1.0F, -1.0F, -1.0F);
        model.root().getExtentsForGui(poseStack, output);
    }

    public record Unbaked() implements NoDataSpecialModelRenderer.Unbaked {
        public static final Unbaked INSTANCE = new Unbaked();
        public static final MapCodec<Unbaked> CODEC = MapCodec.unit(INSTANCE);

        @Override
        public MapCodec<Unbaked> type() {
            return CODEC;
        }

        @Override
        public SpecialModelRenderer<Void> bake(SpecialModelRenderer.BakingContext context) {
            return new NuminaArmorStandItemRenderer(context.entityModelSet());
        }
    }
}
