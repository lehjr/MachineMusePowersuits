package lehjr.numina.common.capabilities.render.color;

import lehjr.numina.common.math.Color;

public class ColorStorage implements IColorTag {
    Color color;

    public ColorStorage() {
        color = Color.LIGHT_BLUE;
    }

    public ColorStorage(Color colorIn) {
        color = colorIn;
    }

    @Override
    public Color getColor() {
        return color;
    }

    @Override
    public void setColor(Color color) {
        this.color = color;
    }
}
