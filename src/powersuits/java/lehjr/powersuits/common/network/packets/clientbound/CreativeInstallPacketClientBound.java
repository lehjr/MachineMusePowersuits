package lehjr.powersuits.common.network.packets.clientbound;

import lehjr.powersuits.common.constants.MPSConstants;
import lehjr.powersuits.common.network.packets.clienthandlers.CreativeInstallPacketClientHandler;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.EquipmentSlot;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.loading.FMLEnvironment;
import net.neoforged.neoforge.network.handling.IPayloadContext;

public record CreativeInstallPacketClientBound (EquipmentSlot slotType, Identifier regName) implements CustomPacketPayload {
    public static final Type<CreativeInstallPacketClientBound> ID = new Type<>(Identifier.fromNamespaceAndPath(MPSConstants.MOD_ID, "creative_install_to_client"));

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return ID;
    }

    public static final StreamCodec<RegistryFriendlyByteBuf,  CreativeInstallPacketClientBound> STREAM_CODEC =
            StreamCodec.ofMember( CreativeInstallPacketClientBound::write,  CreativeInstallPacketClientBound::new);

    public CreativeInstallPacketClientBound(RegistryFriendlyByteBuf packetBuffer) {
        this(packetBuffer.readEnum(EquipmentSlot.class), packetBuffer.readIdentifier());
    }

    public void write(RegistryFriendlyByteBuf packetBuffer) {
        packetBuffer.writeEnum(slotType);
        packetBuffer.writeIdentifier(regName);
    }

    public static void handle(CreativeInstallPacketClientBound data, IPayloadContext ctx) {
        ctx.enqueueWork(() -> {
            if (FMLEnvironment.dist == Dist.CLIENT) {
                CreativeInstallPacketClientHandler.handlePacket(data, ctx);
            }
        });
    }
}
