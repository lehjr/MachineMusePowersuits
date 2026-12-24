package lehjr.numina.common.utils;

import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.energy.IEnergyStorage;

import javax.annotation.Nonnull;
import java.util.stream.IntStream;

public class ElectricItemUtils {
    /**
     * returns the sum of the energy of the entity's equipped items
     */
    public static double getPlayerEnergy(LivingEntity entity) {
        double avail = 0;
        for (EquipmentSlot slot : EquipmentSlot.values()) {
            avail += getItemEnergy(ItemUtils.getItemFromEntitySlot(entity, slot));
        }
        return avail;
    }

    /**
     * returns the total possible amount of energy the entity's equipped items can hold
     */
    public static double getMaxPlayerEnergy(LivingEntity entity) {
        double avail = 0;
        for (EquipmentSlot slot : EquipmentSlot.values()) {
            avail += getMaxItemEnergy(ItemUtils.getItemFromEntitySlot(entity, slot));
        }
        return avail;
    }

    /**
     * returns the total amount of energy drained from the entity's equipped items
     */
    public static double drainPlayerEnergy(LivingEntity entity, double drainAmount, boolean simulate) {
        double drainLeft = drainAmount;
        if (entity.level().isClientSide() || (entity instanceof Player player && player.getAbilities().instabuild)) {
            return drainAmount;
        }

        for (EquipmentSlot slot : EquipmentSlot.values()) {
            if (Double.compare(drainLeft, 0.0) != 1) {
                break;
            }
            ItemStack stack = ItemUtils.getItemFromEntitySlot(entity, slot);
            drainLeft -= drainItem(stack, drainLeft, simulate);
        }

        if (!simulate && Double.compare(drainAmount - drainLeft, 0.0) == 1 && entity instanceof Player player) {
            player.getInventory().setChanged();
        }
        return drainAmount - drainLeft;
    }

    /**
     * returns the total amount of energy given to an entity's equipped items
     */
    public static double givePlayerEnergy(LivingEntity entity, double rfToGive, boolean simulate) {
        if (Double.compare(rfToGive, 0.0) != 1) {
            return 0;
        }

        double rfLeft = rfToGive;
        // Charge equipped items first
        for (EquipmentSlot slot : EquipmentSlot.values()) {
            if (Double.compare(rfLeft, 0.0) != 1) {
                break;
            }
            ItemStack stack = ItemUtils.getItemFromEntitySlot(entity, slot);
            rfLeft -= chargeItem(stack, rfLeft, simulate);
        }

        // Charge other compatible items in main inventory
        if (entity instanceof Player player && Double.compare(rfLeft, 0.0) == 1) {
            int selected = player.getInventory().selected;
            for (int i : IntStream.range(0, player.getInventory().items.size()).toArray()) {
                if (Double.compare(rfLeft, 0.0) != 1) {
                    break;
                }
                if (i == selected) {
                    continue;
                }
                rfLeft -= chargeItem(player.getInventory().items.get(i), rfLeft, simulate);
            }

            if (!simulate && Double.compare(rfToGive - rfLeft, 0.0) == 1) {
                player.getInventory().setChanged();
            }
        }
        return rfToGive - rfLeft;
    }

    public static int drainItem(@Nonnull ItemStack itemStack, double drainAmount, boolean simulate) {
        IEnergyStorage iEnergyStorage = itemStack.getCapability(Capabilities.EnergyStorage.ITEM);
        if (iEnergyStorage != null) {
            return iEnergyStorage.extractEnergy((int) drainAmount, simulate);
        }
        return 0;
    }

    public static int getItemEnergy(@Nonnull ItemStack itemStack) {
        IEnergyStorage iEnergyStorage = itemStack.getCapability(Capabilities.EnergyStorage.ITEM);
        if (iEnergyStorage != null) {
            return iEnergyStorage.getEnergyStored();
        }
        return 0;
    }

    public static int getMaxItemEnergy(@Nonnull ItemStack itemStack) {
        IEnergyStorage iEnergyStorage = itemStack.getCapability(Capabilities.EnergyStorage.ITEM);
        if (iEnergyStorage != null) {
            return iEnergyStorage.getMaxEnergyStored();
        }
        return 0;
    }

    public static int chargeItem(@Nonnull ItemStack itemStack, double chargeAmount, boolean simulate) {
        IEnergyStorage iEnergyStorage = itemStack.getCapability(Capabilities.EnergyStorage.ITEM);
        if (iEnergyStorage != null) {
            return iEnergyStorage.receiveEnergy((int) chargeAmount, simulate);
        }
        return 0;
    }
}
