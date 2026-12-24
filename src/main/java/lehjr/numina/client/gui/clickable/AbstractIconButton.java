package lehjr.numina.client.gui.clickable;

import lehjr.numina.client.gui.geometry.MusePoint2D;
import net.minecraft.resources.ResourceLocation;

public abstract class AbstractIconButton extends Clickable {
    ResourceLocation icon;

    public AbstractIconButton(ResourceLocation icon, double width, double height, double leftPos, double topPos) {
        this(icon, new MusePoint2D(width, height), new MusePoint2D(leftPos, topPos));
    }

    public AbstractIconButton(ResourceLocation icon, MusePoint2D wh, MusePoint2D ul) {
        super(ul, wh);
        this.icon = icon;
        super.setWH(wh);
        super.setUL(ul);
    }

    public ResourceLocation getIcon() {
        return icon;
    }
}
