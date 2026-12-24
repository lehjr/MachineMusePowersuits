package lehjr.numina.common.capabilities.inventory.modularitem;

import com.mojang.datafixers.util.Pair;
import lehjr.numina.common.capabilities.module.externalitems.IOtherModItemsAsModules;
import lehjr.numina.common.capabilities.module.powermodule.IPowerModule;
import lehjr.numina.common.capabilities.module.powermodule.ModuleCategory;
import lehjr.numina.common.registration.NuminaCapabilities;
import lehjr.numina.common.utils.StringUtils;
import net.minecraft.core.NonNullList;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.items.IItemHandler;
import net.neoforged.neoforge.items.IItemHandlerModifiable;

import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import java.util.Map;
import java.util.stream.IntStream;

public interface IModularItem extends IItemHandlerModifiable, IItemHandler {
    @Nonnull
    ItemStack getModularItemStack();

    default boolean isHandHeld() {
        return isTool();
    }

    default boolean isTool() {
        return false;
    }

    int getTier();

    void setRangedWrapperMap(Map<ModuleCategory, RangedRecord> rangedWrappers);

    Map<ModuleCategory, RangedRecord> getRangedWrappers();

    boolean isModuleValidForPlacement(int slot, ItemStack module);

    boolean isModuleValid(IPowerModule pm);

    boolean isModuleValid(ItemStack module);

    void updateModuleInSlot(int slot, ItemStack module);

    @Nullable
    Pair<Integer, Integer> getRangeForCategory(ModuleCategory category);

    int getStackLimit(final int slot, final ItemStack module);

    @Override
    default int getSlotLimit(int slot) {
        return 1;
    }

    int findInstalledModule(Item item);

    @Nullable
    IPowerModule getModuleCapabilityOnlineOrNull(ResourceLocation moduleName);

    @Nullable
    IPowerModule getModuleCapability(ResourceLocation moduleName);

    int findInstalledModule(ItemStack module);

    int findInstalledModule(ResourceLocation registryName);

    boolean isModuleInstalled(ResourceLocation regName);

    boolean isModuleInstalled(ItemStack module);

    boolean isModuleInstalled(Item item);

    boolean isModuleOnline(int slot);

    boolean isModuleOnline(ResourceLocation moduleName);

    boolean isModuleOnline(ItemStack module);

    int findInstalledModuleByGroup(String moduleGroup);

    boolean isModuleGroupOnline(String moduleGroup);

    void toggleModuleByGroup(String moduleGroup, boolean online);

    ItemStack getOnlineModuleOrEmpty(ResourceLocation moduleName);

    boolean toggleModule(boolean online, int moduleIndex);

    boolean toggleModule(ResourceLocation moduleName, boolean online);

    void setModuleBoolean(ResourceLocation moduleName, String key, boolean value);

    boolean setModuleDouble(ResourceLocation moduleName, String key, double value);

    boolean setModuleDouble(int index, String key, double value);

    double getModuleDouble(ResourceLocation moduleName, String key);

    double getModuleDouble(int index, String key);

    boolean setModuleFloat(int index, String key, float value);

    void setModuleFloat(ResourceLocation moduleName, String key, float value);

    float getModuleFloat(int index, String key);

    float getModuleFloat(ResourceLocation moduleName, String key);

    void setModuleBlockState(ResourceLocation moduleName, BlockState state);

    void setModuleString(ResourceLocation moduleName, String key, String value);

    default NonNullList<ItemStack> getInstalledModules() {
        NonNullList<ItemStack> modules = NonNullList.create();
        for (int i : IntStream.range(0, getSlots()).toArray()) {
            ItemStack module = getStackInSlot(i);
            if (!module.isEmpty()) {
                modules.add(module);
            }
        }
        return modules;
    }

    default boolean isSlotValid(int slot) {
        return slot >= 0 && getSlots() - slot >= 1;
    }

    double getMovementResistance();

    boolean tick(Player player, Level level, ItemStack host);

    @Nullable
    default IPowerModule getModuleCapability(ItemStack module) {
        IOtherModItemsAsModules otherCap = module.getCapability(NuminaCapabilities.Module.EXTERNAL_MOD_ITEMS_AS_MODULES);
        if (otherCap != null) {
            return otherCap;
        }
        return module.getCapability(NuminaCapabilities.Module.POWER_MODULE);
    }

    default String formatInfo(String string, double value) {
        return string + '\t' + StringUtils.formatNumberShort(value);
    }
}
