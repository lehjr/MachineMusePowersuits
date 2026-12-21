package lehjr.numina.common.container.slot;

import lehjr.numina.common.base.NuminaLogger;
import lehjr.numina.common.capabilities.module.powermodule.ModuleCategory;
import lehjr.numina.common.constants.NuminaSlotBackgrounds;
import net.minecraft.resources.Identifier;
import net.neoforged.neoforge.transfer.ResourceHandler;
import net.neoforged.neoforge.transfer.item.ItemResource;

import javax.annotation.Nullable;

public class CategoryIconSlotItemHandler extends IconSlotItemHandler {
    final ModuleCategory category;

    public CategoryIconSlotItemHandler(ResourceHandler<ItemResource> itemHandler, int parent, int index, int xPosition, int yPosition, ModuleCategory category) {
        super(itemHandler, parent, index, xPosition, yPosition);
        this.category = category;
    }

    @Override
    @Nullable
    public Identifier getNoItemIcon() {
        return NuminaSlotBackgrounds.getIconSpriteForCategory(category);
    }
}
