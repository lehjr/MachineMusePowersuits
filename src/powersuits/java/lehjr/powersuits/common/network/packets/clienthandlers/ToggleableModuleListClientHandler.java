package lehjr.powersuits.common.network.packets.clienthandlers;

import lehjr.powersuits.client.control.KeyMappingReaderWriter;
import lehjr.powersuits.client.control.KeymappingKeyHandler;
import lehjr.powersuits.client.overlay.MPSOverlay;
import lehjr.powersuits.common.network.packets.clientbound.ToggleableModuleListClientBound;
import net.minecraft.client.Minecraft;
import net.minecraft.core.Holder;
import net.minecraft.core.NonNullList;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.neoforged.neoforge.network.handling.IPayloadContext;

public class ToggleableModuleListClientHandler {
    public static void handlePacket(ToggleableModuleListClientBound data, IPayloadContext ctx) {
        ctx.enqueueWork(() -> {
            NonNullList<Identifier> moduleNames = data.moduleNames();

            Player player = Minecraft.getInstance().player;
            if (player == null) {
                return;
            }

            for (Identifier location : moduleNames) {
                Item item = BuiltInRegistries.ITEM.get(location)
                    .map(Holder::value)
                    .orElse(Items.AIR);
                if (item != Items.AIR) {
                    KeymappingKeyHandler.registerKeybinding(item);
                }
            }
            KeyMappingReaderWriter.INSTANCE.writeOutKeybindSetings();
            MPSOverlay.makeKBDisplayList();
        });
    }
}
