package lehjr.numina.client.screen;

import lehjr.numina.client.gui.ExtendedContainerScreen;
import lehjr.numina.common.constants.NuminaConstants;
import lehjr.numina.common.container.ArmorStandMenu;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Inventory;

public class ArmorStandScreen extends ExtendedContainerScreen<ArmorStandMenu> {
    public static final Identifier BACKGROUND = Identifier.fromNamespaceAndPath(NuminaConstants.MOD_ID, "textures/gui/container/armorstand.png");

    public ArmorStandScreen(ArmorStandMenu menu, Inventory inventory, Component title) {
        super(menu, inventory, title);
    }

    @Override
    protected void extractTooltip(GuiGraphicsExtractor gfx, int mouseX, int mouseY) {
        super.extractTooltip(gfx, mouseX, mouseY);
        super.superRenderTooltip(gfx, mouseX, mouseY);
    }

    @Override
    public void extractBackground(GuiGraphicsExtractor gfx, int mouseX, int mouseY, float partialTick) {
        int i = this.leftPos;
        int j = this.topPos;

        gfx.blit(RenderPipelines.GUI_TEXTURED, BACKGROUND, i, j, 0.0F, 0.0F, this.imageWidth, this.imageHeight, 256, 256);
        if (this.minecraft != null && this.minecraft.player != null) {
            InventoryScreen.extractEntityInInventoryFollowsMouse(
                gfx,
                i + 25,
                j + 7,
                i + 25 + 49,
                j + 7 + 70,
                30,
                0.0625F,
                (float) (i + 25 + mouseX - 150),
                (float) (j + 7 - 60 + mouseY),
                this.minecraft.player
            );
        }

        if (this.menu.getArmorStand() != null) {
            InventoryScreen.extractEntityInInventoryFollowsMouse(
                gfx,
                i + 103,
                j + 7,
                i + 103 + 49,
                j + 7 + 70,
                30,
                0.0625F,
                (float) (i + 103 + mouseX - 257),
                (float) (j + 7 + mouseY - 60),
                this.menu.getArmorStand()
            );
        }
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor gfx, int mouseX, int mouseY, float partialTick) {
        super.extractRenderState(gfx, mouseX, mouseY, partialTick);
        this.extractTooltip(gfx, mouseX, mouseY);
    }

    @Override
    protected void extractLabels(GuiGraphicsExtractor gfx, int mouseX, int mouseY) {
    }
}
