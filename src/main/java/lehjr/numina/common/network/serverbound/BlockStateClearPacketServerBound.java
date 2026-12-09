package lehjr.numina.common.network.serverbound;

import lehjr.numina.common.base.NuminaLogger;
import lehjr.numina.common.capabilities.inventory.modechanging.IModeChangingItem;
import lehjr.numina.common.constants.NuminaConstants;
import lehjr.numina.common.registration.NuminaCapabilities;
import lehjr.numina.common.utils.ItemUtils;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.neoforge.network.handling.IPayloadContext;

import javax.annotation.Nonnull;

/**
 * Clears the state for which a certain module would be searching for
 */
public class BlockStateClearPacketServerBound implements CustomPacketPayload {
    public BlockStateClearPacketServerBound() {
    }

    public static final Type<BlockStateClearPacketServerBound> ID = new Type<>(
        Identifier.fromNamespaceAndPath(NuminaConstants.MOD_ID, "block_state_clear_to_sever"));

    @Override
    @Nonnull
    public Type<? extends CustomPacketPayload> type() {
        return ID;
    }

    public static final StreamCodec<FriendlyByteBuf, BlockStateClearPacketServerBound> STREAM_CODEC = StreamCodec.ofMember(
        BlockStateClearPacketServerBound::write, BlockStateClearPacketServerBound::new);

    public BlockStateClearPacketServerBound(FriendlyByteBuf packetBuffer) {
        this();
    }

    public void write(FriendlyByteBuf packetBuffer) {
    }

    public static void handle(BlockStateClearPacketServerBound ignored, IPayloadContext ctx) {
        ctx.enqueueWork(() -> {
            Player player = ctx.player();
            if (player instanceof ServerPlayer) {
                try {
                    IModeChangingItem mci = NuminaCapabilities.getModeChangingModularItem(player.getMainHandItem());
                    if (mci != null && mci.setModuleBlockState(ItemUtils.getRegistryName(mci.getActiveModule()), Blocks.AIR.defaultBlockState())) {
                        player.setItemSlot(EquipmentSlot.MAINHAND, mci.getModularItemStack());
                        player.getInventory().setChanged();
                        player.inventoryMenu.broadcastChanges();
                    }
                } catch (Exception e) {
                    NuminaLogger.logException("failed to clear blockstate: ", e);
                }
            }
        }).exceptionally(e -> {
            // Handle exception
            ctx.disconnect(Component.translatable(NuminaConstants.MOD_ID + ".networking.failed", e.getMessage()));
            return null;
        });
    }
}
