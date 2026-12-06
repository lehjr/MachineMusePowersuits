package lehjr.powersuits.client.gui.cosmetic.colorpicker;

import lehjr.numina.client.gui.clickable.RadioButton;
import lehjr.numina.client.gui.geometry.MusePoint2D;
import lehjr.numina.common.constants.NuminaIcons;
import lehjr.numina.common.math.Color;
import lehjr.numina.common.utils.IconUtils;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.renderer.RenderPipelines;

public class PlusButton extends RadioButton {
    public PlusButton(double leftPos, double topPos) {
        super(NuminaIcons.plusSign, 8, 8, leftPos, topPos);
    }

    public PlusButton(MusePoint2D ul) {
        super(NuminaIcons.plusSign, new MusePoint2D(8,8), ul);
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
                Color.GREEN.getARGBInt()
            );
        }
    }
}
