package lehjr.numina.common.container.slot;

import com.mojang.datafixers.util.Pair;
import lehjr.numina.common.base.Numina;
import lehjr.numina.common.base.NuminaLogger;
import lehjr.numina.common.constants.NuminaSlotBackgrounds;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.items.IItemHandler;

public class EquipmentIconSlotItemHandler extends HideableSlotItemHandler {
    final EquipmentSlot equipmentSlot;
    public EquipmentIconSlotItemHandler(IItemHandler itemHandler, int parent, int index, int xPosition, int yPosition, EquipmentSlot equipmentSlot) {
        super(itemHandler, parent, index, xPosition, yPosition);
        this.equipmentSlot = equipmentSlot;
    }

    @OnlyIn(Dist.CLIENT)
    @Override
    public Pair<ResourceLocation, ResourceLocation> getNoItemIcon() {
        NuminaLogger.logDebug("Creating equipment icon slot item handler : " + NuminaSlotBackgrounds.getSlotBackground(equipmentSlot));


        return NuminaSlotBackgrounds.getSlotBackground(equipmentSlot);
    }
}
