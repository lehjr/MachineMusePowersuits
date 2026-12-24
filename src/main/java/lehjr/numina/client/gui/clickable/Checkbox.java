package lehjr.numina.client.gui.clickable;

import lehjr.numina.client.gui.geometry.IDrawable;
import lehjr.numina.client.gui.geometry.IDrawableRect;
import lehjr.numina.client.gui.geometry.MusePoint2D;
import lehjr.numina.client.gui.geometry.Rect;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvents;

public class Checkbox extends Clickable {
    // From Minecraft's own Checkbox
    private static final Identifier CHECKBOX_SELECTED_HIGHLIGHTED_SPRITE = Identifier.withDefaultNamespace("widget/checkbox_selected_highlighted");
    private static final Identifier CHECKBOX_SELECTED_SPRITE = Identifier.withDefaultNamespace("widget/checkbox_selected");
    private static final Identifier CHECKBOX_HIGHLIGHTED_SPRITE = Identifier.withDefaultNamespace("widget/checkbox_highlighted");
    private static final Identifier CHECKBOX_SPRITE = Identifier.withDefaultNamespace("widget/checkbox");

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
        setPosition(position);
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

    public Checkbox(double posX, double posY, double width, Component message, boolean checked, boolean showLabel) {
        this(new MusePoint2D(posX, posY), message, checked, showLabel);
        this.setWidth(width);
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor gfx, int mouseX, int mouseY, float partialTick) {
        super.extractRenderState(gfx, mouseX, mouseY, partialTick);

        if (this.isVisible()) {
            makeNewTile();
            this.tile.extractRenderState(gfx, mouseX, mouseY, partialTick);
            if (showLabel) {
                gfx.text(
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
            this.tile = new CheckboxTile(ul);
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
        if (tile == null) {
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
        public void extractRenderState(GuiGraphicsExtractor gfx, int mouseX, int mouseY, float partialTick) {
            Identifier sprite;
            if (Checkbox.this.containsPoint(mouseX, mouseY)) {
                sprite = isChecked ? CHECKBOX_SELECTED_HIGHLIGHTED_SPRITE : CHECKBOX_HIGHLIGHTED_SPRITE;
            } else {
                sprite = isChecked ? CHECKBOX_SELECTED_SPRITE : CHECKBOX_SPRITE;
            }

            gfx.blitSprite(
                RenderPipelines.GUI_TEXTURED,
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
