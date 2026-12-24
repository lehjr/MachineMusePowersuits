package lehjr.powersuits.client.overlay;

import com.mojang.blaze3d.platform.InputConstants;
import com.mojang.datafixers.util.Pair;
import lehjr.numina.client.gui.geometry.DrawableRect;
import lehjr.numina.client.render.item.OfflineModuleRenderer;
import lehjr.numina.common.capabilities.inventory.modechanging.IModeChangingItem;
import lehjr.numina.common.capabilities.inventory.modularitem.IModularItem;
import lehjr.numina.common.capabilities.module.powermodule.IPowerModule;
import lehjr.numina.common.capabilities.module.powermodule.ModuleCategory;
import lehjr.numina.common.math.Color;
import lehjr.numina.common.registration.NuminaCapabilities;
import lehjr.powersuits.client.control.MPSKeyMapping;
import lehjr.powersuits.common.registration.MPSItems;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.client.settings.KeyModifier;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class KBDisplay extends DrawableRect {
    List<MPSKeyMapping> boundKeybinds = new ArrayList<>();
    Map<MPSKeyMapping, Pair<ItemStack, Boolean>> keybindsToRender = new LinkedHashMap<>();

    final InputConstants.Key finalId;
    final KeyModifier keyModifier;

    public KBDisplay(MPSKeyMapping kb, double left, double top, double right) {
        super(left, top, right, top + 16, true, Color.DARK_GREEN.withAlpha(0.2F), Color.GREEN.withAlpha(0.2F));
        this.finalId = kb.getKey();
        this.keyModifier = kb.getKeyModifier();
        addKeyBind(kb);
    }

    public Component getLabel() {
        return keyModifier.getCombinedName(finalId, finalId::getDisplayName);
    }

    public void addKeyBind(MPSKeyMapping kb) {
        if (!boundKeybinds.contains(kb)) {
            boundKeybinds.add(kb);
        }
    }

    void refreshKBList() {
        LocalPlayer player = getPlayer();
        if (player == null) {
            return;
        }

        keybindsToRender.clear();
        List<MPSKeyMapping> syncKBList = new ArrayList<>();

        for (MPSKeyMapping kb : boundKeybinds) {
            if (!kb.showOnHud) {
                continue;
            }

            ItemStack installedStack = ItemStack.EMPTY;
            boolean active = false;

            for (EquipmentSlot slot : EquipmentSlot.values()) {
                IModularItem iModularItem = NuminaCapabilities.getModularItemOrModeChangingCapability(player.getItemBySlot(slot));
                if (iModularItem != null) {
                    int index = iModularItem.findInstalledModuleByGroup(kb.moduleGroup);
                    if (index != -1) {
                        installedStack = iModularItem.getStackInSlot(index);
                        if (iModularItem instanceof IModeChangingItem mci) {
                            if (index >= 0 && index < mci.getSlots()) {
                                if (index == mci.getActiveMode()) {
                                    active = mci.hasActiveModule(index, installedStack.getItem());
                                } else {
                                    IPowerModule pm = mci.getModuleCapability(installedStack);
                                    if (pm != null && pm.isAllowed() && pm.isModuleOnline()) {
                                        if (pm.getModule().is(MPSItems.SHEARS_MODULE.get())) {
                                            active = true;
                                            break;
                                        }
                                        for (ModuleCategory category : List.of(ModuleCategory.AXE, ModuleCategory.PICKAXE, ModuleCategory.HOE, ModuleCategory.SHOVEL)) {
                                            if (pm.getCategory() == category) {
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
            }

            if (!installedStack.isEmpty()) {
                Pair<ItemStack, Boolean> prev = keybindsToRender.get(kb);
                if (prev != null && prev.getSecond() != active) {
                    syncKBList.add(kb);
                } else {
                    keybindsToRender.put(kb, Pair.of(installedStack, active));
                }
            }
        }

        if (!syncKBList.isEmpty()) {
            for (MPSKeyMapping kb : syncKBList) {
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

        for (Map.Entry<MPSKeyMapping, Pair<ItemStack, Boolean>> entry : keybindsToRender.entrySet()) {
            Pair<ItemStack, Boolean> value = entry.getValue();
            ItemStack module = value.getFirst();
            boolean active = value.getSecond();
            if (active) {
                anyActive = true;
            }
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
