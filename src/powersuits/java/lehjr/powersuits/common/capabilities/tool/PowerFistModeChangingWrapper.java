package lehjr.powersuits.common.capabilities.tool;

import lehjr.numina.common.capabilities.inventory.modechanging.ModeChangingModularItem;
import lehjr.numina.common.capabilities.inventory.modularitem.RangedRecord;
import lehjr.numina.common.capabilities.module.powermodule.ModuleCategory;
import net.minecraft.util.Mth;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.transfer.access.ItemAccess;
import org.jspecify.annotations.NonNull;

import javax.annotation.Nonnull;
import java.util.HashMap;
import java.util.Map;

public class PowerFistModeChangingWrapper extends ModeChangingModularItem {
    public PowerFistModeChangingWrapper(@NonNull ItemAccess access, int tier, int size) {
        super(access, tier, (int)Mth.absMax(size, 4));
        Map<ModuleCategory, RangedRecord> rangedWrapperMap = new HashMap<>();
        if (size > 0) {
            rangedWrapperMap.put(ModuleCategory.ENERGY_STORAGE, new RangedRecord( 0, 1));
            if (size > 1) {
                rangedWrapperMap.put(ModuleCategory.PICKAXE, new RangedRecord( 1, 2));
            }
            if (size > 2) {
                rangedWrapperMap.put(ModuleCategory.SHOVEL, new RangedRecord( 2, 3));
            }
            if (size > 3) {
                rangedWrapperMap.put(ModuleCategory.AXE, new RangedRecord( 3, 4));
            }
            if (size > 4) {
                rangedWrapperMap.put(ModuleCategory.HOE, new RangedRecord( 4, 5));
            }
            if (size > 5) {
                rangedWrapperMap.put(ModuleCategory.NONE, new RangedRecord( 5, this.size()));
            }
        }
        this.setRangedWrapperMap(rangedWrapperMap);
    }

    @Override
    public boolean isTool() {
        return true;
    }
}
