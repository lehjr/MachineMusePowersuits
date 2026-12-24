package lehjr.powersuits.client.gui.keymap;

import lehjr.numina.client.gui.clickable.Checkbox;
import lehjr.numina.client.gui.clickable.button.VanillaButton;
import lehjr.numina.client.gui.clickable.slider.VanillaFrameScrollBar;
import lehjr.numina.client.gui.frame.AbstractGuiFrame;
import lehjr.numina.client.gui.frame.ScrollableFrame;
import lehjr.numina.client.gui.geometry.MusePoint2D;
import lehjr.numina.client.gui.geometry.Rect;
import lehjr.numina.common.capabilities.inventory.modularitem.IModularItem;
import lehjr.numina.common.registration.NuminaCapabilities;
import lehjr.numina.client.render.item.OfflineModuleRenderer;
import lehjr.powersuits.client.control.KeyMappingReaderWriter;
import lehjr.powersuits.client.control.KeymappingKeyHandler;
import lehjr.powersuits.client.control.MPSKeyMapping;
import lehjr.powersuits.client.overlay.MPSOverlay;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class KeymapFrame extends ScrollableFrame {
    @Nullable
    MPSKeyMapping keybindingToRemap = null;
    VanillaFrameScrollBar scrollBar;
    List<KeyBindSubFrame> keyBindSubFrames = new ArrayList<>();

    public KeymapFrame(MusePoint2D topleft, MusePoint2D bottomright) {
        super(new Rect(topleft, bottomright));
        this.enableAndShow();
        keybindingToRemap = null;
        this.scrollBar = new VanillaFrameScrollBar(this, "slider");
    }

    @Override
    public void setVisible(boolean visible) {
        super.setVisible(visible);
        loadConditions();
    }

    private static ItemStack resolveDisplayStack(MPSKeyMapping kb) {
        LocalPlayer player = Minecraft.getInstance().player;
        if (player != null) {
            for (EquipmentSlot slot : EquipmentSlot.values()) {
                IModularItem cap = NuminaCapabilities.getModularItemOrModeChangingCapability(player.getItemBySlot(slot));
                if (cap != null) {
                    int index = cap.findInstalledModuleByGroup(kb.moduleGroup);
                    if (index != -1) {
                        return cap.getStackInSlot(index);
                    }
                }
            }
            for (int i = 0; i < player.getInventory().getContainerSize(); i++) {
                IModularItem cap = NuminaCapabilities.getModularItemOrModeChangingCapability(player.getInventory().getItem(i));
                if (cap != null) {
                    int index = cap.findInstalledModuleByGroup(kb.moduleGroup);
                    if (index != -1) {
                        return cap.getStackInSlot(index);
                    }
                }
            }
        }
        return new ItemStack(BuiltInRegistries.ITEM.getValue(kb.registryName));
    }

    public void loadConditions() {
        this.keyBindSubFrames = new ArrayList<>();
        this.totalSize = 0;
        KeymappingKeyHandler.keyMappings.values().stream()
            .sorted(Comparator.comparing(kb -> resolveDisplayStack(kb).getHoverName().getString()))
            .forEach(keyBinding -> {
                KeyBindSubFrame prev = !keyBindSubFrames.isEmpty() ? keyBindSubFrames.getLast() : null;
                KeyBindSubFrame subFrame = new KeyBindSubFrame(left(), top(), width() - 8, keyBinding, prev);
                keyBindSubFrames.add(subFrame);
                this.totalSize += (int) subFrame.height();
            });
    }

    private boolean isSubFrameVisible(KeyBindSubFrame subframe) {
        double viewTop = top() + this.currentScrollPixels;
        double viewBottom = bottom() + this.currentScrollPixels;
        return subframe.bottom() > viewTop && subframe.top() < viewBottom;
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor gfx, int mouseX, int mouseY, float partialTick) {
        super.extractRenderState(gfx, mouseX, mouseY, partialTick);
        if (this.isEnabled() && this.isVisible()) {
            super.preRender(gfx, mouseX, mouseY, partialTick);
            gfx.pose().pushMatrix();
            gfx.pose().translate(0.0F, (float) -this.currentScrollPixels);

            for (KeyBindSubFrame subframe : keyBindSubFrames) {
                if (isSubFrameVisible(subframe)) {
                    subframe.extractRenderState(gfx, mouseX, (int) (currentScrollPixels + mouseY), partialTick);
                }
            }
            gfx.pose().popMatrix();
            super.postRender(gfx, mouseX, mouseY, partialTick);
            scrollBar.extractRenderState(gfx, mouseX, mouseY, partialTick);
        } else {
            super.preRender(gfx, mouseX, mouseY, partialTick);
            super.postRender(gfx, mouseX, mouseY, partialTick);
        }
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (this.isEnabled() && this.isVisible()) {
            super.mouseClicked(mouseX, mouseY, button);
            if (scrollBar.mouseClicked(mouseX, mouseY, button)) {
                return true;
            }

            if (containsPoint(mouseX, mouseY)) {
                for (KeyBindSubFrame subframe : keyBindSubFrames) {
                    if (isSubFrameVisible(subframe) && subframe.mouseClicked(mouseX, mouseY + getCurrentScrollPixels(), button)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override
    public void update(double mouseX, double mouseY) {
        scrollBar.setMaxValue(getMaxScrollPixels());
        scrollBar.setValueByMouse(mouseY);
        setCurrentScrollPixels(scrollBar.getValue());
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double dWheel) {
        boolean retVal = super.mouseScrolled(mouseX, mouseY, dWheel);
        scrollBar.setValue(currentScrollPixels);
        return retVal;
    }

    @Override
    public boolean mouseReleased(double mouseX, double mouseY, int button) {
        if (this.isEnabled() && this.isVisible()) {
            if (scrollBar.mouseReleased(mouseX, mouseY, button)) {
                return true;
            }
            for (KeyBindSubFrame subframe : keyBindSubFrames) {
                if (subframe.mouseReleased(mouseX, mouseY + getCurrentScrollPixels(), button)) {
                    return true;
                }
            }
        }
        return super.mouseReleased(mouseX, mouseY, button);
    }

    @Override
    public List<Component> getToolTip(int x, int y) {
        if (this.isEnabled() && this.isVisible() && containsPoint(x, y)) {
            return keyBindSubFrames.stream()
                .filter(this::isSubFrameVisible)
                .filter(subframe -> subframe.getToolTip(x, (int) (y + getCurrentScrollPixels())) != null)
                .map(subframe -> subframe.getToolTip(x, (int) (y + getCurrentScrollPixels())))
                .findFirst()
                .orElse(null);
        }
        return super.getToolTip(x, y);
    }

    class KeyBindSubFrame extends AbstractGuiFrame {
        @NonNull
        ItemStack module;
        public Checkbox checkbox;
        public VanillaButton button;
        public MPSKeyMapping kb;

        public KeyBindSubFrame(double left, double top, double width, MPSKeyMapping kb, KeyBindSubFrame aboveThis) {
            super(new Rect(left, top, left + width, top + 22).setBelow(aboveThis));
            this.kb = kb;
            this.module = resolveDisplayStack(kb);
            this.checkbox = new Checkbox(
                left() + 25,
                top(),
                165,
                Component.translatable(module.getItem().getDescriptionId()),
                kb.showOnHud
            );

            this.checkbox.setOnPressed(pressed -> {
                kb.showOnHud = this.checkbox.isChecked();
                KeyMappingReaderWriter.INSTANCE.writeOutKeybindSetings();
                MPSOverlay.makeKBDisplayList();
            });

            this.button = new VanillaButton(right() - 127, top() + 1, 125, kb.getTranslatedKeyMessage(), true);
            this.button.setOnPressed(onPressed -> keybindingToRemap = kb);
        }

        @Override
        public void extractRenderState(GuiGraphicsExtractor gfx, int mouseX, int mouseY, float partialTick) {
            super.extractRenderState(gfx, mouseX, mouseY, partialTick);
            gfx.item(module, (int) Math.round(left() + 2), (int) Math.round(top() + 3));
            checkbox.extractRenderState(gfx, mouseX, mouseY, partialTick);
            if (keybindingToRemap != null && keybindingToRemap == kb) {
                button.setLabel((Component.literal("> ")).append(kb.getTranslatedKeyMessage().copy().withStyle(ChatFormatting.YELLOW)).append(" <").withStyle(ChatFormatting.YELLOW));
            } else {
                button.setLabel(kb.getTranslatedKeyMessage().copy().withStyle(ChatFormatting.WHITE));
            }
            button.extractRenderState(gfx, mouseX, mouseY, partialTick);
        }

        @Override
        public boolean mouseClicked(double mouseX, double mouseY, int button) {
            if (containsPoint(mouseX, mouseY) && this.isEnabled() && this.isVisible()) {
                return checkbox.mouseClicked(mouseX, mouseY, button) || this.button.mouseClicked(mouseX, mouseY, button);
            }
            return false;
        }

        @Override
        public boolean mouseReleased(double mouseX, double mouseY, int button) {
            return checkbox.mouseReleased(mouseX, mouseY, button) || this.button.mouseReleased(mouseX, mouseY, button);
        }
        @Nullable
        @Override
        public List getToolTip(int x, int y) {
            if (checkbox.containsPoint(x, y)) {
                return Arrays.asList(Component.translatable("gui.powersuits.showOnHud"));
            }
            return super.getToolTip(x, y);
        }
    }
}
