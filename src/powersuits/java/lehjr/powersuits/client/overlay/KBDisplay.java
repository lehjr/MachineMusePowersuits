package lehjr.powersuits.client.overlay;

import com.mojang.blaze3d.platform.InputConstants;
import lehjr.numina.client.gui.geometry.DrawableRect;
import lehjr.numina.common.capabilities.inventory.modechanging.IModeChangingItem;
import lehjr.numina.common.capabilities.inventory.modularitem.IModularItem;
import lehjr.numina.common.capabilities.module.powermodule.IPowerModule;
import lehjr.numina.common.math.Color;
import lehjr.numina.common.registration.NuminaCapabilities;
import lehjr.numina.client.render.helper.OfflineModuleRenderer;
import lehjr.powersuits.client.control.MPSKeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

import java.util.*;

public class KBDisplay extends DrawableRect {
    List<MPSKeyMapping> boundKeybinds = new ArrayList<>();
    Map<MPSKeyMapping, Boolean> keybindsToRender = new HashMap<>();

    final InputConstants.Key finalId;
    public KBDisplay(MPSKeyMapping kb, double left, double top, double right) {
        super(left, top, right, top + 16, true, Color.DARK_GREEN.withAlpha(0.2F), Color.GREEN.withAlpha(0.2F));
        this.finalId = kb.getKey();
        addKeyBind(kb);
    }

    public Component getLabel() {
        return finalId.getDisplayName();
    }

    public void addKeyBind(MPSKeyMapping kb) {
        if (!boundKeybinds.contains(kb)){
            boundKeybinds.add(kb);
        }
    }

    void refreshKBList() {
        // clear the map first...
        keybindsToRender.clear();

        List<MPSKeyMapping> syncKBList = new ArrayList<>();

        // ...then filter and repopulate it
        for (MPSKeyMapping  kb : boundKeybinds) {
            if(kb.showOnHud) {
                boolean installed = false;
                boolean active = false;
                // just using the icon
                Item module = BuiltInRegistries.ITEM.get(kb.registryName);
                for (EquipmentSlot slot : EquipmentSlot.values()) {
                    IModularItem iModularItem = NuminaCapabilities.getModularItemOrModeChangingCapability(getPlayer().getItemBySlot(slot));
                    if(iModularItem != null) {
                        int index = iModularItem.findInstalledModule(module);
                        if (index != -1) {
                            installed = true;
                            if (iModularItem instanceof IModeChangingItem mci) {
                                if(index >= 0 && index < mci.getSlots()) {
                                    // check if selected module is the module and if it's online and allowed
                                    if(index == mci.getActiveMode()) {
                                        active = mci.hasActiveModule(index, module);
                                    } else {
                                        // see if the module in question is a block breaking module that doesn't need to be selected to work
                                        IPowerModule pm = mci.getModuleCapability(mci.getStackInSlot(index));
                                        if(pm != null && pm.isAllowed() && pm.isModuleOnline()) {
                                            for (String group : List.of("shovel", "axe", "pickaxe", "hoe", "shears")) {
                                                if(pm.isGroup(group)) {
                                                    active = true;
                                                    break;
                                                }
                                            }
                                        }
                                    }
                                }
                            } else if (slot.isArmor() && iModularItem.isModuleOnline(index)) {
                                active = true;
                            }
                        }
                    }

//                    // stop at the first active instance // keep going anyway so we can sync
//                    if(active) {
//                        break;
//                    }
                }
                if (installed) {
                    if(keybindsToRender.containsKey(kb) && keybindsToRender.get(kb) != active) {
                        syncKBList.add(kb);
                    } else {
                        keybindsToRender.put(kb, active);
                    }
                }
            }
        }

        if(!syncKBList.isEmpty()) {
            for(MPSKeyMapping kb : syncKBList) {
                kb.syncModules(true);
            }
        }
    }

    LocalPlayer getPlayer() {
        return Minecraft.getInstance().player;
    }

    @Override
    public void render(GuiGraphics gfx, int mouseX, int mouseY, float partialTick) {
        if (keybindsToRender.isEmpty()) {
            return;
        }
        Font font = Minecraft.getInstance().font;
        int stringWidth = font.width(getLabel());
        setWidth(stringWidth + 8 + keybindsToRender.size() * 18);
        super.render(gfx, 0, 0, partialTick);

        boolean anyActive = false;
        int x = (int) Math.round(left() + stringWidth + 8);
        int y = (int) Math.round(top());

        for (Map.Entry<MPSKeyMapping, Boolean> entry : keybindsToRender.entrySet()) {
            MPSKeyMapping kb = entry.getKey();
            boolean active = entry.getValue();
            if (active) {
                anyActive = true;
            }
            ItemStack module = new ItemStack(Objects.requireNonNull(BuiltInRegistries.ITEM.get(kb.registryName)));
            if (active) {
                gfx.renderItem(module, x, y);
            } else {
                OfflineModuleRenderer.renderDimmedItem(gfx, module, x, y, 0.35F);
            }
            x += 18;
        }

        gfx.pose().pushPose();
        gfx.pose().translate(0, 0, 100);
        int textX = (int) Math.round(left() + 4);
        int textY = (int) Math.round(top() + 9 - font.lineHeight * 0.5F);
        int textColor = (anyActive ? Color.GREEN : Color.RED).getARGBInt();
        gfx.drawString(font, getLabel(), textX, textY, textColor, false);
        gfx.pose().popPose();
    }
}
