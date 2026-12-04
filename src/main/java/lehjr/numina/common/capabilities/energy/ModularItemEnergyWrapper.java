package lehjr.numina.common.capabilities.energy;

import com.mojang.datafixers.util.Pair;
import lehjr.numina.common.capabilities.inventory.modularitem.IModularItem;
import lehjr.numina.common.capabilities.inventory.modularitem.RangedRecord;
import lehjr.numina.common.capabilities.module.powermodule.ModuleCategory;
import lehjr.numina.common.registration.NuminaCapabilities;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.transfer.access.ItemAccess;
import net.neoforged.neoforge.transfer.energy.EnergyHandler;
import net.neoforged.neoforge.transfer.transaction.TransactionContext;

import javax.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;

public class ModularItemEnergyWrapper implements EnergyHandler {
    protected ItemStack itemStack;
    public ModularItemEnergyWrapper(ItemStack itemStack) {
        this.itemStack = itemStack;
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
                    int recieved = 0;
                    ItemStack module = cap.getStackInSlot(j);
                    EnergyHandler energyHandler = module.getCapability(Capabilities.Energy.ITEM, ItemAccess.forStack(module));
                    if (energyHandler != null) {
                        recieved += energyHandler.insert(remaining, transaction);
                        if (recieved > 0) {
                            remaining -= recieved;
                            cap.updateModuleInSlot(j, module);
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
                    int extracted = 0;
                    ItemStack module = cap.getStackInSlot(j);
                    EnergyHandler energyHandler = module.getCapability(Capabilities.Energy.ITEM, ItemAccess.forStack(module));
                    if (energyHandler != null) {
                        extracted += energyHandler.extract(remaining, transaction);
                        if (extracted > 0) {
                            remaining -= extracted;
                            cap.updateModuleInSlot(j, module);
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
        return NuminaCapabilities.getModularItemOrModeChangingCapability(itemStack);
    }
}
