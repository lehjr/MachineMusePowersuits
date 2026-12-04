package lehjr.numina.common.utils;

import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.transfer.access.ItemAccess;
import net.neoforged.neoforge.transfer.energy.EnergyHandler;
import net.neoforged.neoforge.transfer.transaction.Transaction;
import net.neoforged.neoforge.transfer.transaction.TransactionContext;

public class ElectricItemUtils {

    /**
     * Returns the sum of the energy of the entity's equipped items.
     */
    public static double getPlayerEnergy(LivingEntity entity) {
        long avail = 0;
        for (EquipmentSlot slot : EquipmentSlot.values()) {
            avail += getItemEnergy(ItemUtils.getItemFromEntitySlot(entity, slot));
        }
        return avail;
    }

    /**
     * Returns the total possible amount of energy the entity's equipped items can hold.
     */
    public static double getMaxPlayerEnergy(LivingEntity entity) {
        long avail = 0;
        for (EquipmentSlot slot : EquipmentSlot.values()) {
            avail += getMaxItemEnergy(ItemUtils.getItemFromEntitySlot(entity, slot));
        }
        return avail;
    }

    /**
     * Drains energy across the entity's equipped items inside a single atomic transaction.
     */
    public static double drainPlayerEnergy(LivingEntity entity, double drainAmount, boolean simulate) {
        if (!(drainAmount > 0)) {
            return 0;
        }
        if (entity.level().isClientSide() || (entity instanceof Player player && player.getAbilities().instabuild)) {
            return drainAmount;
        }

        double drainLeft = drainAmount;
        try (Transaction tx = Transaction.openRoot()) {
            for (EquipmentSlot slot : EquipmentSlot.values()) {
                if (!(drainLeft > 0)) {
                    break;
                }
                ItemStack stack = ItemUtils.getItemFromEntitySlot(entity, slot);
                if (stack.isEmpty()) {
                    continue;
                }
                drainLeft -= drainItem(stack, ItemAccess.forStack(stack), drainLeft, tx);
            }

            if (!simulate && drainAmount - drainLeft > 0) {
                tx.commit();
            }
        }
        return drainAmount - drainLeft;
    }

    /**
     * Charges the entity's equipped items first, then compatible inventory items, inside a single atomic transaction.
     */
    public static double givePlayerEnergy(LivingEntity entity, double rfToGive, boolean simulate) {
        if (!(rfToGive > 0)) {
            return 0;
        }

        double rfLeft = rfToGive;
        try (Transaction tx = Transaction.openRoot()) {
            // 1. Charge equipped items first
            for (EquipmentSlot slot : EquipmentSlot.values()) {
                if (!(rfLeft > 0)) {
                    break;
                }
                ItemStack stack = ItemUtils.getItemFromEntitySlot(entity, slot);
                if (stack.isEmpty()) {
                    continue;
                }
                rfLeft -= chargeItem(stack, ItemAccess.forStack(stack), rfLeft, tx);
            }

            // 2. Charge other compatible items in player inventory
            if (rfLeft > 0 && entity instanceof Player player) {
                int size = player.getInventory().getContainerSize();
                for (int i = 0; i != size; i++) {
                    if (!(rfLeft > 0)) {
                        break;
                    }
                    ItemStack stack = player.getInventory().getItem(i);
                    if (stack.isEmpty()) {
                        continue;
                    }
                    rfLeft -= chargeItem(stack, ItemAccess.forPlayerSlot(player, i), rfLeft, tx);
                }
            }

            if (!simulate && rfToGive - rfLeft > 0) {
                tx.commit();
            }
        }
        return rfToGive - rfLeft;
    }

    // Internal transaction-aware helpers -----------------------------------------------------------------------------

    public static int drainItem(ItemStack itemStack, ItemAccess access, double drainAmount, TransactionContext parentTx) {
        if (itemStack.isEmpty() || !(drainAmount > 0)) {
            return 0;
        }
        EnergyHandler handler = itemStack.getCapability(Capabilities.Energy.ITEM, access);
        if (handler != null) {
            int toDrain = (int) Math.min(drainAmount, Integer.MAX_VALUE);
            try (Transaction nested = Transaction.open(parentTx)) {
                int drained = handler.extract(toDrain, nested);
                nested.commit();
                return drained;
            }
        }
        return 0;
    }

    public static int chargeItem(ItemStack itemStack, ItemAccess access, double chargeAmount, TransactionContext parentTx) {
        if (itemStack.isEmpty() || !(chargeAmount > 0)) {
            return 0;
        }
        EnergyHandler handler = itemStack.getCapability(Capabilities.Energy.ITEM, access);
        if (handler != null) {
            int toCharge = (int) Math.min(chargeAmount, Integer.MAX_VALUE);
            try (Transaction nested = Transaction.open(parentTx)) {
                int charged = handler.insert(toCharge, nested);
                nested.commit();
                return charged;
            }
        }
        return 0;
    }

    // Standalone public overloads (for single-item calls outside a player loop) --------------------------------------

    public static int drainItem(ItemStack itemStack, double drainAmount, boolean simulate) {
        if (itemStack.isEmpty() || !(drainAmount > 0)) {
            return 0;
        }
        try (Transaction tx = Transaction.openRoot()) {
            int drained = drainItem(itemStack, ItemAccess.forStack(itemStack), drainAmount, tx);
            if (!simulate && drained > 0) {
                tx.commit();
            }
            return drained;
        }
    }

    public static int chargeItem(ItemStack itemStack, double chargeAmount, boolean simulate) {
        if (itemStack.isEmpty() || !(chargeAmount > 0)) {
            return 0;
        }
        try (Transaction tx = Transaction.openRoot()) {
            int charged = chargeItem(itemStack, ItemAccess.forStack(itemStack), chargeAmount, tx);
            if (!simulate && charged > 0) {
                tx.commit();
            }
            return charged;
        }
    }

    public static long getItemEnergy(ItemStack itemStack) {
        if (itemStack.isEmpty()) {
            return 0;
        }
        EnergyHandler handler = itemStack.getCapability(Capabilities.Energy.ITEM, ItemAccess.forStack(itemStack));
        return handler != null ? handler.getAmountAsLong() : 0;
    }

    public static long getMaxItemEnergy(ItemStack itemStack) {
        if (itemStack.isEmpty()) {
            return 0;
        }
        EnergyHandler handler = itemStack.getCapability(Capabilities.Energy.ITEM, ItemAccess.forStack(itemStack));
        return handler != null ? handler.getCapacityAsLong() : 0;
    }
}
