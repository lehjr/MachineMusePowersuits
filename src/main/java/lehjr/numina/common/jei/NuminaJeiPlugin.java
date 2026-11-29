package lehjr.numina.common.jei;

import lehjr.numina.common.constants.NuminaConstants;
import lehjr.numina.common.registration.NuminaItems;
import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.constants.VanillaTypes;
import mezz.jei.api.registration.ISubtypeRegistration;
import mezz.jei.api.runtime.IJeiRuntime;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.common.capabilities.ForgeCapabilities;
import net.minecraftforge.energy.IEnergyStorage;
import net.minecraftforge.registries.RegistryObject;

import java.util.ArrayList;
import java.util.List;

@JeiPlugin
public class NuminaJeiPlugin implements IModPlugin {

    @Override
    public ResourceLocation getPluginUid() {
        return ResourceLocation.fromNamespaceAndPath(NuminaConstants.MOD_ID, "jei_plugin");
    }

    // 1. TELL JEI HOW TO DIFFERENTIATE THEM
    @Override
    public void registerItemSubtypes(ISubtypeRegistration registration) {
        List<RegistryObject<? extends Item>> batteries = List.of(
                NuminaItems.BATTERY_1,
                NuminaItems.BATTERY_2,
                NuminaItems.BATTERY_3,
                NuminaItems.BATTERY_4
        );

        for (RegistryObject<? extends Item> holder : batteries) {
            if (holder.isPresent()) {
                registration.registerSubtypeInterpreter(VanillaTypes.ITEM_STACK, holder.get(), (itemStack, context) -> {
                    IEnergyStorage energyCapability = itemStack.getCapability(ForgeCapabilities.ENERGY).resolve().orElse(null);
                    if (energyCapability != null && energyCapability.getEnergyStored() > 0) {
                        // Grouping all non-empty configurations prevents subtype bloat
                        return "charged";
                    }
                    return "empty";
                });
            }
        }
    }

    // 2. INJECT BOTH INTO THE JEI INGREDIENT LIST AT RUNTIME
    @Override
    public void onRuntimeAvailable(IJeiRuntime jeiRuntime) {
        List<ItemStack> batteryVariants = new ArrayList<>();

        List<RegistryObject<? extends Item>> batteries = List.of(
                NuminaItems.BATTERY_1,
                NuminaItems.BATTERY_2,
                NuminaItems.BATTERY_3,
                NuminaItems.BATTERY_4
        );

        for (RegistryObject<? extends Item> holder : batteries) {
            if (!holder.isPresent()) continue;
            Item batteryItem = holder.get();

            // Create Fully Empty Variant
            ItemStack emptyStack = new ItemStack(batteryItem);
            batteryVariants.add(emptyStack);

            // Create Fully Charged Variant
            ItemStack chargedStack = new ItemStack(batteryItem);
            IEnergyStorage iEnergyStorage = chargedStack.getCapability(ForgeCapabilities.ENERGY).resolve().orElse(null);
            if(iEnergyStorage != null) {
                int maxEnergy = iEnergyStorage.getMaxEnergyStored();
                while (iEnergyStorage.getEnergyStored() < maxEnergy) {
                    int received = iEnergyStorage.receiveEnergy(maxEnergy - iEnergyStorage.getEnergyStored(), false);
                    if (received <= 0) break;
                }
                batteryVariants.add(chargedStack);
            }
        }

        if (!batteryVariants.isEmpty()) {
            jeiRuntime.getIngredientManager().addIngredientsAtRuntime(VanillaTypes.ITEM_STACK, batteryVariants);
        }
    }
}