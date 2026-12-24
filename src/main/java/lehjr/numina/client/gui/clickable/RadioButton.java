package lehjr.numina.client.gui.clickable;

import lehjr.numina.client.gui.geometry.MusePoint2D;
import lehjr.numina.common.constants.NuminaIcons;
import lehjr.numina.common.math.Color;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;

public class RadioButton extends AbstractIconButton {
    public boolean isSelected = false;
    Color color = Color.WHITE;

    public RadioButton(ResourceLocation icon, double width, double height, double leftPos, double topPos) {
        super(icon, width, height, leftPos, topPos);
    }

    public RadioButton(ResourceLocation icon, MusePoint2D wh, MusePoint2D ul) {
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
    public void render(GuiGraphics gfx, int mouseX, int mouseY, float partialTick) {
        if (isEnabled() && isVisible()) {
            int x = (int) Math.round(this.left());
            int y = (int) Math.round(this.top());
            int w = (int) Math.round(this.width());
            int h = (int) Math.round(this.height());

            gfx.setColor(color.r, color.g, color.b, color.a);
            gfx.blit(getIcon(), x, y, 0, 0, w, h, w, h);
            gfx.setColor(1.0F, 1.0F, 1.0F, 1.0F);

            if (isSelected) {
                gfx.blit(NuminaIcons.armordisplayselect, x, y, 0, 0, w, h, w, h);
            }
        }
    }
}
