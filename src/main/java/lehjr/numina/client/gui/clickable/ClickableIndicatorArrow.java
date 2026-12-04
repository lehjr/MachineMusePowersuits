package lehjr.numina.client.gui.clickable;

import lehjr.numina.client.gui.geometry.MusePoint2D;
import lehjr.numina.client.gui.geometry.NuminaGuiShapes;
import lehjr.numina.common.math.Color;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.navigation.ScreenRectangle;
import org.lwjgl.BufferUtils;

import java.nio.FloatBuffer;

public class ClickableIndicatorArrow extends Clickable {
    public float zLevel = 0;
    ArrowDirection arrowDirection = ArrowDirection.RIGHT;

    public ClickableIndicatorArrow() {
        super(MusePoint2D.ZERO, new MusePoint2D(8, 8));
    }

    public void setDirection(ArrowDirection arrowDirection) {
        this.arrowDirection = arrowDirection;
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor gfx, int mouseX, int mouseY, float partialTick) {
        if (!isVisible()) {
            return;
        }

        FloatBuffer tri = BufferUtils.createFloatBuffer(6);
        float l = (float) this.left();
        float t = (float) this.top();

        switch (arrowDirection) {
        case UP -> tri.put(l + 5).put(t + 2)
            .put(l + 3).put(t + 6)
            .put(l + 7).put(t + 6);
        case RIGHT -> tri.put(l + 3).put(t + 2)
            .put(l + 3).put(t + 6)
            .put(l + 7).put(t + 4);
        case DOWN -> tri.put(l + 3).put(t + 2)
            .put(l + 5).put(t + 6)
            .put(l + 7).put(t + 2);
        case LEFT -> tri.put(l + 7).put(t + 2)
            .put(l + 7).put(t + 6)
            .put(l + 3).put(t + 4);
        }
        tri.flip();

        ScreenRectangle bounds = new ScreenRectangle((int) l, (int) t, (int) this.width(), (int) this.height());
        NuminaGuiShapes.submitPolygon(gfx, tri, Color.LIGHT_BLUE, bounds);
    }

    public enum ArrowDirection {
        UP,
        RIGHT,
        DOWN,
        LEFT
    }
}
