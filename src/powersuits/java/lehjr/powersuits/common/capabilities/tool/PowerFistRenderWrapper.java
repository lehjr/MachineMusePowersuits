package lehjr.powersuits.common.capabilities.tool;

import lehjr.numina.common.capabilities.render.modelspec.IHandHeldEntitySpecNBT;
import lehjr.numina.common.capabilities.render.modelspec.ModelSpecStorage;
import lehjr.numina.common.capabilities.render.modelspec.NuminaModelSpecRegistry;
import lehjr.numina.common.capabilities.render.modelspec.PartSpecBase;
import lehjr.numina.common.capabilities.render.modelspec.SpecBase;
import lehjr.numina.common.capabilities.render.modelspec.SpecType;
import lehjr.numina.common.constants.NuminaConstants;
import lehjr.powersuits.common.item.electric.tool.PowerFist;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.world.item.ItemStack;

import javax.annotation.Nonnull;
import java.util.ArrayList;
import java.util.List;

public class PowerFistRenderWrapper extends ModelSpecStorage implements IHandHeldEntitySpecNBT {
    public PowerFistRenderWrapper(@Nonnull ItemStack itemStackIn) {
        super(itemStackIn);
    }

    @Override
    public CompoundTag getDefaultRenderTag() {
        if (getItemStack().isEmpty()) {
            return new CompoundTag();
        }

        List<CompoundTag> prefArray = new ArrayList<>();
        ListTag specList = new ListTag();
        List<Integer> colors = new ArrayList<>();

        for (SpecBase spec : NuminaModelSpecRegistry.getInstance().getSpecs()) {
            // Only generate NBT data from Specs marked as "default"
            if (spec.isDefault()) {
                if (getItemStack().getItem() instanceof PowerFist && (spec.getSpecType().equals(SpecType.HANDHELD_OBJ_MODEL) || spec.getSpecType().equals(SpecType.HANDHELD_JAVA_MODEL))) {
                    colors = addNewColorstoList(colors, spec.getColors()); // merge new color int arrays in

                    for (PartSpecBase partSpec : spec.getPartSpecs()) {
                        prefArray.add(partSpec.multiSet(new CompoundTag(),
                            getNewColorIndex(colors, spec.getColors(), partSpec.getDefaultColorIndex()),
                            partSpec.getGlow()));
                    }
                }
            }
        }

        CompoundTag nbt = new CompoundTag();
        for (CompoundTag elem : prefArray) {
            nbt.put(elem.getStringOr(NuminaConstants.MODEL, "") + "." + elem.getStringOr(NuminaConstants.PART, ""), elem);
        }

        if (!specList.isEmpty()) {
            nbt.put(NuminaConstants.SPECLIST, specList);
        }

        nbt.putIntArray(NuminaConstants.COLORS, colors.stream().mapToInt(Integer::intValue).toArray());
        return nbt;
    }
}
