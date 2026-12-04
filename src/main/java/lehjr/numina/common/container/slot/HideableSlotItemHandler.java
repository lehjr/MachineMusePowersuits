package lehjr.numina.common.container.slot;

import lehjr.numina.client.gui.geometry.MusePoint2D;
import net.minecraft.world.inventory.Slot;
import net.neoforged.neoforge.transfer.IndexModifier;
import net.neoforged.neoforge.transfer.ResourceHandler;
import net.neoforged.neoforge.transfer.item.ItemResource;
import net.neoforged.neoforge.transfer.item.ResourceHandlerSlot;
import net.neoforged.neoforge.transfer.transaction.Transaction;

public class HideableSlotItemHandler extends ResourceHandlerSlot implements IHideableSlot {
    boolean isEnabled = false;
    protected int parentSlot = -1;
    protected int index;

    public HideableSlotItemHandler(ResourceHandler<ItemResource> itemHandler, int parent, int index, int xPosition, int yPosition) {
        this(itemHandler, parent, index, xPosition, yPosition, false);
    }

    public HideableSlotItemHandler(ResourceHandler<ItemResource> itemHandler, int parent, int index, int xPosition, int yPosition, boolean isEnabled) {
        super(itemHandler, defaultModifier(itemHandler), index, xPosition, yPosition);
        this.parentSlot = parent;
        this.isEnabled = isEnabled;
        this.index = index;
    }

    public static IndexModifier<ItemResource> defaultModifier(ResourceHandler<ItemResource> handler) {
        return (slot, resource, amount) -> {
            try (Transaction tx = Transaction.openRoot()) {
                ItemResource current = handler.getResource(slot);
                int currentAmt = handler.getAmountAsInt(slot);
                if (!current.isEmpty() && currentAmt != 0) {
                    handler.extract(slot, current, currentAmt, tx);
                }
                if (!resource.isEmpty() && amount != 0) {
                    handler.insert(slot, resource, amount, tx);
                }
                tx.commit();
            }
        };
    }

    public int getIndex() {
        return index;
    }

    public int getParentSlot() {
        return parentSlot;
    }

    @Override
    public void enable() {
        this.isEnabled = true;
    }

    @Override
    public void disable() {
        this.isEnabled = false;
    }

    @Override
    public void setPosition(MusePoint2D position) {
        this.x = (int) position.x();
        this.y = (int) position.y();
    }

    @Override
    public boolean isSameInventory(Slot other) {
        return other instanceof ResourceHandlerSlot otherSlot && otherSlot.getResourceHandler() == getResourceHandler();
    }
}
