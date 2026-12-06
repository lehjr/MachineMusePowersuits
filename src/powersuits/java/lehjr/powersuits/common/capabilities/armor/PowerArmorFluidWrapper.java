package lehjr.powersuits.common.capabilities.armor;

import com.mojang.datafixers.util.Pair;
import lehjr.numina.common.capabilities.inventory.modularitem.IModularItem;
import lehjr.numina.common.capabilities.module.powermodule.ModuleCategory;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.transfer.ResourceHandler;
import net.neoforged.neoforge.transfer.access.ItemAccess;
import net.neoforged.neoforge.transfer.fluid.FluidResource;
import net.neoforged.neoforge.transfer.transaction.TransactionContext;

import static lehjr.numina.common.registration.NuminaCapabilities.getModularItem;

public class PowerArmorFluidWrapper implements ResourceHandler<FluidResource> {
    int moduleIndex = -1;
    ResourceHandler<FluidResource> fluidHandler = null;
    IModularItem modularItem;
    final ItemAccess hostAccess;

    public PowerArmorFluidWrapper(ItemStack host, ItemAccess hostAccess) {
        this.hostAccess = hostAccess;
        this.modularItem = getModularItem(host);
        if (modularItem != null) {
            Pair<Integer, Integer> range = modularItem.getRangeForCategory(ModuleCategory.FLUID_STORAGE);
            if (range != null && range.getFirst() >= 0 && range.getSecond() >= range.getFirst()) {
                for (int i = range.getFirst(); i != range.getSecond(); i++) {
                    ItemStack module = modularItem.getStackInSlot(i);
                    ItemAccess moduleAccess = ItemAccess.forHandlerIndex(modularItem, i);
                    ResourceHandler<FluidResource> candidate = module.getCapability(Capabilities.Fluid.ITEM, moduleAccess);
                    if (candidate != null) {
                        this.fluidHandler = candidate;
                        this.moduleIndex = i;
                        break;
                    }
                }
            }
        }
    }

    @Override
    public int size() {
        return fluidHandler != null ? fluidHandler.size() : 0;
    }

    @Override
    public FluidResource getResource(int index) {
        return fluidHandler != null ? fluidHandler.getResource(index) : FluidResource.EMPTY;
    }

    @Override
    public long getAmountAsLong(int index) {
        return fluidHandler != null ? fluidHandler.getAmountAsLong(index) : 0L;
    }

    @Override
    public long getCapacityAsLong(int index, FluidResource resource) {
        return fluidHandler != null ? fluidHandler.getCapacityAsLong(index, resource) : 0L;
    }

    @Override
    public boolean isValid(int index, FluidResource resource) {
        return fluidHandler != null && fluidHandler.isValid(index, resource);
    }

    @Override
    public int insert(int index, FluidResource resource, int amount, TransactionContext transaction) {
        if (fluidHandler != null && modularItem != null) {
            return fluidHandler.insert(index, resource, amount, transaction);
        }
        return 0;
    }

    @Override
    public int extract(int index, FluidResource resource, int amount, TransactionContext transaction) {
        if (fluidHandler != null && modularItem != null) {
            return fluidHandler.extract(index, resource, amount, transaction);
        }
        return 0;
    }
}
