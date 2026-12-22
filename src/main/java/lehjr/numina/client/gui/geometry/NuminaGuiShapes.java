package lehjr.numina.client.gui.geometry;

import com.mojang.blaze3d.vertex.VertexConsumer;
import lehjr.numina.common.math.Color;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.navigation.ScreenRectangle;
import net.minecraft.client.renderer.RenderType;
import org.joml.Matrix4f;

import java.nio.FloatBuffer;
import java.util.Arrays;

public final class NuminaGuiShapes {
    private NuminaGuiShapes() {}

    public static void submitPolygon(GuiGraphics gfx, FloatBuffer vertices, Color color, ScreenRectangle bounds) {
        vertices.rewind();
        int count = vertices.remaining() / 2;
        if (count < 3) return;
        float[] pts = new float[count * 2];
        vertices.get(pts);
        int argb = color.getARGBInt();
        int[] colors = new int[count];
        Arrays.fill(colors, argb);
        submitPolygon(gfx, pts, colors);
    }

    public static void submitPolygon(GuiGraphics gfx, FloatBuffer vertices, FloatBuffer colorBuffer, ScreenRectangle bounds) {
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
        submitPolygon(gfx, pts, colors);
    }

    private static void submitPolygon(GuiGraphics gfx, float[] pts, int[] colors) {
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

        Matrix4f matrix = gfx.pose().last().pose();
        VertexConsumer consumer = gfx.bufferSource().getBuffer(RenderType.gui());

        for (int i = 0; i < count; i++) {
            int next = (i + 1) % count;
            float x1 = pts[i * 2], y1 = pts[i * 2 + 1];
            float x2 = pts[next * 2], y2 = pts[next * 2 + 1];
            consumer.vertex(matrix, cx, cy, 0.0F).color(centerColor).endVertex();
            consumer.vertex(matrix, x1, y1, 0.0F).color(colors[i]).endVertex();
            consumer.vertex(matrix, x2, y2, 0.0F).color(colors[next]).endVertex();
            consumer.vertex(matrix, x2, y2, 0.0F).color(colors[next]).endVertex();
        }
        gfx.flush();
    }

    public static void submitLineLoop(GuiGraphics gfx, FloatBuffer vertices, Color color, float thickness, ScreenRectangle bounds) {
        vertices.rewind();
        int count = vertices.remaining() / 2;
        if (count < 2) return;
        float[] pts = new float[count * 2];
        vertices.get(pts);

        int argb = color.getARGBInt();
        float half = thickness * 0.5F;
        Matrix4f matrix = gfx.pose().last().pose();
        VertexConsumer consumer = gfx.bufferSource().getBuffer(RenderType.gui());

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

            // Counter-clockwise (CCW) screen winding
            consumer.vertex(matrix, x1 - nx, y1 - ny, 0.0F).color(argb).endVertex();
            consumer.vertex(matrix, x1 + nx, y1 + ny, 0.0F).color(argb).endVertex();
            consumer.vertex(matrix, x2 + nx, y2 + ny, 0.0F).color(argb).endVertex();
            consumer.vertex(matrix, x2 - nx, y2 - ny, 0.0F).color(argb).endVertex();
        }
        gfx.flush();
    }

    public static void submitLightning(
            GuiGraphics gfx,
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

        int argb = color.getARGBInt();
        float half = thickness * 0.5F;
        Matrix4f matrix = gfx.pose().last().pose();
        VertexConsumer consumer = gfx.bufferSource().getBuffer(RenderType.gui());

        for (int i = 0; i < segments; i++) {
            float ax = pts[i * 2], ay = pts[i * 2 + 1];
            float bx = pts[i * 2 + 2], by = pts[i * 2 + 3];
            float sdx = bx - ax;
            float sdy = by - ay;
            float slen = (float) Math.hypot(sdx, sdy);
            if (slen < 1e-4F) continue;
            float snx = -sdy / slen * half;
            float sny = sdx / slen * half;

            // Counter-clockwise (CCW) screen winding
            consumer.vertex(matrix, ax - snx, ay - sny, 0.0F).color(argb).endVertex();
            consumer.vertex(matrix, ax + snx, ay + sny, 0.0F).color(argb).endVertex();
            consumer.vertex(matrix, bx + snx, by + sny, 0.0F).color(argb).endVertex();
            consumer.vertex(matrix, bx - snx, by - sny, 0.0F).color(argb).endVertex();
        }
        gfx.flush();
    }
}