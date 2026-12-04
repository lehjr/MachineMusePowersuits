package lehjr.numina.client.gui.geometry;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Renderable;

public interface IDrawable extends Renderable {
    @Override
    void extractRenderState(GuiGraphicsExtractor gfx, int mouseX, int mouseY, float partialTick);

    float getZLevel();

    IDrawable setZLevel(float zLevel);
}
