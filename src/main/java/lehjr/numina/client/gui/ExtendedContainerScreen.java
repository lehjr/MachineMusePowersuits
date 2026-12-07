package lehjr.numina.client.gui;

import com.mojang.blaze3d.platform.InputConstants;
import lehjr.numina.client.gui.frame.IGuiFrame;
import lehjr.numina.client.gui.geometry.IRect;
import lehjr.numina.client.gui.geometry.MusePoint2D;
import lehjr.numina.common.container.slot.IHideableSlot;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Renderable;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;

import org.jspecify.annotations.Nullable;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * TODO: inventory label
 * @param <T>
 */
public class ExtendedContainerScreen<T extends AbstractContainerMenu> extends AbstractContainerScreen<T> implements IRect {
    public ExtendedContainerScreen(T screenAbstractContainerMenu, Inventory inv, Component titleIn) {
        super(screenAbstractContainerMenu, inv, titleIn);
    }

    public ExtendedContainerScreen(T screenAbstractContainerMenu, Inventory inv, Component titleIn, int guiWidth, int guiHeight) {
        super(screenAbstractContainerMenu, inv, titleIn, guiWidth, guiHeight);
    }

    MusePoint2D getUlOffset () {
        return new MusePoint2D(leftPos, topPos);
    }

    public IContainerULOffSet.ulGetter ulGetter() {
        return () -> getUlOffset();
    }

    @Override
    protected void extractSlot(GuiGraphicsExtractor gfx, Slot slot, int mouseX, int mouseY) {
        if (slot instanceof IHideableSlot) {
            if (slot.isActive()) {
                super.extractSlot(gfx, slot, mouseX, mouseY);
            }
        } else {
            super.extractSlot(gfx, slot, mouseX, mouseY);
        }
    }

    @Override
    public void init() {
        super.init();
    }

    public void addFrame(IGuiFrame frame) {
        renderables.add(frame);
    }

    public void removeFrame(IGuiFrame frame) {
        renderables.remove(frame);
    }

    @Override
    public void extractBackground(GuiGraphicsExtractor gfx, int mouseX, int mouseY, float partialTick) {
        update(mouseX, mouseY);
        renderFrames(gfx, mouseX, mouseY, partialTick);
    }

    public void update(double x, double y) {
        renderables.stream().filter(IGuiFrame.class::isInstance).map(IGuiFrame.class::cast).forEach(frame -> frame.update(x, y));
    }

    public void renderFrames(GuiGraphicsExtractor gfx, int mouseX, int mouseY, float partialTicks) {
        renderables.stream().filter(IGuiFrame.class::isInstance).map(IGuiFrame.class::cast)
            .forEach(frame->frame.extractRenderState(gfx, mouseX, mouseY, partialTicks));
    }

    @Override
    protected void extractLabels(GuiGraphicsExtractor gfx, int mouseX, int mouseY) {
        super.extractLabels(gfx, mouseX, mouseY);
        renderFrameLabels(gfx, mouseX, mouseY);
    }

    public void renderFrameLabels(GuiGraphicsExtractor gfx, int mouseX, int mouseY) {
        renderables.stream().filter(IGuiFrame.class::isInstance).map(IGuiFrame.class::cast)
            .forEach(frame -> frame.renderLabels(gfx, mouseX, mouseY));
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double scrollX, double scrollY) {
        if (renderables.stream().filter(IGuiFrame.class::isInstance).map(IGuiFrame.class::cast)
            .anyMatch(frame->frame.mouseScrolled(mouseX, mouseY, scrollY))) {
            return true;
        }
        return super.mouseScrolled(mouseX, mouseY, scrollX, scrollY);
    }

    /**
     * Called when the mouse is clicked.
     */
    @Override
    public boolean mouseClicked(MouseButtonEvent event, boolean doubleClick) {
        int button = normalizeMouseButton(event.button());
        for (Renderable renderable : renderables) {
            if (renderable instanceof IGuiFrame frame) {
                if (frame.mouseClicked(event.x(), event.y(), button)) {
                    return true;
                }
            }
        }
        return super.mouseClicked(event, doubleClick);
    }

    @Override
    protected boolean isHovering(int pX, int pY, int pWidth, int pHeight, double pMouseX, double pMouseY) {
        return super.isHovering(pX, pY, pWidth, pHeight, pMouseX, pMouseY);
    }

    /**
     * Called when the mouse is moved or a mouse button is released. Signature:
     * (mouseX, mouseY, which) which==-1 is mouseMove, which==0 or which==1 is
     * mouseUp
     */
    @Override
    public boolean mouseReleased(MouseButtonEvent event) {
        int button = normalizeMouseButton(event.button());
        for (Renderable renderable : renderables) {
            if (renderable instanceof IGuiFrame frame) {
                if (frame.mouseReleased(event.x(), event.y(), button)) {
                    return true;
                }
            }
        }
        return super.mouseReleased(event);
    }

    private static int normalizeMouseButton(int sdlButton) {
        return switch (sdlButton) {
            case InputConstants.MOUSE_BUTTON_LEFT -> 0;   // 1 -> 0
            case InputConstants.MOUSE_BUTTON_RIGHT -> 1;  // 3 -> 1
            case InputConstants.MOUSE_BUTTON_MIDDLE -> 2; // 2 -> 2
            default -> sdlButton - 1;
        };
    }

    @Override
    protected void extractTooltip(GuiGraphicsExtractor gfx, int mouseX, int mouseY) {
        super.extractTooltip(gfx, mouseX, mouseY);
        List<Component> tooltip = getToolTip(mouseX, mouseY);
        if (tooltip != null) {
            gfx.setComponentTooltipForNextFrame(Minecraft.getInstance().font, tooltip, mouseX, mouseY);
        }
    }

    // FIXME: Temporary method for rendering tooltips for slots until I fix the GUI's using workarounds, or until I forget

    public void superRenderTooltip(GuiGraphicsExtractor gfx, int mouseX, int mouseY) {
        if (this.menu.getCarried().isEmpty() && this.hoveredSlot != null && this.hoveredSlot.hasItem()) {
            ItemStack itemstack = this.hoveredSlot.getItem();
            gfx.setTooltipForNextFrame(this.font, this.getTooltipFromContainerItem(itemstack), itemstack.getTooltipImage(), itemstack, mouseX, mouseY);
        }
    }

    @Nullable
    public List<Component> getToolTip(int mouseX, int mouseY) {
        return renderables.stream()
            .filter(IGuiFrame.class::isInstance)
            .map(IGuiFrame.class::cast)
            .map(frame -> frame.getToolTip(mouseX, mouseY))
            .filter(Objects::nonNull).findFirst().orElse(null);
    }

    public MusePoint2D center() {
        return new MusePoint2D(leftPos, topPos).plus(width * 0.5, height * 0.5);
    }

    protected IRect belowMe;
    protected IRect aboveMe;
    protected IRect leftOfMe;
    protected IRect rightOfMe;

    @Override
    public double left() {
        return leftPos;
    }

    @Override
    public IRect setLeft(double value) {
        leftPos = (int) value;
        return this;
    }

    @Override
    public double top() {
        return topPos;
    }

    @Override
    public IRect setTop(double value) {
        this.topPos = (int) value;
        return this;
    }

    @Override
    public double right() {
        return left() + imageWidth;
    }

    @Override
    public IRect setRight(double value) {
        return setLeft(value - imageWidth);
    }

    @Override
    public double bottom() {
        return top() + imageHeight;
    }

    @Override
    public IRect setBottom(double value) {
        return setTop(value - imageHeight);
    }

    @Override
    public double width() {
        return imageWidth;
    }

    @Override
    public IRect setWidth(double value) {
        //        this.imageWidth = (int) value;
        return this;
    }

    @Override
    public double height() {
        return imageHeight;
    }

    @Override
    public IRect setHeight(double value) {
        //        this.imageHeight = (int) value;
        return this;
    }

    @Override
    public void setPosition(MusePoint2D positionIn) {
        IRect.super.setPosition(positionIn);
    }

    @Override
    public MusePoint2D getUL() {
        return new MusePoint2D(left(), top());
    }

    @Override
    public IRect setUL(MusePoint2D ul) {
        setLeft(ul.x());
        setTop(ul.y());
        return this;
    }

    @Override
    public MusePoint2D getWH() {
        return new MusePoint2D(imageWidth, imageHeight);
    }

    @Override
    public IRect setWH(MusePoint2D wh) {
        setWidth(wh.x());
        setHeight(wh.y());
        return this;
    }

    @Override
    public IRect setAbove(IRect belowMe) {
        this.belowMe = belowMe;
        return this;
    }

    @Override
    public IRect setLeftOf(IRect rightOfMe) {
        this.rightOfMe = rightOfMe;
        return this;
    }

    @Override
    public IRect setBelow(IRect aboveMe) {
        this.aboveMe = aboveMe;
        return this;
    }

    @Override
    public IRect setRightOf(IRect leftOfMe) {
        this.leftOfMe = leftOfMe;
        return this;
    }
}
