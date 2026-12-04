package lehjr.numina.client.overlay;

import lehjr.numina.common.capabilities.inventory.modechanging.IModeChangingItem;
import lehjr.numina.common.capabilities.module.externalitems.IOtherModItemsAsModules;
import lehjr.numina.common.registration.NuminaCapabilities;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.client.gui.GuiLayer;

public class ModeChangingIconOverlay {
    public static final GuiLayer MODE_CHANGING_ICON_OVERLAY = (gfx, partialTick) -> {
        Minecraft mc = Minecraft.getInstance();
        LocalPlayer player = mc.player;
        if (player != null) {
            Level level = player.level();
            for (int i = 0; i < Inventory.getSelectionSize(); i++) {
                ItemStack itemStack = player.getInventory().getItem(i);
                if (!itemStack.isEmpty()) {
                    IModeChangingItem modeChangingItemCap = NuminaCapabilities.getModeChangingModularItemOrStored(itemStack, level);
                    if (modeChangingItemCap != null) {
                        modeChangingItemCap.drawModeChangeIcon(player, i, gfx, gfx.guiWidth(), gfx.guiHeight());
                    } else {
                        IOtherModItemsAsModules foreignModuleCap = itemStack.getCapability(NuminaCapabilities.Module.EXTERNAL_MOD_ITEMS_AS_MODULES);
                        if (foreignModuleCap != null) {
                            IModeChangingItem storedMCIC = foreignModuleCap.getStoredModeChangingModuleCapInStorage(NuminaCapabilities.getProvider(level));
                            if (storedMCIC != null) {
                                storedMCIC.drawModeChangingModularItemIcon(player, i, gfx, gfx.guiWidth(), gfx.guiHeight());
                            }
                        }
                    }
                }
            }
        }
    };
}
