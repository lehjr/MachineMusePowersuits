package lehjr.numina.common.container.slot;

import lehjr.numina.common.constants.NuminaSlotBackgrounds;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.EquipmentSlot;
import net.neoforged.neoforge.transfer.ResourceHandler;
import net.neoforged.neoforge.transfer.item.ItemResource;

import org.jspecify.annotations.Nullable;

public class EquipmentIconSlotItemHandler extends IconSlotItemHandler {
    final EquipmentSlot equipmentSlot;
    public EquipmentIconSlotItemHandler(ResourceHandler<ItemResource> itemHandler, int parent, int index, int xPosition, int yPosition, EquipmentSlot equipmentSlot) {
        super(itemHandler, parent, index, xPosition, yPosition);
        this.equipmentSlot = equipmentSlot;
    }

    @Override
    @Nullable
    public Identifier getNoItemIcon() {
        return NuminaSlotBackgrounds.getSlotSprite(equipmentSlot);
    }
}
