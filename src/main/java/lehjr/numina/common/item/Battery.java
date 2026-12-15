package lehjr.numina.common.item;

import lehjr.numina.common.capabilities.module.powermodule.ModuleCategory;
import lehjr.numina.common.capabilities.module.powermodule.ModuleTarget;
import lehjr.numina.common.capabilities.module.powermodule.PowerModule;
import lehjr.numina.common.config.NuminaCommonConfig;
import lehjr.numina.common.constants.NuminaConstants;
import lehjr.numina.common.registration.NuminaCapabilities;
import lehjr.numina.common.utils.AdditionalInfo;
import net.minecraft.network.chat.Component;
import net.minecraft.util.Mth;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.transfer.access.ItemAccess;
import net.neoforged.neoforge.transfer.energy.EnergyHandler;

import java.util.function.Consumer;

public class Battery extends Item {
    public Battery(Item.Properties properties) {
        super(properties);
    }

    public static class BatteryPowerModule extends PowerModule {
        int tier;
        public BatteryPowerModule(ItemStack module, int tier) {
            super(module, ModuleCategory.ENERGY_STORAGE, ModuleTarget.ALLITEMS);
            this.tier = tier;
        }

        @Override
        public boolean isModuleOnline() {
            return true;
        }

        @Override
        public int getTier() {
            return tier;
        }

        @Override
        public String getModuleGroup() {
            return NuminaConstants.MOD_ID + ":battery";
        }

        @Override
        public boolean isAllowed() {
            return switch (tier) {
                case 1 -> NuminaCommonConfig.batteryIsAllowed1;
                case 2 -> NuminaCommonConfig.batteryIsAllowed2;
                case 3 -> NuminaCommonConfig.batteryIsAllowed3;
                case 4 -> NuminaCommonConfig.batteryIsAllowed4;
                default -> false;
            };
        }
    }

    @Override
    public boolean shouldCauseReequipAnimation(ItemStack oldStack, ItemStack newStack, boolean slotChanged) {
        return !ItemStack.isSameItem(oldStack, newStack);
    }

    @Override
    public boolean isBarVisible(ItemStack stack) {
        EnergyHandler energyHandler = NuminaCapabilities.getItemCapability(stack, Capabilities.Energy.ITEM);
        if (energyHandler != null) {
            return energyHandler.getCapacityAsLong() > 0;
        }
        return false;
    }

    @Override
    public int getBarWidth(ItemStack stack) {
        EnergyHandler energyHandler = NuminaCapabilities.getItemCapability(stack, Capabilities.Energy.ITEM);
        // prevent integer overflow by using double in calculation
        double retVal = 1D;
        if(energyHandler != null) {
            return (int) (energyHandler.getAmountAsLong() * 13.0D / energyHandler.getCapacityAsLong());
        }
        return (int)retVal;
    }

    @Override
    public int getBarColor(ItemStack stack) {
        EnergyHandler energyHandler = NuminaCapabilities.getItemCapability(stack, Capabilities.Energy.ITEM);
        if (energyHandler == null) {
            return super.getBarColor(stack);
        }
        return Mth.hsvToRgb(Math.max(0.0F, (float) energyHandler.getAmountAsLong() / (float) energyHandler.getCapacityAsLong()) / 3.0F, 1.0F, 1.0F);
    }

    @Override
    public void appendHoverText(
        ItemStack itemStack,
        TooltipContext context,
        TooltipDisplay tooltipDisplay,
        Consumer<Component> tooltipAdder,
        TooltipFlag flags
    ) {
        super.appendHoverText(itemStack, context, tooltipDisplay, tooltipAdder, flags);
        AdditionalInfo.appendHoverText(itemStack, tooltipAdder);
    }
}
