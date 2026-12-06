package lehjr.numina.common.capabilities.energy;

import com.mojang.datafixers.util.Pair;
import lehjr.numina.common.capabilities.inventory.modularitem.IModularItem;
import lehjr.numina.common.capabilities.module.powermodule.ModuleCategory;
import lehjr.numina.common.registration.NuminaCapabilities;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.transfer.access.ItemAccess;
import net.neoforged.neoforge.transfer.energy.EnergyHandler;
import net.neoforged.neoforge.transfer.transaction.TransactionContext;
import org.jspecify.annotations.Nullable;

public class ModularItemEnergyWrapper implements EnergyHandler {
    protected final ItemStack itemStack;
    protected final ItemAccess hostAccess;

    public ModularItemEnergyWrapper(ItemStack itemStack, ItemAccess hostAccess) {
        this.itemStack = itemStack;
        this.hostAccess = hostAccess;
    }

    @Override
    public int insert(int amount, TransactionContext transaction) {
        IModularItem cap = getModularItemCap();
        int remaining = amount;
        if (cap != null) {
            @Nullable Pair<Integer, Integer> range = cap.getRangeForCategory(ModuleCategory.ENERGY_STORAGE);
            if (range != null) {
                for (int j = range.getFirst(); j < range.getSecond(); j++) {
                    if (remaining <= 0) {
                        break;
                    }
                    ItemStack module = cap.getStackInSlot(j);
                    EnergyHandler energyHandler = module.getCapability(Capabilities.Energy.ITEM, ItemAccess.forHandlerIndex(cap, j));
                    if (energyHandler != null) {
                        int received = energyHandler.insert(remaining, transaction);
                        if (received > 0) {
                            remaining -= received;
                        }
                    }
                }
            }
        }
        return amount - remaining;
    }

    @Override
    public int extract(int amount, TransactionContext transaction) {
        IModularItem cap = getModularItemCap();
        int remaining = amount;
        if (cap != null) {
            @Nullable Pair<Integer, Integer> range = cap.getRangeForCategory(ModuleCategory.ENERGY_STORAGE);
            if (range != null) {
                for (int j = range.getFirst(); j < range.getSecond(); j++) {
                    if (remaining <= 0) {
                        break;
                    }
                    ItemStack module = cap.getStackInSlot(j);
                    EnergyHandler energyHandler = module.getCapability(Capabilities.Energy.ITEM, ItemAccess.forHandlerIndex(cap, j));
                    if (energyHandler != null) {
                        int extracted = energyHandler.extract(remaining, transaction);
                        if (extracted > 0) {
                            remaining -= extracted;
                        }
                    }
                }
            }
        }
        return amount - remaining;
    }

    @Override
    public long getAmountAsLong() {
        long amount = 0L;
        IModularItem cap = getModularItemCap();
        if (cap != null) {
            @Nullable Pair<Integer, Integer> range = cap.getRangeForCategory(ModuleCategory.ENERGY_STORAGE);
            if (range != null) {
                for (int j = range.getFirst(); j < range.getSecond(); j++) {
                    ItemStack module = cap.getStackInSlot(j);
                    EnergyHandler energyHandler = module.getCapability(Capabilities.Energy.ITEM, ItemAccess.forStack(module));
                    if (energyHandler != null) {
                        amount += energyHandler.getAmountAsLong();
                    }
                }
            }
        }
        return amount;
    }

    @Override
    public long getCapacityAsLong() {
        long capacity = 0L;
        IModularItem cap = getModularItemCap();
        if (cap != null) {
            @Nullable Pair<Integer, Integer> range = cap.getRangeForCategory(ModuleCategory.ENERGY_STORAGE);
            if (range != null) {
                for (int j = range.getFirst(); j < range.getSecond(); j++) {
                    ItemStack module = cap.getStackInSlot(j);
                    EnergyHandler energyHandler = module.getCapability(Capabilities.Energy.ITEM, ItemAccess.forStack(module));
                    if (energyHandler != null) {
                        capacity += energyHandler.getCapacityAsLong();
                    }
                }
            }
        }
        return capacity;
    }

    @Nullable
    public IModularItem getModularItemCap() {
        ItemStack current = hostAccess.getResource().toStack();
        ItemStack target = current.isEmpty() ? itemStack : current;
        IModularItem modItem = target.getCapability(NuminaCapabilities.Inventory.MODULAR_ITEM, hostAccess);
        if (modItem != null) {
            return modItem;
        }
        return target.getCapability(NuminaCapabilities.Inventory.MODE_CHANGING_MODULAR_ITEM, hostAccess);
    }
}
