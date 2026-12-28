package lehjr.numina.common.utils;

import lehjr.numina.common.capabilities.inventory.modechanging.IModeChangingItem;
import lehjr.numina.common.capabilities.inventory.modularitem.IModularItem;
import lehjr.numina.common.capabilities.module.externalitems.IOtherModItemsAsModules;
import lehjr.numina.common.capabilities.module.powermodule.IPowerModule;
import lehjr.numina.common.constants.NuminaConstants;
import lehjr.numina.common.item.ComponentItem;
import lehjr.numina.common.registration.NuminaCapabilities;
import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.Style;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.common.capabilities.ForgeCapabilities;
import net.minecraftforge.energy.IEnergyStorage;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.capability.IFluidHandlerItem;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class AdditionalInfo {
    public static void appendHoverText(ItemStack stack, List<Component> components) {
        boolean doAdditionalInfo = Screen.hasShiftDown();

        List<Component> installed = new ArrayList<>();
        Map<Component, FluidInfo> fluids = new HashMap<>();

        // is this a Modular Item
        IModularItem iModularItem = NuminaCapabilities.getModularItemOrModeChangingCapability(stack);
        if (iModularItem != null) {
            // Mode changing item such as power fist
            if (iModularItem instanceof IModeChangingItem mci) {
                ItemStack activeModule = mci.getActiveModule();
                if (!activeModule.isEmpty()) {
                    MutableComponent localizedName = activeModule.getDisplayName().copy();
                    components.add(
                            Component.translatable(NuminaConstants.TOOLTIP_MODE)
                                    .append(Component.literal(" "))
                                    .append(localizedName.setStyle(Style.EMPTY.applyFormat(ChatFormatting.RED))));
                } else {
                    components.add(Component.translatable(NuminaConstants.TOOLTIP_CHANGE_MODES));
                }
            }
        }

        // is it a power module, or is it both (special case)?
        IPowerModule pm = stack.getCapability(NuminaCapabilities.Module.POWER_MODULE).resolve().orElse(null);
        IOtherModItemsAsModules otherCap = stack.getCapability(NuminaCapabilities.Module.EXTERNAL_MOD_ITEMS_AS_MODULES).resolve().orElse(null);
        int tier = otherCap != null ? otherCap.getTier() : (pm != null ? pm.getTier() : -1);
        if (tier > 0) {
            components.add(
                    Component.translatable(NuminaConstants.TOOLTIP_MODULE_TIER, tier)
                            .withStyle(ChatFormatting.GOLD)
            );
        }

        if (iModularItem != null) {
            for (ItemStack module : iModularItem.getInstalledModules()) {
                installed.add(module.getDisplayName().copy().setStyle(Style.EMPTY.applyFormat(ChatFormatting.LIGHT_PURPLE)));
                powerModuleFluidInfo(module, fluids);
            }
        }

        boolean hasExtraInfo = false;
        if (pm != null || otherCap != null || stack.getItem() instanceof ComponentItem) {
            hasExtraInfo = true;
            if (doAdditionalInfo) {
                Component description = Component.translatable(stack.getItem().getDescriptionId() + ".desc");
                components.addAll(StringUtils.wrapComponentToLength(description, 30));
            }
            if (pm != null) {
                powerModuleFluidInfo(stack, fluids);
            }
        }

        if (iModularItem != null) {
            hasExtraInfo = true;
            if (doAdditionalInfo) {
                if (installed.isEmpty()) {
                    Component message = Component.translatable(NuminaConstants.TOOLTIP_NO_MODULES);
                    components.addAll(StringUtils.wrapComponentToLength(message, 30));
                } else {
                    components.add(Component.translatable(NuminaConstants.TOOLTIP_INSTALLED_MODULES));
                    components.addAll(installed);
                }
            }
        }

        if (hasExtraInfo && !doAdditionalInfo) {
            components.add(additionalInfoInstructions());
        }

        if (!fluids.isEmpty()) {
            for (FluidInfo info : fluids.values()) {
                components.add(info.getOutput());
            }
        }

        IEnergyStorage energyStorage = stack.getCapability(ForgeCapabilities.ENERGY).resolve().orElse(null);
        if (energyStorage != null) {
            components.add(Component.translatable(NuminaConstants.TOOLTIP_BATTERY_ENERGY,
                            StringUtils.formatNumberShort(energyStorage.getEnergyStored()),
                            StringUtils.formatNumberShort(energyStorage.getMaxEnergyStored()))
                    .withStyle(ChatFormatting.AQUA, ChatFormatting.ITALIC));
        }
    }

    static void powerModuleFluidInfo(ItemStack module, Map<Component, FluidInfo> fluids) {
        IFluidHandlerItem iFluidHandlerItem = module.getCapability(ForgeCapabilities.FLUID_HANDLER_ITEM).resolve().orElse(null);
        if (iFluidHandlerItem != null) {
            int numTanks = iFluidHandlerItem.getTanks();
            for (int i = 0; i < numTanks; i++) {
                FluidStack fluidStack = iFluidHandlerItem.getFluidInTank(i);
                if (fluidStack.isEmpty()) {
                    continue;
                }
                int capacity = iFluidHandlerItem.getTankCapacity(i);

                Component fluidName = fluidStack.getDisplayName().copy();
                FluidInfo fluidInfo = fluids.getOrDefault(fluidName, new FluidInfo(fluidName)).addAmmount(fluidStack.getAmount()).addMax(capacity);
                fluids.put(fluidName, fluidInfo);
            }
        }
    }

    public static void addDesc(ItemStack stack, List<Component> components) {
        boolean doAdditionalInfo = Screen.hasShiftDown();

        if (doAdditionalInfo) {
            Component description = Component.translatable(stack.getItem().getDescriptionId() + ".desc");
            components.addAll(StringUtils.wrapComponentToLength(description, 30));
        } else {
            components.add(additionalInfoInstructions());
        }
    }

    static class FluidInfo {
        Component displayName;
        int currentAmount = 0;
        int maxAmount = 0;

        FluidInfo(Component displayName) {
            this.displayName = displayName;
        }

        public Component getDisplayName() {
            return displayName;
        }

        public int getMaxAmount() {
            return maxAmount;
        }

        public int getCurrentAmount() {
            return currentAmount;
        }

        public FluidInfo addMax(int maxAmountIn) {
            maxAmount += maxAmountIn;
            return this;
        }

        public FluidInfo addAmmount(int currentAmountIn) {
            currentAmount += currentAmountIn;
            return this;
        }

        public Component getOutput() {
            return displayName.copy().append(Component.literal(": ")).append("" + currentAmount).append(Component.literal("/" + maxAmount))
                    .setStyle(Style.EMPTY.applyFormat(ChatFormatting.DARK_AQUA).withItalic(true));
        }
    }

    public static Component additionalInfoInstructions() {
        return Component.translatable(NuminaConstants.TOOLTIP_PRESS_SHIFT)
                .setStyle(Style.EMPTY.applyFormat(ChatFormatting.GRAY).withItalic(true));
    }
}