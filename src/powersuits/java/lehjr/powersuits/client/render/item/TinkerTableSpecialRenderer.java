package lehjr.powersuits.client.render.item;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import lehjr.numina.common.math.Color;
import lehjr.powersuits.client.model.block.TinkerTableModel;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.special.NoDataSpecialModelRenderer;
import net.minecraft.client.renderer.special.SpecialModelRenderer;
import org.joml.Vector3fc;

import java.util.function.Consumer;

public class TinkerTableSpecialRenderer implements NoDataSpecialModelRenderer {
    private static final int WHITE = Color.WHITE.getARGBInt();
    private final TinkerTableModel tinkerTableModel;
    private final boolean itemEntity;

    public TinkerTableSpecialRenderer(boolean itemEntity) {
        this.tinkerTableModel = new TinkerTableModel();
        this.itemEntity = itemEntity;
    }

    @Override
    public void submit(PoseStack poseStack, SubmitNodeCollector collector, int packedLight, int packedOverlay, boolean hasFoil, int outlineColor) {
        var renderType = this.itemEntity
            ? RenderTypes.itemTranslucent(TinkerTableModel.TEXTURE)
            : RenderTypes.entityTranslucentCull(TinkerTableModel.TEXTURE);

        collector.submitCustomGeometry(poseStack, renderType, (pose, consumer) -> {
            PoseStack localStack = new PoseStack();
            localStack.last().pose().set(pose.pose());
            localStack.last().normal().set(pose.normal());
            tinkerTableModel.renderToBuffer(localStack, consumer, packedLight, packedOverlay, WHITE);
        });
    }

    @Override
    public void getExtents(Consumer<Vector3fc> output) {
    }

    public record Unbaked(boolean itemEntity) implements SpecialModelRenderer.Unbaked<Void> {
        public static final MapCodec<Unbaked> MAP_CODEC = RecordCodecBuilder.mapCodec(
            instance -> instance.group(
                Codec.BOOL.optionalFieldOf("item_entity", false).forGetter(Unbaked::itemEntity)
            ).apply(instance, Unbaked::new)
        );

        @Override
        public SpecialModelRenderer<Void> bake(BakingContext context) {
            return new TinkerTableSpecialRenderer(this.itemEntity);
        }

        @Override
        public MapCodec<Unbaked> type() {
            return MAP_CODEC;
        }
    }
}
