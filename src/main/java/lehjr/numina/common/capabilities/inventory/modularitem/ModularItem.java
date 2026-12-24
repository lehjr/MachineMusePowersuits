package lehjr.numina.common.capabilities.inventory.modularitem;

import com.mojang.datafixers.util.Pair;
import lehjr.numina.common.capabilities.module.powermodule.IPowerModule;
import lehjr.numina.common.capabilities.module.powermodule.ModuleCategory;
import lehjr.numina.common.capabilities.module.thruster.IThruster;
import lehjr.numina.common.capabilities.module.tickable.IPlayerTickModule;
import lehjr.numina.common.capabilities.module.toggleable.IToggleableModule;
import lehjr.numina.common.constants.ModuleProperties;
import lehjr.numina.common.utils.ItemUtils;
import lehjr.numina.common.utils.TagUtils;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.items.ComponentItemHandler;

import javax.annotation.Nullable;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.IntStream;

public class ModularItem extends ComponentItemHandler implements IModularItem {
    final boolean isTool;
    final int tier;
    Map<ModuleCategory, RangedRecord> rangedWrappers;

    public ModularItem(ItemStack modularItem, int tier, int size) {
        this(modularItem, tier, size, false);
    }

    public ModularItem(ItemStack modularItem, int tier, int size, boolean isTool) {
        super(modularItem, DataComponents.CONTAINER, size);
        this.rangedWrappers = new HashMap<>();
        this.isTool = isTool;
        this.tier = tier;
    }

    @Override
    public ItemStack getModularItemStack() {
        return (ItemStack) parent;
    }

    @Override
    public int getTier() {
        return tier;
    }

    @Override
    public Map<ModuleCategory, RangedRecord> getRangedWrappers() {
        return rangedWrappers;
    }

    @Override
    public void setRangedWrapperMap(Map<ModuleCategory, RangedRecord> rangedWrappersIn) {
        this.rangedWrappers = rangedWrappersIn;
    }

    @Override
    public boolean isModuleValid(IPowerModule pm) {
        if (pm.isAllowed() && pm.getTier() <= getTier()) {
            switch (pm.getTarget()) {
            case ALLITEMS -> {
                return true;
            }
            case TOOLONLY -> {
                return isTool();
            }
            case HANDHELD -> {
                return isHandHeld();
            }
            case ARMORONLY -> {
                return getModularItemStack().getItem() instanceof ArmorItem;
            }
            case HEADONLY -> {
                return getModularItemStack().getItem() instanceof ArmorItem && ItemUtils.getEquipmentSlotForItem(getModularItemStack()) == EquipmentSlot.HEAD;
            }
            case TORSOONLY -> {
                return getModularItemStack().getItem() instanceof ArmorItem && ItemUtils.getEquipmentSlotForItem(getModularItemStack()) == EquipmentSlot.CHEST;
            }
            case LEGSONLY -> {
                return getModularItemStack().getItem() instanceof ArmorItem && ItemUtils.getEquipmentSlotForItem(getModularItemStack()) == EquipmentSlot.LEGS;
            }
            case FEETONLY -> {
                return getModularItemStack().getItem() instanceof ArmorItem && ItemUtils.getEquipmentSlotForItem(getModularItemStack()) == EquipmentSlot.FEET;
            }
            default -> {
                return false;
            }
            }
        }
        return false;
    }

    @Override
    public boolean isModuleValid(ItemStack module) {
        if (module.isEmpty() || module.isDamaged()) {
            return false;
        }
        IPowerModule cap = getModuleCapability(module);
        return cap != null && isModuleValid(cap);
    }

    @Nullable
    @Override
    public Pair<Integer, Integer> getRangeForCategory(ModuleCategory category) {
        RangedRecord rangedRecord = getRangedWrappers().get(category);
        return rangedRecord != null ? rangedRecord.toPair() : null;
    }

    @Override
    public int getStackLimit(final int slot, final ItemStack module) {
        if (module.isEmpty()) {
            return 1;
        }

        if (isModuleValid(module)) {
            int isInstalled = findInstalledModule(module);
            if (isSlotValid(isInstalled) && isInstalled != slot) {
                return 0;
            }

            IPowerModule pm = getModuleCapability(module);
            ModuleCategory category = pm == null ? ModuleCategory.NONE : pm.getCategory();

            RangedRecord wrapper = getRangedWrappers().get(category);
            if (wrapper == null) {
                wrapper = getRangedWrappers().get(ModuleCategory.NONE);
            }

            if (wrapper != null && wrapper.containsSlot(slot)) {
                if (getStackInSlot(slot).is(module.getItem())) {
                    return 1;
                }
                return getStackInSlot(slot).isEmpty() ? 1 : 0;
            }
        }
        return 0;
    }

    @Override
    public boolean isModuleValidForPlacement(int slot, ItemStack module) {
        return getStackInSlot(slot).isEmpty() && getStackLimit(slot, module) != 0 && isItemValid(slot, module);
    }

    @Override
    public boolean isModuleOnline(int slot) {
        return isSlotValid(slot) && isModuleOnline(getStackInSlot(slot));
    }

    @Override
    public boolean isModuleOnline(ResourceLocation moduleName) {
        int slot = findInstalledModule(moduleName);
        return isSlotValid(slot) && isModuleOnline(getStackInSlot(slot));
    }

    @Override
    public boolean isModuleOnline(ItemStack module) {
        IPowerModule pm = getModuleCapability(module);
        return pm != null && pm.isModuleOnline() && pm.isAllowed();
    }

    @Override
    public int findInstalledModuleByGroup(String moduleGroup) {
        if (moduleGroup != null && !moduleGroup.isEmpty()) {
            for (int i : IntStream.range(0, getSlots()).toArray()) {
                IPowerModule pm = getModuleCapability(getStackInSlot(i));
                if (pm != null && pm.isGroup(moduleGroup)) {
                    return i;
                }
            }
        }
        return -1;
    }

    @Override
    public boolean isModuleGroupOnline(String moduleGroup) {
        int slot = findInstalledModuleByGroup(moduleGroup);
        return isSlotValid(slot) && isModuleOnline(getStackInSlot(slot));
    }

    @Override
    public void toggleModuleByGroup(String moduleGroup, boolean online) {
        int slot = findInstalledModuleByGroup(moduleGroup);
        toggleModule(online, slot);
    }

    @Override
    public ItemStack getOnlineModuleOrEmpty(ResourceLocation moduleName) {
        int i = findInstalledModule(moduleName);
        if (isSlotValid(i)) {
            ItemStack module = getStackInSlot(i);
            if (isModuleOnline(module)) {
                return module;
            }
        }
        return ItemStack.EMPTY;
    }

    @Override
    public boolean toggleModule(boolean online, int moduleIndex) {
        if (isSlotValid(moduleIndex)) {
            ItemStack module = getStackInSlot(moduleIndex);
            IPowerModule pm = getModuleCapability(module);
            if (pm instanceof IToggleableModule tm && tm.isModuleOnline() != online) {
                ItemStack newModule = tm.toggleModule(online);
                updateModuleInSlot(moduleIndex, newModule);
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean toggleModule(ResourceLocation moduleName, boolean online) {
        int slot = findInstalledModule(moduleName);
        return toggleModule(online, slot);
    }

    @Override
    public void setModuleBoolean(ResourceLocation moduleName, String key, boolean value) {
        int slot = findInstalledModule(moduleName);
        if (isSlotValid(slot)) {
            ItemStack module = getStackInSlot(slot);
            IPowerModule pm = getModuleCapability(module);
            if (pm != null) {
                ItemStack newModule = TagUtils.setModuleBoolean(module, key, value);
                updateModuleInSlot(slot, newModule);
            }
        }
    }

    @Override
    public boolean setModuleDouble(int index, String key, double value) {
        if (isSlotValid(index)) {
            ItemStack module = getStackInSlot(index);
            IPowerModule pm = getModuleCapability(module);
            if (pm != null) {
                double testValue = TagUtils.getModuleDouble(module, key);
                if (Double.compare(value, testValue) != 0) {
                    ItemStack newModule = TagUtils.setModuleDouble(module, key, value);
                    updateModuleInSlot(index, newModule);
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public boolean setModuleDouble(ResourceLocation moduleName, String key, double value) {
        return setModuleDouble(findInstalledModule(moduleName), key, value);
    }

    @Override
    public double getModuleDouble(int index, String key) {
        if (isSlotValid(index)) {
            ItemStack module = getStackInSlot(index);
            IPowerModule pm = getModuleCapability(module);
            if (pm != null) {
                return TagUtils.getModuleDouble(module, key);
            }
        }
        return 0;
    }

    @Override
    public double getModuleDouble(ResourceLocation moduleName, String key) {
        return getModuleDouble(findInstalledModule(moduleName), key);
    }

    @Override
    public boolean setModuleFloat(int index, String key, float value) {
        if (isSlotValid(index)) {
            ItemStack module = getStackInSlot(index);
            IPowerModule pm = getModuleCapability(module);
            if (pm != null) {
                float testValue = TagUtils.getModuleFloat(module, key);
                if (Float.compare(value, testValue) != 0) {
                    ItemStack newModule = TagUtils.setModuleFloat(module, key, value);
                    updateModuleInSlot(index, newModule);
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public void setModuleFloat(ResourceLocation moduleName, String key, float value) {
        setModuleFloat(findInstalledModule(moduleName), key, value);
    }

    @Override
    public float getModuleFloat(int index, String key) {
        if (isSlotValid(index)) {
            ItemStack module = getStackInSlot(index);
            IPowerModule pm = getModuleCapability(module);
            if (pm != null) {
                return TagUtils.getModuleFloat(module, key);
            }
        }
        return 0.0F;
    }

    @Override
    public float getModuleFloat(ResourceLocation moduleName, String key) {
        return getModuleFloat(findInstalledModule(moduleName), key);
    }

    @Override
    public void setModuleBlockState(ResourceLocation moduleName, BlockState state) {
        int i = findInstalledModule(moduleName);
        if (isSlotValid(i)) {
            ItemStack module = getStackInSlot(i);
            IPowerModule pm = getModuleCapability(module);
            if (pm != null) {
                ItemStack newModule = TagUtils.setModuleBlockState(module, state);
                updateModuleInSlot(i, newModule);
            }
        }
    }

    @Override
    public void setModuleString(ResourceLocation moduleName, String key, String value) {
        int i = findInstalledModule(moduleName);
        if (isSlotValid(i)) {
            ItemStack module = getStackInSlot(i);
            IPowerModule pm = getModuleCapability(module);
            if (pm != null) {
                ItemStack newModule = TagUtils.setModuleString(module, key, value);
                updateModuleInSlot(i, newModule);
            }
        }
    }

    @Override
    public boolean isModuleInstalled(ResourceLocation regName) {
        return findInstalledModule(regName) > -1;
    }

    @Override
    public boolean isModuleInstalled(ItemStack module) {
        return findInstalledModule(module.getItem()) > -1;
    }

    @Override
    public boolean isModuleInstalled(Item item) {
        return findInstalledModule(item) > -1;
    }

    @Nullable
    @Override
    public IPowerModule getModuleCapabilityOnlineOrNull(ResourceLocation moduleName) {
        IPowerModule pm = getModuleCapability(moduleName);
        if (pm != null && pm.isModuleOnline()) {
            return pm;
        }
        return null;
    }

    @Nullable
    @Override
    public IPowerModule getModuleCapability(ResourceLocation moduleName) {
        int slot = findInstalledModule(moduleName);
        if (isSlotValid(slot)) {
            IPowerModule pm = getModuleCapability(getStackInSlot(slot));
            if (pm != null && pm.isAllowed()) {
                return pm;
            }
        }
        return null;
    }

    @Override
    public int findInstalledModule(Item item) {
        if (item != Items.AIR) {
            for (int i : IntStream.range(0, getSlots()).toArray()) {
                if (getStackInSlot(i).is(item)) {
                    return i;
                }
            }
        }
        return -1;
    }

    @Override
    public int findInstalledModule(ItemStack module) {
        return findInstalledModule(module.getItem());
    }

    @Override
    public int findInstalledModule(ResourceLocation registryName) {
        return findInstalledModule(BuiltInRegistries.ITEM.get(registryName));
    }

    @Override
    public boolean tick(Player player, Level level, ItemStack host) {
        boolean updated = false;
        for (int i : IntStream.range(0, getSlots()).toArray()) {
            IPowerModule pm = getModuleCapability(getStackInSlot(i));
            if (pm instanceof IPlayerTickModule ticker) {
                if (ticker.isAllowed() && ticker.isModuleOnline()) {
                    if (ticker.onPlayerTickActive(player, level, this.getModularItemStack(), i)) {
                        updateModuleInSlot(i, ticker.getModule());
                        updated = true;
                    }
                } else {
                    if (ticker.onPlayerTickInactive(player, level, this.getModularItemStack(), i)) {
                        updateModuleInSlot(i, ticker.getModule());
                        updated = true;
                    }
                }
            }
            if (pm instanceof IThruster thruster && !pm.isModuleOnline()) {
                thruster.stopSound(player, level);
            }
        }
        return updated;
    }

    @Override
    public void updateModuleInSlot(int slot, ItemStack module) {
        this.updateContents(getContents(), module, slot);
    }

    @Override
    public double getMovementResistance() {
        double movementResistance = 0;
        for (int i : IntStream.range(0, getSlots()).toArray()) {
            IPowerModule pm = getModuleCapability(getStackInSlot(i));
            if (pm != null && pm.isAllowed() && pm.isModuleOnline()) {
                movementResistance += pm.applyPropertyModifiers(ModuleProperties.MOVEMENT_RESISTANCE);
            }
        }
        return movementResistance;
    }
}
