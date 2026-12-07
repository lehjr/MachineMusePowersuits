package lehjr.numina.common.jei;

import lehjr.numina.common.constants.NuminaConstants;
import lehjr.numina.common.item.Battery;
import lehjr.numina.common.registration.NuminaCapabilities;
import lehjr.numina.common.registration.NuminaCodecs;
import lehjr.numina.common.registration.NuminaItems;
import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.constants.VanillaTypes;
import mezz.jei.api.registration.IExtraIngredientRegistration;
import mezz.jei.api.registration.ISubtypeRegistration;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.transfer.access.ItemAccess;
import net.neoforged.neoforge.transfer.energy.EnergyHandler;

import java.util.ArrayList;
import java.util.List;

@JeiPlugin
public class NuminaJeiPlugin implements IModPlugin {

    @Override
    public Identifier getPluginUid() {
        return Identifier.fromNamespaceAndPath(NuminaConstants.MOD_ID, "jei_plugin");
    }

    @Override
    public void registerItemSubtypes(ISubtypeRegistration registration) {
        List<DeferredHolder<Item, Battery>> batteries = List.of(
            NuminaItems.BATTERY_1,
            NuminaItems.BATTERY_2,
            NuminaItems.BATTERY_3,
            NuminaItems.BATTERY_4
        );

        for (DeferredHolder<Item, Battery> holder : batteries) {
            if (holder.isBound()) {
                registration.registerSubtypeInterpreter(VanillaTypes.ITEM_STACK, holder.get(), (itemStack, context) -> {
                    Integer energy = itemStack.get(NuminaCodecs.ENERGY);
                    if (energy != null && energy > 0) {
                        return "charged";
                    }
                    return "empty";
                });
            }
        }
    }

    @Override
    public void registerExtraIngredients(IExtraIngredientRegistration registration) {
        List<ItemStack> batteryVariants = new ArrayList<>();

        List<DeferredHolder<Item, Battery>> batteries = List.of(
            NuminaItems.BATTERY_1,
            NuminaItems.BATTERY_2,
            NuminaItems.BATTERY_3,
            NuminaItems.BATTERY_4
        );

        for (DeferredHolder<Item, Battery> holder : batteries) {
            if (!holder.isBound()) continue;
            Item batteryItem = holder.get();

            // Create Fully Empty Variant
            ItemStack emptyStack = new ItemStack(batteryItem);
            emptyStack.set(NuminaCodecs.ENERGY, 0);
            batteryVariants.add(emptyStack);

            // Create Fully Charged Variant
            ItemStack chargedStack = new ItemStack(batteryItem);
            EnergyHandler energyHandler = NuminaCapabilities.getItemCapability(chargedStack, Capabilities.Energy.ITEM);
            if (energyHandler != null) {
                chargedStack.set(NuminaCodecs.ENERGY, energyHandler.getCapacityAsInt());
            } else {
                chargedStack.set(NuminaCodecs.ENERGY, 1000000);
            }
            batteryVariants.add(chargedStack);
        }

        if (!batteryVariants.isEmpty()) {
            registration.addExtraIngredients(VanillaTypes.ITEM_STACK, batteryVariants);
        }
    }
}
