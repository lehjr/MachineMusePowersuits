package lehjr.numina.client.render.item;

import com.mojang.blaze3d.vertex.PoseStack;
import lehjr.numina.mixin.client.GuiGraphicsExtractorAccessor;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.model.Model;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.OrderedSubmitNodeCollector;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.block.MovingBlockRenderState;
import net.minecraft.client.renderer.block.dispatch.BlockStateModelPart;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
import net.minecraft.client.renderer.gizmos.DrawableGizmoPrimitives;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.client.renderer.item.TrackingItemStackRenderState;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.state.gui.GuiItemRenderState;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.state.level.QuadParticleRenderState;
import net.minecraft.client.renderer.texture.UvMapping;
import net.minecraft.client.resources.model.geometry.BakedQuad;
import net.minecraft.client.resources.model.geometry.ItemQuads;
import net.minecraft.network.chat.Component;
import net.minecraft.util.ARGB;
import net.minecraft.util.FormattedCharSequence;
import net.minecraft.util.Mth;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.neoforged.neoforge.client.model.quad.BakedColors;
import org.joml.Matrix3x2f;
import org.joml.Quaternionf;
import org.jspecify.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;

public final class OfflineModuleRenderer {
    private OfflineModuleRenderer() {}

    public static void renderDimmedItem(GuiGraphicsExtractor gfx, ItemStack stack, int x, int y, float brightness) {
        if (stack.isEmpty()) {
            return;
        }
        float clamped = Mth.clamp(brightness, 0.0F, 1.0F);
        if (Float.compare(clamped, 1.0F) >= 0) {
            gfx.item(stack, x, y);
            return;
        }

        Minecraft mc = Minecraft.getInstance();
        DimmedItemStackRenderState state = new DimmedItemStackRenderState(clamped);
        mc.getItemModelResolver().updateForTopItem(state, stack, ItemDisplayContext.GUI, mc.level, mc.player, 0);
        state.appendModelIdentityElement(brightness);
        ((GuiGraphicsExtractorAccessor) gfx).numina$getGuiRenderState().addItem(new GuiItemRenderState(
            new Matrix3x2f(gfx.pose()),
            state,
            x,
            y,
            gfx.peekScissorStack()
        ));
    }

    private static final class DimmedItemStackRenderState extends TrackingItemStackRenderState {
        private final int dimTint;

        private DimmedItemStackRenderState(float brightness) {
            this.dimTint = ARGB.colorFromFloat(1.0F, brightness, brightness, brightness);
        }

        @Override
        public void submit(PoseStack poseStack, SubmitNodeCollector collector, int lightCoords, int overlayCoords, int outlineColor) {
            super.submit(poseStack, new DimmingSubmitNodeCollector(collector, dimTint), lightCoords, overlayCoords, outlineColor);
        }
    }

    private static final class DimmingSubmitNodeCollector implements SubmitNodeCollector {
        private final SubmitNodeCollector delegate;
        private final int dimTint;

        private DimmingSubmitNodeCollector(SubmitNodeCollector delegate, int dimTint) {
            this.delegate = delegate;
            this.dimTint = dimTint;
        }

        private ItemQuads dimQuads(ItemQuads quads) {
            if (quads.isEmpty()) {
                return quads;
            }
            List<BakedQuad> dimmed = new ArrayList<>(quads.all().size());
            for (BakedQuad q : quads.all()) {
                BakedQuad.MaterialInfo oldInfo = q.materialInfo();
                BakedQuad.MaterialInfo newInfo = oldInfo.tintIndex() == -1
                    ? new BakedQuad.MaterialInfo(
                    oldInfo.sprite(), oldInfo.layer(), oldInfo.itemRenderType(),
                    oldInfo.itemGlintRenderType(), oldInfo.itemGlintSpecialRenderType(),
                    0, oldInfo.shadeDirectionOverride(), oldInfo.lightEmission(), oldInfo.ambientOcclusion()
                )
                    : oldInfo;
                dimmed.add(new BakedQuad(
                    q.position0(), q.position1(), q.position2(), q.position3(),
                    q.packedUV0(), q.packedUV1(), q.packedUV2(), q.packedUV3(),
                    q.direction(), newInfo, q.bakedNormals(), q.bakedColors()
                ));
            }
            return ItemQuads.split(dimmed);
        }

        private int[] dimTints(int[] original) {
            if (original.length == 0) {
                return new int[]{dimTint};
            }
            int[] result = new int[original.length];
            for (int i = 0; i < original.length; i++) {
                result[i] = ARGB.multiply(original[i], dimTint);
            }
            return result;
        }

        @Override
        public void submitItem(PoseStack poseStack, ItemDisplayContext context, int lightCoords, int overlayCoords, int outlineColor, int[] tints, ItemQuads quads, ItemStackRenderState.FoilType foilType) {
            delegate.submitItem(poseStack, context, lightCoords, overlayCoords, outlineColor, dimTints(tints), dimQuads(quads), foilType);
        }


        @Override
        public OrderedSubmitNodeCollector order(int order) {
            return delegate.order(order);
        }

        @Override
        public <S> void submitModel(Model<? super S> model, S state, PoseStack poseStack, RenderType renderType, int lightCoords, int overlayCoords, int tintedColor, @Nullable UvMapping uvMapping, int outlineColor) {
            delegate.submitModel(model, state, poseStack, renderType, lightCoords, overlayCoords, ARGB.multiply(tintedColor, dimTint), uvMapping, outlineColor);
        }

        @Override
        public void submitModelPart(ModelPart modelPart, PoseStack poseStack, RenderType renderType, int lightCoords, int overlayCoords, @Nullable UvMapping uvMapping, int tintedColor, int outlineColor) {
            delegate.submitModelPart(modelPart, poseStack, renderType, lightCoords, overlayCoords, uvMapping, ARGB.multiply(tintedColor, dimTint), outlineColor);
        }

        @Override
        public void submitCustomGeometry(PoseStack poseStack, RenderType renderType, CustomGeometryRenderer renderer) {
            delegate.submitCustomGeometry(poseStack, renderType, renderer);
        }

        @Override
        public void submitShadow(PoseStack poseStack, float radius, List<EntityRenderState.ShadowPiece> pieces) {
            delegate.submitShadow(poseStack, radius, pieces);
        }

        @Override
        public void submitNameTag(PoseStack poseStack, @Nullable Vec3 offset, int yOffset, Component text, boolean seeThrough, int backgroundColor, CameraRenderState cameraState) {
            delegate.submitNameTag(poseStack, offset, yOffset, text, seeThrough, backgroundColor, cameraState);
        }

        @Override
        public void submitText(PoseStack poseStack, float x, float y, FormattedCharSequence text, boolean dropShadow, Font.DisplayMode mode, int packedLight, int color, int backgroundColor, int outlineColor) {
            delegate.submitText(poseStack, x, y, text, dropShadow, mode, packedLight, color, backgroundColor, outlineColor);
        }

        @Override
        public void submitTextBackground(PoseStack poseStack, float x, float y, float width, float height, int color, Font.DisplayMode mode, int packedLight) {
            delegate.submitTextBackground(poseStack, x, y, width, height, color, mode, packedLight);
        }

        @Override
        public void submitFlame(PoseStack poseStack, EntityRenderState state, Quaternionf rotation) {
            delegate.submitFlame(poseStack, state, rotation);
        }

        @Override
        public void submitLeash(PoseStack poseStack, EntityRenderState.LeashState state) {
            delegate.submitLeash(poseStack, state);
        }

        @Override
        public <S> void submitCrumblingOverlay(Model<? super S> model, S state, PoseStack poseStack, RenderType renderType, int lightCoords, int overlayCoords, int tintedColor, ModelFeatureRenderer.CrumblingOverlay overlay) {
            delegate.submitCrumblingOverlay(model, state, poseStack, renderType, lightCoords, overlayCoords, tintedColor, overlay);
        }

        @Override
        public void submitMovingBlock(PoseStack poseStack, MovingBlockRenderState state, int lightCoords) {
            delegate.submitMovingBlock(poseStack, state, lightCoords);
        }

        @Override
        public void submitBlockModel(PoseStack poseStack, RenderType renderType, List<BlockStateModelPart> parts, int[] tints, int lightCoords, int overlayCoords, int outlineColor) {
            delegate.submitBlockModel(poseStack, renderType, parts, tints, lightCoords, overlayCoords, outlineColor);
        }

        @Override
        public void submitBreakingBlockModel(PoseStack poseStack, List<BlockStateModelPart> parts, int progress, boolean damaged) {
            delegate.submitBreakingBlockModel(poseStack, parts, progress, damaged);
        }

        @Override
        public void submitShapeOutline(PoseStack poseStack, VoxelShape shape, RenderType renderType, int color, float lineWidth, boolean depthTest) {
            delegate.submitShapeOutline(poseStack, shape, renderType, color, lineWidth, depthTest);
        }

        @Override
        public void submitQuadParticleGroup(QuadParticleRenderState state) {
            delegate.submitQuadParticleGroup(state);
        }

        @Override
        public void submitGizmoPrimitives(DrawableGizmoPrimitives.Group primitives, CameraRenderState cameraState, boolean depthTest) {
            delegate.submitGizmoPrimitives(primitives, cameraState, depthTest);
        }
    }
}
