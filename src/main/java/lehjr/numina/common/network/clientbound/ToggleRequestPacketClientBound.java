//package lehjr.numina.common.network.clientbound;
//
//import lehjr.numina.client.network.ToggleRequestPacketClientHandler;
//import lehjr.numina.common.constants.NuminaConstants;
//import net.minecraft.network.FriendlyByteBuf;
//import net.minecraft.network.codec.StreamCodec;
//import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
//import net.minecraft.resources.Identifier;
//import net.neoforged.api.distmarker.Dist;
//import net.neoforged.fml.loading.FMLEnvironment;
//import net.neoforged.neoforge.network.handling.IPayloadContext;
//
//import javax.annotation.Nonnull;
//
//public record ToggleRequestPacketClientBound(Identifier registryName, boolean toggleval) implements CustomPacketPayload {
//    public static final Type<ToggleRequestPacketClientBound> ID = new Type<>(Identifier.fromNamespaceAndPath(NuminaConstants.MOD_ID, "toggle_request_client"));
//
//    @Override
//    @Nonnull
//    public Type<? extends CustomPacketPayload> type() {
//        return ID;
//    }
//
//    public static final StreamCodec<FriendlyByteBuf, ToggleRequestPacketClientBound> STREAM_CODEC =
//            StreamCodec.ofMember(ToggleRequestPacketClientBound::write, ToggleRequestPacketClientBound::new);
//
//    public ToggleRequestPacketClientBound(FriendlyByteBuf packetBuffer) {
//        this(packetBuffer.readIdentifier(), packetBuffer.readBoolean());
//    }
//
//    public void write(FriendlyByteBuf packetBuffer) {
//        packetBuffer.writeIdentifier(registryName);
//        packetBuffer.writeBoolean(toggleval);
//    }
//
//    public static void handle(ToggleRequestPacketClientBound data, IPayloadContext ctx) {
//        ctx.enqueueWork(() -> {
//            if (FMLEnvironment.dist == Dist.CLIENT) {
//                ToggleRequestPacketClientHandler.handlePacket(data.registryName, data.toggleval);
//            }
//        });
//    }
//}
