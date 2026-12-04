package lehjr.numina.common.utils;

import lehjr.numina.common.capabilities.inventory.modechanging.IModeChangingItem;
import lehjr.numina.common.capabilities.inventory.modularitem.IModularItem;
import lehjr.numina.common.capabilities.module.powermodule.IPowerModule;
import lehjr.numina.common.constants.NuminaConstants;
import lehjr.numina.common.item.ComponentItem;
import lehjr.numina.common.registration.NuminaCapabilities;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.language.I18n;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.transfer.ResourceHandler;
import net.neoforged.neoforge.transfer.access.ItemAccess;
import net.neoforged.neoforge.transfer.energy.EnergyHandler;
import net.neoforged.neoforge.transfer.fluid.FluidResource;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;

public class AdditionalInfo {

    public static void appendHoverText(ItemStack stack, Consumer<Component> tooltipAdder) {
        List<Component> components = new ArrayList<>();
        appendHoverText(stack, components);
        components.forEach(tooltipAdder);
    }

    public static void appendHoverText(ItemStack stack, List<Component> components) {
        boolean doAdditionalInfo = Minecraft.getInstance().hasShiftDown();

        List<Component> installed = new ArrayList<>();
        Map<Component, FluidInfo> fluids = new HashMap<>();

        // is this a Modular Item
        IModularItem iModularItem = NuminaCapabilities.getModularItemOrModeChangingCapability(stack);
        if (iModularItem != null) {
            // Mode changing item such as power fist
            if (iModularItem instanceof IModeChangingItem modeChangingItem) {
                ItemStack activeModule = modeChangingItem.getActiveModule();
                if (!activeModule.isEmpty()) {
                    components.add(
                        Component.translatable(NuminaConstants.TOOLTIP_MODE)
                            .append(Component.literal(" "))
                            .append(activeModule.getDisplayName().copy().setStyle(Style.EMPTY.applyFormat(ChatFormatting.RED))));
                } else {
                    components.add(Component.translatable(NuminaConstants.TOOLTIP_CHANGE_MODES));
                }
            }
        }

        // is it a power module, or is it both (special case)?
        IPowerModule pm = stack.getCapability(NuminaCapabilities.Module.POWER_MODULE);
        if (iModularItem != null) {
            for (ItemStack module : iModularItem.getInstalledModules()) {
                installed.add(module.getDisplayName().copy().setStyle(Style.EMPTY.applyFormat(ChatFormatting.LIGHT_PURPLE)));
                powerModuleFluidInfo(module, fluids);
            }
        }

        if (pm != null || stack.getItem() instanceof ComponentItem) {
            addDesc(stack, components);
            if (pm != null) {
                powerModuleFluidInfo(stack, fluids);
            }
        }

        if (iModularItem != null) {
            if (doAdditionalInfo) {
                if (installed.isEmpty()) {
                    Component message = Component.translatable(NuminaConstants.TOOLTIP_NO_MODULES);
                    components.addAll(StringUtils.wrapComponentToLength(message, 30));
                } else {
                    components.add(Component.translatable(NuminaConstants.TOOLTIP_INSTALLED_MODULES));
                    components.addAll(installed);
                }
            } else {
                components.add(additionalInfoInstructions());
            }
        }

        if (!fluids.isEmpty()) {
            for (FluidInfo info : fluids.values()) {
                components.add(info.getOutput());
            }
        }

        EnergyHandler energyHandler = stack.getCapability(Capabilities.Energy.ITEM, ItemAccess.forStack(stack));
        if (energyHandler != null) {
            components.add(Component.literal(I18n.get(NuminaConstants.TOOLTIP_BATTERY_ENERGY,
                    StringUtils.formatNumberShort(energyHandler.getAmountAsLong()),
                    StringUtils.formatNumberShort(energyHandler.getCapacityAsLong())))
                .setStyle(Style.EMPTY.applyFormat(ChatFormatting.AQUA).withItalic(true)));
        }
    }

    static void powerModuleFluidInfo(ItemStack module, Map<Component, FluidInfo> fluids) {
        ResourceHandler<FluidResource> fluidHandler = module.getCapability(Capabilities.Fluid.ITEM, ItemAccess.forStack(module));
        if (fluidHandler != null) {
            int numTanks = fluidHandler.size();
            for (int i = 0; i < numTanks; i++) {
                FluidResource resource = fluidHandler.getResource(i);
                int amount = fluidHandler.getAmountAsInt(i);
                if (resource.isEmpty() || amount <= 0) {
                    continue;
                }
                int capacity = fluidHandler.getCapacityAsInt(i,resource);
                Component fluidName = resource.getHoverName();
                FluidInfo fluidInfo = fluids.getOrDefault(fluidName, new FluidInfo(fluidName))
                    .addAmount(amount)
                    .addMax(capacity);
                fluids.put(fluidName, fluidInfo);
            }
        }
    }

    public static void addDesc(ItemStack stack, List<Component> components) {
        boolean doAdditionalInfo = Minecraft.getInstance().hasShiftDown();

        if (doAdditionalInfo) {
            String descKey = BuiltInRegistries.ITEM.getKey(stack.getItem()).toLanguageKey("item", "desc");
            Component description = Component.translatable(descKey);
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

        public FluidInfo addAmount(int currentAmountIn) {
            currentAmount += currentAmountIn;
            return this;
        }

        public Component getOutput() {
            return displayName.copy()
                .append(Component.literal(": " + currentAmount + "/" + maxAmount))
                .setStyle(Style.EMPTY.applyFormat(ChatFormatting.DARK_AQUA).withItalic(true));
        }
    }

    public static Component additionalInfoInstructions() {
        return Component.translatable(NuminaConstants.TOOLTIP_PRESS_SHIFT)
            .setStyle(Style.EMPTY.applyFormat(ChatFormatting.GRAY).withItalic(true));
    }
}
