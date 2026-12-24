package lehjr.powersuits.common.network.packets.clienthandlers;

import lehjr.numina.common.capabilities.module.powermodule.IPowerModule;
import lehjr.numina.common.registration.NuminaCapabilities;
import lehjr.powersuits.client.control.KeyMappingReaderWriter;
import lehjr.powersuits.client.control.KeymappingKeyHandler;
import lehjr.powersuits.client.overlay.MPSOverlay;
import lehjr.powersuits.common.network.packets.clientbound.ToggleableModuleListClientBound;
import net.minecraft.client.Minecraft;
import net.minecraft.core.NonNullList;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.neoforged.neoforge.network.handling.IPayloadContext;

public class ToggleableModuleListClientHandler {
    public static void handlePacket(ToggleableModuleListClientBound data, IPayloadContext ctx) {
        ctx.enqueueWork(() -> {
            NonNullList<ResourceLocation> moduleNames = data.moduleNames();

            Player player = Minecraft.getInstance().player;
            if (player == null) {
                return;
            }

            for (ResourceLocation location : moduleNames) {
                Item item = BuiltInRegistries.ITEM.get(location);
                if (item != Items.AIR) {
                    IPowerModule pm = new ItemStack(item).getCapability(NuminaCapabilities.Module.POWER_MODULE);
                    String group = (pm != null && !pm.getModuleGroup().isEmpty()) ? pm.getModuleGroup() : location.toString();
                    KeymappingKeyHandler.registerKeybinding(location, group, false);
                } else {
                    KeymappingKeyHandler.registerKeybinding(location, location.toString(), false);
                }
            }
            KeyMappingReaderWriter.INSTANCE.writeOutKeybindSetings();
            MPSOverlay.makeKBDisplayList();
        });
    }
}
