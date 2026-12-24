package lehjr.numina.common.utils;

import lehjr.numina.common.capabilities.inventory.modechanging.IModeChangingItem;
import lehjr.numina.common.capabilities.module.externalitems.IOtherModItemsAsModules;
import lehjr.numina.common.registration.NuminaCapabilities;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.equipment.ArmorType;
import net.minecraft.world.item.equipment.Equippable;
import net.minecraft.world.level.Level;
import org.jspecify.annotations.Nullable;

import javax.annotation.Nonnull;

public class ItemUtils {
    /**
     * ItemStacks are now more like items with a single instance for all. Data storage is now a separate concept
     * So remember to keep this in mind when working with tags
     */
    public static Identifier getRegistryName(Item item) {
        return BuiltInRegistries.ITEM.getKey(item);
    }

    public static Identifier getRegistryName(@Nonnull ItemStack itemStack) {
        return getRegistryName(itemStack.getItem());
    }

    @Nonnull
    public static ItemStack getItemFromEntitySlot(@Nullable LivingEntity entity, EquipmentSlot slot) {
        if (entity == null) {
            return ItemStack.EMPTY;
        }
        return entity.getItemBySlot(slot);
    }

    @Nonnull
    public static ItemStack getItemFromEntityHand(LivingEntity entity, InteractionHand hand) {
        if (hand == InteractionHand.MAIN_HAND) {
            return getItemFromEntitySlot(entity, EquipmentSlot.MAINHAND);
        }
        return getItemFromEntitySlot(entity, EquipmentSlot.OFFHAND);
    }

    public static EquipmentSlot getEquipmentSlotForItem(ItemStack itemStack) {
        Equippable equippable = itemStack.get(DataComponents.EQUIPPABLE);
        if (equippable != null && equippable.slot() != EquipmentSlot.BODY) {
            return equippable.slot();
        }
        return EquipmentSlot.MAINHAND;
    }

    /**
     * @param player player holding the mode changing modular item
     * @param mode   new mode to set
     */
    public static boolean setModeAndSwapIfNeeded(Player player, int mode) {
        boolean updated = false;
        Level level = player.level();
        int selected = player.getInventory().getSelectedSlot();
        ItemStack itemStack = player.getInventory().getSelectedItem();
        ItemStack host;
        ItemStack newModule;
        ItemStack stackToSet = ItemStack.EMPTY;
        HolderLookup.Provider provider = NuminaCapabilities.getProvider(level);

        @Nullable
        IOtherModItemsAsModules foreignModuleCap = NuminaCapabilities.getOtherModItemsAsModules(itemStack);
        IModeChangingItem mcmi = NuminaCapabilities.getModeChangingModularItemOrStored(itemStack, provider);

        // held item is item from another mod
        if (foreignModuleCap != null) {
            host = foreignModuleCap.retrieveHostStack(NuminaCapabilities.getProvider(level));
            mcmi = NuminaCapabilities.getModeChangingModularItemOrStored(host, provider);
            if (mcmi != null) {
                if (mcmi.returnForeignModuleToModularItem(itemStack)) {
                    mcmi.setActiveMode(mode);
                    newModule = mcmi.getActiveModule();
                    IOtherModItemsAsModules foreignModuleCap1 = NuminaCapabilities.getOtherModItemsAsModules(newModule);
                    if (foreignModuleCap1 != null) {
                        foreignModuleCap1.storeHostStack(NuminaCapabilities.getProvider(level), host.copy());
                        stackToSet = newModule.copy();
                    } else {
                        stackToSet = host;
                    }
                    updated = true;
                }
            }
        // held item is modular item
        } else if (mcmi != null) {
            mcmi.setActiveMode(mode);
            newModule = mcmi.getActiveModule();
            IOtherModItemsAsModules foreignModuleCap1 = NuminaCapabilities.getOtherModItemsAsModules(newModule);
            if (foreignModuleCap1 != null) {
                foreignModuleCap1.storeHostStack(NuminaCapabilities.getProvider(level), mcmi.getModularItemStack().copy());
                stackToSet = newModule;
            } else {
                stackToSet = mcmi.getModularItemStack();
            }
            updated = true;
        }
        if (updated && !level.isClientSide()) {
            player.getInventory().setItem(selected, stackToSet);
            player.containerMenu.broadcastChanges();
        }
        return updated;
    }

    public static ArmorType getArmorType(ItemStack stack) {
        EquipmentSlot slot = getEquipmentSlotForItem(stack);
        if (slot != null && slot.isArmor()) {
            return switch (slot) {
                case HEAD -> ArmorType.HELMET;
                case CHEST -> ArmorType.CHESTPLATE;
                case LEGS -> ArmorType.LEGGINGS;
                case FEET -> ArmorType.BOOTS;
                default -> throw new RuntimeException("Invalid ItemStack for armor capability");
            };
        }
        throw new RuntimeException("Invalid ItemStack for armor capability");
    }
}
