package lehjr.numina.client.gui.geometry;

import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.renderpearl.api.pipeline.RenderPipeline;
import lehjr.numina.common.math.Color;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.navigation.ScreenRectangle;
import net.minecraft.client.gui.render.TextureSetup;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.state.gui.GuiElementRenderState;
import org.joml.Matrix3x2f;
import org.jspecify.annotations.Nullable;

import java.nio.FloatBuffer;

public final class NuminaGuiShapes {
    private NuminaGuiShapes() {}

    public static void submitPolygon(GuiGraphicsExtractor gfx, FloatBuffer vertices, Color color, ScreenRectangle bounds) {
        vertices.rewind();
        int count = vertices.remaining() / 2;
        if (count < 3) return;
        float[] pts = new float[count * 2];
        vertices.get(pts);
        int argb = color.getARGBInt();
        int[] colors = new int[count];
        java.util.Arrays.fill(colors, argb);
        submitPolygon(gfx, pts, colors, bounds);
    }

    public static void submitPolygon(GuiGraphicsExtractor gfx, FloatBuffer vertices, FloatBuffer colorBuffer, ScreenRectangle bounds) {
        vertices.rewind();
        colorBuffer.rewind();
        int count = Math.min(vertices.remaining() / 2, colorBuffer.remaining() / 4);
        if (count < 3) return;
        float[] pts = new float[count * 2];
        vertices.get(pts);
        int[] colors = new int[count];
        for (int i = 0; i < count; i++) {
            colors[i] = new Color(colorBuffer.get(), colorBuffer.get(), colorBuffer.get(), colorBuffer.get()).getARGBInt();
        }
        submitPolygon(gfx, pts, colors, bounds);
    }

    private static void submitPolygon(GuiGraphicsExtractor gfx, float[] pts, int[] colors, ScreenRectangle bounds) {
        gfx.submitGuiElementRenderState(new PolygonRenderState(
            new Matrix3x2f(gfx.pose()),
            pts,
            colors,
            bounds,
            gfx.peekScissorStack()
        ));
    }

    public static void submitLineLoop(GuiGraphicsExtractor gfx, FloatBuffer vertices, Color color, float thickness, ScreenRectangle bounds) {
        vertices.rewind();
        int count = vertices.remaining() / 2;
        if (count < 2) return;
        float[] pts = new float[count * 2];
        vertices.get(pts);
        gfx.submitGuiElementRenderState(new LineLoopRenderState(
            new Matrix3x2f(gfx.pose()),
            pts,
            color.getARGBInt(),
            thickness,
            bounds,
            gfx.peekScissorStack()
        ));
    }

    private record PolygonRenderState(
        Matrix3x2f pose,
        float[] pts,
        int[] colors,
        ScreenRectangle bounds,
        @Nullable ScreenRectangle scissorArea
    ) implements GuiElementRenderState {
        @Override
        public RenderPipeline pipeline() {
            return RenderPipelines.GUI;
        }

        @Override
        public TextureSetup textureSetup() {
            return TextureSetup.noTexture();
        }

        @Override
        public void buildVertices(VertexConsumer consumer) {
            int count = pts.length / 2;
            float cx = 0, cy = 0;
            long r = 0, g = 0, b = 0, a = 0;
            for (int i = 0; i < count; i++) {
                cx += pts[i * 2];
                cy += pts[i * 2 + 1];
                int c = colors[i];
                a += (c >>> 24) & 0xFF;
                r += (c >>> 16) & 0xFF;
                g += (c >>> 8) & 0xFF;
                b += c & 0xFF;
            }
            cx /= count;
            cy /= count;
            int centerColor = ((int) (a / count) << 24) | ((int) (r / count) << 16) | ((int) (g / count) << 8) | (int) (b / count);

            for (int i = 0; i < count; i++) {
                int next = (i + 1) % count;
                float x1 = pts[i * 2], y1 = pts[i * 2 + 1];
                float x2 = pts[next * 2], y2 = pts[next * 2 + 1];
                consumer.addVertexWith2DPose(pose, cx, cy).setColor(centerColor);
                consumer.addVertexWith2DPose(pose, x1, y1).setColor(colors[i]);
                consumer.addVertexWith2DPose(pose, x2, y2).setColor(colors[next]);
                consumer.addVertexWith2DPose(pose, x2, y2).setColor(colors[next]);
            }
        }
    }

    private record LineLoopRenderState(
        Matrix3x2f pose,
        float[] pts,
        int argb,
        float thickness,
        ScreenRectangle bounds,
        @Nullable ScreenRectangle scissorArea
    ) implements GuiElementRenderState {
        @Override
        public RenderPipeline pipeline() {
            return RenderPipelines.GUI;
        }

        @Override
        public TextureSetup textureSetup() {
            return TextureSetup.noTexture();
        }

        @Override
        public void buildVertices(VertexConsumer consumer) {
            int count = pts.length / 2;
            float half = thickness * 0.5F;
            for (int i = 0; i < count; i++) {
                int next = (i + 1) % count;
                float x1 = pts[i * 2], y1 = pts[i * 2 + 1];
                float x2 = pts[next * 2], y2 = pts[next * 2 + 1];
                float dx = x2 - x1;
                float dy = y2 - y1;
                float len = (float) Math.hypot(dx, dy);
                if (len < 1e-4F) continue;
                float nx = -dy / len * half;
                float ny = dx / len * half;

                consumer.addVertexWith2DPose(pose, x1 + nx, y1 + ny).setColor(argb);
                consumer.addVertexWith2DPose(pose, x1 - nx, y1 - ny).setColor(argb);
                consumer.addVertexWith2DPose(pose, x2 - nx, y2 - ny).setColor(argb);
                consumer.addVertexWith2DPose(pose, x2 + nx, y2 + ny).setColor(argb);
            }
        }
    }

    public static void submitLightning(
        GuiGraphicsExtractor gfx,
        float x1, float y1, float x2, float y2,
        Color color, float thickness, int segments, float displacement,
        ScreenRectangle bounds
    ) {
        float[] pts = new float[(segments + 1) * 2];
        pts[0] = x1;
        pts[1] = y1;
        pts[segments * 2] = x2;
        pts[segments * 2 + 1] = y2;

        float dx = x2 - x1;
        float dy = y2 - y1;
        float len = (float) Math.hypot(dx, dy);
        float nx = len > 1e-4F ? -dy / len : 0.0F;
        float ny = len > 1e-4F ? dx / len : 1.0F;

        for (int i = 1; i < segments; i++) {
            float t = (float) i / segments;
            float offset = (float) ((Math.random() - 0.5) * 2.0 * displacement);
            pts[i * 2] = x1 + dx * t + nx * offset;
            pts[i * 2 + 1] = y1 + dy * t + ny * offset;
        }

        Matrix3x2f pose = new Matrix3x2f(gfx.pose());
        ScreenRectangle paddedLocal = new ScreenRectangle(
            bounds.left() - 2,
            bounds.top() - 2,
            bounds.width() + 4,
            bounds.height() + 4
        );
        ScreenRectangle transformedBounds = paddedLocal.transformMaxBounds(pose);

        gfx.submitGuiElementRenderState(new LightningRenderState(
            pose,
            pts,
            color.getARGBInt(),
            thickness,
            transformedBounds,
            gfx.peekScissorStack()
        ));
    }

    private record LightningRenderState(
        Matrix3x2f pose,
        float[] pts,
        int argb,
        float thickness,
        ScreenRectangle bounds,
        @Nullable ScreenRectangle scissorArea
    ) implements GuiElementRenderState {
        @Override
        public RenderPipeline pipeline() {
            return RenderPipelines.GUI;
        }

        @Override
        public TextureSetup textureSetup() {
            return TextureSetup.noTexture();
        }

        @Override
        public void buildVertices(VertexConsumer consumer) {
            int count = pts.length / 2;
            float half = thickness * 0.5F;
            for (int i = 0; i < count - 1; i++) {
                float x1 = pts[i * 2], y1 = pts[i * 2 + 1];
                float x2 = pts[i * 2 + 2], y2 = pts[i * 2 + 3];
                float dx = x2 - x1;
                float dy = y2 - y1;
                float len = (float) Math.hypot(dx, dy);
                if (len < 1e-4F) continue;
                float nx = -dy / len * half;
                float ny = dx / len * half;

                // Counter-clockwise (CCW) screen winding for RenderPipelines.GUI
                consumer.addVertexWith2DPose(pose, x1 - nx, y1 - ny).setColor(argb);
                consumer.addVertexWith2DPose(pose, x1 + nx, y1 + ny).setColor(argb);
                consumer.addVertexWith2DPose(pose, x2 + nx, y2 + ny).setColor(argb);
                consumer.addVertexWith2DPose(pose, x2 - nx, y2 - ny).setColor(argb);
            }
        }
    }
}
