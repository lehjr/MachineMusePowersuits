package lehjr.powersuits.client.gui.cosmetic.partmanip;

import lehjr.numina.client.gui.clickable.ClickableIndicatorArrow;
import lehjr.numina.client.gui.clickable.RadioButton;
import lehjr.numina.client.gui.frame.AbstractGuiFrame;
import lehjr.numina.client.gui.frame.ModularItemSelectionFrame;
import lehjr.numina.client.gui.geometry.MusePoint2D;
import lehjr.numina.client.gui.geometry.Rect;
import lehjr.numina.common.capabilities.render.modelspec.IModelSpec;
import lehjr.numina.common.capabilities.render.modelspec.NuminaModelSpecRegistry;
import lehjr.numina.common.capabilities.render.modelspec.PartSpecBase;
import lehjr.numina.common.capabilities.render.modelspec.SpecBase;
import lehjr.numina.common.capabilities.render.modelspec.SpecBinding;
import lehjr.numina.common.constants.NuminaConstants;
import lehjr.numina.common.math.Color;
import lehjr.numina.common.network.NuminaPackets;
import lehjr.numina.common.network.serverbound.CosmeticInfoPacketServerBound;
import lehjr.numina.common.registration.NuminaCapabilities;
import lehjr.numina.common.utils.ItemUtils;
import lehjr.numina.common.utils.StringUtils;
import lehjr.powersuits.client.gui.cosmetic.colorpicker.ColorPickerFrame;
import lehjr.powersuits.client.gui.cosmetic.colorpicker.ColorRadioButton;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.EquipmentSlot;
import org.jspecify.annotations.NonNull;

import java.util.ArrayList;
import java.util.List;

/**
 * Author: MachineMuse (Claire Semple)
 * Created: 1:46 AM, 30/04/13
 * <p>
 * Ported to Java by lehjr on 11/2/16.
 */
public class ModelManipSubframe extends AbstractGuiFrame {
    private static final Identifier TRANSPARENT_ARMOR_SPRITE = Identifier.fromNamespaceAndPath(NuminaConstants.MOD_ID, "gui/transparentarmor");
    private static final Identifier NORMAL_ARMOR_SPRITE = Identifier.fromNamespaceAndPath(NuminaConstants.MOD_ID, "gui/normalarmor");
    private static final Identifier GLOW_ARMOR_SPRITE = Identifier.fromNamespaceAndPath(NuminaConstants.MOD_ID, "gui/glowarmor");

    ClickableIndicatorArrow openCloseButton;

    public SpecBase model;
    public ColorPickerFrame colorframe;
    public ModularItemSelectionFrame itemSelector;
    public List<PartManipSubFrame> partFrames;
    public boolean open;
    Minecraft minecraft;
    float zLevel;
    final double specHeight = 9;
    final double iconWidth = 8;

    public ModelManipSubframe(SpecBase model,
        double left,
        double top,
        double right,
        double bottom,
        ColorPickerFrame colorframe,
        ModularItemSelectionFrame itemSelector,
        float zLevel) {
        super(new Rect(left, top, right, bottom));
        this.model = model;
        this.colorframe = colorframe;
        this.itemSelector = itemSelector;
        this.open = true;
        this.zLevel = zLevel;
        minecraft = Minecraft.getInstance();
        openCloseButton = new ClickableIndicatorArrow();
        openCloseButton.setOnPressed(pressed -> openClose());
        this.refreshPartSpecs(true);
    }

    public List<PartManipSubFrame> getPartFrames() {
        return partFrames;
    }

    public IModelSpec getRenderCapability() {
        return this.itemSelector.getModularItemOrEmpty().getCapability(NuminaCapabilities.RENDER);
    }

    @Override
    public double bottom() {
        if (partFrames != null && !partFrames.isEmpty() && open) {
            return partFrames.get(partFrames.size() - 1).bottom();
        }
        return super.bottom();
    }

    public void refreshPartSpecs(boolean startClean) {
        this.partFrames = new ArrayList<>();
        LocalPlayer player = minecraft.player;
        IModelSpec iModelSpecNBT = getRenderCapability();

        if (iModelSpecNBT != null) {
            CompoundTag renderTag = iModelSpecNBT.getRenderTag();
            if (startClean || partFrames.isEmpty()) {
                EquipmentSlot slot = ItemUtils.getEquipmentSlotForItem(iModelSpecNBT.getItemStack());
                if (slot.getType() == EquipmentSlot.Type.HUMANOID_ARMOR) {
                    model.getPartSpecs().forEach(partSpecBase -> {
                        if (partSpecBase.hasArmorEquipmentSlot(slot)) {
                            String tagName = NuminaModelSpecRegistry.getInstance().makeName(partSpecBase);
                            partFrames.add(createNewFrame(partSpecBase, renderTag.getCompound(tagName).orElse(new CompoundTag())));
                        }
                    });
                } else {
                    model.getPartSpecs().forEach(partSpecBase -> {
                        SpecBinding binding = partSpecBase.getBinding();
                        if (binding.getTarget().handMatches(player, slot)) {
                            String tagName = NuminaModelSpecRegistry.getInstance().makeName(partSpecBase);
                            partFrames.add(createNewFrame(partSpecBase, renderTag.getCompound(tagName).orElse(new CompoundTag())));
                        }
                    });
                }

                partFrames.forEach(spec -> {
                    spec.setEnabled(this.open);
                    spec.setVisible(this.open);
                    spec.setTop(this.top() + specHeight);
                    spec.tagdata = renderTag.getCompound(spec.tagname).orElse(new CompoundTag());
                });
            }
        }

        if (!partFrames.isEmpty() && this.open) {
            this.setHeight(specHeight + specHeight * partFrames.size());
        } else {
            this.setHeight(specHeight);
        }
    }

    public PartManipSubFrame createNewFrame(PartSpecBase partSpec, CompoundTag tagdata) {
        PartManipSubFrame newFrame = new PartManipSubFrame(
            partSpec,
            this.left(),
            this.top() + specHeight,
            this.width(),
            specHeight,
            tagdata);

        if (!partFrames.isEmpty()) {
            newFrame.setBelow(partFrames.get(partFrames.size() - 1));
        }
        return newFrame;
    }

    public void decrAbove(int index) {
        for (PartManipSubFrame subFrame : partFrames) {
            subFrame.decrAbove(index);
        }
    }

    @NonNull
    public CompoundTag getSpecTagOrEmpty(PartSpecBase partSpec) {
        IModelSpec iModelSpecNBT = getRenderCapability();
        if (iModelSpecNBT != null) {
            CompoundTag renderTag = iModelSpecNBT.getRenderTag();
            String name = NuminaModelSpecRegistry.getInstance().makeName(partSpec);
            return renderTag.getCompound(name).orElse(new CompoundTag());
        }
        return new CompoundTag();
    }

    public CompoundTag getOrMakeSpecTag(PartSpecBase partSpec) {
        CompoundTag nbt = getSpecTagOrEmpty(partSpec);
        if (nbt.isEmpty()) {
            String name = NuminaModelSpecRegistry.getInstance().makeName(partSpec);
            partSpec.multiSet(nbt, null, null);
            IModelSpec specNBT = getRenderCapability();
            if (specNBT != null) {
                CompoundTag renderTag = specNBT.getRenderTag().copy();
                if (!renderTag.isEmpty()) {
                    renderTag.put(name, nbt);
                }
            }
        }
        return nbt;
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor gfx, int mouseX, int mouseY, float partialTick) {
        if (!partFrames.isEmpty()) {
            StringUtils.drawShadowedString(gfx, model.getDisaplayName(), left() + iconWidth, top() + StringUtils.getStringHeight() - iconWidth);
            openCloseButton.setPosition(new MusePoint2D(this.left() + 2, this.top() + iconWidth * 0.5));
            openCloseButton.setDirection(open ? ClickableIndicatorArrow.ArrowDirection.DOWN : ClickableIndicatorArrow.ArrowDirection.RIGHT);
            openCloseButton.extractRenderState(gfx, mouseX, mouseY, partialTick);
            if (open) {
                for (PartManipSubFrame partFrame : partFrames) {
                    partFrame.extractRenderState(gfx, mouseX, mouseY, partialTick);
                }
            }
        }
    }

    public void openClose() {
        this.open = !open;
        refreshPartSpecs(false);
    }

    @Override
    public boolean mouseClicked(double x, double y, int button) {
        if (!this.containsPoint(x, y)) {
            return false;
        }

        if (openCloseButton.mouseClicked(x, y, button)) {
            return true;
        }

        for (PartManipSubFrame partFrame : partFrames) {
            if (partFrame.mouseClicked(x, y, button)) {
                return true;
            }
        }
        return false;
    }

    class PartManipSubFrame extends AbstractGuiFrame {
        PartSpecBase partSpec;
        CompoundTag tagdata;
        String tagname;

        RadioButton transparent;
        RadioButton normal;
        RadioButton glow;
        ArrayList<RadioButton> buttons;
        Rect spacerRect;
        List<ColorRadioButton> colorButtons;

        public PartManipSubFrame(PartSpecBase partSpec, double left, double top, double width, double height, CompoundTag tagdataIn) {
            super(new Rect(left, top, left + width, top + height));
            this.partSpec = partSpec;
            this.tagname = NuminaModelSpecRegistry.getInstance().makeName(partSpec);
            this.tagdata = tagdataIn;
            this.buttons = new ArrayList<>();
            this.colorButtons = new ArrayList<>();

            /** Transparent (turns rendering off for part) */
            transparent = new RadioButton(TRANSPARENT_ARMOR_SPRITE, 8, 8, 0, 0);
            transparent.setOnPressed(pressed -> {
                tagdata = new CompoundTag();
                itemSelector.selectedType().ifPresent(slotType -> {
                    NuminaPackets.sendToServer(new CosmeticInfoPacketServerBound(slotType, tagname, tagdata));
                });
            });
            buttons.add(transparent);
            /** Normal (enables rendering of part with normal lighting) */
            normal = new RadioButton(NORMAL_ARMOR_SPRITE, 8, 8, 0, 0);
            normal.setOnPressed(pressed -> {
                tagdata = getOrMakeSpecTag(partSpec);
                partSpec.setGlow(tagdata, false);
                itemSelector.selectedType().ifPresent(slotType -> {
                    NuminaPackets.sendToServer(new CosmeticInfoPacketServerBound(slotType, tagname, tagdata));
                });
            });
            normal.setRightOf(transparent);
            buttons.add(normal);
            /** Glow (enables rendering of part with full brightness ) */
            glow = new RadioButton(GLOW_ARMOR_SPRITE, 8, 8, 0, 0);
            glow.setOnPressed(pressed -> {
                tagname = NuminaModelSpecRegistry.getInstance().makeName(partSpec);
                tagdata = getOrMakeSpecTag(partSpec);
                partSpec.setGlow(tagdata, true);
                itemSelector.selectedType().ifPresent(slotType -> {
                    NuminaPackets.sendToServer(new CosmeticInfoPacketServerBound(slotType, tagname, tagdata));
                });
            });
            glow.setEnabled(true);
            glow.setRightOf(normal);
            buttons.add(glow);
            int selcomp = tagdata.isEmpty() ? 0 : (partSpec.getGlow(tagdata) ? 2 : 1);
            buttons.get(selcomp).isSelected = true;
            spacerRect = new Rect(MusePoint2D.ZERO, new MusePoint2D(4, height)).setRightOf(glow);
            for (int i = 0; i != colorframe.colors.size(); i++) {
                Color color = new Color(colorframe.colors.get(i));
                ColorRadioButton colorRadioButton = makeColorButton(color);
                colorButtons.add(colorRadioButton);
            }
        }
        public void decrAbove(int index) {
            this.tagdata = getOrMakeSpecTag(partSpec);
            if (tagdata != null) {
                int oldindex = partSpec.getColorIndex(tagdata);
                if (oldindex >= index && oldindex != 0 && oldindex >= 1) {
                    int newIndex = oldindex - 1;
                    partSpec.setColorIndex(tagdata, newIndex);
                    while (colorButtons.size() > colorframe.colors.size()) {
                        colorButtons.remove(colorButtons.size() - 1);
                    }
                    for (int i = 0; i != Math.min(colorButtons.size(), colorframe.colors.size()); i++) {
                        ColorRadioButton button = colorButtons.get(i);
                        button.setColor(new Color(colorframe.colors.get(i)));
                        button.isSelected = i == newIndex;
                    }
                    itemSelector.selectedType().ifPresent(slotType -> {
                        NuminaPackets.sendToServer(new CosmeticInfoPacketServerBound(slotType, tagname, tagdata));
                    });
                }
            }
        }
        ColorRadioButton makeColorButton(Color color) {
            ColorRadioButton colorRadioButton = new ColorRadioButton(0, 0, color);
            colorRadioButton.setOnPressed(pressed -> {
                int index = colorButtons.indexOf(colorRadioButton);
                partSpec.setColorIndex(tagdata, index);
                itemSelector.selectedType().ifPresent(slotType -> {
                    NuminaPackets.sendToServer(new CosmeticInfoPacketServerBound(slotType, tagname, tagdata));
                });
            });
            int colorIndex = partSpec.getColorIndex(tagdata);
            int i = colorButtons.size();
            colorRadioButton.isSelected = i == colorIndex;
            if (i == 0) {
                colorRadioButton.setRightOf(spacerRect);
            } else {
                colorRadioButton.setRightOf(colorButtons.get(i - 1));
            }
            return colorRadioButton;
        }
        @Override
        public void extractRenderState(GuiGraphicsExtractor gfx, int mouseX, int mouseY, float partialTick) {
            if (this.isEnabled() && this.isVisible()) {
                if (tagdata == null || tagdata.isEmpty()) {
                    transparent.isSelected = true;
                    normal.isSelected = false;
                    glow.isSelected = false;
                } else if (partSpec.getGlow(tagdata)) {
                    transparent.isSelected = false;
                    normal.isSelected = false;
                    glow.isSelected = true;
                } else {
                    transparent.isSelected = false;
                    normal.isSelected = true;
                    glow.isSelected = false;
                }
                MusePoint2D pos = new MusePoint2D(this.left() + 3, this.centerY());
                for (int i = 0; i != buttons.size(); i++) {
                    RadioButton button = buttons.get(i);
                    button.setPosition(pos);
                    button.extractRenderState(gfx, mouseX, mouseY, partialTick);
                }
                spacerRect.setPosition(pos);
                while (colorButtons.size() > colorframe.colors.size()) {
                    colorButtons.remove(colorButtons.size() - 1);
                }
                while (colorButtons.size() < colorframe.colors.size()) {
                    Color color = new Color(colorframe.colors.get(colorButtons.size()));
                    colorButtons.add(makeColorButton(color));
                }
                for (int i = 0; i != Math.min(colorButtons.size(), colorframe.colors.size()); i++) {
                    ColorRadioButton button = colorButtons.get(i);
                    button.setPosition(pos);
                    button.setColor(new Color(colorframe.colors.get(i)));
                    button.isSelected = i == partSpec.getColorIndex(tagdata);
                    button.extractRenderState(gfx, mouseX, mouseY, partialTick);
                }
                if (!colorButtons.isEmpty()) {
                    StringUtils.drawText(gfx, partSpec.getDisaplayName(),
                        colorButtons.get(colorButtons.size() - 1).right() + 4,
                        top() + StringUtils.getStringHeight() - iconWidth,
                        Color.WHITE);
                } else {
                    StringUtils.drawShadowedString(gfx, partSpec.getDisaplayName(),
                        buttons.get(buttons.size() - 1).right() + 4,
                        top() + StringUtils.getStringHeight() - iconWidth);
                }
            }
        }
        @Override
        public boolean mouseClicked(double mouseX, double mouseY, int button) {
            int i, j;
            for (i = 0; i != buttons.size(); i++) {
                if (buttons.get(i).mouseClicked(mouseX, mouseY, button)) {
                    for (j = 0; j != buttons.size(); j++) {
                        buttons.get(j).isSelected = i == j;
                    }
                    return true;
                }
            }
            for (i = 0; i != colorButtons.size(); i++) {
                if (colorButtons.get(i).mouseClicked(mouseX, mouseY, button)) {
                    for (j = 0; j != colorButtons.size(); j++) {
                        colorButtons.get(j).isSelected = i == j;
                    }
                    return true;
                }
            }
            return false;
        }
    }
}
