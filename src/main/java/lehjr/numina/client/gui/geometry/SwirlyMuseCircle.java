package lehjr.numina.client.gui.geometry;

import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import lehjr.numina.common.math.Color;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.RenderType;
import org.joml.Matrix4f;

import java.nio.FloatBuffer;

public class SwirlyMuseCircle {
    public static final float detail = 2;
    protected FloatBuffer points;
    protected FloatBuffer color;
    int numsegments;

    public SwirlyMuseCircle() {
        this(new Color(0.0f, 1.0f, 0.0f, 0.0f), new Color(0.8f, 1.0f, 0.8f, 1.0f));
    }

    public SwirlyMuseCircle(Color c1, Color c2) {
        if (points == null) {
            points = GradientAndArcCalculator.getArcPoints(0, (float) (Math.PI * 2 + 0.0001), detail, 0, 0);
        }
        numsegments = points.limit() / 2;
        color = GradientAndArcCalculator.getColorGradient(c1, c2, points.limit() / 2);
    }

    public void draw(GuiGraphics gfx, float radius, double x, double y, float zLevel) {
        float ratio = (System.currentTimeMillis() % 2000) / 2000.0F;
        color.rewind();
        points.rewind();

        int count = Math.min(points.remaining() / 2, color.remaining() / 4);
        if (count < 2) {
            return;
        }

        float[] pts = new float[count * 2];
        int[] argb = new int[count];
        for (int i = 0; i < count; i++) {
            pts[i * 2] = points.get();
            pts[i * 2 + 1] = points.get();
            argb[i] = new Color(color.get(), color.get(), color.get(), color.get()).getARGBInt();
        }

        gfx.pose().pushPose();
        gfx.pose().translate(x, y, zLevel);
        gfx.pose().scale(radius / detail, radius / detail, 1.0F);
        gfx.pose().mulPose(Axis.ZP.rotationDegrees(-ratio * 360.0F));

        Matrix4f matrix = gfx.pose().last().pose();
        VertexConsumer consumer = gfx.bufferSource().getBuffer(RenderType.gui());
        float halfThickness = 0.12F;

        for (int i = 0; i < count - 1; i++) {
            float x1 = pts[i * 2], y1 = pts[i * 2 + 1];
            float x2 = pts[(i + 1) * 2], y2 = pts[(i + 1) * 2 + 1];
            float dx = x2 - x1;
            float dy = y2 - y1;
            float len = (float) Math.hypot(dx, dy);
            if (len < 1e-4F) continue;
            float nx = -dy / len * halfThickness;
            float ny = dx / len * halfThickness;

            // Counter-clockwise (CCW) screen winding
            consumer.vertex(matrix, x1 - nx, y1 - ny, 0.0F).color(argb[i]).endVertex();
            consumer.vertex(matrix, x1 + nx, y1 + ny, 0.0F).color(argb[i]).endVertex();
            consumer.vertex(matrix, x2 + nx, y2 + ny, 0.0F).color(argb[i + 1]).endVertex();
            consumer.vertex(matrix, x2 - nx, y2 - ny, 0.0F).color(argb[i + 1]).endVertex();
        }

        gfx.flush();
        gfx.pose().popPose();
    }
}
