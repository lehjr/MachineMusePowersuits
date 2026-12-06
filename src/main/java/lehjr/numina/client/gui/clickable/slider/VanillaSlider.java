package lehjr.numina.client.gui.clickable.slider;

import com.mojang.blaze3d.systems.RenderSystem;
import lehjr.numina.client.gui.geometry.MusePoint2D;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.util.ARGB;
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
    private static final Identifier SLIDER_SPRITE = Identifier.fromNamespaceAndPath("minecraft","widget/slider");
    private static final Identifier HIGHLIGHTED_SPRITE = Identifier.fromNamespaceAndPath("minecraft","widget/slider_highlighted");
    private static final Identifier SLIDER_HANDLE_SPRITE = Identifier.fromNamespaceAndPath("minecraft","widget/slider_handle");
    private static final Identifier SLIDER_HANDLE_HIGHLIGHTED_SPRITE = Identifier.fromNamespaceAndPath("minecraft","widget/slider_handle_highlighted");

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

    float alpha = 1F;

    @Override
    public void renderBg(GuiGraphicsExtractor gfx, int mouseX, int mouseY, float frameTime) {
        Identifier sprite = this.containsPoint(mouseX, mouseY) ? HIGHLIGHTED_SPRITE : SLIDER_SPRITE;
        gfx.blitSprite(
            RenderPipelines.GUI_TEXTURED,
            sprite,
            (int) this.left(),
            (int) this.top(),
            (int) this.width(),
            (int) this.height(),
            ARGB.white(this.alpha)
        );
        Font fontrenderer = getMinecraft().font;
        int j = getFGColor();
        gfx.centeredText(
            fontrenderer,
            this.getMessage(),
            (int) (this.left() + this.width() / 2),
            (int) (this.top() + (this.height() - 8) / 2),
            j | Mth.ceil(this.alpha * 255.0F) << 24
        );
    }


    Component getMessage() {
        return message;
    }

    @Override
    public void renderKnob(GuiGraphicsExtractor gfx, int mouseX, int mouseY, float frameTime) {
        Identifier sprite = this.containsPoint(mouseX, mouseY) ? SLIDER_HANDLE_HIGHLIGHTED_SPRITE : SLIDER_HANDLE_SPRITE;
        gfx.blitSprite(
            RenderPipelines.GUI_TEXTURED,
            sprite,
            (int) this.left() + (int) (this.sliderValue * (this.width() - 8)),
            (int) this.top(),
            8,
            (int) this.height(),
            ARGB.white(this.alpha)
        );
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
