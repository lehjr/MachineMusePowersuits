package lehjr.numina.common.container.slot;

import lehjr.numina.common.constants.NuminaSlotBackgrounds;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.EquipmentSlot;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;
import net.neoforged.neoforge.transfer.ResourceHandler;
import net.neoforged.neoforge.transfer.item.ItemResource;

import javax.annotation.Nullable;

public class EquipmentIconSlotItemHandler extends IconSlotItemHandler {
    final EquipmentSlot equipmentSlot;
    public EquipmentIconSlotItemHandler(ResourceHandler<ItemResource> itemHandler, int parent, int index, int xPosition, int yPosition, EquipmentSlot equipmentSlot) {
        super(itemHandler, parent, index, xPosition, yPosition);
        this.equipmentSlot = equipmentSlot;
    }

    @OnlyIn(Dist.CLIENT)
    @Override
    @Nullable
    public Identifier getNoItemIcon() {
        return NuminaSlotBackgrounds.getSlotSprite(equipmentSlot);
    }
}
