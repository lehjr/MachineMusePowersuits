package lehjr.numina.common.network.serverbound;

import lehjr.numina.common.capabilities.inventory.modularitem.IModularItem;
import lehjr.numina.common.constants.NuminaConstants;
import lehjr.numina.common.registration.NuminaCapabilities;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.network.handling.IPayloadContext;

import javax.annotation.Nonnull;

public record ToggleRequestPacketServerBound(Identifier registryName, boolean toggleval) implements CustomPacketPayload {
    public static final Type<ToggleRequestPacketServerBound> ID = new Type<>(Identifier.fromNamespaceAndPath(NuminaConstants.MOD_ID, "toggle_request_to_server"));

    @Override
    @Nonnull
    public Type<? extends CustomPacketPayload> type() {
        return ID;
    }

    public static final StreamCodec<FriendlyByteBuf, ToggleRequestPacketServerBound> STREAM_CODEC =
            StreamCodec.ofMember(ToggleRequestPacketServerBound::write, ToggleRequestPacketServerBound::new);

    public void write(FriendlyByteBuf packetBuffer) {
        packetBuffer.writeIdentifier(registryName);
        packetBuffer.writeBoolean(toggleval);
    }

    public ToggleRequestPacketServerBound(FriendlyByteBuf packetBuffer) {
            this(packetBuffer.readIdentifier(), packetBuffer.readBoolean()
        );
    }

    public static void handle(ToggleRequestPacketServerBound message, IPayloadContext ctx) {
        ctx.enqueueWork(() -> {
            Player player = ctx.player();
            boolean updated = false;

            // 1. Equipped slots (Armor, Mainhand, Offhand)
            for (EquipmentSlot slot : EquipmentSlot.values()) {
                ItemStack stack = player.getItemBySlot(slot);
                IModularItem modularItem = NuminaCapabilities.getModularItemOrModeChangingCapability(stack);
                if (modularItem != null && modularItem.toggleModule(message.registryName, message.toggleval)) {
                    player.setItemSlot(slot, modularItem.getModularItemStack());
                    updated = true;
                }
            }

            // 2. Main inventory slots (0..35, skipping currently held mainhand already handled above)
            int selectedSlot = player.getInventory().getSelectedSlot();
            for (int i = 0; i < player.getInventory().getContainerSize(); i++) {
                if (i == selectedSlot) continue;
                ItemStack stack = player.getInventory().getItem(i);
                IModularItem modularItem = NuminaCapabilities.getModularItemOrModeChangingCapability(stack);
                if (modularItem != null && modularItem.toggleModule(message.registryName, message.toggleval)) {
                    player.getInventory().setItem(i, modularItem.getModularItemStack());
                    updated = true;
                }
            }

            if (updated) {
                player.getInventory().setChanged();
                player.inventoryMenu.broadcastChanges();
            }
        });
    }
}
