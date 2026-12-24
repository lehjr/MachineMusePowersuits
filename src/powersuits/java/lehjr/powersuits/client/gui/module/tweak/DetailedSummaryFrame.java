package lehjr.powersuits.client.gui.module.tweak;

import com.mojang.datafixers.util.Pair;
import lehjr.numina.client.gui.frame.ModularItemSelectionFrame;
import lehjr.numina.client.gui.frame.ScrollableFrame;
import lehjr.numina.client.gui.geometry.Rect;
import lehjr.numina.common.capabilities.inventory.modularitem.IModularItem;
import lehjr.numina.common.capabilities.module.powermodule.IPowerModule;
import lehjr.numina.common.capabilities.module.powermodule.ModuleCategory;
import lehjr.numina.common.constants.ModuleProperties;
import lehjr.numina.common.registration.NuminaCapabilities;
import lehjr.numina.common.utils.ItemUtils;
import lehjr.numina.common.utils.StringUtils;
import lehjr.powersuits.common.constants.MPSConstants;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.EquipmentSlot;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.energy.IEnergyStorage;

public class DetailedSummaryFrame extends ScrollableFrame {
    protected int energy = 0;
    protected double armor = 0;
    protected ModularItemSelectionFrame itemSelectionFrame;
    Component energyText = Component.translatable(MPSConstants.GUI_ENERGY_STORAGE);
    Component armorText = Component.translatable(MPSConstants.GUI_ARMOR);

    public DetailedSummaryFrame(Rect rect, ModularItemSelectionFrame itemSelectionFrame) {
        super(rect);
        this.itemSelectionFrame = itemSelectionFrame;
    }

    @Override
    public void update(double mousex, double mousey) {
        energy = 0;
        armor = 0;
        if (getMinecraft().player == null) {
            return;
        }

        for (EquipmentSlot type : EquipmentSlot.values()) {
            IModularItem iModularItem = NuminaCapabilities.getModularItemOrModeChangingCapability(
                ItemUtils.getItemFromEntitySlot(getMinecraft().player, type)
            );
            if (iModularItem != null) {
                Pair<Integer, Integer> range = iModularItem.getRangeForCategory(ModuleCategory.ARMOR);
                if (range != null) {
                    for (int i = range.getFirst(); i <= range.getSecond(); i++) {
                        IPowerModule pm = iModularItem.getModuleCapability(iModularItem.getStackInSlot(i));
                        if (pm != null && pm.isModuleOnline()) {
                            armor += pm.applyPropertyModifiers(ModuleProperties.ARMOR_VALUE_PHYSICAL);
                            armor += pm.applyPropertyModifiers(ModuleProperties.ARMOR_VALUE_ENERGY);
                        }
                    }
                }

                range = iModularItem.getRangeForCategory(ModuleCategory.ENERGY_STORAGE);
                if (range != null) {
                    for (int i = range.getFirst(); i <= range.getSecond(); i++) {
                        IEnergyStorage energyStorage = iModularItem.getStackInSlot(i).getCapability(Capabilities.EnergyStorage.ITEM);
                        if (energyStorage != null) {
                            energy += energyStorage.getEnergyStored();
                        }
                    }
                }
            }
        }
    }

    @Override
    public void render(GuiGraphics gfx, int mouseX, int mouseY, float partialTick) {
        if (getMinecraft().player != null) {
            super.render(gfx, mouseX, mouseY, partialTick);
            Font font = getMinecraft().font;
            int margin = 4;
            int leftX = (int) Math.round(left() + margin);
            int rightX = (int) Math.round(right() - margin);
            int nexty = (int) Math.round(top() + margin + 4);

            // Max Energy
            String formattedValue = StringUtils.formatNumberFromUnits(energy, "FE");
            gfx.drawString(font, energyText, leftX, nexty, 0xFFFFFFFF, true);
            gfx.drawString(font, formattedValue, rightX - font.width(formattedValue), nexty, 0xFFFFFFFF, true);
            nexty += 10;

            // Armor points
            formattedValue = StringUtils.formatNumberFromUnits(armor, "pts");
            gfx.drawString(font, armorText, leftX, nexty, 0xFFFFFFFF, true);
            gfx.drawString(font, formattedValue, rightX - font.width(formattedValue), nexty, 0xFFFFFFFF, true);
        }
    }
}
