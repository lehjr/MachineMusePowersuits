package lehjr.numina.common.network.serverbound;

import lehjr.numina.common.capabilities.render.modelspec.IModelSpec;
import lehjr.numina.common.constants.NuminaConstants;
import lehjr.numina.common.registration.NuminaCapabilities;
import lehjr.numina.common.utils.ItemUtils;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.network.handling.IPayloadContext;

import javax.annotation.Nonnull;

public record ColorInfoPacketServerBound(EquipmentSlot slotType, int[] tagData) implements CustomPacketPayload {
    public static final Type<ColorInfoPacketServerBound> ID = new Type<>(Identifier.fromNamespaceAndPath(NuminaConstants.MOD_ID, "color_info_to_server"));

    @Override
    @Nonnull
    public Type<? extends CustomPacketPayload> type() {
        return ID;
    }

    public static final StreamCodec<FriendlyByteBuf, ColorInfoPacketServerBound> STREAM_CODEC =
            StreamCodec.ofMember(ColorInfoPacketServerBound::write, ColorInfoPacketServerBound::new);

    public ColorInfoPacketServerBound(FriendlyByteBuf packetBuffer) {
        this(packetBuffer.readEnum(EquipmentSlot.class), packetBuffer.readVarIntArray());
    }

    public void write(FriendlyByteBuf packetBuffer) {
        packetBuffer.writeEnum(slotType);
        packetBuffer.writeVarIntArray(tagData);
    }

    public static void handle(ColorInfoPacketServerBound data, IPayloadContext ctx) {
        ctx.enqueueWork(() -> {
            Player player = ctx.player();
            ItemStack itemStack = ItemUtils.getItemFromEntitySlot(player, data.slotType);
            IModelSpec spec = NuminaCapabilities.getRenderCapability(itemStack);
            if (spec != null) {
                ItemStack newStack = spec.setColorArray(data.tagData);
                player.setItemSlot(data.slotType, newStack);
                player.getInventory().setChanged();
                player.inventoryMenu.broadcastChanges();
            }
        });
    }

}
