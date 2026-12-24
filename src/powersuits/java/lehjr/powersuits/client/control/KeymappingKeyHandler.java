package lehjr.powersuits.client.control;

import com.mojang.blaze3d.platform.InputConstants;
import lehjr.numina.common.capabilities.inventory.modechanging.IModeChangingItem;
import lehjr.numina.common.capabilities.module.externalitems.IOtherModItemsAsModules;
import lehjr.numina.common.capabilities.module.powermodule.IPowerModule;
import lehjr.numina.common.capabilities.module.toggleable.IToggleableModule;
import lehjr.numina.common.network.NuminaPackets;
import lehjr.numina.common.network.packets.serverbound.PlayerUpdatePacketServerBound;
import lehjr.numina.common.registration.NuminaCapabilities;
import lehjr.numina.common.utils.ItemUtils;
import lehjr.numina.common.utils.MathUtils;
import lehjr.powersuits.client.gui.module.select.GuiModeSelector;
import lehjr.powersuits.common.constants.MPSConstants;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.client.settings.KeyModifier;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.registries.ForgeRegistries;
import org.lwjgl.glfw.GLFW;

import javax.annotation.Nullable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@OnlyIn(Dist.CLIENT)
public class KeymappingKeyHandler {
    public static final String MPS_CATEGORY = MPSConstants.MPS_ITEM_GROUP;

    public static final KeyMapping goDownKey = new KeyMapping("keybinding.powersuits.goDownKey", GLFW.GLFW_KEY_Z, MPS_CATEGORY);
    public static final KeyMapping cycleToolBackward = new KeyMapping("keybinding.powersuits.cycleToolBackward", GLFW.GLFW_KEY_UNKNOWN, MPS_CATEGORY);
    public static final KeyMapping cycleToolForward = new KeyMapping("keybinding.powersuits.cycleToolForward", GLFW.GLFW_KEY_UNKNOWN, MPS_CATEGORY);
    public static final KeyMapping openKeybindGUI = new KeyMapping("keybinding.powersuits.openKeybindGui", GLFW.GLFW_KEY_UNKNOWN, MPS_CATEGORY);
    public static final KeyMapping openCosmeticGUI = new KeyMapping("keybinding.powersuits.openCosmeticGUI", GLFW.GLFW_KEY_UNKNOWN, MPS_CATEGORY);
    public static final KeyMapping openModuleTweakGUI = new KeyMapping("keybinding.powersuits.openModuleTweakGUI", GLFW.GLFW_KEY_UNKNOWN, MPS_CATEGORY);
    public static final KeyMapping openInstallSalvageGUI = new KeyMapping("keybinding.powersuits.openInstallSalvageGUI", GLFW.GLFW_KEY_UNKNOWN, MPS_CATEGORY);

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
        return GLFW.glfwGetKey(Minecraft.getInstance().getWindow().getWindow(), key) == GLFW.GLFW_PRESS;
    }

    void updatePlayerValues(LocalPlayer clientPlayer, Minecraft mc) {
        clientPlayer.getCapability(NuminaCapabilities.PLAYER_KEYSTATES).ifPresent(playerCap -> {
            boolean forwardKeyState = mc.options.keyUp.isDown();
            boolean reverseKeyState = mc.options.keyDown.isDown();
            boolean strafeLeftKeyState = mc.options.keyLeft.isDown();
            boolean strafeRightKeyState = mc.options.keyRight.isDown();
            boolean downKeyState = goDownKey.isDown();
            boolean jumpKeyState = mc.options.keyJump.isDown();

            boolean markForSync =
                    playerCap.getForwardKeyState() != forwardKeyState ||
                            playerCap.getReverseKeyState() != reverseKeyState ||
                            playerCap.getLeftStrafeKeyState() != strafeLeftKeyState ||
                            playerCap.getRightStrafeKeyState() != strafeRightKeyState ||
                            playerCap.getDownKeyState() != downKeyState ||
                            playerCap.getJumpKeyState() != jumpKeyState;

            if (markForSync) {
                playerCap.setForwardKeyState(forwardKeyState);
                playerCap.setReverseKeyState(reverseKeyState);
                playerCap.setLeftStrafeKeyState(strafeLeftKeyState);
                playerCap.setRightStrafeKeyState(strafeRightKeyState);
                playerCap.setDownKeyState(downKeyState);
                playerCap.setJumpKeyState(jumpKeyState);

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
        });
    }

    @SubscribeEvent
    public void onClientTick(TickEvent.ClientTickEvent event) {
        if (event.phase != TickEvent.Phase.END) {
            return;
        }
        Minecraft mc = Minecraft.getInstance();
        LocalPlayer player = mc.player;
        if (player == null || !mc.isWindowActive() || mc.screen != null) {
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

            if (hotbarKeys[inventory.selected].isDown() && !(mc.screen instanceof GuiModeSelector)) {
                mc.setScreen(new GuiModeSelector(player, Component.literal("modeChanging")));
            }

            while (cycleToolBackward.consumeClick()) {
                mci.cycleMode(player, 1);
            }

            while (cycleToolForward.consumeClick()) {
                mci.cycleMode(player, -1);
            }
        }
    }

    public static void loadKeyBindings() {
        for (Item item : ForgeRegistries.ITEMS.getValues()) {
            ItemStack module = new ItemStack(item);
            if (module.isEmpty()) {
                continue;
            }
            IPowerModule pm = module.getCapability(NuminaCapabilities.Module.POWER_MODULE).resolve().orElse(null);
            if (pm instanceof IToggleableModule) {
                registerKeybinding(item);
            } else if (item == Items.CLOCK || item == Items.COMPASS || item == Items.RECOVERY_COMPASS
                    || ItemUtils.getRegistryName(item).equals(ResourceLocation.fromNamespaceAndPath("ae2", "meteorite_compass"))) {
                registerKeybinding(item);
            }
        }
    }

    public static List<MPSKeyMapping> getMPSKeyMappings() {
        return new ArrayList<>(keyMappings.values());
    }

    public static void registerKeybinding(ItemLike itemLike) {
        if (itemLike instanceof Item item && item != Items.AIR) {
            ResourceLocation regName = ItemUtils.getRegistryName(item);
            IPowerModule pm = new ItemStack(item).getCapability(NuminaCapabilities.Module.POWER_MODULE).resolve().orElse(null);
            String group = (pm != null && !pm.getModuleGroup().isEmpty()) ? pm.getModuleGroup() : regName.toString();
            registerKeybinding(regName, group, false);
        }
    }

    public static void registerKeybinding(ResourceLocation registryName, String moduleGroup, boolean showOnHud) {
        if (registryName == null || registryName.equals(ItemUtils.getRegistryName(Items.AIR))) {
            return;
        }
        String cleanGroup = (moduleGroup == null || moduleGroup.isEmpty()) ? registryName.toString() : moduleGroup;
        String keybindingName = "keybinding." + cleanGroup.replace(':', '.');
        registerKeyBinding(registryName, cleanGroup, keybindingName, InputConstants.UNKNOWN, KeyModifier.NONE, MPS_CATEGORY, showOnHud, false);
    }

    public static void registerKeyBinding(
            ResourceLocation registryName,
            String moduleGroup,
            String keybindingName,
            InputConstants.Key key,
            KeyModifier modifier,
            String category,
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
            newMapping.setKeyModifierAndCode(modifier, key);
            keyMappings.put(keybindingName, newMapping);
        } else if (overwrite) {
            existing.showOnHud = showOnHud;
            existing.setKeyModifierAndCode(modifier, key);
        }
    }

    @Nullable
    static IModeChangingItem getModeChangingItem(Player player) {
        ItemStack stack = player.getMainHandItem();
        IModeChangingItem modeChangingItem = NuminaCapabilities.getModeChangingModularItem(stack);
        if (modeChangingItem != null) {
            return modeChangingItem;
        }
        IOtherModItemsAsModules foreignModuleCap = stack.getCapability(NuminaCapabilities.Module.EXTERNAL_MOD_ITEMS_AS_MODULES).resolve().orElse(null);
        if (foreignModuleCap != null) {
            return foreignModuleCap.getStoredModeChangingModuleCapInStorage();
        }
        return null;
    }
}