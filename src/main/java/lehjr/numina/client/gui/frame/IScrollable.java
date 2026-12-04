package lehjr.numina.client.gui.frame;

import lehjr.numina.client.gui.geometry.IDrawableRect;
import lehjr.numina.client.gui.geometry.NuminaGuiShapes;
import lehjr.numina.common.math.Color;
import lehjr.numina.common.utils.MathUtils;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.navigation.ScreenRectangle;
import org.lwjgl.BufferUtils;

import java.nio.FloatBuffer;

public interface IScrollable extends IGuiFrame, IDrawableRect {
    void setTotalSize(int totalSize);

    int getButtonSize();

    void setButtonSize(int buttonSize);

    int getTotalSize();

    double getCurrentScrollPixels();

    void setCurrentScrollPixels(double scrollPixels);

    default double getMaxScrollPixels() {
        return Math.max(getTotalSize() - height(), 0);
    }

    default double getScrollAmount() {
        return 8;
    }

    default void setScrollAmount(double scrollAmount) {
        setCurrentScrollPixels((int) MathUtils.clampDouble(scrollAmount, 0, getMaxScrollPixels()));
    }

    @Override
    default boolean mouseScrolled(double mouseX, double mouseY, double dWheel) {
        if (this.containsPoint(mouseX, mouseY)) {
            setCurrentScrollPixels((int) MathUtils.clampDouble(getCurrentScrollPixels() - dWheel * getScrollAmount(), 0, getMaxScrollPixels()));
            return true;
        }
        return false;
    }

    @Override
    default boolean mouseClicked(double x, double y, int button) {
        if (isVisible() && containsPoint(x, y) && button == 0) {
            double dscroll = 0;
            if (y - top() < getButtonSize() && this.getCurrentScrollPixels() > 0) {
                dscroll = (dscroll - this.getScrollAmount());
            } else if (bottom() - y < getButtonSize()) {
                dscroll = (dscroll + this.getScrollAmount());
            }
            if (dscroll != 0) {
                setCurrentScrollPixels(MathUtils.clampDouble(this.getCurrentScrollPixels() + dscroll, 0.0D, this.getMaxScrollPixels()));
            }
            return true;
        }
        return false;
    }

    default void canScrollDown(GuiGraphicsExtractor gfx, int mouseX, int mouseY, float frameTIme) {
        if (getCurrentScrollPixels() + height() < getTotalSize()) {
            FloatBuffer tri = BufferUtils.createFloatBuffer(6);
            tri.put((float) (left() + width() / 2F)).put((float) bottom());
            tri.put((float) (left() + width() / 2F + 2)).put((float) bottom() - 4);
            tri.put((float) (left() + width() / 2F - 2)).put((float) bottom() - 4);
            tri.flip();
            ScreenRectangle bounds = new ScreenRectangle((int) left(), (int) top(), (int) width(), (int) height());
            NuminaGuiShapes.submitPolygon(gfx, tri, Color.LIGHT_BLUE, bounds);
        }
    }

    default void canScrollUp(GuiGraphicsExtractor gfx, int mouseX, int mouseY, float frameTIme) {
        if (getCurrentScrollPixels() > 0) {
            FloatBuffer tri = BufferUtils.createFloatBuffer(6);
            tri.put((float) (left() + width() / 2F)).put((float) top());
            tri.put((float) (left() + width() / 2F - 2)).put((float) top() + 4);
            tri.put((float) (left() + width() / 2F + 2)).put((float) top() + 4);
            tri.flip();
            ScreenRectangle bounds = new ScreenRectangle((int) left(), (int) top(), (int) width(), (int) height());
            NuminaGuiShapes.submitPolygon(gfx, tri, Color.LIGHT_BLUE, bounds);
        }
    }

    @Override
    default void preRender(GuiGraphicsExtractor gfx, int mouseX, int mouseY, float frameTIme) {
        if (isVisible()) {
            canScrollDown(gfx, mouseX, mouseY, frameTIme);
            canScrollUp(gfx, mouseX, mouseY, frameTIme);
            gfx.enableScissor((int) left(), (int) top(), (int) right(), (int) bottom());
        }
    }

    @Override
    default void postRender(GuiGraphicsExtractor gfx, int mouseX, int mouseY, float partialTicks) {
        if (isVisible()) {
            gfx.disableScissor();
        }
    }
}
