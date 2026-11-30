package lehjr.powersuits.common.capability.armor;

import lehjr.numina.common.base.NuminaLogger;
import lehjr.numina.common.capabilities.heat.IHeatStorage;
import lehjr.numina.common.capabilities.heat.ModularItemHeatWrapper;
import lehjr.numina.common.capabilities.inventory.modularitem.IModularItem;
import lehjr.numina.common.capabilities.render.IModelSpec;
import lehjr.numina.common.registration.NuminaCapabilities;
import lehjr.powersuits.common.config.ArmorConfig;
import lehjr.powersuits.common.constants.MPSRegistryNames;
import net.minecraft.core.Direction;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.ForgeCapabilities;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import net.minecraftforge.common.util.LazyOptional;
import net.minecraftforge.energy.IEnergyStorage;
import net.minecraftforge.fluids.capability.IFluidHandlerItem;
import net.minecraftforge.fluids.capability.templates.FluidHandlerItemStack;

import javax.annotation.Nonnull;
import javax.annotation.Nullable;

public class PowerArmorCap implements ICapabilityProvider {
    final ItemStack itemStack;
    final ArmorItem.Type targetType;
    final PowerArmorModularItemWrapper modularItem;
    final LazyOptional<IModularItem> modularItemHolder;

    final PowerArmorRenderWrapper modelSpec;
    final LazyOptional<IModelSpec> modelSpecHolder;

    final ModularItemEnergyWrapper energy;
    final LazyOptional<IEnergyStorage> energyStorage;

    final LazyOptional<IHeatStorage> heatHolder;

    final LazyOptional<IFluidHandlerItem> fluidHolder;

    int tier;
    double maxHeat;

    public PowerArmorCap(@Nonnull ItemStack itemStackIn, ArmorItem.Type type, int tier) {
        this.itemStack = itemStackIn;
        this.targetType = type;
        this.tier = tier;
        int size = getActualSize(this.tier, type);
        this.modularItem = new PowerArmorModularItemWrapper(itemStackIn, type, this.tier, size);

        this.modularItemHolder = LazyOptional.of(()-> {
            modularItem.loadCapValues();
            return modularItem;
        });

        this.energy = new ModularItemEnergyWrapper(itemStackIn);
        energyStorage = LazyOptional.of(() -> {
            modularItem.loadCapValues();
            return energy;
        });

        this.modelSpec = new PowerArmorRenderWrapper(itemStackIn);
        this.modelSpecHolder = LazyOptional.of(()-> modelSpec);

        heatHolder = LazyOptional.of(() -> {
            modularItem.loadCapValues();

            final ModularItemHeatWrapper heatStorage = new PowerArmorHeatWrapper(itemStack, type, this.tier);
            heatStorage.loadCapValues();
            return heatStorage;
        });

        this.fluidHolder = LazyOptional.of(()-> {
            if (targetType == ArmorItem.Type.CHESTPLATE) {
                modularItem.loadCapValues();
                return modularItem.getOnlineModuleOrEmpty(MPSRegistryNames.FLUID_TANK_MODULE).getCapability(ForgeCapabilities.FLUID_HANDLER_ITEM).orElse(new EmptyFluidHandler());
            } else {
                return new EmptyFluidHandler();
            }
        });
    }

    public static int getActualSize(int tier, ArmorItem.Type type) {
        return switch (type) {
            case HELMET -> switch (tier) {
                case 1 -> ArmorConfig.helmInventorySlots1;
                case 2 -> ArmorConfig.helmInventorySlots2;
                case 3 -> ArmorConfig.helmInventorySlots3;
                case 4 -> ArmorConfig.helmInventorySlots4;
                default -> 0;
            };
            case CHESTPLATE -> switch (tier) {
                case 1 -> ArmorConfig.chestPlateInventorySlots1;
                case 2 -> ArmorConfig.chestPlateInventorySlots2;
                case 3 -> ArmorConfig.chestPlateInventorySlots3;
                case 4 -> ArmorConfig.chestPlateInventorySlots4;
                default -> 0;
            };
            case LEGGINGS -> switch (tier) {
                case 1 -> ArmorConfig.leggingsInventorySlots1;
                case 2 -> ArmorConfig.leggingsInventorySlots2;
                case 3 -> ArmorConfig.leggingsInventorySlots3;
                case 4 -> ArmorConfig.leggingsInventorySlots4;
                default -> 0;
            };
            case BOOTS -> switch (tier) {
                case 1 -> ArmorConfig.bootsInventorySlots1;
                case 2 -> ArmorConfig.bootsInventorySlots2;
                case 3 -> ArmorConfig.bootsInventorySlots3;
                case 4 -> ArmorConfig.bootsInventorySlots4;
                default -> 0;
            };
        };
    }

    @Override
    public <T> LazyOptional<T> getCapability(Capability<T> cap, @Nullable Direction side) {
        if (cap == null) {
            return LazyOptional.empty();
        }

        final LazyOptional<T> modularItemCapability = NuminaCapabilities.Inventory.MODULAR_ITEM.orEmpty(cap, modularItemHolder);
        if (modularItemCapability.isPresent()) {
            return modularItemCapability;
        }

        final LazyOptional<T> modelSpecCapability = NuminaCapabilities.RENDER.orEmpty(cap, modelSpecHolder);
        if (modelSpecCapability.isPresent()) {
            return modelSpecCapability;
        }

        final LazyOptional<T> heatCapability = NuminaCapabilities.HEAT.orEmpty(cap, heatHolder);
        if (heatCapability.isPresent()) {
            return heatCapability;
        }

        // update item handler to gain access to the battery module if installed
        LazyOptional<T> energyCapability = ForgeCapabilities.ENERGY.orEmpty(cap, energyStorage);
        if(energyCapability.isPresent()) {
            return energyCapability;
        }

        final LazyOptional<T> fluidCapability = ForgeCapabilities.FLUID_HANDLER_ITEM.orEmpty(cap, fluidHolder);
        if (fluidCapability.isPresent()) {
            return fluidCapability;
        }

        // Why?
//        // Try this and see if it works
//        for (int i=0; i < modularItem.getSlots(); i++) {
//            ItemStack module = modularItem.getStackInSlot(i);
//            if (!module.isEmpty()) {
//                if (module.getCapability(cap).isPresent()) {
//                    return module.getCapability(cap);
//                }
//            }
//        }
        return LazyOptional.empty();
    }

    class EmptyFluidHandler extends FluidHandlerItemStack {
        public EmptyFluidHandler() {
            super(ItemStack.EMPTY, 0);
        }
    }
}