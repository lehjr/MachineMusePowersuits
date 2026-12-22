package lehjr.numina.client.gui.clickable;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.datafixers.util.Pair;
import lehjr.numina.common.capabilities.inventory.modularitem.IModularItem;
import lehjr.numina.common.constants.NuminaSlotBackgrounds;
import lehjr.numina.common.registration.NuminaCapabilities;
import lehjr.numina.common.utils.IconUtils;
import lehjr.numina.common.utils.ItemUtils;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

import javax.annotation.Nonnull;

/**
 * A left hand toggleable tab widget based on Minecraft's RecipeTabToggleWidget
 */
public class ModularItemTabToggleWidget extends Clickable {
    protected ResourceLocation resourceLocation;
    protected boolean isStateActive;
    protected double xTexStart;
    protected double yTexStart;
    protected double xDiffTex;
    protected double yDiffTex;

    private float animationTime;

    @Nonnull
    ItemStack icon;
    EquipmentSlot type;

    public ModularItemTabToggleWidget(EquipmentSlot type) {
        super(0, 0, 35, 27, false);
        this.isStateActive = false;
        this.initTextureValues(153, 2, 35, 0, ResourceLocation.withDefaultNamespace("textures/gui/recipe_book.png"));

        this.type = type;
        Player player = getMinecraft().player;
        ItemStack test = ItemUtils.getItemFromEntitySlot(player, type);
        IModularItem iModularItem = NuminaCapabilities.getModularItemOrModeChangingCapability(test);
        this.icon = iModularItem == null ? ItemStack.EMPTY : test;
    }

    public void initTextureValues(int pXTexStart, int pYTexStart, int pXDiffTex, int pYDiffTex, ResourceLocation pResourceLocation) {
        this.xTexStart = pXTexStart;
        this.yTexStart = pYTexStart;
        this.xDiffTex = pXDiffTex;
        this.yDiffTex = pYDiffTex;
        this.resourceLocation = pResourceLocation;
    }

    public void setStateActive(boolean active) {
        this.isStateActive = active;
    }

    public EquipmentSlot getSlotType() {
        return type;
    }

    @Override
    public void render(GuiGraphics gfx, int mouseX, int mouseY, float partialTick) {
        if (this.animationTime > 0.0F) {
            float f = 1.0F + 0.1F * (float) Math.sin((double) (this.animationTime / 15.0F * (float) Math.PI));
            gfx.pose().pushPose();
            gfx.pose().translate((float) (this.left() + 8), (float) (this.top() + 12), 0.0F);
            gfx.pose().scale(1.0F, f, 1.0F);
            gfx.pose().translate((float) (-(this.left() + 8)), (float) (-(this.top() + 12)), 0.0F);
        }

        int u = (int) Math.round(this.xTexStart);
        int v = (int) Math.round(this.yTexStart);
        if (this.isStateActive) {
            u += (int) Math.round(this.xDiffTex);
        }

        if (this.containsPoint(mouseX, mouseY)) {
            v += (int) Math.round(this.yDiffTex);
        }

        int x = (int) Math.round(this.left());
        if (this.isStateActive) {
            x -= 2;
        }
        int y = (int) Math.round(this.top());
        int w = (int) Math.round(this.width());
        int h = (int) Math.round(this.height());

        gfx.blit(this.resourceLocation, x, y, u, v, w, h);
        this.renderIcon(gfx);

        if (this.animationTime > 0.0F) {
            gfx.pose().popPose();
            this.animationTime -= partialTick;
        }
    }

    /**
     * Renders the item icons for the tabs. Some tabs have 2 icons, some just one.
     */
    private void renderIcon(GuiGraphics gfx) {
        int offset = -2;
        int x = (int) Math.round(left());
        int y = (int) Math.round(top());
        if (this.icon.isEmpty()) {
            Pair<ResourceLocation, ResourceLocation> pair = NuminaSlotBackgrounds.getSlotBackground(type);
            TextureAtlasSprite sprite = getMinecraft().getTextureAtlas(pair.getFirst()).apply(pair.getSecond());
            gfx.blit(x + 10 + offset, y + 5, 0, 16, 16, sprite);
        } else {
            gfx.renderItem(icon, x + 9 + offset, y + 6);
            gfx.renderItemDecorations(Minecraft.getInstance().font, icon, x + 9 + offset, y + 6);
        }
    }
}
