package lehjr.numina.common.capabilities.render;

import lehjr.numina.common.constants.ModuleProperties;
import lehjr.numina.common.utils.TagUtils;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.common.util.INBTSerializable;

import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import java.util.List;
import java.util.Objects;

public class ModelSpecStorage implements IModelSpec, INBTSerializable<CompoundTag> {
    ItemStack itemStack;

    public ModelSpecStorage(@Nonnull ItemStack itemStackIn){
        this.itemStack = itemStackIn;
    }

    @Nonnull
    @Override
    public ItemStack getItemStack() {
        return this.itemStack;
    }

    @Override
    public CompoundTag setRenderTag(CompoundTag renderDataIn, String tagName) {
        CompoundTag itemTag = TagUtils.getMuseModularItemTag(itemStack);
        if (tagName != null) {
            if (Objects.equals(tagName, ModuleProperties.RENDER)) {
                itemTag.remove(ModuleProperties.RENDER);
                if (!renderDataIn.isEmpty()) {
                    itemTag.put(ModuleProperties.RENDER, renderDataIn);
                } else {
                    itemTag.put(ModuleProperties.RENDER, new CompoundTag());
                    setColorArray(new int[]{-1});
                }
            } else {
                CompoundTag renderTag = itemTag.contains(ModuleProperties.RENDER)
                        ? itemTag.getCompound(ModuleProperties.RENDER)
                        : new CompoundTag();
                if (renderDataIn.isEmpty()) {
                    renderTag.remove(tagName);
                    renderTag.remove(tagName.replace(".", ""));
                } else {
                    renderTag.put(tagName, renderDataIn);
                }
                itemTag.put(ModuleProperties.RENDER, renderTag);
            }
        }
        return getRenderTag();
    }

    @Override
    @Nullable
    public CompoundTag getRenderTag() {
        CompoundTag itemTag = TagUtils.getMuseModularItemTagReadOnly(itemStack);
        return itemTag != null && itemTag.contains(ModuleProperties.RENDER)
                ? itemTag.getCompound(ModuleProperties.RENDER)
                : null;
    }

    @Override
    public CompoundTag getDefaultRenderTag() {
        return new CompoundTag();
    }

    /**
     * When dealing with possibly multiple specs and color lists, new list needs to be created, since there is only one list per item.
     */
    @Override
    public List<Integer> addNewColorstoList(List<Integer> colors, List<Integer> colorsToAdd) {
        for (Integer i : colorsToAdd) {
            if (!colors.contains(i))
                colors.add(i);
        }
        return colors;
    }

    @Override
    public int[] getColorArray() {
        CompoundTag renderTag = getRenderTag();
        return renderTag != null ? renderTag.getIntArray(ModuleProperties.COLORS) : new int[0];
    }

    /**
     * new array means setting a new array index for the same getValue
     */
    @Override
    public int getNewColorIndex(List<Integer> colors, List<Integer> oldColors, Integer index) {
        return colors.indexOf(oldColors.get(index != null ? index : 0));
    }

    @Override
    public CompoundTag setColorArray(int[] colors) {
        CompoundTag itemTag = TagUtils.getMuseModularItemTag(itemStack);
        CompoundTag renderTag = itemTag.contains(ModuleProperties.RENDER)
                ? itemTag.getCompound(ModuleProperties.RENDER)
                : new CompoundTag();
        renderTag.putIntArray(ModuleProperties.COLORS, colors);
        itemTag.put(ModuleProperties.RENDER, renderTag);
        return renderTag;
    }

    // INBTSerializable<CompoundTag> ----------------------------------------------------------------------------------
    @Override
    public CompoundTag serializeNBT() {
        return getRenderTag();
    }

    @Override
    public void deserializeNBT(CompoundTag nbt) {
        setRenderTag(nbt, ModuleProperties.RENDER);
    }
}