package lehjr.numina.common.utils;

import lehjr.numina.common.constants.ModuleProperties;
import lehjr.numina.common.constants.NuminaConstants;
import lehjr.numina.common.math.Color;
import lehjr.numina.common.registration.NuminaCodecs;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtUtils;
import net.minecraft.nbt.Tag;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;

import javax.annotation.Nonnull;
import javax.annotation.Nullable;

public class TagUtils {
    @Nonnull
    static CompoundTag getTag(ItemStack stack, DataComponentType<CompoundTag> dataComponent, String tagKey) {
        if (stack.isEmpty()) {
            return new CompoundTag();
        }

        if (stack.has(dataComponent)) {
            CompoundTag data = stack.get(dataComponent);
            if (data != null && data.contains(tagKey, Tag.TAG_COMPOUND)) {
                return data.getCompound(tagKey).copy();
            }
        }
        return new CompoundTag();
    }

    static ItemStack setTag(@Nonnull ItemStack stack, DataComponentType<CompoundTag> dataComponent, String tagKey, @Nonnull CompoundTag nbt) {
        if (stack.isEmpty()) {
            return stack;
        }
        CompoundTag existing = stack.get(dataComponent);
        CompoundTag tagCompound = existing != null ? existing.copy() : new CompoundTag();
        tagCompound.put(tagKey, nbt);
        stack.set(dataComponent, tagCompound);
        return stack;
    }

    // Module ---------------------------------------------------------------------------------------------------------
    public static CompoundTag getModuleTag(@Nonnull ItemStack module) {
        return getTag(module, NuminaCodecs.POWERMODULE_ITEM_CODEC, NuminaConstants.MODULES_TAG);
    }

    public static ItemStack setModuleTag(@Nonnull ItemStack module, @Nonnull CompoundTag nbt) {
        return setTag(module, NuminaCodecs.POWERMODULE_ITEM_CODEC, NuminaConstants.MODULES_TAG, nbt);
    }

    public static String getModuleString(@Nonnull ItemStack module, String tagName) {
        return getString(getModuleTag(module), tagName);
    }

    public static ItemStack setModuleString(@Nonnull ItemStack module, String tagName, String value) {
        return setModuleTag(module, setString(getModuleTag(module), tagName, value));
    }

    public static float getModuleFloat(@Nonnull ItemStack module, String tagName) {
        return getFloatOrZero(getModuleTag(module), tagName);
    }

    public static ItemStack setModuleFloat(@Nonnull ItemStack module, String tagName, float value) {
        return setModuleTag(module, setFloat(getModuleTag(module), tagName, value));
    }

    public static ItemStack setModuleDouble(@Nonnull ItemStack module, String tagName, double value) {
        CompoundTag tag = getModuleTag(module);
        return setModuleTag(module, setDouble(tag, tagName, value));
    }

    public static double getModuleDouble(@Nonnull ItemStack module, String tagName) {
        return getDouble(getModuleTag(module), tagName);
    }

    public static ItemStack setModuleInt(@Nonnull ItemStack module, String tagName, int value) {
        CompoundTag tag = getModuleTag(module);
        return setModuleTag(module, setInt(tag, tagName, value));
    }

    public static int getModuleInt(@Nonnull ItemStack module, String tagName) {
        return getIntOrZero(getModuleTag(module), tagName);
    }

    public static ItemStack setModuleBoolean(@Nonnull ItemStack module, String tagName, boolean value) {
        CompoundTag tag = getModuleTag(module);
        return setModuleTag(module, setBool(tag, tagName, value));
    }

    public static boolean getModuleIsOnline(@Nonnull ItemStack module) {
        if (module.isEmpty()) {
            return false;
        }
        return module.getOrDefault(NuminaCodecs.ONLINE, false);
    }

    public static ItemStack setModuleIsOnline(@Nonnull ItemStack module, boolean isOnline) {
        if (!module.isEmpty()) {
            module.set(NuminaCodecs.ONLINE, isOnline);
        }
        return module;
    }

    public static boolean getModuleBoolean(@Nonnull ItemStack module, String tagName) {
        return getBool(getModuleTag(module), tagName);
    }

    public static ItemStack setModuleBlockState(@Nonnull ItemStack stack, @Nullable BlockState mimicBlock) {
        CompoundTag tagCompound = getModuleTag(stack);
        if (mimicBlock != null) {
            tagCompound.put(ModuleProperties.BLOCKSTATE, NbtUtils.writeBlockState(mimicBlock));
        } else {
            tagCompound.remove(ModuleProperties.BLOCKSTATE);
        }
        return setModuleTag(stack, tagCompound);
    }

    public static BlockState getModuleBlockState(@Nonnull ItemStack stack) {
        return getModuleBlockState(stack, null);
    }

    public static BlockState getModuleBlockState(@Nonnull ItemStack stack, @Nullable Level level) {
        CompoundTag tagCompound = getModuleTag(stack);
        if (tagCompound.contains(ModuleProperties.BLOCKSTATE, Tag.TAG_COMPOUND)) {
            HolderGetter<Block> blockGetter = level != null ? level.holderLookup(Registries.BLOCK) : BuiltInRegistries.BLOCK.asLookup();
            return NbtUtils.readBlockState(blockGetter, tagCompound.getCompound(ModuleProperties.BLOCKSTATE));
        }
        return Blocks.AIR.defaultBlockState();
    }

    // Modular Item ---------------------------------------------------------------------------------------------------
    public static CompoundTag getModularItemTag(@Nonnull ItemStack stack) {
        return getTag(stack, NuminaCodecs.MODULAR_ITEM_CODEC, NuminaConstants.MODULAR_ITEM_TAG);
    }

    public static ItemStack setModularItemTag(@Nonnull ItemStack stack, @Nonnull CompoundTag nbt) {
        return setTag(stack, NuminaCodecs.MODULAR_ITEM_CODEC, NuminaConstants.MODULAR_ITEM_TAG, nbt);
    }

    public static ItemStack setAttributes(@Nonnull ItemStack stack, ItemAttributeModifiers modifiers) {
        if (!stack.isEmpty()) {
            stack.set(DataComponents.ATTRIBUTE_MODIFIERS, modifiers);
        }
        return stack;
    }

    public static float getModularItemFloat(@Nonnull ItemStack stack, String tagName) {
        return getFloatOrZero(getModularItemTag(stack), tagName);
    }

    public static ItemStack setModularItemFloat(@Nonnull ItemStack stack, String tagName, float value) {
        CompoundTag tag = getModularItemTag(stack);
        return setModularItemTag(stack, setFloat(tag, tagName, value));
    }

    public static double getModularItemDouble(@Nonnull ItemStack stack, String tagName) {
        return getDouble(getModularItemTag(stack), tagName);
    }

    public static ItemStack setModularItemDouble(@Nonnull ItemStack stack, String tagName, double value) {
        CompoundTag tag = getModularItemTag(stack);
        return setModularItemTag(stack, setDouble(tag, tagName, value));
    }

    public static int getModularItemInt(@Nonnull ItemStack stack, String tagName) {
        return getIntOrZero(getModularItemTag(stack), tagName);
    }

    public static ItemStack setModularItemInt(@Nonnull ItemStack stack, String tagName, int value) {
        CompoundTag tag = getModularItemTag(stack);
        return setModularItemTag(stack, setInt(tag, tagName, value));
    }

    public static int getModularItemIntOrDefault(@Nonnull ItemStack stack, String tagName, int defVal) {
        return getIntOrDefault(getModularItemTag(stack), tagName, defVal);
    }

    public static ItemStack setModularItemBoolean(@Nonnull ItemStack stack, String tagName, boolean value) {
        CompoundTag tag = getModularItemTag(stack);
        tag = setBool(tag, tagName, value);
        return setModularItemTag(stack, tag);
    }

    public static boolean getModularItemBoolean(@Nonnull ItemStack stack, String tagName) {
        return getBool(getModularItemTag(stack), tagName);
    }

    // Render ---------------------------------------------------------------------------------------------------------
    public static CompoundTag getRenderTag(@Nonnull ItemStack stack) {
        return getTag(stack, NuminaCodecs.MODEL_SPEC_ITEM_CODEC, NuminaConstants.RENDER_TAG);
    }

    public static ItemStack setRenderTag(@Nonnull ItemStack stack, @Nonnull CompoundTag nbt) {
        return setTag(stack, NuminaCodecs.MODEL_SPEC_ITEM_CODEC, NuminaConstants.RENDER_TAG, nbt);
    }

    public static int[] getColors(@Nonnull ItemStack stack) {
        CompoundTag renderTag = getRenderTag(stack);
        if (renderTag.contains(ModuleProperties.COLORS)) {
            return renderTag.getIntArray(ModuleProperties.COLORS);
        }
        int[] colors = new int[] { -1 };
        setColorArray(stack, colors);
        return colors;
    }

    public static ItemStack setColorArray(@Nonnull ItemStack stack, int[] colors) {
        CompoundTag renderTag = getRenderTag(stack);
        renderTag.putIntArray(ModuleProperties.COLORS, colors);
        return setRenderTag(stack, renderTag);
    }

    // Color ---------------------------------------------------------------------------------------------------------
    public static Color getColorOrDefault(@Nonnull ItemStack itemStack, Color color) {
        if (!itemStack.isEmpty() && itemStack.has(NuminaCodecs.COLOR)) {
            Integer colorInt = itemStack.get(NuminaCodecs.COLOR);
            if (colorInt != null) {
                return new Color(colorInt);
            }
        }
        return color;
    }

    public static Color getColor(@Nonnull ItemStack itemStack) {
        return getColorOrDefault(itemStack, Color.WHITE);
    }

    public static ItemStack setColor(@Nonnull ItemStack itemStack, Color color) {
        if (!itemStack.isEmpty()) {
            itemStack.set(NuminaCodecs.COLOR, color.getARGBInt());
        }
        return itemStack;
    }

    // Heat -----------------------------------------------------------------------------------------------------------
    public static double getHeat(@Nonnull ItemStack itemStack) {
        if (itemStack.isEmpty()) {
            return 0.0D;
        }
        return itemStack.getOrDefault(NuminaCodecs.HEAT, 0.0D);
    }

    public static ItemStack setHeat(@Nonnull ItemStack itemStack, double heat) {
        if (!itemStack.isEmpty()) {
            itemStack.set(NuminaCodecs.HEAT, heat);
        }
        return itemStack;
    }

    // String --------------------------------------------------------------------------------------------------------
    public static String getString(@Nonnull CompoundTag nbt, String tagName) {
        if (nbt.contains(tagName, Tag.TAG_STRING)) {
            return nbt.getString(tagName);
        }
        return "";
    }

    public static CompoundTag setString(@Nonnull CompoundTag nbt, String tagName, String value) {
        if (value == null || value.isEmpty()) {
            nbt.remove(tagName);
        } else {
            nbt.putString(tagName, value);
        }
        return nbt;
    }

    // Float ---------------------------------------------------------------------------------------------------------
    public static float getFloatOrZero(@Nonnull CompoundTag nbt, String tagName) {
        if (nbt.contains(tagName, Tag.TAG_FLOAT)) {
            return nbt.getFloat(tagName);
        }
        return 0;
    }

    public static CompoundTag setFloat(@Nonnull CompoundTag nbt, String tagName, float value) {
        if (Float.compare(value, 0F) == 0) {
            nbt.remove(tagName);
        } else {
            nbt.putFloat(tagName, value);
        }
        return nbt;
    }

    // Double ---------------------------------------------------------------------------------------------------------
    public static double getDouble(@Nonnull CompoundTag nbt, String tagName) {
        if (nbt.contains(tagName, Tag.TAG_DOUBLE)) {
            return nbt.getDouble(tagName);
        }
        return 0;
    }

    public static CompoundTag setDouble(@Nonnull CompoundTag nbt, String tagName, double value) {
        if (value == 0) {
            nbt.remove(tagName);
        } else {
            nbt.putDouble(tagName, value);
        }
        return nbt;
    }

    // Integer --------------------------------------------------------------------------------------------------------
    public static int getIntOrDefault(@Nonnull CompoundTag nbt, String tagName, int defVal) {
        if (nbt.contains(tagName, Tag.TAG_INT)) {
            return nbt.getInt(tagName);
        }
        return defVal;
    }

    public static int getIntOrZero(@Nonnull CompoundTag nbt, String tagName) {
        return getIntOrDefault(nbt, tagName, 0);
    }

    public static CompoundTag setInt(@Nonnull CompoundTag nbt, String tagName, int value) {
        if (value == 0) {
            nbt.remove(tagName);
        } else {
            nbt.putInt(tagName, value);
        }
        return nbt;
    }

    // Boolean --------------------------------------------------------------------------------------------------------
    public static boolean getBool(@Nonnull CompoundTag nbt, String tagName) {
        if (nbt.contains(tagName, Tag.TAG_BYTE)) {
            return nbt.getBoolean(tagName);
        }
        return false;
    }

    public static CompoundTag setBool(@Nonnull CompoundTag nbt, String tagName, boolean value) {
        nbt.putBoolean(tagName, value);
        return nbt;
    }
}
