package lehjr.powersuits.client.gui.cosmetic.colorpicker;

import lehjr.numina.client.gui.clickable.RadioButton;
import lehjr.numina.client.gui.geometry.MusePoint2D;
import lehjr.numina.common.math.Color;
import lehjr.numina.common.utils.IconUtils;
import net.minecraft.client.gui.GuiGraphicsExtractor;

public class ColorRadioButton extends RadioButton {
    public int index = 0;
    public ColorRadioButton(double leftPos, double topPos, Color color) {
        super(IconUtils.getIcon().colorclicker, 8, 8, leftPos, topPos);
    }

    public ColorRadioButton(MusePoint2D pos, Color color) {
        super(IconUtils.getIcon().colorclicker, new MusePoint2D(8,8), pos);
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor gfx, int mouseX, int mouseY, float partialTick) {
        super.extractRenderState(gfx, mouseX, mouseY, partialTick);
    }
}
