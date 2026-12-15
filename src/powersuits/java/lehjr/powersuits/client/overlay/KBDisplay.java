package lehjr.powersuits.client.overlay;

import com.google.common.util.concurrent.AtomicDouble;
import com.mojang.blaze3d.platform.InputConstants;
import com.mojang.datafixers.util.Pair;
import lehjr.numina.client.gui.geometry.DrawableRect;
import lehjr.numina.common.capabilities.inventory.modechanging.IModeChangingItem;
import lehjr.numina.common.capabilities.inventory.modularitem.IModularItem;
import lehjr.numina.common.capabilities.module.powermodule.IPowerModule;
import lehjr.numina.common.capabilities.module.powermodule.ModuleCategory;
import lehjr.numina.common.math.Color;
import lehjr.numina.common.registration.NuminaCapabilities;
import lehjr.numina.common.utils.IconUtils;
import lehjr.numina.common.utils.StringUtils;
import lehjr.powersuits.client.control.MPSKeyMapping;
import lehjr.powersuits.common.registration.MPSItems;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.client.settings.KeyModifier;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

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
                            if (index >= 0 && index < mci.size()) {
                                if (index == mci.getActiveMode()) {
                                    active = mci.hasActiveModule(index, installedStack.getItem());
                                } else {
                                    IPowerModule pm = mci.getModuleCapability(installedStack);
                                    if (pm != null && pm.isAllowed() && pm.isModuleOnline()) {
                                        if (pm.getModule().is(MPSItems.SHEARS_MODULE)) {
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
    public void extractRenderState(GuiGraphicsExtractor gfx, int mouseX, int mouseY, float partialTick) {
        if (keybindsToRender.isEmpty()) {
            return;
        }
        float stringwidth = (float) StringUtils.getFontRenderer().width(getLabel());
        setWidth(stringwidth + 8 + keybindsToRender.size() * 18);
        super.extractRenderState(gfx, 0, 0, partialTick);
        AtomicBoolean kbToggleVal = new AtomicBoolean(false);
        AtomicDouble x = new AtomicDouble(left() + stringwidth + 8);

        keybindsToRender.forEach((kb, entry) -> {
            ItemStack module = entry.getFirst();
            boolean active = entry.getSecond();
            if (active) {
                kbToggleVal.set(true);
            }

            IconUtils.drawModuleAt(gfx, x.get(), top(), module, active);
            x.getAndAdd(16);
        });

        gfx.pose().pushMatrix();
        StringUtils.drawLeftAlignedText(gfx, getLabel(), (float) left() + 4, (float) top() + 9, (kbToggleVal.get()) ? Color.GREEN : Color.RED);
        gfx.pose().popMatrix();
    }
}
