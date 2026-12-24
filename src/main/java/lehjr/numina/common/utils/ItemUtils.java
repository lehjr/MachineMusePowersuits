package lehjr.numina.common.utils;

import lehjr.numina.common.capabilities.inventory.modechanging.IModeChangingItem;
import lehjr.numina.common.capabilities.module.externalitems.IOtherModItemsAsModules;
import lehjr.numina.common.registration.NuminaCapabilities;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraftforge.registries.ForgeRegistries;

import javax.annotation.Nonnull;

public class ItemUtils {
    public static EquipmentSlot getEquipmentSlotForItem(ItemStack stack) {
        return Mob.getEquipmentSlotForItem(stack);
    }

    public static ResourceLocation getRegistryName(@Nonnull ItemStack itemStack) {
        return getRegistryName(itemStack.getItem());
    }

    @Nonnull
    public static ItemStack getItemFromEntitySlot(LivingEntity entity, EquipmentSlot slot) {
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

    public static ResourceLocation getRegistryName(Item item) {
        return ForgeRegistries.ITEMS.getKey(item);
    }


    /**
     * @param player player holding the mode changing modular item
     * @param mode   new mode to set
     * @return
     */
    public static boolean setModeAndSwapIfNeeded(Player player, int mode) {
        boolean updated = false;
        Level level = player.level();
        int selected = player.getInventory().selected;
        ItemStack itemStack = player.getInventory().getSelected();
        ItemStack host;
        ItemStack newModule;
        ItemStack stackToSet = ItemStack.EMPTY;
        IOtherModItemsAsModules foreignModuleCap = getForeignItemAsModuleCap(itemStack);
        IModeChangingItem mciCap = NuminaCapabilities.getModeChangingModularItem(itemStack);

        // held item is item from another mod
        if (foreignModuleCap != null) {
            host = foreignModuleCap.retrieveHostStack();
            mciCap = NuminaCapabilities.getModeChangingModularItem(host);
            if(mciCap != null) {
                if (mciCap.returnForeignModuleToModularItem(itemStack)) {
                    mciCap.setActiveMode(mode);
                    newModule = mciCap.getActiveModule();
                    IOtherModItemsAsModules foreignModuleCap1 = getForeignItemAsModuleCap(newModule);
                    if (foreignModuleCap1 != null) {
                        foreignModuleCap1.storeHostStack(host.copy());
                        stackToSet = newModule.copy();
                    } else {
                        stackToSet = host;
                    }
                    updated = true;
                }
            }
        } else if (mciCap != null) {
            mciCap.setActiveMode(mode);
            newModule = mciCap.getActiveModule();
            IOtherModItemsAsModules foreignModuleCap1 = getForeignItemAsModuleCap(newModule);
            if (foreignModuleCap1 != null) {
                foreignModuleCap1.storeHostStack(itemStack.copy());
                stackToSet = newModule;
            } else {
                stackToSet = mciCap.getModularItemStack();
            }
            updated = true;
        }
        if (updated && !level.isClientSide()) {
            player.getInventory().setItem(selected, stackToSet);
            player.containerMenu.broadcastChanges();
        }
        return updated;
    }

    public static IOtherModItemsAsModules getForeignItemAsModuleCap(@Nonnull ItemStack module) {
        return module.getCapability(NuminaCapabilities.Module.EXTERNAL_MOD_ITEMS_AS_MODULES).resolve().orElse(null);
    }
}