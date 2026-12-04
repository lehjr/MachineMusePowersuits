package lehjr.numina.client.gui.geometry;

import lehjr.numina.common.math.Color;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.navigation.ScreenRectangle;
import org.lwjgl.BufferUtils;

import java.nio.FloatBuffer;

public class DrawableRect extends Rect implements IDrawableRect {
    Color backgroundColor;
    Color borderColor;
    Color backgroundColor2 = null;
    float cornerradius = 3;
    public float zLevel = 1;
    boolean shrinkBorder = true;

    public DrawableRect(double left, double top, double right, double bottom, boolean growFromMiddle,
                        Color backgroundColor,
                        Color borderColor) {
        super(left, top, right, bottom, growFromMiddle);
        this.backgroundColor = backgroundColor;
        this.borderColor = borderColor;
    }

    public DrawableRect(Rect ref, Color backgroundColor, Color borderColor) {
        super(ref.getUL(), ref.getWH());
        this.backgroundColor = backgroundColor;
        this.borderColor = borderColor;
    }

    public DrawableRect(double left, double top, double right, double bottom,
                        Color backgroundColor,
                        Color borderColor) {
        super(left, top, right, bottom, false);
        this.backgroundColor = backgroundColor;
        this.borderColor = borderColor;
    }

    public DrawableRect(MusePoint2D ul, MusePoint2D br,
                        Color backgroundColor,
                        Color borderColor) {
        super(ul, br);
        this.backgroundColor = backgroundColor;
        this.borderColor = borderColor;
    }
    @Override
    public float getZLevel() {
        return this.zLevel;
    }

    @Override
    public IDrawable setZLevel(float zLevelIn) {
        zLevel = zLevelIn;
        return this;
    }

    /**
     * determine if the border should be smaller than the background rectangle (like tooltips)
     *
     * @param shrinkBorder
     */
    public void setShrinkBorder(boolean shrinkBorder) {
        this.shrinkBorder = shrinkBorder;
    }

    public DrawableRect setBackgroundColor(Color backgroundColor) {
        this.backgroundColor = backgroundColor;
        return this;
    }

    public DrawableRect setSecondBackgroundColor(Color backgroundColor2In) {
        backgroundColor2 = backgroundColor2In;
        return this;
    }

    public DrawableRect setBorderColor(Color borderColor) {
        this.borderColor = borderColor;
        return this;
    }

    public FloatBuffer preDraw(double shrinkBy) {
        return preDraw(left() + shrinkBy, top() + shrinkBy, right() - shrinkBy, bottom() - shrinkBy);
    }

    public FloatBuffer preDraw(double left, double top, double right, double bottom) {
        FloatBuffer vertices;
        // top left corner
        FloatBuffer corner = GradientAndArcCalculator.getArcPoints(
                (float)Math.PI,
                (float)(3.0 * Math.PI / 2.0),
                getCornerradius(),
                (float)(left + getCornerradius()),
                (float)(top + getCornerradius()));

        vertices = BufferUtils.createFloatBuffer(corner.limit() * 4);
        vertices.put(corner);

        // bottom left corner
        corner = GradientAndArcCalculator.getArcPoints(
                (float)(3.0 * Math.PI / 2.0F),
                (float)(2.0 * Math.PI),
                getCornerradius(),
                (float)(left + getCornerradius()),
                (float)(bottom - getCornerradius()));
        vertices.put(corner);

        // bottom right corner
        corner = GradientAndArcCalculator.getArcPoints(
                0,
                (float) (Math.PI / 2.0),
                getCornerradius(),
                (float)(right - getCornerradius()),
                (float)(bottom - getCornerradius()));
        vertices.put(corner);

        // top right corner
        corner = GradientAndArcCalculator.getArcPoints(
                (float) (Math.PI / 2.0),
                (float) Math.PI,
                getCornerradius(),
                (float)(right - getCornerradius()),
                (float)(top + getCornerradius()));
        vertices.put(corner);
        vertices.flip();

        return vertices;
    }

    private ScreenRectangle getScreenBounds() {
        return new ScreenRectangle((int) Math.floor(left()), (int) Math.floor(top()), (int) Math.ceil(width()), (int) Math.ceil(height()));
    }

    public void drawBackground(GuiGraphicsExtractor gfx, FloatBuffer vertices) {
        NuminaGuiShapes.submitPolygon(gfx, vertices, backgroundColor, getScreenBounds());
    }

    public void drawBackground(GuiGraphicsExtractor gfx, FloatBuffer vertices, FloatBuffer colors) {
        NuminaGuiShapes.submitPolygon(gfx, vertices, colors, getScreenBounds());
    }

    public void drawBorder(GuiGraphicsExtractor gfx, FloatBuffer vertices) {
        NuminaGuiShapes.submitLineLoop(gfx, vertices, borderColor, 1.0F, getScreenBounds());
    }
    public float getCornerradius() {
        return cornerradius;
    }

    public DrawableRect setCornerradius(float cornerradiusIn) {
        this.cornerradius = cornerradiusIn;
        return this;
    }

    @Override
    public void preRender(GuiGraphicsExtractor gfx, int mouseX, int mouseY, float frameTIme) {
        IDrawableRect.super.preRender(gfx, mouseX, mouseY, frameTIme);
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor gfx, int mouseX, int mouseY, float partialTick) {
//        ShaderInstance oldShader = RenderSystem.getShader();
        FloatBuffer vertices = preDraw(0);

        if (backgroundColor2 != null) {
            FloatBuffer colors = GradientAndArcCalculator.getColorGradient(backgroundColor,
                    backgroundColor2, vertices.limit() * 4);
            drawBackground(gfx, vertices, colors);
        } else {
            drawBackground(gfx, vertices);
        }

        if (shrinkBorder) {
            vertices = preDraw(1);
        } else {
            vertices.rewind();
        }
        drawBorder(gfx, vertices);
//        RenderSystem.setShader(() -> oldShader);
    }

    @Override
    public String toString() {
        StringBuilder stringbuilder = new StringBuilder();
        stringbuilder.append(super.toString());
        stringbuilder.append("Background Color: ").append(backgroundColor.toString()).append("\n");
        stringbuilder.append("Background Color 2: ").append(backgroundColor2 == null? "null" : backgroundColor2.toString()).append("\n");
        stringbuilder.append("Border Color: ").append(borderColor.toString()).append("\n");
        return stringbuilder.toString();
    }
}
