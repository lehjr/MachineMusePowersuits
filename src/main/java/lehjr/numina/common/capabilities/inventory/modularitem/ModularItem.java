package lehjr.numina.common.capabilities.inventory.modularitem;

import com.mojang.datafixers.util.Pair;
import lehjr.numina.common.capabilities.module.powermodule.IPowerModule;
import lehjr.numina.common.capabilities.module.powermodule.ModuleCategory;
import lehjr.numina.common.capabilities.module.thruster.IThruster;
import lehjr.numina.common.capabilities.module.tickable.IPlayerTickModule;
import lehjr.numina.common.capabilities.module.toggleable.IToggleableModule;
import lehjr.numina.common.constants.ModuleProperties;
import lehjr.numina.common.utils.TagUtils;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.equipment.Equippable;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.transfer.access.ItemAccess;
import net.neoforged.neoforge.transfer.item.ItemAccessItemHandler;
import net.neoforged.neoforge.transfer.item.ItemResource;
import net.neoforged.neoforge.transfer.transaction.Transaction;
import org.jspecify.annotations.Nullable;

import java.util.EnumMap;
import java.util.Map;

public class ModularItem extends ItemAccessItemHandler implements IModularItem {
    final boolean isTool;
    final int tier;
    Map<ModuleCategory, RangedRecord> rangedWrappers;

    public ModularItem(ItemAccess access, int tier, int size) {
        this(access, tier, size, false);
    }

    public ModularItem(ItemAccess access, int tier, int size, boolean isTool) {
        super(access, DataComponents.CONTAINER, size);
        this.rangedWrappers = new EnumMap<>(ModuleCategory.class);
        this.isTool = isTool;
        this.tier = tier;
    }

    @Override
    public ItemStack getModularItemStack() {
        ItemResource resource = itemAccess.getResource();
        int amount = itemAccess.getAmount();
        return resource.isEmpty() || amount == 0 ? ItemStack.EMPTY : resource.toStack(amount);
    }

    @Override
    public boolean isTool() {
        return isTool;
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

    private static @Nullable EquipmentSlot getArmorSlot(ItemStack stack) {
        Equippable equippable = stack.get(DataComponents.EQUIPPABLE);
        if (equippable != null && equippable.slot().isArmor()) {
            return equippable.slot();
        }
        return null;
    }

    @Override
    public boolean isModuleValid(IPowerModule pm) {
        // follow tier requirements
        if (pm.isAllowed() && pm.getTier() != 0 && !(pm.getTier() > getTier()) || (pm.isAllowed() && pm.getTier() == 0)) {
            ItemStack host = getModularItemStack();
            // check module target against item stack type
            switch (pm.getTarget()) {
            case ALLITEMS -> {
                return true;
            }
            case TOOLONLY -> {
                return isTool();
            }
            // this was meant for a shield but never quite got there
            case HANDHELD -> {
                return isHandHeld();
            }
            case ARMORONLY -> {
                return getArmorSlot(host) != null;
            }
            case HEADONLY -> {
                return getArmorSlot(host) == EquipmentSlot.HEAD;
            }
            case TORSOONLY -> {
                return getArmorSlot(host) == EquipmentSlot.CHEST;
            }
            case LEGSONLY -> {
                return getArmorSlot(host) == EquipmentSlot.LEGS;
            }
            case FEETONLY -> {
                return getArmorSlot(host) == EquipmentSlot.FEET;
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
        // filter out empty or damaged items
        if (module.isEmpty() || module.isDamaged()) {
            return false;
        }

        IPowerModule cap = getModuleCapability(module);
        if (cap == null) {
            return false;
        }
        return isModuleValid(cap);
    }

    /**
     * Returns a range of slots (partition) for a given module category, or null if there is none
     */
    @Nullable
    @Override
    public Pair<Integer, Integer> getRangeForCategory(ModuleCategory category) {
        RangedRecord range = getRangedWrappers().get(category);
        if (range != null) {
            return Pair.of(range.minSlot(), range.maxSlot());
        }
        return null;
    }

    @Override
    public int getStackLimit(final int slot, final ItemStack module) {
        // allow empty slots, else empty slots will crash on opening container
        if (module.isEmpty()) {
            return 1;
        }

        if (isModuleValid(module)) {
            // Check if the module is already in this slot instead of just blindly
            // checking if module is already installed somewhere. This is because this method will be called
            // on loading to check if the module is valid for the given slot.
            int isInstalled = findInstalledModule(module);
            if (isSlotValid(isInstalled) && isInstalled != slot) {
                return 0;
            }

            // get the module category... CATEGORY_NONE is actually just a fallback
            IPowerModule pm = getModuleCapability(module);
            ModuleCategory category = pm == null ? ModuleCategory.NONE : pm.getCategory();

            // Specific module type for limited modules
            RangedRecord range = getRangedWrappers().get(category);
            // fallback on generic type if null
            if (range == null) {
                range = getRangedWrappers().get(ModuleCategory.NONE);
            }

            if (range != null && range.containsSlot(slot)) {
                if (getResource(slot).is(module.getItem())) {
                    return 1;
                }
                return getResource(slot).isEmpty() ? 1 : 0;
            }
        }
        return 0;
    }

    @Override
    public boolean isValid(int index, ItemResource resource) {
        if (resource.isEmpty()) {
            return true;
        }
        ItemStack stack = resource.toStack();
        return isModuleValid(stack) && getStackLimit(index, stack) > 0;
    }

    @Override
    protected int getCapacity(int index, ItemResource resource) {
        return 1;
    }

    /**
     * An alternative to isItemValid since the requirements are different WILL cause issues
     */
    @Override
    public boolean isModuleValidForPlacement(int slot, ItemStack module) {
        if (!isModuleValid(module)) {
            IPowerModule cap = getModuleCapability(module);
            if (cap == null) {
                return false;
            }
        }
        return getResource(slot).isEmpty()
            && getStackLimit(slot, module) != 0
            && isValid(slot, ItemResource.of(module));
    }

    @Override
    public boolean isModuleOnline(int slot) {
        if (isSlotValid(slot)) {
            return isModuleOnline(getStackInSlot(slot));
        }
        return false;
    }

    @Override
    public boolean isModuleOnline(Identifier moduleName) {
        int slot = findInstalledModule(moduleName);
        if (isSlotValid(slot)) {
            return isModuleOnline(getStackInSlot(slot));
        }
        return false;
    }

    @Override
    public boolean isModuleOnline(ItemStack module) {
        IPowerModule pm = getModuleCapability(module);
        if (pm != null) {
            return pm.isModuleOnline() && pm.isAllowed();
        }
        return false;
    }

    @Override
    public ItemStack getOnlineModuleOrEmpty(Identifier moduleName) {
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
            if (pm instanceof IToggleableModule tm) {
                boolean wasOnline = tm.isModuleOnline();
                if(wasOnline != online) {
                    ItemStack newModule = tm.toggleModule(online);
                    updateModuleInSlot(moduleIndex, newModule);
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public boolean toggleModule(Identifier moduleName, boolean online) {
        int slot = findInstalledModule(moduleName);
        return toggleModule(online, slot);
    }

    @Override
    public void setModuleBoolean(Identifier moduleName, String key, boolean value) {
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
                if (value != testValue) {
                    ItemStack newModule = TagUtils.setModuleDouble(module, key, value);
                    updateModuleInSlot(index, newModule);
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public boolean setModuleDouble(Identifier moduleName, String key, double value) {
        return setModuleDouble(findInstalledModule(moduleName), key, value);
    }

    @Override
    public double getModuleDouble(int index, String key) {
        if (!isSlotValid(index)) {
            return 0;
        }
        ItemStack module = getStackInSlot(index);
        IPowerModule pm = getModuleCapability(module);
        if (pm != null) {
            return TagUtils.getModuleDouble(module, key);
        }
        return 0;
    }

    @Override
    public double getModuleDouble(Identifier moduleName, String key) {
        return getModuleDouble(findInstalledModule(moduleName), key);
    }

    @Override
    public void setModuleFloat(int index, String key, float value) {
        if (isSlotValid(index)) {
            ItemStack module = getStackInSlot(index);
            IPowerModule pm = getModuleCapability(module);
            if (pm != null) {
                ItemStack newModule = TagUtils.setModuleFloat(module, key, value);
                updateModuleInSlot(index, newModule);
            }
        }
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
    public float getModuleFloat(Identifier moduleName, String key) {
        return getModuleFloat(findInstalledModule(moduleName), key);
    }

    @Override
    public void setModuleFloat(Identifier moduleName, String key, float value) {
        setModuleFloat(findInstalledModule(moduleName), key, value);
    }

    @Override
    public boolean setModuleBlockState(Identifier moduleName, BlockState state) {
        int i = findInstalledModule(moduleName);
        if (isSlotValid(i)) {
            ItemStack module = getStackInSlot(i);
            IPowerModule pm = getModuleCapability(module);
            if (pm != null) {
                ItemStack newModule = TagUtils.setModuleBlockState(module, state);
                updateModuleInSlot(i, newModule);
                return true;
            }
        }
        return false;
    }

    @Override
    public void setModuleString(Identifier moduleName, String key, String value) {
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
    public boolean isModuleInstalled(Identifier regName) {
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

    @Override
    public int findInstalledModuleByGroup(String moduleGroup) {
        if (moduleGroup != null && !moduleGroup.isEmpty()) {
            int slots = size();
            for (int i = 0; i < slots; i++) {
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
    public boolean toggleModuleByGroup(String moduleGroup, boolean online) {
        int slot = findInstalledModuleByGroup(moduleGroup);
        return toggleModule(online, slot);
    }

    /**
     * returns the module capability only if the module is present and online
     */

    @Nullable
    @Override
    public IPowerModule getModuleCapabilityOnlineOrNull(Identifier moduleName) {
        IPowerModule pm = getModuleCapability(moduleName);
        if (pm != null && pm.isModuleOnline()) {
            return pm;
        }
        return null;
    }

    /**
     * returns the module capability if the module is present even if offline
     */
    @Nullable
    @Override
    public IPowerModule getModuleCapability(Identifier moduleName) {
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
            int slots = size();
            for (int i = 0; i != slots; i++) {
                if (getResource(i).is(item)) {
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
    public int findInstalledModule(Identifier registryName) {
        Item item = BuiltInRegistries.ITEM.get(registryName)
            .map(Holder::value)
            .orElse(Items.AIR);
        return findInstalledModule(item);
    }

    @Override
    public boolean tick(Player player, Level level, ItemStack host) {
        boolean updated = false;
        int slots = size();
        for (int i = 0; i != slots; i++) {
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

    // call server side only
    @Override
    public void updateModuleInSlot(int slot, ItemStack module) {
        if (!isSlotValid(slot)) {
            return;
        }
        try (Transaction tx = Transaction.openRoot()) {
            ItemResource current = getResource(slot);
            int currentAmount = getAmountAsInt(slot);
            if (!current.isEmpty() && currentAmount > 0) {
                extract(slot, current, currentAmount, tx);
            }
            if (!module.isEmpty()) {
                insert(slot, ItemResource.of(module), module.getCount(), tx);
            }
            tx.commit();
        }
    }

    @Override
    public double getMovementResistance() {
        double movementResistance = 0;
        int slots = size();
        for (int i = 0; i != slots; i++) {
            IPowerModule pm = getModuleCapability(getStackInSlot(i));
            if (pm != null && pm.isAllowed() && pm.isModuleOnline()) {
                movementResistance += pm.applyPropertyModifiers(ModuleProperties.MOVEMENT_RESISTANCE);
            }
        }
        return movementResistance;
    }
}
