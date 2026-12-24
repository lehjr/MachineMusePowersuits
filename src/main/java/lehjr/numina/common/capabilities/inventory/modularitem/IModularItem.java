package lehjr.numina.common.capabilities.inventory.modularitem;

import com.mojang.datafixers.util.Pair;
import lehjr.numina.common.capabilities.module.externalitems.IOtherModItemsAsModules;
import lehjr.numina.common.capabilities.module.powermodule.IPowerModule;
import lehjr.numina.common.capabilities.module.powermodule.ModuleCategory;
import lehjr.numina.common.registration.NuminaCapabilities;
import net.minecraft.core.NonNullList;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.transfer.ResourceHandler;
import net.neoforged.neoforge.transfer.item.ItemResource;
import org.jspecify.annotations.Nullable;

import java.util.Map;

/**
 * Important: changes made to a module do not automatically get applied, even with a codec. So
 * all changes require the module to be updated in the inventory.
 */
public interface IModularItem extends ResourceHandler<ItemResource> {
    /**
     * This is the "Modular Item" (weapon, armor, shield?) that has the inventory for modules.
     * @return host item
     */
    ItemStack getModularItemStack();

    /**
     * Any handheld item, tool, shield, crayon, whatever
     * @return is handheld item. No would generally be armor
     */
    default boolean isHandHeld() {
        return isTool();
    }

    /**
     * A handheld item that is specifically a tool or weapon
     * @return is tool
     */
    default boolean isTool() {
        return false;
    }

    /**
     * Tiers help improve a sense of progression.
     * @return actual tier
     */
    int getTier();

    void setRangedWrapperMap(Map<ModuleCategory, RangedRecord> rangedWrappers);

    /**
     * Ranged records are used as a way of partitioning the storage so that some special purpose modules have a specific slot.
     * This is done as a way of mitigating performance issues of parsing the entire storage while having to perform related calculations
     * based on the presence of certain modules.
     *
     * @return ranged record map
     */
    Map<ModuleCategory, RangedRecord> getRangedWrappers();

    boolean isModuleValidForPlacement(int slot, ItemStack module);

    boolean isModuleValid(IPowerModule pm);

    boolean isModuleValid(ItemStack module);

    void updateModuleInSlot(int slot, ItemStack module);

    /**
     * Returns a range of slots (partition) for a given module category, or null if there is none
     * @param category
     * @return
     */
    @Nullable
    Pair<Integer, Integer> getRangeForCategory(ModuleCategory category);

    int getStackLimit(final int slot, final ItemStack module);

    default int getSlotLimit(int slot) {
        return 1;
    }

    default ItemStack getStackInSlot(int slot) {
        if (!isSlotValid(slot)) {
            return ItemStack.EMPTY;
        }
        ItemResource resource = getResource(slot);
        int amount = getAmountAsInt(slot);
        return resource.isEmpty() || amount <= 0 ? ItemStack.EMPTY : resource.toStack(amount);
    }

    int findInstalledModule(Item item);

    @Nullable
    IPowerModule getModuleCapabilityOnlineOrNull(Identifier moduleName);

    @Nullable
    IPowerModule getModuleCapability(Identifier moduleName);

    int findInstalledModule(ItemStack module);

    int findInstalledModule(Identifier registryName);

    boolean isModuleInstalled(Identifier regName);

    boolean isModuleInstalled(ItemStack module);

    boolean isModuleInstalled(Item item);

    boolean isModuleOnline(int slot);

    boolean isModuleOnline(Identifier moduleName);

    /**
     * return true for a module is allowed and either can't be turned off or is on, otherwise return false
     */
    boolean isModuleOnline(ItemStack module);

    int findInstalledModuleByGroup(String moduleGroup);

    boolean isModuleGroupOnline(String moduleGroup);

    boolean toggleModuleByGroup(String moduleGroup, boolean online);

    ItemStack getOnlineModuleOrEmpty(Identifier moduleName);

    boolean toggleModule(boolean online, int moduleIndex);

    boolean toggleModule(Identifier moduleName, boolean online);

    void setModuleBoolean(Identifier moduleName, String key, boolean value);

    boolean setModuleDouble(Identifier moduleName, String key, double value);

    boolean setModuleDouble(int index, String key, double value);

    double getModuleDouble(Identifier moduleName, String key);

    double getModuleDouble(int index, String key);

    void setModuleFloat(int index, String key, float value);

    void setModuleFloat(Identifier moduleName, String key, float value);

    float getModuleFloat(int index, String key);

    float getModuleFloat(Identifier moduleName, String key);

    boolean setModuleBlockState(Identifier moduleName, BlockState state);

    void setModuleString(Identifier moduleName, String key, String value);

    default NonNullList<ItemStack> getInstalledModules() {
        NonNullList<ItemStack> modules = NonNullList.create();
        int slots = size();
        for (int i = 0; i < slots; i++) {
            ItemStack module = getStackInSlot(i);
            if (!module.isEmpty()) {
                modules.add(module);
            }
        }
        return modules;
    }

    default boolean isSlotValid(int slot) {
        return slot >= 0 && slot < size();
    }

    /**
     * Can be used as part of a movement restrictive system like weight.
     *
     * @return total movement resistance of all online modules installed in this modular item
     */
    double getMovementResistance();

    boolean tick(Player player, Level level, ItemStack host);

    @Nullable
    default IPowerModule getModuleCapability(ItemStack module) {
        if (module.isEmpty()) {
            return null;
        }
        IOtherModItemsAsModules otherCap = module.getCapability(NuminaCapabilities.Module.EXTERNAL_MOD_ITEMS_AS_MODULES);
        if (otherCap != null) {
            return otherCap;
        }
        return module.getCapability(NuminaCapabilities.Module.POWER_MODULE);
    }
}
