package lehjr.numina.client.render.helper;

import com.mojang.blaze3d.platform.Lighting;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.client.model.pipeline.VertexConsumerWrapper;
import org.joml.Matrix4f;

public final class OfflineModuleRenderer {
    private OfflineModuleRenderer() {}

    public static void renderDimmedItem(GuiGraphics gfx, ItemStack stack, int x, int y, float brightness) {
        Minecraft mc = Minecraft.getInstance();
        BakedModel model = mc.getItemRenderer().getModel(stack, null, null, 0);
        gfx.pose().pushPose();
        gfx.pose().translate(x + 8, y + 8, 150.0F);
        gfx.pose().mulPoseMatrix(new Matrix4f().scaling(1.0F, -1.0F, 1.0F));
        gfx.pose().scale(16.0F, 16.0F, 16.0F);

        boolean flat = !model.usesBlockLight();
        if (flat) {
            Lighting.setupForFlatItems();
        }

        MultiBufferSource.BufferSource bufferSource = gfx.bufferSource();
        MultiBufferSource tintedSource = renderType ->
                new VertexConsumerWrapper(bufferSource.getBuffer(renderType)) {
                    @Override
                    public VertexConsumer color(int r, int g, int b, int a) {
                        return super.color(
                                Math.round(r * brightness),
                                Math.round(g * brightness),
                                Math.round(b * brightness),
                                a
                        );
                    }
                };

        mc.getItemRenderer().render(
                stack,
                ItemDisplayContext.GUI,
                false,
                gfx.pose(),
                tintedSource,
                LightTexture.FULL_BRIGHT,
                OverlayTexture.NO_OVERLAY,
                model
        );
        gfx.flush();

        if (flat) {
            Lighting.setupFor3DItems();
        }
        gfx.pose().popPose();
    }
}