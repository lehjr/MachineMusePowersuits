package lehjr.numina.client.gui.geometry;

import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.renderpearl.api.pipeline.RenderPipeline;
import lehjr.numina.common.math.Color;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.navigation.ScreenRectangle;
import net.minecraft.client.gui.render.TextureSetup;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.state.gui.GuiElementRenderState;
import org.joml.Matrix3x2f;
import org.jspecify.annotations.Nullable;

import java.nio.FloatBuffer;

public class SwirlyMuseCircle {
    public static final float detail = 32F;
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

    public void draw(GuiGraphicsExtractor gfx, float radius, double x, double y) {
        float ratio = (System.currentTimeMillis() % 2000) / 2000.0F;
        float angleRad = (float) Math.toRadians(-ratio * 360.0F);
        float scale = Math.max(0.01F, radius / detail);

        Matrix3x2f pose = new Matrix3x2f(gfx.pose());
        pose.translate((float) x, (float) y);
        pose.rotate(angleRad);
        pose.scale(scale, scale);

        int rInt = (int) Math.ceil(radius + 2);
        ScreenRectangle bounds = new ScreenRectangle(
            (int) Math.floor(x - rInt),
            (int) Math.floor(y - rInt),
            rInt * 2,
            rInt * 2
        ).transformMaxBounds(gfx.pose());

        gfx.submitGuiElementRenderState(new SwirlyCircleRenderState(
            pose,
            points.duplicate(),
            color.duplicate(),
            1.0F / (scale * (float) Minecraft.getInstance().getWindow().getGuiScale()), // ~1px line thickness in screen space
            gfx.peekScissorStack(),
            bounds
        ));
    }

    private record SwirlyCircleRenderState(
        Matrix3x2f pose,
        FloatBuffer points,
        FloatBuffer colors,
        float halfThickness,
        @Nullable ScreenRectangle scissorArea,
        @Nullable ScreenRectangle bounds
    ) implements GuiElementRenderState {

        @Override
        public void buildVertices(VertexConsumer consumer) {
            points.rewind();
            colors.rewind();

            int count = Math.min(points.limit() / 2, colors.limit() / 4);
            if (count < 2) {
                return;
            }

            float[] xs = new float[count];
            float[] ys = new float[count];
            float[] rs = new float[count];
            float[] gs = new float[count];
            float[] bs = new float[count];
            float[] as = new float[count];

            for (int i = 0; i < count; i++) {
                xs[i] = points.get();
                ys[i] = points.get();
                rs[i] = colors.get();
                gs[i] = colors.get();
                bs[i] = colors.get();
                as[i] = colors.get();
            }

            for (int i = 0; i < count - 1; i++) {
                float x0 = xs[i], y0 = ys[i];
                float x1 = xs[i + 1], y1 = ys[i + 1];

                // Outward radial unit normal (circle is centered at 0,0 with radius = detail)
                float nx0 = (x0 / detail) * halfThickness;
                float ny0 = (y0 / detail) * halfThickness;
                float nx1 = (x1 / detail) * halfThickness;
                float ny1 = (y1 / detail) * halfThickness;

                consumer.addVertexWith2DPose(pose, x0 - nx0, y0 - ny0).setColor(rs[i], gs[i], bs[i], as[i]);
                consumer.addVertexWith2DPose(pose, x0 + nx0, y0 + ny0).setColor(rs[i], gs[i], bs[i], as[i]);
                consumer.addVertexWith2DPose(pose, x1 + nx1, y1 + ny1).setColor(rs[i + 1], gs[i + 1], bs[i + 1], as[i + 1]);
                consumer.addVertexWith2DPose(pose, x1 - nx1, y1 - ny1).setColor(rs[i + 1], gs[i + 1], bs[i + 1], as[i + 1]);
            }
        }

        @Override
        public RenderPipeline pipeline() {
            return RenderPipelines.GUI;
        }

        @Override
        public TextureSetup textureSetup() {
            return TextureSetup.noTexture();
        }
    }
}
