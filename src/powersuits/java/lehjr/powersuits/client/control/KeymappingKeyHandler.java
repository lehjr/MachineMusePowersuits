package lehjr.powersuits.client.control;

import com.mojang.blaze3d.platform.InputConstants;
import lehjr.numina.common.capabilities.inventory.modechanging.IModeChangingItem;
import lehjr.numina.common.capabilities.module.externalitems.IOtherModItemsAsModules;
import lehjr.numina.common.capabilities.module.powermodule.IPowerModule;
import lehjr.numina.common.capabilities.player.keystates.IPlayerKeyStates;
import lehjr.numina.common.network.NuminaPackets;
import lehjr.numina.common.network.serverbound.PlayerUpdatePacketServerBound;
import lehjr.numina.common.registration.NuminaCapabilities;
import lehjr.numina.common.utils.ItemUtils;
import lehjr.numina.common.utils.MathUtils;
import lehjr.powersuits.client.gui.module.select.GuiModeSelector;
import lehjr.powersuits.common.constants.MPSConstants;
import lehjr.powersuits.common.registration.MPSCapabilities;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.Options;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.settings.KeyModifier;
import org.jspecify.annotations.Nullable;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class KeymappingKeyHandler {
    public static final KeyMapping.Category MPS_CATEGORY = new KeyMapping.Category(
        Identifier.fromNamespaceAndPath(MPSConstants.MOD_ID, "general")
    );

    public static final KeyMapping goDownKey = new KeyMapping("keybinding.powersuits.goDownKey", InputConstants.KEY_Z, MPS_CATEGORY);
    public static final KeyMapping cycleToolBackward = new KeyMapping("keybinding.powersuits.cycleToolBackward", InputConstants.UNKNOWN.getValue(), MPS_CATEGORY);
    public static final KeyMapping cycleToolForward = new KeyMapping("keybinding.powersuits.cycleToolForward", InputConstants.UNKNOWN.getValue(), MPS_CATEGORY);
    public static final KeyMapping openKeybindGUI = new KeyMapping("keybinding.powersuits.openKeybindGui", InputConstants.UNKNOWN.getValue(), MPS_CATEGORY);
    public static final KeyMapping openCosmeticGUI = new KeyMapping("keybinding.powersuits.openCosmeticGUI", InputConstants.UNKNOWN.getValue(), MPS_CATEGORY);
    public static final KeyMapping openModuleTweakGUI = new KeyMapping("keybinding.powersuits.openModuleTweakGUI", InputConstants.UNKNOWN.getValue(), MPS_CATEGORY);
    public static final KeyMapping openInstallSalvageGUI = new KeyMapping("keybinding.powersuits.openInstallSalvageGUI", InputConstants.UNKNOWN.getValue(), MPS_CATEGORY);

    public static final KeyMapping[] keybindArray = new KeyMapping[]{
        goDownKey,
        cycleToolBackward,
        cycleToolForward,
        openKeybindGUI,
        openCosmeticGUI,
        openModuleTweakGUI,
        openInstallSalvageGUI
    };

    public static final Map<String, MPSKeyMapping> keyMappings = new HashMap<>();

    public static boolean isKeyPressed(int key) {
        return InputConstants.isKeyDown(key);
    }

    void updatePlayerValues(LocalPlayer clientPlayer, Minecraft mc) {
        IPlayerKeyStates keyStates = clientPlayer.getCapability(NuminaCapabilities.PLAYER_KEYSTATES);
        if (keyStates == null) {
            return;
        }

        boolean forwardKeyState = mc.options.keyUp.isDown();
        boolean reverseKeyState = mc.options.keyDown.isDown();
        boolean strafeLeftKeyState = mc.options.keyLeft.isDown();
        boolean strafeRightKeyState = mc.options.keyRight.isDown();
        boolean downKeyState = goDownKey.isDown();
        boolean jumpKeyState = mc.options.keyJump.isDown();

        boolean markForSync =
            keyStates.getForwardKeyState() != forwardKeyState ||
                keyStates.getReverseKeyState() != reverseKeyState ||
                keyStates.getLeftStrafeKeyState() != strafeLeftKeyState ||
                keyStates.getRightStrafeKeyState() != strafeRightKeyState ||
                keyStates.getDownKeyState() != downKeyState ||
                keyStates.getJumpKeyState() != jumpKeyState;

        if (markForSync) {
            keyStates.setForwardKeyState(forwardKeyState);
            keyStates.setReverseKeyState(reverseKeyState);
            keyStates.setLeftStrafeKeyState(strafeLeftKeyState);
            keyStates.setRightStrafeKeyState(strafeRightKeyState);
            keyStates.setDownKeyState(downKeyState);
            keyStates.setJumpKeyState(jumpKeyState);

            byte byteOut = MathUtils.boolArrayToByte(new boolean[]{
                forwardKeyState,
                reverseKeyState,
                strafeLeftKeyState,
                strafeRightKeyState,
                downKeyState,
                jumpKeyState,
                false,
                false
            });
            NuminaPackets.sendToServer(new PlayerUpdatePacketServerBound(byteOut));
        }
    }

    @SubscribeEvent
    public void onClientTick(ClientTickEvent.Post event) {
        Minecraft mc = Minecraft.getInstance();
        LocalPlayer player = mc.player;
        if (player == null || !mc.isWindowActive() || mc.gui.screen() != null) {
            return;
        }

        updatePlayerValues(player, mc);

        for (MPSKeyMapping keyMapping : getMPSKeyMappings()) {
            while (keyMapping.consumeClick()) {
                keyMapping.toggleModules();
            }
        }

        IModeChangingItem mci = getModeChangingItem(player);
        if (mci != null) {
            Inventory inventory = player.getInventory();
            KeyMapping[] hotbarKeys = mc.options.keyHotbarSlots;

            if (hotbarKeys[inventory.getSelectedSlot()].isDown() && !(mc.gui.screen() instanceof GuiModeSelector)) {
                mc.gui.setScreen(new GuiModeSelector(player, Component.literal("modeChanging")));
            }

            while (cycleToolBackward.consumeClick()) {
                mci.cycleMode(player, 1);
            }

            while (cycleToolForward.consumeClick()) {
                mci.cycleMode(player, -1);
            }
        }
    }

    public static void checkCapabilitiesForMoreModules() {
        for (ItemLike item : MPSCapabilities.toggleableModules) {
            registerKeybinding(item);
        }
    }

    @SuppressWarnings("ConstantValue")
    public static List<MPSKeyMapping> getMPSKeyMappings() {
//        Options options = Minecraft.getInstance().options;
//        if (options == null || options.keyMappings == null) {
//            return new ArrayList<>(keyMappings.values());
//        }
//        return Arrays.stream(options.keyMappings)
//            .filter(MPSKeyMapping.class::isInstance)
//            .map(MPSKeyMapping.class::cast)
//            .collect(Collectors.toList());
        return new ArrayList<>(keyMappings.values());
    }

    public static void registerKeybinding(ItemLike itemLike) {
        if (itemLike instanceof Item item && item != Items.AIR) {
            Identifier regName = ItemUtils.getRegistryName(item);
            IPowerModule pm = NuminaCapabilities.getPowerModuleCapability(new ItemStack(item));
            String group = (pm != null && !pm.getModuleGroup().isEmpty()) ? pm.getModuleGroup() : regName.toString();
            registerKeybinding(regName, group, false);
        }
    }

    public static void registerKeybinding(Identifier registryName, String moduleGroup, boolean showOnHud) {
        if (registryName == null || registryName.equals(ItemUtils.getRegistryName(Items.AIR))) {
            return;
        }
        String cleanGroup = (moduleGroup == null || moduleGroup.isEmpty()) ? registryName.toString() : moduleGroup;
        String keybindingName = "keybinding." + cleanGroup.replace(':', '.');
        registerKeyBinding(registryName, cleanGroup, keybindingName, InputConstants.UNKNOWN, KeyModifier.NONE, MPS_CATEGORY, showOnHud, false);
    }

    public static void registerKeyBinding(
        Identifier registryName,
        String moduleGroup,
        String keybindingName,
        InputConstants.Key key,
        KeyModifier modifier,
        KeyMapping.Category category,
        boolean showOnHud,
        boolean overwrite
    ) {
        if (registryName == null || registryName.equals(ItemUtils.getRegistryName(Items.AIR))) {
            return;
        }
        String cleanGroup = (moduleGroup == null || moduleGroup.isEmpty()) ? registryName.toString() : moduleGroup;
        MPSKeyMapping existing = keyMappings.get(keybindingName);
        if (existing == null) {
            MPSKeyMapping newMapping = new MPSKeyMapping(registryName, cleanGroup, keybindingName, key.getValue(), category, showOnHud);
            newMapping.setKeyModifierAndCodeInternal(modifier, key);
            keyMappings.put(keybindingName, newMapping);
        } else if (overwrite) {
            existing.showOnHud = showOnHud;
            existing.setKeyModifierAndCodeInternal(modifier, key);
        }
    }

    @Nullable
    static IModeChangingItem getModeChangingItem(Player player) {
        ItemStack stack = player.getMainHandItem();
        IModeChangingItem modeChangingItem = NuminaCapabilities.getModeChangingModularItem(stack);
        if (modeChangingItem != null) {
            return modeChangingItem;
        }

        IOtherModItemsAsModules foreignModuleCap = stack.getCapability(NuminaCapabilities.Module.EXTERNAL_MOD_ITEMS_AS_MODULES);
        if (foreignModuleCap != null) {
            return foreignModuleCap.getStoredModeChangingModuleCapInStorage(NuminaCapabilities.getProvider(player.level()));
        }
        return null;
    }
}
