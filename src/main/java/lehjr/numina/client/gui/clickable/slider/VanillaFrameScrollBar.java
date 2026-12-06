package lehjr.numina.client.gui.clickable.slider;

import lehjr.numina.client.gui.frame.ScrollableFrame;
import lehjr.numina.common.constants.NuminaConstants;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.resources.Identifier;

public class VanillaFrameScrollBar extends AbstractSlider {
    Identifier SCROLL_TEXTURE = Identifier.fromNamespaceAndPath(NuminaConstants.MOD_ID, "textures/gui/scrollbar.png");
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

            gfx.blit(
                RenderPipelines.GUI_TEXTURED,
                SCROLL_TEXTURE,
                x,
                (int) Math.round(this.top()),
                0.0F,
                0.0F,
                w,
                halfH,
                256,
                256
            );

            gfx.blit(
                RenderPipelines.GUI_TEXTURED,
                SCROLL_TEXTURE,
                x,
                (int) Math.round(centerY()),
                0.0F,
                (float) (256 - halfH),
                w,
                halfH,
                256,
                256
            );
        }
    }

    @Override
    public void renderKnob(GuiGraphicsExtractor gfx, int mouseX, int mouseY, float frameTime) {
        double knobSize = getKnobSize();
        if (knobSize > 0) {
            int x = (int) Math.round(this.left());
            int w = (int) Math.round(this.width());
            float textureLeft = (this.containsPoint(mouseX, mouseY) ? 2 : 1) * 6.0F;
            double knobTop = this.top() + (this.sliderValue * (this.height() - knobSize));
            int halfKnobH = (int) Math.round(knobSize * 0.5);

            gfx.blit(
                RenderPipelines.GUI_TEXTURED,
                SCROLL_TEXTURE,
                x,
                (int) Math.round(knobTop),
                textureLeft,
                0.0F,
                w,
                halfKnobH,
                256,
                256
            );

            gfx.blit(
                RenderPipelines.GUI_TEXTURED,
                SCROLL_TEXTURE,
                x,
                (int) Math.round(knobTop + halfKnobH),
                textureLeft,
                (float) (256 - halfKnobH),
                w,
                halfKnobH,
                256,
                256
            );
        }
    }
}
