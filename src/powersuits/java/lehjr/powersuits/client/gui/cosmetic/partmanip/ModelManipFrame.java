package lehjr.powersuits.client.gui.cosmetic.partmanip;

import lehjr.numina.client.gui.clickable.ModularItemTabToggleWidget;
import lehjr.numina.client.gui.clickable.slider.VanillaFrameScrollBar;
import lehjr.numina.client.gui.frame.ModularItemSelectionFrame;
import lehjr.numina.client.gui.frame.ScrollableFrame;
import lehjr.numina.client.gui.geometry.Rect;
import lehjr.numina.common.base.Numina;
import lehjr.numina.common.base.NuminaLogger;
import lehjr.numina.common.capabilities.render.modelspec.IModelSpec;
import lehjr.numina.common.capabilities.render.modelspec.NuminaModelSpecRegistry;
import lehjr.numina.common.capabilities.render.modelspec.SpecBase;
import lehjr.numina.common.math.Color;
import lehjr.numina.common.registration.NuminaCapabilities;
import lehjr.powersuits.client.gui.cosmetic.colorpicker.ColorPickerFrame;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.item.ItemStack;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicBoolean;

/**
 * Author: MachineMuse (Claire Semple)
 * Created: 6:39 PM, 29/04/13
 * <p>
 * Ported to Java by lehjr on 11/9/16.
 */
public class ModelManipFrame extends ScrollableFrame {
    public ModularItemSelectionFrame itemSelect;
    public ColorPickerFrame colorSelect;
    public ModularItemTabToggleWidget lastItemSlot;
    public int lastColor;
    public int lastColorIndex;
    public List<ModelManipSubframe> modelframes = new ArrayList<>();
    CompoundTag oldTag;

    VanillaFrameScrollBar scrollBar;

    public ModelManipFrame(double left, double top, double right, double bottom,
        ModularItemSelectionFrame itemSelect,
        ColorPickerFrame colorSelect) {
        super(new Rect(left, top, right, bottom));
        this.itemSelect = itemSelect;
        this.colorSelect = colorSelect;
        this.lastItemSlot = null;
        this.lastColor = this.getColor();
        this.lastColorIndex = this.getColorIndex();
        this.enableAndShow();
        scrollBar = new VanillaFrameScrollBar(this, "scroll");
    }

    @NonNull
    public ItemStack getItem() {
        return itemSelect.getModularItemOrEmpty();
    }

    public Optional<EquipmentSlot> getSlot() {
        return itemSelect.selectedType();
    }

    @Nullable
    public IModelSpec getRenderCapability() {
        return NuminaCapabilities.getRenderCapability(itemSelect.getModularItemOrEmpty());
    }

    @NonNull
    public CompoundTag getRenderTag() {
        IModelSpec iModelSpec = getRenderCapability();
        return iModelSpec != null ? iModelSpec.getRenderTag() : new CompoundTag();
    }

    /**
     * @return get int value representing selected color from color picker frame or default of white
     */
    public int getColor() {
        if (getItem().isEmpty()) {
            return Color.WHITE.getARGBInt();
        } else if (colorSelect.selectedColor != colorSelect.colors.size() && colorSelect.selectedColor >= 0 && colorSelect.selectedColor <= colorSelect.colors.size()) {
            return colorSelect.colors.get(colorSelect.selectedColor);
        }
        return Color.WHITE.getARGBInt();
    }

    /**
     * @return index of color value. Color values are stored in an NBT INT array
     */
    public int getColorIndex() {
        return this.colorSelect.selectedColor;
    }

    /**
     * creates new frames for displaying parts
     */
    public void refreshModelframes() {
        this.modelframes = new ArrayList<>();
        if (!getItem().isEmpty()) {
            NuminaModelSpecRegistry.getInstance().getSpecsAsStream().forEach(specBase -> {
                if (isSpecValid(specBase)) {
                    ModelManipSubframe newframe = createNewFrame(specBase);
                    // empty when the parts are for a different equipment slot
                    if (!newframe.getPartFrames().isEmpty()) {
                        ModelManipSubframe prev = !modelframes.isEmpty() ? modelframes.get(modelframes.size() - 1) : null;
                        newframe.setBelow(prev);
                        modelframes.add(newframe);
                    }
                }
            });
        }
    }

    /**
     * Filters out parts that don't apply to the equipped item. Needed because some models
     * apply to more than just a single slot, such as legs and feet.
     */
    boolean isSpecValid(SpecBase specBase) {
        if (getSlot().isPresent() && !getItem().isEmpty()) {
            EquipmentSlot slot = getSlot().get();

            if (slot.getType() == EquipmentSlot.Type.HUMANOID_ARMOR) {
                return specBase.hasArmorEquipmentSlot(slot);
            } else {
                HumanoidArm arm = slot.equals(EquipmentSlot.MAINHAND) ? getMinecraft().player.getMainArm() : getMinecraft().player.getMainArm().getOpposite();
                return specBase.getPartsAsStream().anyMatch(partSpecBase -> partSpecBase.isForHand(arm, getMinecraft().player));
            }
        }
        //        NuminaLogger.logDebug("returning false ");
        return false;
    }

    /**
     * Checks to see if the model has parts for a specific equipment slot.
     */
    boolean doesSpecHaveSlotType(SpecBase specBase, EquipmentSlot slot) {
        AtomicBoolean hasType = new AtomicBoolean(false);
        specBase.getPartSpecs().forEach(spec -> {
            if (spec.getBinding().slot().equals(slot)) {
                hasType.set(true);
            }
        });
        return hasType.get();
    }

    /**
     * Creates the frame that displays the model and its part controls and part display name
     */
    public ModelManipSubframe createNewFrame(SpecBase modelspec) {
        return new ModelManipSubframe(
            modelspec,
            left() + 4,
            top() + 4,
            right(),
            top() + 10,
            this.colorSelect, this.itemSelect, this.zLevel);
    }

    @Override
    public boolean mouseClicked(double x, double y, int button) {
        if (super.mouseClicked(x, y, button)) {
            for (ModelManipSubframe frame : modelframes) {
                if (frame.mouseClicked(x, y + getCurrentScrollPixels(), button)) {
                    return true;
                }
            }
            return scrollBar.mouseClicked(x, y, button);
        }
        return false;
    }

    @Override
    public boolean mouseReleased(double mouseX, double mouseY, int button) {
        return scrollBar.mouseReleased(mouseX, mouseY, button);
    }

    @Override
    public void update(double mousex, double mousey) {
        super.update(mousex, mousey);
        // only completely disable this if the player has no items equipped
        if (!itemSelect.playerHasModularItems()) {
            this.disableAndHide();
            return;
        }

        CompoundTag testTag = getRenderTag();
        if (!Objects.equals(testTag, oldTag)) {
            oldTag = testTag;
        }

        ModularItemTabToggleWidget currentTab = itemSelect.getSelectedTab().orElse(null);
        if (!Objects.equals(lastItemSlot, currentTab)) {
            colorSelect.selectedColor = 0;
            setCurrentScrollPixels(0); // reset scroll
            lastItemSlot = currentTab;
            refreshModelframes();
        }

        if (!itemSelect.getModularItemOrEmpty().isEmpty()) {
            if (colorSelect.decrAbove > -1) {
                decrAbove(colorSelect.decrAbove);
                colorSelect.decrAbove = -1;
            }

            double y = 0;
            for (ModelManipSubframe subframe : modelframes) {
                subframe.refreshPartSpecs(false);
                y += subframe.height() + 1;
            }
            this.totalSize = (int) y + 10;
        }
        scrollBar.setMaxValue(getMaxScrollPixels());
        scrollBar.setValueByMouse(mousey);
        setCurrentScrollPixels(scrollBar.getValue());
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double dWheel) {
        boolean retVal = super.mouseScrolled(mouseX, mouseY, dWheel);
        scrollBar.setValue(currentScrollPixels);
        return retVal;
    }

    /**
     * Only used when a color is removed
     */
    public void decrAbove(int index) {
        for (ModelManipSubframe frame : modelframes) {
            frame.decrAbove(index);
        }
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor gfx, int mouseX, int mouseY, float partialTick) {
        super.extractRenderState(gfx, mouseX, mouseY, partialTick);
        scrollBar.extractRenderState(gfx, mouseX, mouseY, partialTick);

        if (this.isVisible() && !modelframes.isEmpty()) {
            super.preRender(gfx, mouseX, mouseY, partialTick);
            gfx.pose().pushMatrix();
            gfx.pose().translate(0.0F, (float) -this.currentScrollPixels);
            for (ModelManipSubframe f : modelframes) {
                f.extractRenderState(gfx, mouseX, (int) (this.currentScrollPixels + mouseY), partialTick);
            }
            gfx.pose().popMatrix();
            super.postRender(gfx, mouseX, mouseY, partialTick);
        } else {
            super.preRender(gfx, mouseX, mouseY, partialTick);
            super.postRender(gfx, mouseX, mouseY, partialTick);
        }
    }
}
