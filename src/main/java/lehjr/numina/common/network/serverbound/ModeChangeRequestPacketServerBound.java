package lehjr.numina.common.network.serverbound;

import lehjr.numina.common.constants.NuminaConstants;
import lehjr.numina.common.utils.ItemUtils;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Player;
import net.neoforged.neoforge.network.handling.IPayloadContext;

import javax.annotation.Nonnull;

public record ModeChangeRequestPacketServerBound(int mode) implements CustomPacketPayload {
    public static final Type<ModeChangeRequestPacketServerBound> ID = new Type<>(Identifier.fromNamespaceAndPath(NuminaConstants.MOD_ID, "mode_change_request_to_server"));

    @Override
    @Nonnull
    public Type<? extends CustomPacketPayload> type() {
        return ID;
    }

    public static final StreamCodec<FriendlyByteBuf, ModeChangeRequestPacketServerBound> STREAM_CODEC =
            StreamCodec.ofMember(ModeChangeRequestPacketServerBound::write, ModeChangeRequestPacketServerBound::new);

    public void write(FriendlyByteBuf packetBuffer) {
        packetBuffer.writeInt(mode);
    }

    public ModeChangeRequestPacketServerBound(FriendlyByteBuf packetBuffer) {
        this(packetBuffer.readInt());
    }

    public static void handle(ModeChangeRequestPacketServerBound data, @Nonnull IPayloadContext ctx) {
        ctx.enqueueWork(() -> {
                Player player = ctx.player();
                ItemUtils.setModeAndSwapIfNeeded(player, data.mode);
            })
            .exceptionally(e -> {
                ctx.disconnect(Component.translatable(NuminaConstants.MOD_ID + ".networking.failed", e.getMessage()));
                return null;
            });
    }
}

