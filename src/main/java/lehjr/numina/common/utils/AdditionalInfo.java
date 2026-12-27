package lehjr.numina.common.utils;

import lehjr.numina.common.capabilities.inventory.modechanging.IModeChangingItem;
import lehjr.numina.common.capabilities.inventory.modularitem.IModularItem;
import lehjr.numina.common.capabilities.module.externalitems.IOtherModItemsAsModules;
import lehjr.numina.common.capabilities.module.powermodule.IPowerModule;
import lehjr.numina.common.constants.NuminaConstants;
import lehjr.numina.common.item.ComponentItem;
import lehjr.numina.common.registration.NuminaCapabilities;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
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
import java.util.stream.IntStream;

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

        IModularItem iModularItem = NuminaCapabilities.getModularItemOrModeChangingCapability(stack);
        if (iModularItem != null) {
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

        IPowerModule pm = NuminaCapabilities.getPowerModuleCapability(stack);
        IOtherModItemsAsModules otherCap = NuminaCapabilities.getOtherModItemsAsModules(stack);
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
                String descKey = BuiltInRegistries.ITEM.getKey(stack.getItem()).toLanguageKey("item", "desc");
                Component description = Component.translatable(descKey);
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

        EnergyHandler energyHandler = NuminaCapabilities.getItemCapability(stack, Capabilities.Energy.ITEM);
        if (energyHandler != null) {
            components.add(Component.translatable(NuminaConstants.TOOLTIP_BATTERY_ENERGY,
                    StringUtils.formatNumberShort(energyHandler.getAmountAsLong()),
                    StringUtils.formatNumberShort(energyHandler.getCapacityAsLong()))
                .withStyle(ChatFormatting.AQUA, ChatFormatting.ITALIC));
        }
    }

    static void powerModuleFluidInfo(ItemStack module, Map<Component, FluidInfo> fluids) {
        ResourceHandler<FluidResource> fluidHandler = module.getCapability(Capabilities.Fluid.ITEM, ItemAccess.forStack(module));
        if (fluidHandler != null) {
            int numTanks = fluidHandler.size();
            for (int i : IntStream.range(0, numTanks).toArray()) {
                FluidResource resource = fluidHandler.getResource(i);
                int amount = fluidHandler.getAmountAsInt(i);
                if (resource.isEmpty() || amount <= 0) {
                    continue;
                }
                int capacity = fluidHandler.getCapacityAsInt(i, resource);
                Component fluidName = resource.getHoverName().copy();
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
