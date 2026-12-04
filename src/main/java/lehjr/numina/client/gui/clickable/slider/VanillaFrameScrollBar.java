package lehjr.numina.client.gui.clickable.slider;

import com.mojang.blaze3d.systems.RenderSystem;
import lehjr.numina.client.gui.frame.ScrollableFrame;
import lehjr.numina.common.constants.NuminaConstants;
import lehjr.numina.common.utils.IconUtils;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.resources.Identifier;

public class VanillaFrameScrollBar extends AbstractSlider {
    Identifier SCROLL_TEXTURE = Identifier.fromNamespaceAndPath(NuminaConstants.MOD_ID, "textures/gui/scrollbar.png");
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
    public void renderBg(GuiGraphicsExtractor gfx, int mouseX, int mouseY, float frameTime) {
        if (parent.getMaxScrollPixels() > 0) {
            RenderSystem.setShader(GameRenderer::getPositionTexShader);
            RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
            RenderSystem.setShaderTexture(0, SCROLL_TEXTURE);

            RenderSystem.enableBlend();
            RenderSystem.defaultBlendFunc();
            RenderSystem.enableDepthTest();
            IconUtils.blit(gfx.pose(),
                (float)this.left(),  // left
                (float)this.top(),   // top
                (float)0,                  // texture start x
                (float)0,                  // texture start y
                (float)(this.width()), // texture uWidth
                (float)(this.height() * 0.5)); // texture vHeight

            IconUtils.blit(
                gfx.pose(),
                (float)this.left(), //  left
                (float)centerY(), // top
                (float) 0, // texture startX
                (float) (256 - (this.height() * 0.5)),  // texture startY
                (float)this.width(), // uWidth
                (float)(this.height() * 0.5)); // vHeight
        }
    }

    @Override
    public void renderKnob(GuiGraphicsExtractor gfx, int mouseX, int mouseY, float frameTime) {
        if (getKnobSize() > 0) {
            RenderSystem.setShader(GameRenderer::getPositionTexShader);
            RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
            RenderSystem.setShaderTexture(0, SCROLL_TEXTURE);
            int textureLeft = (this.containsPoint(mouseX, mouseY) ? 2 : 1) * 6;
            double knobTop = (this.top() + (this.sliderValue * (this.height() - getKnobSize())));
            double halfKnobSize = getKnobSize() * 0.5;

            IconUtils.blit(gfx.pose(),
                // left pos
                (float)left(),
                // top pos
                (float)knobTop,
                // texture start x
                (float)textureLeft,
                // texture start y
                0,
                // texture end x
                (float)width(),
                // texture end y
                (float)halfKnobSize);

            IconUtils.blit(gfx.pose(),
                // left pos
                (float) this.left(),
                // top pos
                (float) (knobTop + halfKnobSize),
                // texture start x
                (float)textureLeft,
                // texture start y
                (float)(256 - halfKnobSize),
                // texture end x
                (float)this.width(),
                // texture end y
                (float)halfKnobSize);
        }
    }
}
