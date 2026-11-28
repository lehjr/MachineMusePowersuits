package lehjr.numina.client.gui.clickable.slider;

import com.mojang.blaze3d.systems.RenderSystem;
import lehjr.numina.client.gui.geometry.MusePoint2D;
import lehjr.numina.common.utils.IconUtils;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.network.chat.Component;
import net.minecraft.util.Mth;


/**
 * uses vanilla texture for vanilla look and feel
 */
public class VanillaSlider extends AbstractSlider {
    public Component displayString = Component.empty();
    public Component message = Component.empty();
    public String suffix = "";
    boolean showDecimal = false;
    int precision = 2;
    boolean drawString = true;


    public VanillaSlider(double left, double top, double width, String id) {
        super(left, top, left + width, top + 20, id, true);
    }

    public VanillaSlider(MusePoint2D ul, double width, String id) {
        super(ul, ul.plus(width, 20), id, true);
    }

    public int getFGColor() {
        return this.active ? 16777215 : 10526880; // White : Light Grey
    }
    boolean active = false;

    public void setActive(boolean active) {
        this.active = active;
    }

    @Override
    public void renderBg(GuiGraphics gfx, int mouseX, int mouseY, float frameTime) {
        Font fontrenderer = getMinecraft().font;
        RenderSystem.setShader(GameRenderer::getPositionTexShader);
        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
        RenderSystem.setShaderTexture(0, AbstractWidget.WIDGETS_LOCATION);

        int i = 0;
        float textureStartY = 46F + i * 20F;

        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.enableDepthTest();
        IconUtils.blit(gfx.pose(),
                (float)this.left(), // left
                (float)this.top(),  // top
                (float)0,           // texture startx
                textureStartY,    // texture starty
                (float)(this.width() * 0.5F), // texture uWidth
                (float)this.height()); // texture vHeight

        IconUtils.blit(gfx.pose(),
                (float)centerX(),
                (float)this.top(),
                (float)(200F - this.width() * 0.5F),
                textureStartY,
                (float)(this.width() * 0.5F),
                (float)this.height());



//            this.renderBg(matrixStack, mouseX, mouseY);
        int j = getFGColor();
        gfx.drawCenteredString(fontrenderer, this.getMessage(), (int) (this.left() + this.width() / 2), (int) (this.top() + (this.height() - 8) / 2), j | Mth.ceil(255.0F) << 24);
    }

    Component getMessage() {
        return message;
    }

    @Override
    public void renderKnob(GuiGraphics gfx, int mouseX, int mouseY, float frameTime) {
        RenderSystem.setShader(GameRenderer::getPositionTexShader);
        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
        RenderSystem.setShaderTexture(0, AbstractWidget.WIDGETS_LOCATION);
        int i = (this.containsPoint(mouseX, mouseY) ? 2 : 1) * 20;
        float textureStartY = 46F + i;
        float textureVheight = 20F;
        float textureUwidth = 4F;
        float leftStart = (float)(this.left() + (this.sliderValue * (this.width() - 8F)));

        IconUtils.blit(gfx.pose(),
                leftStart, // left
                (float)this.top(), // top
                0F, // textureStartX
                textureStartY, // textureStartY
                textureUwidth, // textureUwidth
                textureVheight); // textureVheight
        IconUtils.blit(gfx.pose(),
                leftStart + 4,
                (float)this.top(),
                196F,
                textureStartY,
                textureUwidth,
                textureVheight);

        updateSlider();
    }

    public void setDisplayString(Component dispString) {
        this.displayString = dispString;
    }

    public void setMessage(Component pMessage) {
        this.message = pMessage;
    }

    public void setSuffix(String suffix) {
        this.suffix = suffix;
    }

    public void setShowDecimal(boolean showDecimal) {
        this.showDecimal = showDecimal;
    }

    public void setPrecision(int precision) {
        this.precision = precision;
    }

    public void setDrawString(boolean drawString) {
        this.drawString = drawString;
    }

    public void updateSlider() {
        String valString;

        if (showDecimal) {
            valString = Double.toString( (sliderValue * (maxValue - minValue) + minValue));

            if (valString.substring(valString.indexOf(".") + 1).length() > precision) {
                valString = valString.substring(0, valString.indexOf(".") + precision + 1);

                if (valString.endsWith(".")) {
                    valString = valString.substring(0, valString.indexOf(".") + precision);
                }
            } else {
                while (valString.substring(valString.indexOf(".") + 1).length() < precision) {
                    valString = valString + "0";
                }
            }
        } else {
            valString = Integer.toString((int) Math.round(sliderValue * (maxValue - minValue) + minValue));
        }

        if (drawString) {
            setMessage(Component.empty().append(displayString).append(valString).append(suffix));
        }
    }
}
