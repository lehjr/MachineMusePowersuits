package lehjr.powersuits.client.overlay;

import com.mojang.blaze3d.platform.Window;
import lehjr.powersuits.client.config.MPSClientConfig;
import lehjr.powersuits.client.control.KeymappingKeyHandler;
import lehjr.powersuits.client.control.MPSKeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.neoforged.neoforge.client.gui.GuiLayer;

import java.util.ArrayList;
import java.util.List;

public class MPSOverlay {
    static List<KBDisplay> kbDisplayList = new ArrayList<>();

    public static final GuiLayer MPS_KEYBIND_OVERLAY = (gfx, deltaTracker) -> {
        Minecraft mc = Minecraft.getInstance();
        LocalPlayer player = mc.player;
        if (player == null) {
            return;
        }

        Window screen = mc.getWindow();
        float scaledWidth = screen.getGuiScaledWidth();
        float scaledHeight = screen.getGuiScaledHeight();
        MPSMeterOverlay.render(player, gfx, deltaTracker, scaledWidth, scaledHeight);

        double top = MPSClientConfig.hud_keybind_y;
        if (MPSClientConfig.hud_display_keybindings_hud) {
            for (KBDisplay kbDisplay : kbDisplayList) {
                kbDisplay.refreshKBList();

                if (!kbDisplay.keybindsToRender.isEmpty()) {
                    kbDisplay.setLeft(MPSClientConfig.hud_keybind_x);
                    kbDisplay.setTop(top);
                    kbDisplay.setBottom(top + 16);
                    kbDisplay.extractRenderState(gfx, 0, 0, 0);
                    top += 16;
                }
            }
        }

        top += 4;
        MPSHUD.render(player, gfx, (float) top, (float) MPSClientConfig.hud_keybind_x);
    };

    /**
     * This is now only called when the list needs to be initialized or changes.
     */
    public static void makeKBDisplayList() {
        kbDisplayList.clear();
        for (MPSKeyMapping kb : KeymappingKeyHandler.getMPSKeyMappings()) {
            if (!kb.isUnbound() && kb.showOnHud) {
                boolean added = false;
                for (KBDisplay kbd : kbDisplayList) {
                    if (kbd.finalId.equals(kb.getKey()) && kbd.keyModifier == kb.getKeyModifier()) {
                        kbd.addKeyBind(kb);
                        added = true;
                        break;
                    }
                }
                if (!added) {
                    kbDisplayList.add(new KBDisplay(kb, MPSClientConfig.hud_keybind_x, MPSClientConfig.hud_keybind_y + 16, MPSClientConfig.hud_keybind_x + 16));
                }
            }
        }
    }
}
