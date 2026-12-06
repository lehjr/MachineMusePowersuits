package lehjr.powersuits.common.network.packets.clientbound;

import lehjr.powersuits.common.constants.MPSConstants;
import lehjr.powersuits.common.network.packets.clienthandlers.ToggleableModuleListClientHandler;
import net.minecraft.core.NonNullList;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.loading.FMLEnvironment;
import net.neoforged.neoforge.network.handling.IPayloadContext;

public record ToggleableModuleListClientBound(NonNullList<Identifier> moduleNames) implements CustomPacketPayload {
    public static final CustomPacketPayload.Type<ToggleableModuleListClientBound> ID =
        new CustomPacketPayload.Type<>(Identifier.fromNamespaceAndPath(MPSConstants.MOD_ID, "toggleable_module_list_to_client"));

    public static final StreamCodec<RegistryFriendlyByteBuf, ToggleableModuleListClientBound> STREAM_CODEC =
        StreamCodec.composite(
            Identifier.STREAM_CODEC.apply(ByteBufCodecs.collection(NonNullList::createWithCapacity)),
            ToggleableModuleListClientBound::moduleNames,
            ToggleableModuleListClientBound::new
        );

    @Override
    public CustomPacketPayload.Type<? extends CustomPacketPayload> type() {
        return ID;
    }

    public static void handle(ToggleableModuleListClientBound data, IPayloadContext ctx) {
        ctx.enqueueWork(() -> {
            if (FMLEnvironment.getDist() == Dist.CLIENT) {
                ToggleableModuleListClientHandler.handlePacket(data, ctx);
            }
        });
    }
}
