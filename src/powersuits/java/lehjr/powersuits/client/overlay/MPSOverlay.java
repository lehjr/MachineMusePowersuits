package lehjr.powersuits.client.overlay;

import lehjr.powersuits.client.config.MPSClientConfig;
import lehjr.powersuits.client.control.KeymappingKeyHandler;
import lehjr.powersuits.client.control.MPSKeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraftforge.client.gui.overlay.IGuiOverlay;

import java.util.ArrayList;
import java.util.List;

public class MPSOverlay {
    static List<KBDisplay> kbDisplayList = new ArrayList<>();

    public static final IGuiOverlay MPS_KEYBIND_OVERLAY = (gui, gfx, partialTick, screenWidth, screenHeight) -> {
        Minecraft mc = gui.getMinecraft();
        LocalPlayer player = mc.player;
        if (player == null || mc.options.hideGui) {
            return;
        }

        MPSMeterOverlay.render(player, gfx, partialTick, screenWidth, screenHeight);

        double top = MPSClientConfig.hud_keybind_y;
        if (MPSClientConfig.hud_display_keybindings_hud) {
            for (KBDisplay kbDisplay : kbDisplayList) {
                kbDisplay.refreshKBList();

                if (!kbDisplay.keybindsToRender.isEmpty()) {
                    kbDisplay.setLeft(MPSClientConfig.hud_keybind_x);
                    kbDisplay.setTop(top);
                    kbDisplay.setBottom(top + 16);
                    kbDisplay.render(gfx, 0, 0, partialTick);
                    top += 16;
                }
            }
        }

        top += 4;
        MPSHUD.render(player, gfx, (float) top, (float) MPSClientConfig.hud_keybind_x);
    };

    /**
     * Only called when the list needs to be initialized or changes.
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
