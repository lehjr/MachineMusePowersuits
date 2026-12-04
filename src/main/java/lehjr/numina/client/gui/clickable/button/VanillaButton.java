package lehjr.numina.client.gui.clickable.button;

import com.mojang.blaze3d.systems.RenderSystem;
import lehjr.numina.client.gui.clickable.Clickable;
import lehjr.numina.client.gui.geometry.MusePoint2D;
import lehjr.numina.client.gui.geometry.Rect;
import lehjr.numina.common.utils.StringUtils;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.util.ARGB;
import net.minecraft.util.Mth;

import java.util.ArrayList;
import java.util.List;

/**
 * Vanilla styled button based on vanilla button
 */
public class VanillaButton extends Clickable {
    List<Component> toolTip = new ArrayList<>();
    Component label;
    static final Identifier BUTTON = Identifier.fromNamespaceAndPath("minecraft", "widget/button");
    static final Identifier BUTTON_DISABLED = Identifier.fromNamespaceAndPath("minecraft","widget/button_disabled");
    static final Identifier BUTTON_HIGHLIGHTED = Identifier.fromNamespaceAndPath("minecraft","widget/button_highlighted");

    /**
     * For a button with a set width
     * @param left
     * @param top
     * @param width
     * @param label
     * @param enabled
     */
    public VanillaButton(double left, double top, double width, Component label, boolean enabled) {
        super(new Rect(left, top, left + width, top + 20));
        this.label = label;
        this.setEnabled(enabled);
    }

    public VanillaButton(double left, double top, Component label, boolean enabled) {
        this(new MusePoint2D(left, top), label, enabled);
    }

    public VanillaButton(MusePoint2D ul, Component label, boolean enabled) {
        super(ul, MusePoint2D.ZERO, false);
        this.label = label;
        this.setWH(new MusePoint2D(StringUtils.getStringWidth(label.getString()) + 20, 20));
        this.setEnabled(enabled);
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor gfx, int mouseX, int mouseY, float partialTick) {
        if (isVisible()) {
            renderButton(gfx, mouseX, mouseY, partialTick);
            renderBg(gfx, mouseX, mouseY, partialTick);
        }
    }

    public static final int UNSET_FG_COLOR = -1;
    protected int packedFGColor = UNSET_FG_COLOR;

    public int getFGColor() {
        if (packedFGColor != UNSET_FG_COLOR) return packedFGColor;
        return this.isEnabled() ? 16777215 : 10526880; // White : Light Grey
    }

    public void setToolTip(List<Component> toolTip) {
        this.toolTip = toolTip;
    }

    public float getAlpha() {
        return alpha;
    }

    float alpha = 1;

    protected int getYImage(boolean pIsHovered) {
        int i = 1;
        if (!this.isEnabled()) {
            i = 0;
        } else if (pIsHovered) {
            i = 2;
        }

        return i;
    }

    protected void renderButton(GuiGraphicsExtractor gfx, int mouseX, int mouseY, float partialTick) {
        Identifier sprite;
        if (this.isEnabled()) {
            sprite = this.containsPoint(mouseX, mouseY) ? BUTTON_HIGHLIGHTED : BUTTON;
        } else {
            sprite = BUTTON_DISABLED;
        }
        gfx.blitSprite(
            RenderPipelines.GUI_TEXTURED,
            sprite,
            (int) this.left(),
            (int) this.top(),
            (int) this.width(),
            (int) this.height(),
            ARGB.white(this.alpha)
        );

        int fgColor = getFGColor();
        gfx.centeredText(
            StringUtils.getFontRenderer(),
            this.getLabel(),
            (int) (this.left() + this.width() / 2),
            (int) (this.top() + (this.height() - 8) / 2),
            fgColor | Mth.ceil(this.alpha * 255.0F) << 24
        );
    }

    protected void renderBg(GuiGraphicsExtractor gfx, int pMouseX, int pMouseY, float frameTime) {
    }

    public void setLabel(Component label) {
        this.label = label;
    }

    public Component getLabel() {
        return label;
    }

    @Override
    public List<Component> getToolTip(int x, int y) {
        if (this.containsPoint(x, y)) {
            if (toolTip.isEmpty()) {
                return super.getToolTip(x, y);
            }
            return toolTip;
        }
        return null;
    }
}
