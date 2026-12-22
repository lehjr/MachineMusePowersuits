/*
 * Copyright (c) 2021. MachineMuse, Lehjr
 *  All rights reserved.
 *
 * Redistribution and use in source and binary forms, with or without
 * modification, are permitted provided that the following conditions are met:
 *
 *      Redistributions of source code must retain the above copyright notice, this
 *      list of conditions and the following disclaimer.
 *
 *     Redistributions in binary form must reproduce the above copyright notice,
 *     this list of conditions and the following disclaimer in the documentation
 *     and/or other materials provided with the distribution.
 *
 *  THIS SOFTWARE IS PROVIDED BY THE COPYRIGHT HOLDERS AND CONTRIBUTORS "AS IS" AND
 *  ANY EXPRESS OR IMPLIED WARRANTIES, INCLUDING, BUT NOT LIMITED TO, THE IMPLIED
 *  WARRANTIES OF MERCHANTABILITY AND FITNESS FOR A PARTICULAR PURPOSE ARE
 *  DISCLAIMED. IN NO EVENT SHALL THE COPYRIGHT OWNER OR CONTRIBUTORS BE LIABLE FOR
 *  ANY DIRECT, INDIRECT, INCIDENTAL, SPECIAL, EXEMPLARY, OR CONSEQUENTIAL DAMAGES
 *  (INCLUDING, BUT NOT LIMITED TO, PROCUREMENT OF SUBSTITUTE GOODS OR SERVICES;
 *  LOSS OF USE, DATA, OR PROFITS; OR BUSINESS INTERRUPTION) HOWEVER CAUSED AND
 *  ON ANY THEORY OF LIABILITY, WHETHER IN CONTRACT, STRICT LIABILITY, OR TORT
 *  (INCLUDING NEGLIGENCE OR OTHERWISE) ARISING IN ANY WAY OUT OF THE USE OF THIS
 *  SOFTWARE, EVEN IF ADVISED OF THE POSSIBILITY OF SUCH DAMAGE.
 */

package lehjr.numina.common.capabilities.inventory.modularitem;

import com.mojang.datafixers.util.Pair;
import lehjr.numina.common.capabilities.CapabilityUpdate;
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
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.IItemHandlerModifiable;

import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import java.util.Map;

/**
 * Important: changes made to a module do not automatically get applied, even with a codec. So
 * all changes require the module to be updated in the inventory
 */
public interface IModularItem extends IItemHandlerModifiable, IItemHandler, CapabilityUpdate {
    /**
     * This is the "Modular Item" (weapon, armor, shield?) that has the inventory for modules.
     * @return host item
     */
    @Nonnull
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
     * Ranged wrappers are used as a way of partitioning the storage so that some special purpose modules have a specific slot.
     * This is done as a way of mitigating performance issues of parsing the entire storage while having to perform related calculations
     * based on the presence of certain modules.
     *
     * @return ranged wrapper
     */
    Map<ModuleCategory, RangedRecord> getRangedWrappers();

    boolean isModuleValidForPlacement(int slot, ItemStack module);

    boolean isModuleValid (IPowerModule pm);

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

    /**
     * return true for a module is allowed and either can't be turned off or is on, otherwise return false
     */
    boolean isModuleOnline(ItemStack module);

    ItemStack getOnlineModuleOrEmpty(ResourceLocation moduleName);

    void toggleModule(boolean online, int moduleIndex);

    void toggleModule(ResourceLocation moduleName, boolean online);

    void setModuleBoolean(ResourceLocation moduleName, String key, boolean value);

    /**
     * TODO: WIP!! Still assessing what changes actually need to be made for things to work
     *
     * @param moduleName
     * @param key
     * @param value
     * @return
     */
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

        for (int i = 0; i < getSlots(); i++) {
            ItemStack module = getStackInSlot(i);
            if (!module.isEmpty()) {
                modules.add(module);
            }
        }
        return modules;
    }

    default boolean isSlotValid(int slot) {
        return slot >= 0 && slot < getSlots();
    }

    /**
     * Can be used as port of a movement restrictive system like weight.
     *
     * @return total movement resistance of all online modules installed in this modular item
     */
    double getMovementResistance();

    void tick(Player player, Level level, ItemStack host);

    @Nullable
    default IPowerModule getModuleCapability(ItemStack module) {
        var externalCap = module.getCapability(NuminaCapabilities.Module.EXTERNAL_MOD_ITEMS_AS_MODULES).resolve().orElse(null);
        if(externalCap != null) {
            return externalCap;
        }
        return module.getCapability(NuminaCapabilities.Module.POWER_MODULE).resolve().orElse(null);
    }

    default String formatInfo(String string, double value) {
        return string + '\t' + StringUtils.formatNumberShort(value);
    }
}