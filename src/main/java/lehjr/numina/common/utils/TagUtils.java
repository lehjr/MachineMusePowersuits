package lehjr.numina.common.utils;

import lehjr.numina.common.constants.ModuleProperties;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtUtils;
import net.minecraft.nbt.Tag;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;

import javax.annotation.Nonnull;
import javax.annotation.Nullable;

public class TagUtils {
    /**
     * Gets or creates stack.getTag.getTag(TAG_ITEM_PREFIX)
     *
     * @param stack
     * @return an CompoundTag, may be newly created. If stack is empty, returns null.
     */
    public static CompoundTag getMuseModularItemTag(@Nonnull ItemStack stack) {
        if (stack.isEmpty()) {
            return new CompoundTag();
        }

        CompoundTag stackTag = stack.getOrCreateTag();
        CompoundTag properties = (stackTag.contains(ModuleProperties.TAG_ITEM_PREFIX)) ? stackTag.getCompound(ModuleProperties.TAG_ITEM_PREFIX) : new CompoundTag();
        stackTag.put(ModuleProperties.TAG_ITEM_PREFIX, properties);
        stack.setTag(stackTag);
        return properties;
    }

    /**
     * Gets or creates stack.getTag.getTag(TAG_MODULE_PREFIX)
     *
     * @param module
     * @return an CompoundTag, may be newly created. If stack is empty, returns null.
     */
    public static CompoundTag getModuleTag(@Nonnull ItemStack module) {
        if (module.isEmpty()) {
            return new CompoundTag();
        }

        CompoundTag stackTag = module.getOrCreateTag();
        CompoundTag properties = (stackTag.contains(ModuleProperties.TAG_MODULE_PREFIX)) ? stackTag.getCompound(ModuleProperties.TAG_MODULE_PREFIX) : new CompoundTag();
        stackTag.put(ModuleProperties.TAG_MODULE_PREFIX, properties);
        module.setTag(stackTag);
        return properties;
    }


    /**
     * Gets or creates stack.getTag.getTag(TAG_ITEM_PREFIX)
     *
     * @param stack
     * @return an CompoundTag, may be newly created. If stack is empty, returns null.
     */
    @Nullable
    public static CompoundTag getMuseModularItemTagReadOnly(@Nonnull ItemStack stack) {
        if (stack.isEmpty() || !stack.hasTag()) {
            return null;
        }
        CompoundTag stackTag = stack.getTag();
        return stackTag != null && stackTag.contains(ModuleProperties.TAG_ITEM_PREFIX, Tag.TAG_COMPOUND)
                ? stackTag.getCompound(ModuleProperties.TAG_ITEM_PREFIX)
                : null;
    }

    /**
     * Gets or creates stack.getTag.getTag(TAG_MODULE_PREFIX)
     *
     * @param module
     * @return an CompoundTag, may be newly created. If stack is empty, returns null.
     */
    @Nullable
    public static CompoundTag getModuleTagReadOnly(@Nonnull ItemStack module) {
        if (module.isEmpty() || !module.hasTag()) {
            return null;
        }
        CompoundTag stackTag = module.getTag();
        return stackTag != null && stackTag.contains(ModuleProperties.TAG_MODULE_PREFIX, Tag.TAG_COMPOUND)
                ? stackTag.getCompound(ModuleProperties.TAG_MODULE_PREFIX)
                : null;
    }

    // Floats ---------------------------------------------------------------------------------------------------------
    /**
     * Bouncer for succinctness. Checks the itemStack's modular properties and
     * returns the getValue if it exists, otherwise 0.
     */
    public static float getModuleFloat(@Nonnull ItemStack stack, String string) {
        return getFloatOrZero(getModuleTagReadOnly(stack), string);
    }

    public static float getModularItemFloatOrZero(@Nonnull ItemStack stack, String string) {
        return getFloatOrZero(getMuseModularItemTagReadOnly(stack), string);
    }

    public static float getFloatOrZero(@Nullable CompoundTag nbt, String tagName) {
        if(nbt != null && nbt.contains(tagName)) {
            return nbt.getFloat(tagName);
        }
        return 0;
    }

    /**
     * Sets the given itemstack's modular property, or removes it if the getValue
     * would be zero.
     */
    public static void setModularItemFloatOrRemove(@Nonnull ItemStack stack, String string, float value) {
        setFloatOrRemove(getMuseModularItemTag(stack), string, value);
    }

    public static void setModuleFloat(@Nonnull ItemStack stack, String string, float value) {
        setFloatOrRemove(getModuleTag(stack), string, value);
    }

    /**
     * Sets the getValue of the given nbt tag, or removes it if the getValue would be
     * zero.
     */
    public static void setFloatOrRemove(CompoundTag itemProperties, String string, float value) {
        if (itemProperties != null) {
            /**
             * Float#compare(f1, f2);
             * F1 < F2 = -1
             * F1 > F2 = 1
             * F1 == F2 = 0;
             */
            if (Float.compare(value, 0F) == 0) {
                itemProperties.remove(string);
            } else {
                itemProperties.putFloat(string, value);
            }
        }
    }

    // Doubles --------------------------------------------------------------------------------------------------------
    /**
     * Bouncer for succinctness. Checks the itemStack's modular properties and
     * returns the getValue if it exists, otherwise 0.
     */
    public static double getModuleDouble(@Nonnull ItemStack stack, String string) {
        return getDouble(getModuleTagReadOnly(stack), string);
    }

    public static double getModularItemDouble(@Nonnull ItemStack stack, String string) {
        return getDouble(getMuseModularItemTagReadOnly(stack), string);
    }

    public static double getDouble(@Nullable CompoundTag nbt, String tagName) {
        if(nbt != null && nbt.contains(tagName)) {
            return nbt.getDouble(tagName);
        }
        return 0;
    }

    /**
     * Sets the given itemstack's modular property, or removes it if the getValue
     * would be zero.
     */
    public static void setModularItemDouble(@Nonnull ItemStack stack, String string, double value) {
        setDoubleOrRemove(getMuseModularItemTag(stack), string, value);
    }

    public static void setModuleDouble(@Nonnull ItemStack stack, String string, double value) {
        setDoubleOrRemove(getModuleTag(stack), string, value);
    }

    /**
     * Sets the getValue of the given nbt tag, or removes it if the getValue would be
     * zero.
     */
    public static void setDoubleOrRemove(CompoundTag itemProperties, String string, double value) {
        if (itemProperties != null) {
            if (value == 0) {
                itemProperties.remove(string);
            } else {
                itemProperties.putDouble(string, value);
            }
        }
    }

    // Integers -------------------------------------------------------------------------------------------------------
    /**
     * Bouncer for succinctness. Checks the itemStack's modular properties and
     * returns the getValue if it exists, otherwise 0.
     */
    public static int getModuleInt(@Nonnull ItemStack module, String string) {
        return getInt(getModuleTagReadOnly(module), string);
    }

    public static int getModularItemInt(@Nonnull ItemStack module, String string) {
        return getInt(getMuseModularItemTagReadOnly(module), string);
    }

    static int getInt(@Nullable CompoundTag nbt, String tagName) {
        if(nbt != null && nbt.contains(tagName)) {
            return nbt.getInt(tagName);
        }
        return 0;
    }

    public static void setModuleInt(@Nonnull ItemStack stack, String tagName, int value) {
        setInt(getModuleTag(stack), tagName, value);
    }

    public static void setModularItemInt(@Nonnull ItemStack stack, String tagName, int value) {
        setInt(getMuseModularItemTag(stack), tagName, value);
    }

    public static void setInt(@Nonnull CompoundTag nbt, String tagName, int value) {
        if (value == 0)
            nbt.remove(tagName);
        else
            nbt.putInt(tagName, value);
    }

    // Boolean --------------------------------------------------------------------------------------------------------
    public static boolean getModuleBoolean(@Nonnull ItemStack module, String string) {
        return getBoolean(getModuleTagReadOnly(module), string);
    }

    public static boolean getModularItemBoolean(@Nonnull ItemStack itemStack, String string) {
        return getBoolean(getMuseModularItemTagReadOnly(itemStack), string);
    }

    static boolean getBoolean(@Nullable CompoundTag nbt, String tagName) {
        if(nbt != null && nbt.contains(tagName)) {
            return nbt.getBoolean(tagName);
        }
        return false;
    }

    public static void setModuleBoolean(@Nonnull ItemStack module, String string, boolean value) {
        getModuleTag(module).putBoolean(string, value);
    }

    public static void setModularItemBoolean(@Nonnull ItemStack module, String string, boolean value) {
        getMuseModularItemTag(module).putBoolean(string, value);
    }

    // String ---------------------------------------------------------------------------------------------------------
    public static void setModuleString(@Nonnull ItemStack module, String string, String value) {
        if(value != null) {
            if(value.isEmpty()) {
                getModuleTag(module).remove(string);
            } else {
                getModuleTag(module).putString(string, value);
            }
        }
    }

    // Misc -----------------------------------------------------------------------------------------------------------
    public static void setModuleBlockState(@Nonnull ItemStack module, BlockState mimicBlock) {
        if(mimicBlock != null) {
            getModuleTag(module).put(ModuleProperties.BLOCKSTATE, NbtUtils.writeBlockState(mimicBlock));
        } else  {
            getModuleTag(module).remove(ModuleProperties.BLOCKSTATE);
        }
    }

    public static BlockState getModuleBlockState(@Nonnull ItemStack module, Level level) {
        HolderGetter<Block> blockGetter = level != null
                ? level.holderLookup(Registries.BLOCK)
                : BuiltInRegistries.BLOCK.asLookup();
        CompoundTag moduleTag = getModuleTagReadOnly(module);
        return NbtUtils.readBlockState(blockGetter, moduleTag != null ? moduleTag.getCompound(ModuleProperties.BLOCKSTATE) : new CompoundTag());
    }
}