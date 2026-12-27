package lehjr.powersuits.client.control;

import com.mojang.blaze3d.platform.InputConstants;
import lehjr.numina.common.capabilities.inventory.modechanging.IModeChangingItem;
import lehjr.numina.common.capabilities.module.externalitems.IOtherModItemsAsModules;
import lehjr.numina.common.capabilities.player.keystates.IPlayerKeyStates;
import lehjr.numina.common.network.NuminaPackets;
import lehjr.numina.common.network.serverbound.PlayerUpdatePacketServerBound;
import lehjr.numina.common.registration.NuminaCapabilities;
import lehjr.numina.common.utils.MathUtils;
import lehjr.powersuits.client.gui.module.select.GuiModeSelector;
import lehjr.powersuits.common.constants.MPSConstants;
import lehjr.powersuits.common.constants.MPSRegistryNames;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModList;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import org.jspecify.annotations.Nullable;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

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

    public static final Map<String, MPSKeyMapping> keyMappings = new LinkedHashMap<>();

    static {
        // Armor / Energy Shield
        registerStatic(MPSRegistryNames.ENERGY_SHIELD_MODULE, MPSConstants.MOD_ID + ":armor", false);

        // Environmental & Special
        registerStatic(MPSRegistryNames.AUTO_FEEDER_MODULE, MPSRegistryNames.AUTO_FEEDER_MODULE.toString(), false);
        registerStatic(MPSRegistryNames.COOLANT_TANK_MODULE_1, MPSConstants.MOD_ID + ":coolant_tank", false);
        registerStatic(MPSRegistryNames.ACTIVE_CAMOUFLAGE_MODULE, MPSRegistryNames.ACTIVE_CAMOUFLAGE_MODULE.toString(), false);
        registerStatic(MPSRegistryNames.MAGNET_MODULE, MPSRegistryNames.MAGNET_MODULE.toString(), false);
        registerStatic(MPSRegistryNames.MOB_REPULSOR_MODULE, MPSRegistryNames.MOB_REPULSOR_MODULE.toString(), false);
        registerStatic(MPSRegistryNames.WATER_ELECTROLYZER_MODULE, MPSRegistryNames.WATER_ELECTROLYZER_MODULE.toString(), false);

        // Energy Generation
        registerStatic(MPSRegistryNames.COAL_GENERATOR_MODULE, MPSRegistryNames.COAL_GENERATOR_MODULE.toString(), false);
        registerStatic(MPSRegistryNames.KINETIC_GENERATOR_MODULE, MPSRegistryNames.KINETIC_GENERATOR_MODULE.toString(), false);
        registerStatic(MPSRegistryNames.SOLAR_GENERATOR_MODULE_1, MPSConstants.MOD_ID + ":solar_generator", false);
        registerStatic(MPSRegistryNames.THERMAL_GENERATOR_MODULE_1, MPSConstants.MOD_ID + ":thermal_generator", false);

        // Movement
        registerStatic(MPSRegistryNames.CLIMB_ASSIST_MODULE, MPSRegistryNames.CLIMB_ASSIST_MODULE.toString(), false);
        registerStatic(MPSRegistryNames.FLIGHT_CONTROL_MODULE, MPSRegistryNames.FLIGHT_CONTROL_MODULE.toString(), false);
        registerStatic(MPSRegistryNames.GLIDER_MODULE, MPSRegistryNames.GLIDER_MODULE.toString(), false);
        registerStatic(MPSRegistryNames.JETBOOTS_MODULE, MPSRegistryNames.JETBOOTS_MODULE.toString(), false);
        registerStatic(MPSRegistryNames.JETPACK_MODULE, MPSRegistryNames.JETPACK_MODULE.toString(), false);
        registerStatic(MPSRegistryNames.JUMP_ASSIST_MODULE, MPSRegistryNames.JUMP_ASSIST_MODULE.toString(), false);
        registerStatic(MPSRegistryNames.PARACHUTE_MODULE, MPSRegistryNames.PARACHUTE_MODULE.toString(), false);
        registerStatic(MPSRegistryNames.SHOCK_ABSORBER_MODULE, MPSRegistryNames.SHOCK_ABSORBER_MODULE.toString(), false);
        registerStatic(MPSRegistryNames.SPRINT_ASSIST_MODULE, MPSRegistryNames.SPRINT_ASSIST_MODULE.toString(), false);
        registerStatic(MPSRegistryNames.CLIMB_ASSIST_MODULE, MPSRegistryNames.CLIMB_ASSIST_MODULE.toString(), false);

        // Vision & Cosmetic
        registerStatic(MPSRegistryNames.NIGHT_VISION_MODULE, MPSRegistryNames.NIGHT_VISION_MODULE.toString(), false);
        registerStatic(MPSRegistryNames.TRANSPARENT_ARMOR_MODULE, MPSRegistryNames.TRANSPARENT_ARMOR_MODULE.toString(), false);

        // Tools (grouped by tier)
        registerStatic(MPSRegistryNames.STONE_AXE_MODULE, MPSConstants.MOD_ID + ":axe", false);
        registerStatic(MPSRegistryNames.STONE_PICKAXE_MODULE, MPSConstants.MOD_ID + ":pickaxe", false);
        registerStatic(MPSRegistryNames.STONE_SHOVEL_MODULE, MPSConstants.MOD_ID + ":shovel", false);
        registerStatic(MPSRegistryNames.ROTOTILLER_MODULE_1, MPSConstants.MOD_ID + ":rototiller", false);
        registerStatic(MPSRegistryNames.SHEARS_MODULE, MPSRegistryNames.SHEARS_MODULE.toString(), false);

        // Mining Enhancements
        registerStatic(MPSRegistryNames.AQUA_AFFINITY_MODULE, MPSRegistryNames.AQUA_AFFINITY_MODULE.toString(), false);
        registerStatic(MPSRegistryNames.FORTUNE_MODULE, MPSRegistryNames.FORTUNE_MODULE.toString(), false);
        registerStatic(MPSRegistryNames.SELECTIVE_MINER_MODULE, MPSRegistryNames.SELECTIVE_MINER_MODULE.toString(), false);
        registerStatic(MPSRegistryNames.SILK_TOUCH_MODULE, MPSRegistryNames.SILK_TOUCH_MODULE.toString(), false);
        registerStatic(MPSRegistryNames.TUNNEL_BORE_MODULE, MPSRegistryNames.TUNNEL_BORE_MODULE.toString(), false);
        registerStatic(MPSRegistryNames.VEIN_MINER_MODULE, MPSRegistryNames.VEIN_MINER_MODULE.toString(), false);

        // External Clock / Compass Items
        registerStatic(Identifier.withDefaultNamespace("clock"), "minecraft:clock", false);
        registerStatic(Identifier.withDefaultNamespace("compass"), "minecraft:compass", false);
        registerStatic(Identifier.withDefaultNamespace("recovery_compass"), "minecraft:recovery_compass", false);
        if (ModList.get().isLoaded("ae2")) {
            registerStatic(Identifier.fromNamespaceAndPath("ae2", "meteorite_compass"), "ae2:meteorite_compass", false);
        }
    }

    private static void registerStatic(Identifier registryName, String moduleGroup, boolean defaultShowOnHud) {
        String keybindingName = "keybinding." + moduleGroup.replace(':', '.');
        MPSKeyMapping mapping = new MPSKeyMapping(
            registryName,
            moduleGroup,
            keybindingName,
            InputConstants.UNKNOWN.getValue(),
            MPS_CATEGORY,
            defaultShowOnHud
        );
        keyMappings.put(keybindingName, mapping);
    }

    public static List<MPSKeyMapping> getMPSKeyMappings() {
        return new ArrayList<>(keyMappings.values());
    }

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
