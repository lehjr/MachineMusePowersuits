package lehjr.numina.common.recipe;

import com.mojang.serialization.MapCodec;
import lehjr.numina.common.capabilities.inventory.modularitem.IModularItem;
import lehjr.numina.common.capabilities.module.powermodule.IPowerModule;
import lehjr.numina.common.registration.NuminaCapabilities;
import lehjr.numina.common.registration.RecipeSerializersRegistry;
import net.minecraft.core.NonNullList;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.CraftingInput;
import net.minecraft.world.item.crafting.CustomRecipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.transfer.item.ItemResource;
import net.neoforged.neoforge.transfer.transaction.Transaction;

import java.util.ArrayList;
import java.util.List;

/**
 * Recipe for installing modules into a modular item without the use of a TinkerTable
 * This is used in conjunction with a single nearly blank recipe where only the type is declared:
 * {
 *   "type": "numina:module_install"
 * }
 */
public class ModuleInstallationRecipe extends CustomRecipe {
    public static final ModuleInstallationRecipe INSTANCE = new ModuleInstallationRecipe();
    private ModuleInstallationRecipe() {
        super();
    }

    @Override
    public boolean matches(CraftingInput container, Level level) {
        List<Integer> modularItemSlots = new ArrayList<>();
        List<Integer> moduleSlots = new ArrayList<>();

        for (int i = 0; i < container.size(); i++) {
            ItemStack itemStack = container.getItem(i);
            if (!itemStack.isEmpty()) {
                IModularItem iModularItem = NuminaCapabilities.getModularItemOrModeChangingCapability(itemStack);
                IPowerModule pm = itemStack.getCapability(NuminaCapabilities.Module.POWER_MODULE);
                if (iModularItem != null) {
                    modularItemSlots.add(i);
                } else if (pm != null) {
                    moduleSlots.add(i);
                } else {
                    return false;
                }
            }
        }
        if (modularItemSlots.size() != 1 || moduleSlots.isEmpty()) {
            return false;
        }

        ItemStack modularItem = container.getItem(modularItemSlots.getFirst());
        IModularItem iModularItem = NuminaCapabilities.getModularItemOrModeChangingCapability(modularItem);
        if (iModularItem != null) {
            return moduleSlots.stream().allMatch(index -> {
                ItemStack module = container.getItem(index);
                if (iModularItem.isModuleInstalled(module)) {
                    return false;
                }
                for (int i = 0; i < iModularItem.size(); i++) {
                    if (iModularItem.isModuleValidForPlacement(i, module)) {
                        return true;
                    }
                }
                return false;
            });
        }
        return false;
    }

    @Override
    public ItemStack assemble(CraftingInput container) {
        List<Integer> modularItemSlots = new ArrayList<>();
        List<Integer> moduleSlots = new ArrayList<>();

        for (int i = 0; i < container.size(); i++) {
            ItemStack itemStack = container.getItem(i);
            if (!itemStack.isEmpty()) {
                IModularItem iModularItem = NuminaCapabilities.getModularItemOrModeChangingCapability(itemStack);
                if (iModularItem != null) {
                    modularItemSlots.add(i);
                }
                IPowerModule pm = itemStack.getCapability(NuminaCapabilities.Module.POWER_MODULE);
                if (pm != null) {
                    moduleSlots.add(i);
                }
            }
        }

        ItemStack modularItem = container.getItem(modularItemSlots.getFirst()).copy();
        IModularItem iModularItem = NuminaCapabilities.getModularItemOrModeChangingCapability(modularItem);
        if (iModularItem != null) {
            for (Integer index : moduleSlots) {
                ItemStack module = container.getItem(index);
                if (iModularItem.isModuleInstalled(module)) {
                    return ItemStack.EMPTY;
                } else {
                    for (int i = 0; i < iModularItem.size(); i++) {
                        if (iModularItem.isModuleValidForPlacement(i, module)) {
                            try (Transaction tx = Transaction.openRoot()) {
                                int inserted = iModularItem.insert(i, ItemResource.of(module), module.getCount(), tx);
                                if (inserted > 0) {
                                    tx.commit();
                                    break;
                                }
                            }
                        }
                    }
                }
            }
            return iModularItem.getModularItemStack().copy();
        }
        return ItemStack.EMPTY;
    }

    @Override
    public NonNullList<ItemStack> getRemainingItems(CraftingInput inv) {
        return NonNullList.withSize(inv.size(), ItemStack.EMPTY);
    }

    public static final RecipeSerializer<ModuleInstallationRecipe> SERIALIZER = new RecipeSerializer<>(
        MapCodec.unit(INSTANCE),
        StreamCodec.unit(INSTANCE)
    );

    @Override
    public RecipeSerializer<? extends CustomRecipe> getSerializer() {
        return RecipeSerializersRegistry.ATTACHMENT.get();
    }
}
