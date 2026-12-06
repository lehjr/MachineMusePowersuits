package lehjr.powersuits.client.control;

import com.mojang.blaze3d.platform.InputConstants;
import lehjr.numina.common.capabilities.inventory.modechanging.IModeChangingItem;
import lehjr.numina.common.capabilities.module.externalitems.IOtherModItemsAsModules;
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
import net.neoforged.neoforge.client.event.InputEvent;
import org.jspecify.annotations.Nullable;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class KeymappingKeyHandler {
    Minecraft minecraft;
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
    public static final KeyMapping[] keybindArray = new KeyMapping[]{goDownKey, cycleToolBackward, cycleToolForward, openKeybindGUI, openCosmeticGUI, openModuleTweakGUI, openInstallSalvageGUI};

    public static boolean isKeyPressed(int key) {
        return InputConstants.isKeyDown(key);
    }

    public KeymappingKeyHandler() {
        minecraft = Minecraft.getInstance();
    }

    void updatePlayerValues(LocalPlayer clientPlayer) {
        IPlayerKeyStates keyStates = clientPlayer.getCapability(NuminaCapabilities.PLAYER_KEYSTATES);
        if (keyStates != null) {
            minecraft = Minecraft.getInstance();
            boolean markForSync = false;

            boolean forwardKeyState = minecraft.options.keyUp.isDown();
            boolean reverseKeyState = minecraft.options.keyDown.isDown();
            boolean strafeLeftKeyState = minecraft.options.keyLeft.isDown();
            boolean strafeRightKeyState = minecraft.options.keyRight.isDown();
            boolean downKeyState = goDownKey.isDown();
            boolean jumpKeyState = minecraft.options.keyJump.isDown();

            if (keyStates.getForwardKeyState() != forwardKeyState) {
                keyStates.setForwardKeyState(forwardKeyState);
                markForSync = true;
            }

            if (keyStates.getReverseKeyState() != reverseKeyState) {
                keyStates.setReverseKeyState(reverseKeyState);
                markForSync = true;
            }

            if (keyStates.getLeftStrafeKeyState() != strafeLeftKeyState) {
                keyStates.setLeftStrafeKeyState(strafeLeftKeyState);
                markForSync = true;
            }

            if (keyStates.getRightStrafeKeyState() != strafeRightKeyState) {
                keyStates.setRightStrafeKeyState(strafeRightKeyState);
                markForSync = true;
            }

            if (keyStates.getDownKeyState() != downKeyState) {
                keyStates.setDownKeyState(downKeyState);
                markForSync = true;
            }

            if (keyStates.getJumpKeyState() != jumpKeyState) {
                keyStates.setJumpKeyState(jumpKeyState);
                markForSync = true;
            }

            boolean[] boolArray = new boolean[]{
                forwardKeyState,
                reverseKeyState,
                strafeLeftKeyState,
                strafeRightKeyState,
                downKeyState,
                jumpKeyState,
                false,
                false
            };
            byte byteOut = MathUtils.boolArrayToByte(boolArray);

            if (markForSync) {
                NuminaPackets.sendToServer(new PlayerUpdatePacketServerBound(byteOut));
            }
        }
    }

    @SubscribeEvent
    public void onKeyInput(InputEvent.Key e) {
        LocalPlayer player = minecraft.player;
        if (player == null) {
            return;
        }
        minecraft = Minecraft.getInstance();

        if (minecraft.isWindowActive()) {
            updatePlayerValues(player);

            for (MPSKeyMapping keyMapping : getMPSKeyMappings()) {
                if (keyMapping.isDown()) {
                    keyMapping.toggleModules();
                }
            }

            KeyMapping[] hotbarKeys = minecraft.options.keyHotbarSlots;
            IModeChangingItem mci = getModeChangingItem(player);
            if (mci != null) {
                Inventory inventory = player.getInventory();

                // Mode changing GUI
                if (hotbarKeys[inventory.getSelectedSlot()].isDown()) {
                    if (!(minecraft.gui.screen() instanceof GuiModeSelector)) {
                        minecraft.execute(() -> minecraft.gui.setScreen(new GuiModeSelector(player, Component.literal("modeChanging"))));
                    }
                }

                /* cycleToolBackward/cycleToolForward */
                if (cycleToolBackward.isDown()) {
                    assert minecraft.gameMode != null;
                    minecraft.gameMode.tick();
                    mci.cycleMode(player, 1);
                }

                if (cycleToolForward.isDown()) {
                    assert minecraft.gameMode != null;
                    minecraft.gameMode.tick();
                    mci.cycleMode(player, -1);
                }
            }
        }
    }

    public static void checkCapabitiesForMoreModules() {
        for (ItemLike item : MPSCapabilities.toggleableModules) {
            registerKeybinding(item);
        }
    }

    @SuppressWarnings("ConstantValue")
    public static List<MPSKeyMapping> getMPSKeyMappings() {
        Options options = Minecraft.getInstance().options;
        if (options == null || options.keyMappings == null) {
            return new ArrayList<>(keyMappings.values());
        }
        return Arrays.stream(options.keyMappings)
            .filter(MPSKeyMapping.class::isInstance)
            .map(MPSKeyMapping.class::cast)
            .collect(Collectors.toList());
    }

    public static Map<String, MPSKeyMapping> keyMappings = new HashMap<>();

    public static void registerKeybinding(ItemLike itemLike) {
        if (itemLike instanceof Item item && item != Items.AIR) {
            registerKeybinding(ItemUtils.getRegistryName(item), false);
        }
    }

    public static void registerKeybinding(Identifier registryName, boolean showOnHud) {
        String keybindingName = "keybinding." + registryName.getNamespace() + "." + registryName.getPath();
        registerKeyBinding(registryName, keybindingName, InputConstants.UNKNOWN.getValue(), MPS_CATEGORY, showOnHud, false);
    }

    public static void registerKeyBinding(Identifier registryName, String keybindingName, int keyIn, KeyMapping.Category category, boolean showOnHud, boolean overwrite) {
        if (overwrite || !keyMappings.containsKey(keybindingName)) {
            keyMappings.put(keybindingName, new MPSKeyMapping(registryName, keybindingName, keyIn, category, showOnHud));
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
            IModeChangingItem storedMCIC = foreignModuleCap.getStoredModeChangingModuleCapInStorage(NuminaCapabilities.getProvider(player.level()));
            if (storedMCIC != null) {
                return storedMCIC;
            }
        }
        return null;
    }
}
