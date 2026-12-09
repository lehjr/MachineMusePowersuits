package lehjr.powersuits.client.overlay;

import com.google.common.util.concurrent.AtomicDouble;
import com.mojang.blaze3d.platform.InputConstants;
import lehjr.numina.client.gui.geometry.DrawableRect;
import lehjr.numina.common.capabilities.inventory.modechanging.IModeChangingItem;
import lehjr.numina.common.capabilities.inventory.modularitem.IModularItem;
import lehjr.numina.common.capabilities.module.powermodule.IPowerModule;
import lehjr.numina.common.math.Color;
import lehjr.numina.common.registration.NuminaCapabilities;
import lehjr.numina.common.utils.IconUtils;
import lehjr.numina.common.utils.StringUtils;
import lehjr.powersuits.client.control.MPSKeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.neoforged.neoforge.client.settings.KeyModifier;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

public class KBDisplay extends DrawableRect {
    List<MPSKeyMapping> boundKeybinds = new ArrayList<>();
    Map<MPSKeyMapping, Boolean> keybindsToRender = new HashMap<>();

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

        // clear the map first...
        keybindsToRender.clear();

        List<MPSKeyMapping> syncKBList = new ArrayList<>();

        // ...then filter and repopulate it
        for (MPSKeyMapping kb : boundKeybinds) {
            if (kb.showOnHud) {
                boolean installed = false;
                boolean active = false;
                // just using the icon
                Item module = BuiltInRegistries.ITEM.getValue(kb.registryName);
                if (module == Items.AIR) {
                    continue;
                }
                for (EquipmentSlot slot : EquipmentSlot.values()) {
                    IModularItem iModularItem = NuminaCapabilities.getModularItemOrModeChangingCapability(player.getItemBySlot(slot));
                    if (iModularItem != null) {
                        int index = iModularItem.findInstalledModule(module);
                        if (index != -1) {
                            installed = true;
                            if (iModularItem instanceof IModeChangingItem mci) {
                                if (index >= 0 && index < mci.size()) {
                                    // check if selected module is the module and if it's online and allowed
                                    if (index == mci.getActiveMode()) {
                                        active = mci.hasActiveModule(index, module);
                                    } else {
                                        // see if the module in question is a block breaking module that doesn't need to be selected to work
                                        IPowerModule pm = mci.getModuleCapability(mci.getStackInSlot(index));
                                        if (pm != null && pm.isAllowed() && pm.isModuleOnline()) {
                                            for (String group : List.of("shovel", "axe", "pickaxe", "hoe", "shears")) {
                                                if (pm.isGroup(group)) {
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
                if (installed) {
                    if (keybindsToRender.containsKey(kb) && keybindsToRender.get(kb) != active) {
                        syncKBList.add(kb);
                    } else {
                        keybindsToRender.put(kb, active);
                    }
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

        keybindsToRender.forEach((kb, active) -> {
            // just using the icon
            ItemStack module = new ItemStack(BuiltInRegistries.ITEM.getValue(kb.registryName));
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
