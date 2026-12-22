package lehjr.numina.client.gui.clickable.slider;

import lehjr.numina.client.gui.frame.ScrollableFrame;
import lehjr.numina.common.constants.NuminaIcons;
import net.minecraft.client.gui.GuiGraphics;

public class VanillaFrameScrollBar extends AbstractSlider {

    ScrollableFrame parent;
    public VanillaFrameScrollBar(ScrollableFrame parent, String id) {
        super(parent.right() -6, parent.top(), parent.right(), parent.bottom(), id,  false);
        this.parent = parent;
        this.setValue(0);
    }

    @Override
    public double getKnobSize() {
        if (parent.getMaxScrollPixels() > 0) {
            return (height() * height()) / this.parent.getTotalSize();
        }
        return 0;
    }

    @Override
    public void renderBg(GuiGraphics gfx, int mouseX, int mouseY, float frameTime) {
        if (parent.getMaxScrollPixels() > 0) {
            int x = (int) Math.round(this.left());
            int y = (int) Math.round(this.top());
            int w = (int) Math.round(this.width());
            int h = (int) Math.round(this.height());
            int topHalfH = h / 2;
            int bottomHalfH = h - topHalfH;

            gfx.blit(NuminaIcons.scrollbar, x, y, 0, 0, w, topHalfH, 256, 256);
            gfx.blit(NuminaIcons.scrollbar, x, y + topHalfH, 0, 256 - bottomHalfH, w, bottomHalfH, 256, 256);
        }
    }

    @Override
    public void renderKnob(GuiGraphics gfx, int mouseX, int mouseY, float frameTime) {
        int knobHeight = (int) Math.round(getKnobSize());
        if (knobHeight > 0) {
            int textureLeft = (this.containsPoint(mouseX, mouseY) ? 2 : 1) * 6;
            int x = (int) Math.round(this.left());
            int w = (int) Math.round(this.width());
            int knobTop = (int) Math.round(this.top() + (this.sliderValue * (this.height() - knobHeight)));
            int topHalfH = knobHeight / 2;
            int bottomHalfH = knobHeight - topHalfH;

            gfx.blit(NuminaIcons.scrollbar, x, knobTop, textureLeft, 0, w, topHalfH, 256, 256);
            gfx.blit(NuminaIcons.scrollbar, x, knobTop + topHalfH, textureLeft, 256 - bottomHalfH, w, bottomHalfH, 256, 256);
        }
    }
}
