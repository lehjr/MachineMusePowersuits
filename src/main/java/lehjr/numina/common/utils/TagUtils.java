package lehjr.numina.common.utils;

import lehjr.numina.common.constants.NuminaConstants;
import lehjr.numina.common.math.Color;
import lehjr.numina.common.registration.NuminaCodecs;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtUtils;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;

public class TagUtils {
    static CompoundTag getTag(ItemStack stack, DataComponentType<CompoundTag> dataComponent, String tagKey) {
        if (stack.isEmpty() || !stack.has(dataComponent)) {
            return new CompoundTag();
        }
        CompoundTag outer = stack.getOrDefault(dataComponent, new CompoundTag());
        return outer.getCompound(tagKey).map(CompoundTag::copy).orElseGet(CompoundTag::new);
    }

    static ItemStack setTag(ItemStack stack, DataComponentType<CompoundTag> dataComponent, String tagKey, CompoundTag nbt) {
        CompoundTag outer = stack.getOrDefault(dataComponent, new CompoundTag()).copy();
        outer.put(tagKey, nbt.copy());
        stack.set(dataComponent, outer);
        return stack;
    }

    // Module ---------------------------------------------------------------------------------------------------------
    public static CompoundTag getModuleTag(ItemStack module) {
        return getTag(module, NuminaCodecs.POWERMODULE_ITEM_CODEC, NuminaConstants.MODULES_TAG);
    }

    public static ItemStack setModuleTag(ItemStack module, CompoundTag nbt) {
        return setTag(module, NuminaCodecs.POWERMODULE_ITEM_CODEC, NuminaConstants.MODULES_TAG, nbt);
    }

    public static String getModuleString(ItemStack module, String tagName) {
        return getString(getModuleTag(module), tagName);
    }

    public static ItemStack setModuleString(ItemStack module, String tagName, String value) {
        return setModuleTag(module, setString(getModuleTag(module), tagName, value));
    }

    public static float getModuleFloat(ItemStack module, String tagName) {
        return getFloatOrZero(getModuleTag(module), tagName);
    }

    public static ItemStack setModuleFloat(ItemStack module, String tagName, float value) {
        return setModuleTag(module, setFloat(getModuleTag(module), tagName, value));
    }

    public static ItemStack setModuleDouble(ItemStack module, String tagName, double value) {
        return setModuleTag(module, setDouble(getModuleTag(module), tagName, value));
    }

    public static double getModuleDouble(ItemStack module, String tagName) {
        return getDoubleOrZero(getModuleTag(module), tagName);
    }

    public static ItemStack setModuleInt(ItemStack module, String tagName, int value) {
        return setModuleTag(module, setInt(getModuleTag(module), tagName, value));
    }

    public static int getModuleInt(ItemStack module, String tagName) {
        return getIntOrZero(getModuleTag(module), tagName);
    }

    public static ItemStack setModuleBoolean(ItemStack module, String tagName, boolean value) {
        return setModuleTag(module, setBool(getModuleTag(module), tagName, value));
    }

    public static boolean getModuleIsOnline(ItemStack module) {
        return module.getOrDefault(NuminaCodecs.ONLINE, false);
    }

    public static ItemStack setModuleIsOnline(ItemStack module, boolean isOnline) {
        module.set(NuminaCodecs.ONLINE, isOnline);
        return module;
    }

    public static boolean getModuleBoolean(ItemStack module, String tagName) {
        return getBool(getModuleTag(module), tagName);
    }

    public static ItemStack setModuleBlockState(ItemStack stack, BlockState mimicBlock) {
        CompoundTag tagCompound = getModuleTag(stack);
        tagCompound.put("blockState", NbtUtils.writeBlockState(mimicBlock));
        return setModuleTag(stack, tagCompound);
    }

    public static BlockState getModuleBlockState(ItemStack stack) {
        return getModuleTag(stack).getCompound("blockState")
            .map(tag -> NbtUtils.readBlockState(BuiltInRegistries.BLOCK, tag))
            .orElseGet(Blocks.AIR::defaultBlockState);
    }

    // Modular Item ---------------------------------------------------------------------------------------------------
    public static CompoundTag getModularItemTag(ItemStack stack) {
        return getTag(stack, NuminaCodecs.MODULAR_ITEM_CODEC, NuminaConstants.MODULAR_ITEM_TAG);
    }

    public static ItemStack setModularItemTag(ItemStack stack, CompoundTag nbt) {
        return setTag(stack, NuminaCodecs.MODULAR_ITEM_CODEC, NuminaConstants.MODULAR_ITEM_TAG, nbt);
    }

    public static ItemStack setAttributes(ItemStack stack, ItemAttributeModifiers modifiers) {
        stack.set(DataComponents.ATTRIBUTE_MODIFIERS, modifiers);
        return stack;
    }

    public static float getModularItemFloat(ItemStack stack, String tagName) {
        return getFloatOrZero(getModularItemTag(stack), tagName);
    }

    public static ItemStack setModularItemFloat(ItemStack stack, String tagName, float value) {
        return setModularItemTag(stack, setFloat(getModularItemTag(stack), tagName, value));
    }

    public static double getModularItemDouble(ItemStack stack, String tagName) {
        return getDoubleOrZero(getModularItemTag(stack), tagName);
    }

    public static ItemStack setModularItemDouble(ItemStack stack, String tagName, double value) {
        return setModularItemTag(stack, setDouble(getModularItemTag(stack), tagName, value));
    }

    public static int getModularItemInt(ItemStack stack, String tagName) {
        return getIntOrZero(getModularItemTag(stack), tagName);
    }

    public static ItemStack setModularItemInt(ItemStack stack, String tagName, int value) {
        return setModularItemTag(stack, setInt(getModularItemTag(stack), tagName, value));
    }

    public static int getModularItemIntOrDefault(ItemStack stack, String tagName, int defVal) {
        return getIntOrDefault(getModularItemTag(stack), tagName, defVal);
    }

    public static ItemStack setModularItemBoolean(ItemStack stack, String tagName, boolean value) {
        return setModularItemTag(stack, setBool(getModularItemTag(stack), tagName, value));
    }

    public static boolean getModularItemBoolean(ItemStack stack, String tagName) {
        return getBool(getModularItemTag(stack), tagName);
    }

    // Render ---------------------------------------------------------------------------------------------------------
    public static CompoundTag getRenderTag(ItemStack stack) {
        return getTag(stack, NuminaCodecs.MODEL_SPEC_ITEM_CODEC, NuminaConstants.RENDER_TAG);
    }

    public static ItemStack setRenderTag(ItemStack stack, CompoundTag nbt) {
        return setTag(stack, NuminaCodecs.MODEL_SPEC_ITEM_CODEC, NuminaConstants.RENDER_TAG, nbt);
    }

    public static int[] getColors(ItemStack stack) {
        CompoundTag renderTag = getRenderTag(stack);
        if (renderTag.contains(NuminaConstants.COLORS)) {
            return renderTag.getIntArray(NuminaConstants.COLORS).orElse(new int[]{-1});
        }
        int[] colors = new int[]{-1};
        setColorArray(stack, colors);
        return colors;
    }

    public static ItemStack setColorArray(ItemStack stack, int[] colors) {
        CompoundTag renderTag = getRenderTag(stack);
        renderTag.putIntArray(NuminaConstants.COLORS, colors);
        return setRenderTag(stack, renderTag);
    }

    // Color ---------------------------------------------------------------------------------------------------------
    public static Color getColorOrDefault(ItemStack itemStack, Color color) {
        Integer colorInt = itemStack.get(NuminaCodecs.COLOR);
        return colorInt != null ? new Color(colorInt) : color;
    }

    public static Color getColor(ItemStack itemStack) {
        return getColorOrDefault(itemStack, Color.WHITE);
    }

    public static ItemStack setColor(ItemStack itemStack, Color color) {
        itemStack.set(NuminaCodecs.COLOR, color.getARGBInt());
        return itemStack;
    }

    // Heat -----------------------------------------------------------------------------------------------------------
    public static double getHeat(ItemStack itemStack) {
        return itemStack.getOrDefault(NuminaCodecs.HEAT, 0.0D);
    }

    public static ItemStack setHeat(ItemStack itemStack, double heat) {
        itemStack.set(NuminaCodecs.HEAT, heat);
        return itemStack;
    }

    // Primitives -----------------------------------------------------------------------------------------------------
    public static String getString(CompoundTag nbt, String tagName) {
        return nbt.getString(tagName).orElse("");
    }

    public static CompoundTag setString(CompoundTag nbt, String tagName, String value) {
        nbt.putString(tagName, value);
        return nbt;
    }

    public static float getFloatOrZero(CompoundTag nbt, String tagName) {
        return nbt.getFloat(tagName).orElse(0F);
    }

    public static CompoundTag setFloat(CompoundTag nbt, String tagName, float value) {
        nbt.putFloat(tagName, value);
        return nbt;
    }

    public static double getDoubleOrZero(CompoundTag nbt, String tagName) {
        return nbt.getDouble(tagName).orElse(0D);
    }

    public static CompoundTag setDouble(CompoundTag nbt, String tagName, double value) {
        nbt.putDouble(tagName, value);
        return nbt;
    }

    public static int getIntOrDefault(CompoundTag nbt, String tagName, int defVal) {
        return nbt.getInt(tagName).orElse(defVal);
    }

    public static int getIntOrZero(CompoundTag nbt, String tagName) {
        return getIntOrDefault(nbt, tagName, 0);
    }

    public static CompoundTag setInt(CompoundTag nbt, String tagName, int value) {
        nbt.putInt(tagName, value);
        return nbt;
    }
    public static boolean getBool(CompoundTag nbt, String tagName) {
        return nbt.getBoolean(tagName).orElse(false);
    }
    public static CompoundTag setBool(CompoundTag nbt, String tagName, boolean value) {
        nbt.putBoolean(tagName, value);
        return nbt;
    }
}
