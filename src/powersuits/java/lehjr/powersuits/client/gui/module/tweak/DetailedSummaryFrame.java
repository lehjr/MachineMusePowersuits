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
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.transfer.access.ItemAccess;
import net.neoforged.neoforge.transfer.energy.EnergyHandler;

import java.util.Objects;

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

        for (EquipmentSlot type : EquipmentSlot.values()) {
            IModularItem iModularItem = NuminaCapabilities.getModularItemOrModeChangingCapability(ItemUtils.getItemFromEntitySlot(Objects.requireNonNull(getMinecraft().player), type));
            if (iModularItem != null) {
                Pair<Integer, Integer> range = iModularItem.getRangeForCategory(ModuleCategory.ARMOR);
                if (range != null) {
                    for (int i = range.getFirst(); i < range.getSecond(); i++) {
                        IPowerModule pm = iModularItem.getModuleCapability(iModularItem.getStackInSlot(i));
                        if (pm != null) {
                            armor += pm.applyPropertyModifiers(ModuleProperties.ARMOR_VALUE_PHYSICAL);
                            armor += pm.applyPropertyModifiers(ModuleProperties.ARMOR_VALUE_ENERGY);
                        }
                    }
                }

                range = iModularItem.getRangeForCategory(ModuleCategory.ENERGY_STORAGE);
                if (range != null) {
                    for (int i = range.getFirst(); i < range.getSecond(); i++) {
                        ItemStack moduleStack = iModularItem.getStackInSlot(i);
                        EnergyHandler energyStorage = NuminaCapabilities.getItemCapability(moduleStack, Capabilities.Energy.ITEM);
                        if (energyStorage != null) {
                            energy += energyStorage.getAmountAsInt();
                        }
                    }
                }
            }
        }
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor gfx, int mouseX, int mouseY, float partialTick) {
        if (getMinecraft().player != null) {
            super.extractRenderState(gfx, mouseX, mouseY, partialTick);
            int margin = 4;
            int nexty = (int) top() + margin + 4;

            // Max Energy
            String formattedValue = StringUtils.formatNumberFromUnits(energy, "FE");
            StringUtils.drawShadowedString(gfx, energyText, left() + margin, nexty);
            StringUtils.drawRightAlignedShadowedString(gfx, formattedValue, right() - margin, nexty);
            nexty += 10;

            // Armor points
            formattedValue = StringUtils.formatNumberFromUnits(armor, "pts");
            StringUtils.drawShadowedString(gfx, armorText, left() + margin, nexty);
            StringUtils.drawRightAlignedShadowedString(gfx, formattedValue, right() - margin, nexty);
        }
    }
}
