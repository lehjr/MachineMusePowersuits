package lehjr.numina.client.gui.clickable;

import com.mojang.blaze3d.vertex.VertexConsumer;
import lehjr.numina.client.gui.geometry.MusePoint2D;
import lehjr.numina.common.math.Color;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.RenderType;
import org.joml.Matrix4f;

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
    public void render(GuiGraphics gfx, int mouseX, int mouseY, float partialTick) {
        float x = (float) this.left();
        float y = (float) this.top();
        int argb = Color.LIGHT_BLUE.getARGBInt();

        float x1, y1, x2, y2, x3, y3;
        switch (arrowDirection) {
            case UP -> {
                x1 = x + 5; y1 = y + 2;
                x2 = x + 3; y2 = y + 6;
                x3 = x + 7; y3 = y + 6;
            }
            case RIGHT -> {
                x1 = x + 3; y1 = y + 2;
                x2 = x + 3; y2 = y + 6;
                x3 = x + 7; y3 = y + 4;
            }
            case DOWN -> {
                x1 = x + 3; y1 = y + 2;
                x2 = x + 5; y2 = y + 6;
                x3 = x + 7; y3 = y + 2;
            }
            case LEFT -> {
                x1 = x + 7; y1 = y + 6;
                x2 = x + 7; y2 = y + 2;
                x3 = x + 3; y3 = y + 4;
            }
            default -> {
                return;
            }
        }

        Matrix4f matrix = gfx.pose().last().pose();
        VertexConsumer consumer = gfx.bufferSource().getBuffer(RenderType.gui());
        consumer.vertex(matrix, x1, y1, zLevel).color(argb);
        consumer.vertex(matrix, x2, y2, zLevel).color(argb);
        consumer.vertex(matrix, x3, y3, zLevel).color(argb);
        consumer.vertex(matrix, x3, y3, zLevel).color(argb);
        gfx.flush();
    }

    public enum ArrowDirection {
        UP,
        RIGHT,
        DOWN,
        LEFT
    }
}
