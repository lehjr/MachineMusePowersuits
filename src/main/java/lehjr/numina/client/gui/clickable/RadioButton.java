package lehjr.numina.client.gui.clickable;

import lehjr.numina.client.gui.geometry.MusePoint2D;
import lehjr.numina.common.constants.NuminaIcons;
import lehjr.numina.common.math.Color;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.resources.Identifier;

public class RadioButton extends AbstractIconButton {
    public boolean isSelected = false;
    Color color = Color.WHITE;

    public RadioButton(Identifier icon, double width, double height, double leftPos, double topPos) {
        super(icon, width, height, leftPos, topPos);
    }

    public RadioButton(Identifier icon, MusePoint2D wh, MusePoint2D ul) {
        super(icon, wh, ul);
    }


    public RadioButton setColor(Color color) {
        this.color = color;
        return this;
    }

    public Color getColor() {
        return color;
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor gfx, int mouseX, int mouseY, float partialTick) {
        if (isEnabled() && isVisible()) {
            gfx.blitSprite(
                RenderPipelines.GUI_TEXTURED,
                getIcon(),
                (int) Math.round(this.left()),
                (int) Math.round(this.top()),
                (int) Math.round(this.width()),
                (int) Math.round(this.height()),
                color.getARGBInt()
            );
            if (isSelected) {
                gfx.blitSprite(
                    RenderPipelines.GUI_TEXTURED,
                    NuminaIcons.armordisplayselect,
                    (int) Math.round(this.left()),
                    (int) Math.round(this.top()),
                    (int) Math.round(this.width()),
                    (int) Math.round(this.height()),
                    Color.WHITE.getARGBInt()
                );
            }
        }
    }
}
