package lehjr.numina.common.registration;

import lehjr.numina.common.capabilities.heat.IHeatStorage;
import lehjr.numina.common.capabilities.inventory.modechanging.IModeChangingItem;
import lehjr.numina.common.capabilities.inventory.modularitem.IModularItem;
import lehjr.numina.common.capabilities.module.externalitems.IOtherModItemsAsModules;
import lehjr.numina.common.capabilities.module.powermodule.IPowerModule;
import lehjr.numina.common.capabilities.player.keystates.IPlayerKeyStates;
import lehjr.numina.common.capabilities.render.color.IColorTag;
import lehjr.numina.common.capabilities.render.modelspec.IModelSpec;
import lehjr.numina.common.config.NuminaCommonConfig;
import lehjr.numina.common.constants.NuminaConstants;
import lehjr.numina.common.item.Battery;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.component.DataComponents;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.capabilities.BlockCapability;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.capabilities.EntityCapability;
import net.neoforged.neoforge.capabilities.ItemCapability;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;
import net.neoforged.neoforge.transfer.access.ItemAccess;
import net.neoforged.neoforge.transfer.energy.ItemAccessEnergyHandler;
import net.neoforged.neoforge.transfer.item.ItemAccessItemHandler;
import org.jspecify.annotations.Nullable;

public class NuminaCapabilities {
    public static final class Inventory {
        public static final ItemCapability<IModularItem, ItemAccess> MODULAR_ITEM =
            ItemCapability.create(create("modular_item"), IModularItem.class, ItemAccess.class);
        public static final ItemCapability<IModeChangingItem, ItemAccess> MODE_CHANGING_MODULAR_ITEM =
            ItemCapability.create(create("mode_changing_modular_tem"), IModeChangingItem.class, ItemAccess.class);
    }

    public static final class Module {
        public static final ItemCapability<IPowerModule, @Nullable Void> POWER_MODULE =
            ItemCapability.createVoid(create("powermodule"), IPowerModule.class);
        public static final ItemCapability<IOtherModItemsAsModules, @Nullable Void> EXTERNAL_MOD_ITEMS_AS_MODULES =
            ItemCapability.createVoid(create("external_mod_items"), IOtherModItemsAsModules.class);
    }

    public static final ItemCapability<IModelSpec, @Nullable Void> RENDER =
        ItemCapability.createVoid(create(NuminaConstants.RENDER_TAG), IModelSpec.class);

    public static final EntityCapability<IPlayerKeyStates,  @Nullable Void> PLAYER_KEYSTATES =
        EntityCapability.createVoid(create("keystates"), IPlayerKeyStates.class);

    public static final ItemCapability<IHeatStorage, @Nullable Void> HEAT =
        ItemCapability.createVoid(create("heat"), IHeatStorage.class);

    public static final class ColorCap {
        public static final ItemCapability<IColorTag,  @Nullable Void> COLOR_ITEM =
            ItemCapability.createVoid(create("color"), IColorTag.class);
        public static final BlockCapability<IColorTag,  @Nullable Void> COLOR_BLOCK =
            BlockCapability.createVoid(create("color"), IColorTag.class);
        public static final EntityCapability<IColorTag,  @Nullable Void> COLOR_ENTITY =
            EntityCapability.createVoid(create("color"), IColorTag.class);
    }

    public static void registerCapabilities(RegisterCapabilitiesEvent event) {
        // Batteries --------------------------------------------------------------------------------------------------
        event.registerItem(Capabilities.Energy.ITEM, (stack, access) -> new ItemAccessEnergyHandler(access, NuminaCodecs.ENERGY, NuminaCommonConfig.batteryMaxEnergy1, NuminaCommonConfig.batteryMaxTransfer1), NuminaItems.BATTERY_1.get());
        event.registerItem(Capabilities.Energy.ITEM, (stack, access) -> new ItemAccessEnergyHandler(access, NuminaCodecs.ENERGY, NuminaCommonConfig.batteryMaxEnergy2, NuminaCommonConfig.batteryMaxTransfer2), NuminaItems.BATTERY_2.get());
        event.registerItem(Capabilities.Energy.ITEM, (stack, access) -> new ItemAccessEnergyHandler(access, NuminaCodecs.ENERGY, NuminaCommonConfig.batteryMaxEnergy3, NuminaCommonConfig.batteryMaxTransfer3), NuminaItems.BATTERY_3.get());
        event.registerItem(Capabilities.Energy.ITEM, (stack, access) -> new ItemAccessEnergyHandler(access, NuminaCodecs.ENERGY, NuminaCommonConfig.batteryMaxEnergy4, NuminaCommonConfig.batteryMaxTransfer4), NuminaItems.BATTERY_4.get());

        event.registerItem(Module.POWER_MODULE, (stack, ctx) -> new Battery.BatteryPowerModule(stack, 1), NuminaItems.BATTERY_1.get());
        event.registerItem(Module.POWER_MODULE, (stack, ctx) -> new Battery.BatteryPowerModule(stack, 2), NuminaItems.BATTERY_2.get());
        event.registerItem(Module.POWER_MODULE, (stack, ctx) -> new Battery.BatteryPowerModule(stack, 3), NuminaItems.BATTERY_3.get());
        event.registerItem(Module.POWER_MODULE, (stack, ctx) -> new Battery.BatteryPowerModule(stack, 4), NuminaItems.BATTERY_4.get());

        // Blocks -----------------------------------------------------------------------------------------------------
        event.registerBlockEntity(Capabilities.Item.BLOCK, NuminaBlockEntities.CHARGING_BASE_BLOCK_ENTITY.get(), (o, direction) -> o.getItemHandler());
        event.registerBlockEntity(Capabilities.Energy.BLOCK, NuminaBlockEntities.CHARGING_BASE_BLOCK_ENTITY.get(), (o, direction) -> o.getEnergyHandler());
        event.registerItem(Capabilities.Item.ITEM, (stack, access) -> new ItemAccessItemHandler(access, DataComponents.CONTAINER, 1), NuminaBlocks.CHARGING_BASE_BLOCK.get().asItem());

        // Entities ---------------------------------------------------------------------------------------------------
        event.registerEntity(NuminaCapabilities.PLAYER_KEYSTATES, EntityTypes.PLAYER, (player, context) -> player.getData(NuminaCodecs.KEYSTATE_HANDLER));
    }

    @Nullable
    public static IModeChangingItem getModeChangingModularItem(ItemStack modularItem, ItemAccess access) {
        if(modularItem.isEmpty()) return null;
        return modularItem.getCapability(Inventory.MODE_CHANGING_MODULAR_ITEM, access);
    }

    @Nullable
    public static IModeChangingItem getModeChangingModularItem(ItemStack modularItem) {
        if(modularItem.isEmpty()) return null;
        return getModeChangingModularItem(modularItem, ItemAccess.forStack(modularItem));
    }

    @Nullable
    public static IModeChangingItem getModeChangingModularItemOrStored(ItemStack modularItem, Level level) {
        if(modularItem.isEmpty()) return null;
        return getModeChangingModularItemOrStored(modularItem, getProvider(level));
    }

    @Nullable
    public static IModeChangingItem getModeChangingModularItemOrStored(ItemStack modularItem, HolderLookup.Provider provider) {
        if(modularItem.isEmpty()) return null;
        IModeChangingItem mcmi = getModeChangingModularItem(modularItem);
        if (mcmi != null) {
            return mcmi;
        }
        IOtherModItemsAsModules foreignModuleCap = modularItem.getCapability(Module.EXTERNAL_MOD_ITEMS_AS_MODULES);
        if (foreignModuleCap != null) {
            return foreignModuleCap.getStoredModeChangingModuleCapInStorage(provider);
        }
        return null;
    }

    @Nullable
    public static IModularItem getModularItem(ItemStack modularItem, ItemAccess access) {
        if(modularItem.isEmpty()) return null;
        return modularItem.getCapability(Inventory.MODULAR_ITEM, access);
    }

    @Nullable
    public static IModularItem getModularItem(ItemStack modularItem) {
        if(modularItem.isEmpty()) return null;
        return getModularItem(modularItem, ItemAccess.forStack(modularItem));
    }

    @Nullable
    public static IOtherModItemsAsModules getOtherModItemsAsModules(ItemStack modularItem) {
        if(modularItem.isEmpty()) return null;
        return modularItem.getCapability(Module.EXTERNAL_MOD_ITEMS_AS_MODULES);
    }

    public static boolean modularItemCapIsPresent(ItemStack itemStack) {
        return getModularItem(itemStack) != null;
    }

    public static boolean modularItemCapIsPresent(Player player, EquipmentSlot slot) {
        return modularItemCapIsPresent(player.getItemBySlot(slot));
    }

    public static boolean modeChangingModularItemCapIsPresent(ItemStack modularItem) {
        return getModeChangingModularItem(modularItem) != null;
    }


    @Nullable
    public static IModularItem getModularItemOrModeChangingCapability(ItemStack modularItem, Level level) {
        IModularItem cap = getModeChangingModularItemOrStored(modularItem, level);
        if (cap != null) {
            return cap;
        }
        return getModularItem(modularItem);
    }

    @Nullable
    public static IModularItem getModularItemOrModeChangingCapability(ItemStack modularItem) {
        IModularItem cap = getModeChangingModularItem(modularItem);
        if (cap != null) {
            return cap;
        }
        return getModularItem(modularItem);
    }

    @Nullable
    public static IPowerModule getPowerModuleCapability(ItemStack itemStack) {
        if (itemStack.isEmpty()) {
            return null;
        }
        return itemStack.getCapability(Module.POWER_MODULE);
    }

    @Nullable
    public static IModularItem getModularItemOrModeChangingCapability(ItemStack modularItem, ItemAccess access) {
        IModularItem cap = getModeChangingModularItem(modularItem, access);
        if (cap != null) {
            return cap;
        }
        return getModularItem(modularItem, access);
    }

    @Nullable
    public static IModelSpec getRenderCapability(ItemStack itemStack) {
        if (itemStack.isEmpty()) {
            return null;
        }
        return itemStack.getCapability(RENDER);
    }

    @Nullable
    public static <T> T getItemCapability(ItemStack stack, ItemCapability<T, ItemAccess> capability) {
        if (stack.isEmpty()) {
            return null;
        }
        return stack.getCapability(capability, ItemAccess.forStack(stack));
    }

    // Note: path can only be lower case or underscore
    private static Identifier create(String path) {
        return Identifier.fromNamespaceAndPath(NuminaConstants.MOD_ID, path);
    }

    public static HolderLookup.Provider getProvider(Level level) {
        return level.registryAccess();
    }
}
