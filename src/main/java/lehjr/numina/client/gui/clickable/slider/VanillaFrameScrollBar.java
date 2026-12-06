package lehjr.numina.client.gui.clickable.slider;

import lehjr.numina.client.gui.frame.ScrollableFrame;
import lehjr.numina.common.constants.NuminaConstants;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.resources.Identifier;

public class VanillaFrameScrollBar extends AbstractSlider {
    Identifier SCROLL_TEXTURE = Identifier.fromNamespaceAndPath(NuminaConstants.MOD_ID, "scrollbar");
    ScrollableFrame parent;

    public VanillaFrameScrollBar(ScrollableFrame parent, String id) {
        super(parent.right() - 6, parent.top(), parent.right(), parent.bottom(), id, false);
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
    public void renderBg(GuiGraphicsExtractor gfx, int mouseX, int mouseY, float frameTime) {
        if (parent.getMaxScrollPixels() > 0) {
            int x = (int) Math.round(this.left());
            int w = (int) Math.round(this.width());
            int halfH = (int) Math.round(this.height() * 0.5);

            gfx.blitSprite(
                RenderPipelines.GUI_TEXTURED,
                SCROLL_TEXTURE,
                256,
                256,
                0,
                0,
                x,
                (int) Math.round(this.top()),
                w,
                halfH
            );

            gfx.blitSprite(
                RenderPipelines.GUI_TEXTURED,
                SCROLL_TEXTURE,
                256,
                256,
                0,
                256 - halfH,
                x,
                (int) Math.round(centerY()),
                w,
                halfH
            );
        }
    }

    @Override
    public void renderKnob(GuiGraphicsExtractor gfx, int mouseX, int mouseY, float frameTime) {
        double knobSize = getKnobSize();
        if (knobSize > 0) {
            int x = (int) Math.round(this.left());
            int w = (int) Math.round(this.width());
            int textureLeft = (this.containsPoint(mouseX, mouseY) ? 2 : 1) * 6;
            double knobTop = this.top() + (this.sliderValue * (this.height() - knobSize));
            int halfKnobH = (int) Math.round(knobSize * 0.5);

            gfx.blitSprite(
                RenderPipelines.GUI_TEXTURED,
                SCROLL_TEXTURE,
                256,
                256,
                textureLeft,
                0,
                x,
                (int) Math.round(knobTop),
                w,
                halfKnobH
            );

            gfx.blitSprite(
                RenderPipelines.GUI_TEXTURED,
                SCROLL_TEXTURE,
                256,
                256,
                textureLeft,
                256 - halfKnobH,
                x,
                (int) Math.round(knobTop + halfKnobH),
                w,
                halfKnobH
            );
        }
    }
}
