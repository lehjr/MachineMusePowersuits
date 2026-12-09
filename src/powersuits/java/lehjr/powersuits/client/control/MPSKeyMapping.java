package lehjr.powersuits.client.control;

import com.mojang.blaze3d.platform.InputConstants;
import lehjr.numina.common.capabilities.inventory.modularitem.IModularItem;
import lehjr.numina.common.network.NuminaPackets;
import lehjr.numina.common.network.serverbound.ToggleRequestPacketServerBound;
import lehjr.numina.common.registration.NuminaCapabilities;
import lehjr.powersuits.client.overlay.MPSOverlay;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.client.settings.KeyModifier;

public class MPSKeyMapping extends KeyMapping {
    public final Identifier registryName;
    public boolean showOnHud = true;
    public boolean toggleVal = false;

    public MPSKeyMapping(Identifier registryName, String name, int key, KeyMapping.Category category, boolean showOnHud) {
        super(name, key, category);
        this.registryName = registryName;
        this.showOnHud = showOnHud;
        initToggleVal();
    }

    @Override
    public void setKeyModifierAndCode(KeyModifier keyModifier, InputConstants.Key key) {
        super.setKeyModifierAndCode(keyModifier, key);
        KeyMapping.resetMapping();
        if (Minecraft.getInstance().gui != null && Minecraft.getInstance().gui.screen() != null) {
            KeyMappingReaderWriter.INSTANCE.writeOutKeybindSetings();
            if (Minecraft.getInstance().options != null) {
                Minecraft.getInstance().options.save();
            }
        }
        MPSOverlay.makeKBDisplayList();
    }

    @Override
    public void setKey(InputConstants.Key key) {
        super.setKey(key);
        KeyMapping.resetMapping();
        if (Minecraft.getInstance().gui != null && Minecraft.getInstance().gui.screen() != null) {
            KeyMappingReaderWriter.INSTANCE.writeOutKeybindSetings();
            if (Minecraft.getInstance().options != null) {
                Minecraft.getInstance().options.save();
            }
        }
        MPSOverlay.makeKBDisplayList();
    }

    public void setKeyModifierAndCodeInternal(KeyModifier keyModifier, InputConstants.Key key) {
        super.setKeyModifierAndCode(keyModifier, key);
        KeyMapping.resetMapping();
        if (Minecraft.getInstance().options != null) {
            Minecraft.getInstance().options.save();
        }
    }

    public void setKeyInternal(InputConstants.Key key) {
        setKeyModifierAndCodeInternal(KeyModifier.NONE, key);
    }

    public void initToggleVal() {
        Player player = Minecraft.getInstance().player;
        if (player == null) {
            return;
        }

        toggleVal = false;

        for (EquipmentSlot slot : EquipmentSlot.values()) {
            IModularItem cap = NuminaCapabilities.getModularItemOrModeChangingCapability(player.getItemBySlot(slot));
            if (cap != null && cap.isModuleOnline(registryName)) {
                toggleVal = true;
                return;
            }
        }

        for (int i = 0; i < player.getInventory().getContainerSize(); i++) {
            IModularItem cap = NuminaCapabilities.getModularItemOrModeChangingCapability(player.getInventory().getItem(i));
            if (cap != null && cap.isModuleOnline(registryName)) {
                toggleVal = true;
                return;
            }
        }
    }

    public void syncModules(boolean online) {
        LocalPlayer player = Minecraft.getInstance().player;
        if (player == null) {
            return;
        }

        toggleVal = online;
        NuminaPackets.sendToServer(new ToggleRequestPacketServerBound(registryName, toggleVal));

        for (EquipmentSlot slot : EquipmentSlot.values()) {
            ItemStack stack = player.getItemBySlot(slot);
            IModularItem modularItem = NuminaCapabilities.getModularItemOrModeChangingCapability(stack);
            if (modularItem != null && modularItem.toggleModule(registryName, toggleVal)) {
                player.setItemSlot(slot, modularItem.getModularItemStack());
            }
        }

        int selectedSlot = player.getInventory().getSelectedSlot();
        for (int i = 0; i < player.getInventory().getContainerSize(); i++) {
            if (i == selectedSlot) continue;
            ItemStack stack = player.getInventory().getItem(i);
            IModularItem modularItem = NuminaCapabilities.getModularItemOrModeChangingCapability(stack);
            if (modularItem != null && modularItem.toggleModule(registryName, toggleVal)) {
                player.getInventory().setItem(i, modularItem.getModularItemStack());
            }
        }

        initToggleVal();
    }

    public void toggleModules() {
        syncModules(!toggleVal);
    }
}
