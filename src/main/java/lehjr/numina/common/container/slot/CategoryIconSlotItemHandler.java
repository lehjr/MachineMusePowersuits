package lehjr.numina.common.container.slot;

import com.mojang.datafixers.util.Pair;
import lehjr.numina.common.base.NuminaLogger;
import lehjr.numina.common.capabilities.module.powermodule.ModuleCategory;
import lehjr.numina.common.constants.NuminaSlotBackgrounds;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.items.IItemHandler;
import org.jetbrains.annotations.Nullable;

public class CategoryIconSlotItemHandler extends HideableSlotItemHandler {
final ModuleCategory category;
    public CategoryIconSlotItemHandler(IItemHandler itemHandler, int parent, int index, int xPosition, int yPosition, ModuleCategory category) {
        super(itemHandler, parent, index, xPosition, yPosition);
        this.category = category;
    }

    @Override
    public @Nullable Pair<ResourceLocation, ResourceLocation> getNoItemIcon() {
                NuminaLogger.logDebug("Creating category icon slot item handler : " + NuminaSlotBackgrounds.getIconLocationPairForCategory(category));


        return NuminaSlotBackgrounds.getIconLocationPairForCategory(category);
    }
}
