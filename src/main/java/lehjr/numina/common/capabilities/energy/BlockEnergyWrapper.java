package lehjr.numina.common.capabilities.energy;

import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.transfer.access.ItemAccess;
import net.neoforged.neoforge.transfer.energy.EnergyHandler;
import net.neoforged.neoforge.transfer.item.ItemResource;
import net.neoforged.neoforge.transfer.item.ItemStacksResourceHandler;
import net.neoforged.neoforge.transfer.transaction.TransactionContext;
import org.jspecify.annotations.Nullable;

/**
 * Energy wrapper to wrap tile energy handler and battery energy handler
 */
public class BlockEnergyWrapper implements EnergyHandler {
    private final EnergyHandler tileEnergy;
    private final ItemStacksResourceHandler itemHandler;

    public BlockEnergyWrapper(EnergyHandler tileEnergyIn, ItemStacksResourceHandler itemHandlerIn) {
        this.tileEnergy = tileEnergyIn;
        this.itemHandler = itemHandlerIn;
    }

    @Override
    public long getAmountAsLong() {
        long stored = tileEnergy.getAmountAsLong();
        EnergyHandler itemEnergyStorage = getItemEnergyHandler();
        if (itemEnergyStorage != null) {
            stored += itemEnergyStorage.getAmountAsLong();
        }
        return stored;
    }

    @Override
    public long getCapacityAsLong() {
        long maxStored = tileEnergy.getCapacityAsLong();
        EnergyHandler itemEnergyStorage = getItemEnergyHandler();
        if (itemEnergyStorage != null) {
            maxStored += itemEnergyStorage.getCapacityAsLong();
        }
        return maxStored;
    }

    @Override
    public int insert(int amount, TransactionContext transaction) {
        int remaining = amount;

        // Charge inventory item first
        EnergyHandler itemEnergyStorage = getItemEnergyHandler();
        if (itemEnergyStorage != null) {
            int itemReceived = itemEnergyStorage.insert(remaining, transaction);
            remaining -= itemReceived;
        }

        int tileReceived = tileEnergy.insert(remaining, transaction);
        remaining -= tileReceived;
        return amount - remaining;
    }

    @Override
    public int extract(int amount, TransactionContext transaction) {
        int remaining = amount;

        // Drain blockEntity first
        int tileExtracted = tileEnergy.extract(remaining, transaction);
        remaining -= tileExtracted;

        // Then the item in inventory
        EnergyHandler itemEnergyStorage = getItemEnergyHandler();
        if (itemEnergyStorage != null) {
            int itemExtracted = itemEnergyStorage.extract(remaining, transaction);
            remaining -= itemExtracted;
        }
        return amount - remaining;
    }

    @Nullable
    EnergyHandler getItemEnergyHandler() {
        ItemResource resource = itemHandler.getResource(0);
        int amount = itemHandler.getAmountAsInt(0);
        if (resource.isEmpty() || amount == 0) {
            return null;
        }
        ItemStack stack = resource.toStack(amount);
        return stack.getCapability(Capabilities.Energy.ITEM, ItemAccess.forHandlerIndex(itemHandler, 0));
    }
}
