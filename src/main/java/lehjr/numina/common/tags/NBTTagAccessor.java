package lehjr.numina.common.tags;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.Tag;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class NBTTagAccessor {

    public static List<CompoundTag> getValues(CompoundTag nbt) {
        List<CompoundTag> list = new ArrayList<>(nbt.size());
        for (Map.Entry<String, Tag> entry : nbt.entrySet()) {
            if (entry.getValue() instanceof CompoundTag compound) {
                list.add(compound);
            }
        }
        return list;
    }
}
