package lehjr.powersuits.common.capability.armor;

import com.mojang.datafixers.util.Pair;
import lehjr.numina.common.capabilities.inventory.modularitem.IModularItem;
import lehjr.numina.common.capabilities.module.powermodule.IPowerModule;
import lehjr.numina.common.capabilities.module.powermodule.ModuleCategory;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.common.capabilities.ForgeCapabilities;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.capability.IFluidHandlerItem;

import javax.annotation.Nonnull;
import javax.annotation.Nullable;

import static lehjr.numina.common.registration.NuminaCapabilities.getModularItem;

public class PowerArmorFluidWrapper implements IFluidHandlerItem {
    private final ItemStack host;
    @Nullable
    private final IModularItem modularItem;
    private int moduleIndex = -1;
    @Nullable
    private IFluidHandlerItem fluidHandler = null;

    public PowerArmorFluidWrapper(ItemStack host) {
        this.host = host;
        this.modularItem = getModularItem(host);
    }

    @Nullable
    private IFluidHandlerItem resolveHandler() {
        this.fluidHandler = null;
        this.moduleIndex = -1;
        if (modularItem != null) {
            modularItem.loadCapValues();
            Pair<Integer, Integer> range = modularItem.getRangeForCategory(ModuleCategory.FLUID_STORAGE);
            if (range != null && range.getFirst() >= 0 && range.getSecond() >= range.getFirst()) {
                for (int i = range.getFirst(); i <= range.getSecond(); i++) {
                    ItemStack module = modularItem.getStackInSlot(i);
                    IPowerModule pm = modularItem.getModuleCapability(module);
                    if (pm != null && !pm.isModuleOnline()) {
                        continue;
                    }
                    IFluidHandlerItem handler = module.getCapability(ForgeCapabilities.FLUID_HANDLER_ITEM, null).resolve().orElse(null);
                    if (handler != null) {
                        this.moduleIndex = i;
                        this.fluidHandler = handler;
                        break;
                    }
                }
            }
        }
        return this.fluidHandler;
    }

    @Nonnull
    @Override
    public ItemStack getContainer() {
        return host;
    }

    @Override
    public int getTanks() {
        IFluidHandlerItem handler = resolveHandler();
        return handler != null ? handler.getTanks() : 0;
    }

    @Nonnull
    @Override
    public FluidStack getFluidInTank(int i) {
        IFluidHandlerItem handler = resolveHandler();
        return handler != null ? handler.getFluidInTank(i) : FluidStack.EMPTY;
    }

    @Override
    public int getTankCapacity(int i) {
        IFluidHandlerItem handler = resolveHandler();
        return handler != null ? handler.getTankCapacity(i) : 0;
    }

    @Override
    public boolean isFluidValid(int i, @Nonnull FluidStack fluidStack) {
        IFluidHandlerItem handler = resolveHandler();
        return handler != null && handler.isFluidValid(i, fluidStack);
    }

    @Override
    public int fill(FluidStack fluidStack, FluidAction fluidAction) {
        IFluidHandlerItem handler = resolveHandler();
        if (handler != null && modularItem != null) {
            int result = handler.fill(fluidStack, fluidAction);
            if (result > 0 && fluidAction.execute()) {
                modularItem.updateModuleInSlot(moduleIndex, handler.getContainer());
            }
            return result;
        }
        return 0;
    }

    @Nonnull
    @Override
    public FluidStack drain(FluidStack fluidStack, FluidAction fluidAction) {
        IFluidHandlerItem handler = resolveHandler();
        if (handler != null && modularItem != null) {
            FluidStack result = handler.drain(fluidStack, fluidAction);
            if (!result.isEmpty() && fluidAction.execute()) {
                modularItem.updateModuleInSlot(moduleIndex, handler.getContainer());
            }
            return result;
        }
        return FluidStack.EMPTY;
    }

    @Nonnull
    @Override
    public FluidStack drain(int i, FluidAction fluidAction) {
        IFluidHandlerItem handler = resolveHandler();
        if (handler != null && modularItem != null) {
            FluidStack result = handler.drain(i, fluidAction);
            if (!result.isEmpty() && fluidAction.execute()) {
                modularItem.updateModuleInSlot(moduleIndex, handler.getContainer());
            }
            return result;
        }
        return FluidStack.EMPTY;
    }
}