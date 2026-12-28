package lehjr.numina.client.gui.clickable;

import lehjr.numina.client.gui.geometry.IDrawable;
import lehjr.numina.client.gui.geometry.IDrawableRect;
import lehjr.numina.client.gui.geometry.MusePoint2D;
import lehjr.numina.client.gui.geometry.Rect;
import lehjr.numina.common.constants.NuminaIcons;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;

public class Checkbox extends Clickable {
    private final boolean showLabel;
    protected boolean isChecked;
    protected CheckboxTile tile;
    Component label;

    @Deprecated
    public Checkbox(MusePoint2D position, String displayString, boolean isChecked) {
        this(position, Component.literal(displayString), isChecked);
    }

    @Deprecated

    public Checkbox(MusePoint2D position, Component displayString, boolean isChecked) {
        this(position, displayString, isChecked, true);
    }

    public Checkbox(MusePoint2D position, Component displayString, boolean isChecked, boolean showLabel) {
        super(MusePoint2D.ZERO, MusePoint2D.ZERO);
        setPosition(position); // FIXME: IS this center or UL?
        makeNewTile();
        this.label = displayString;
        this.isChecked = isChecked;
        this.enableAndShow();
        this.showLabel = showLabel;
        this.setHeight(20);
    }

    public Checkbox(double left, double top, int width, Component message, boolean checked) {
        super(new Rect(left, top, left + width, top + 20));
        this.isChecked = checked;
        this.label = message;
        this.showLabel = true;
        makeNewTile();
        this.enableAndShow();
    }

    @Override
    public void render(GuiGraphics gfx, int mouseX, int mouseY, float partialTick) {
        super.render(gfx, mouseX, mouseY, partialTick);
        if (this.isVisible()) {
            makeNewTile();
            this.tile.render(gfx, mouseX, mouseY, partialTick);
            if (showLabel) {
                gfx.drawString(
                    Minecraft.getInstance().font,
                    this.label,
                    (int) Math.round(this.tile.centerX() + 10.0D),
                    (int) Math.round(this.tile.centerY() - 4.0D),
                    0xFFFFFFFF,
                    true
                );
            }
        }
    }

    void makeNewTile() {
        if (tile == null) {
            MusePoint2D ul = new MusePoint2D(left() + 2, centerY() - 5);
            this.tile = (new CheckboxTile(ul));//.setBackgroundColor(Color.BLACK).setTopBorderColor(Color.DARK_GREY).setBottomBorderColor(Color.DARK_GREY);
        } else {
            tile.setUL(new MusePoint2D(left() + 2, centerY() - 5));
        }
    }

    @Override
    public boolean containsPoint(double x, double y) {
        if (this.tile == null) {
            makeNewTile();
        }
        return this.isVisible() && this.isEnabled() && this.tile.containsPoint(x, y);
    }

    @Override
    public void setPosition(MusePoint2D position) {
        super.setPosition(position);
        if(tile == null) {
            makeNewTile();
        }
        this.tile.setPosition(position);
    }

    public boolean isChecked() {
        return this.isChecked;
    }

    public void setChecked(boolean checked) {
        this.isChecked = checked;
    }

    @Override
    public void onPressed() {
        if (this.isVisible() && this.isEnabled()) {
            Minecraft.getInstance().getSoundManager().play(SimpleSoundInstance.forUI(SoundEvents.UI_BUTTON_CLICK, 1.0F));
            this.isChecked = !this.isChecked;
        }
        super.onPressed();
    }

    class CheckboxTile extends Rect implements IDrawableRect {
        public CheckboxTile(MusePoint2D ul) {
            super(ul, ul.plus(10, 10));
        }

        @Override
        public void render(GuiGraphics gfx, int mouseX, int mouseY, float partialTick) {
            boolean isHovered = containsPoint(mouseX, mouseY);

            ResourceLocation sprite = isChecked
                ? (isHovered ? ResourceLocation.withDefaultNamespace("widget/checkbox_selected_highlighted")
                : ResourceLocation.withDefaultNamespace("widget/checkbox_selected"))
                : (isHovered ? ResourceLocation.withDefaultNamespace("widget/checkbox_highlighted")
                : ResourceLocation.withDefaultNamespace("widget/checkbox"));

            gfx.blitSprite(
                sprite,
                (int) left(),
                (int) top(),
                (int) width(),
                (int) height()
            );
        }

        @Override
        public float getZLevel() {
            return 0;
        }

        @Override
        public IDrawable setZLevel(float zLevel) {
            return this;
        }
    }
}
