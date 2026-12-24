package lehjr.numina.client.gui.clickable;

import lehjr.numina.client.gui.geometry.MusePoint2D;
import lehjr.numina.common.capabilities.module.externalitems.IOtherModItemsAsModules;
import lehjr.numina.common.capabilities.module.powermodule.IPowerModule;
import lehjr.numina.common.capabilities.module.powermodule.ModuleCategory;
import lehjr.numina.common.constants.NuminaIcons;
import lehjr.numina.common.math.Color;
import lehjr.numina.common.registration.NuminaCapabilities;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;

import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import java.util.List;

/**
 * Extends the Clickable class to make a clickable Augmentation; note that this
 * will not be an actual item.
 *
 * @author MachineMuse
 * <p>
 * Ported to Java by lehjr on 10/19/16.
 */
public class ClickableModule extends Clickable {
    boolean allowed;
    boolean installed = false;
    boolean isEnabled = true;
    boolean isVisible = true;
    ItemStack module;
    int inventorySlot;
    public final ModuleCategory category;
    Integer tier;
    ResourceLocation regName;

    public ClickableModule(@Nonnull ItemStack module, MusePoint2D position, int inventorySlot, ModuleCategory category) {
        super(MusePoint2D.ZERO, new MusePoint2D(16, 16));
        super.setPosition(position);
        this.module = module;
        this.inventorySlot = inventorySlot;
        this.category = category;
        IOtherModItemsAsModules otherCap = module.getCapability(NuminaCapabilities.Module.EXTERNAL_MOD_ITEMS_AS_MODULES);
        if (otherCap != null) {
            allowed = otherCap.isAllowed();
            tier = otherCap.getTier();
        } else {
            IPowerModule pm = module.getCapability(NuminaCapabilities.Module.POWER_MODULE);
            allowed = pm != null && pm.isAllowed();
            tier = pm == null ? -1 : pm.getTier();
        }
        this.regName = BuiltInRegistries.ITEM.getKey(module.getItem());
    }

    @Nullable
    public Integer getTier() {
        return tier;
    }

    public int getInventorySlot() {
        return inventorySlot;
    }

    @Override
    public List<Component> getToolTip(int x, int y) {
        if (containsPoint(x, y)) {
            return module.getTooltipLines(
                Item.TooltipContext.of(Minecraft.getInstance().level),
                Minecraft.getInstance().player,
                Screen.hasShiftDown() ? TooltipFlag.Default.ADVANCED : TooltipFlag.Default.NORMAL);
        }
        return null;
    }

    public ResourceLocation getRegName() {
        return this.regName;
    }

    @Override
    public void setEnabled(boolean enabled) {
        this.isEnabled = enabled;
    }

    @Override
    public boolean isEnabled() {
        return isEnabled;
    }

    @Override
    public void setVisible(boolean visible) {
        this.isVisible = visible;
    }

    @Override
    public boolean isVisible() {
        return isVisible;
    }

    @Override
    public void render(GuiGraphics gfx, int mouseX, int mouseY, float partialTick) {
        if (!getModule().isEmpty()) {
            int x = (int) Math.round(left());
            int y = (int) Math.round(top());
            gfx.renderItem(getModule(), x, y);
            gfx.renderItemDecorations(Minecraft.getInstance().font, getModule(), x, y);

            if (!allowed) {
                gfx.pose().pushPose();
                gfx.pose().translate(0, 0, 250);
                Component marker = Component.literal("X").withStyle(ChatFormatting.BOLD, ChatFormatting.DARK_RED);
                gfx.drawString(Minecraft.getInstance().font, marker, (int) Math.round(centerX() + 3), (int) Math.round(centerY() + 1), 0xFFFFFFFF, true);
                gfx.pose().popPose();
            } else if (installed) {
                gfx.pose().pushPose();
                gfx.pose().translate(0, 0, 250);
                Color c = Color.LIGHT_GREEN;
                gfx.setColor(c.r, c.g, c.b, c.a);
                gfx.blit(NuminaIcons.checkmark, x + 1, y + 1, 0, 0, 16, 16, 16, 16);
                gfx.setColor(1.0F, 1.0F, 1.0F, 1.0F);
                gfx.pose().popPose();
            }
        }
    }

    public void setModule(@Nonnull ItemStack module) {
        this.module = module;
    }

    @Nonnull
    public ItemStack getModule() {
        return module;
    }

    public boolean equals(ClickableModule other) {
        return this.module == other.getModule();
    }

    public void setInstalled(boolean installed) {
        this.installed = installed;
    }

    public boolean isInstalled() {
        return installed;
    }
}
