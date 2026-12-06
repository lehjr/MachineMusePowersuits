package lehjr.powersuits.client.gui.cosmetic;

import lehjr.numina.client.gui.ContainerlessGui;
import lehjr.numina.client.gui.frame.EntityRenderFrame;
import lehjr.numina.client.gui.frame.ModularItemSelectionFrame;
import lehjr.numina.client.gui.geometry.MusePoint2D;
import lehjr.powersuits.client.gui.common.TabSelectFrame;
import lehjr.powersuits.client.gui.cosmetic.colorpicker.ColorPickerFrame;
import lehjr.powersuits.client.gui.cosmetic.partmanip.ModelManipFrame;
import lehjr.powersuits.common.constants.MPSConstants;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.server.permissions.Permissions;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;

/**
 * Author: MachineMuse (Claire Semple)
 * Created: 6:32 PM, 29/04/13
 * <p>
 * Ported to Java by lehjr on 10/19/16.
 */
public class CosmeticGui extends ContainerlessGui {
    public static final Identifier BACKGROUND = Identifier.fromNamespaceAndPath(MPSConstants.MOD_ID, "textures/gui/background/cosmetic.png");
    Player player;
    ModularItemSelectionFrame itemSelectFrame;
    EntityRenderFrame renderframe;
    ColorPickerFrame colorpicker;
    ModelManipFrame partframe;
    TabSelectFrame tabSelectFrame;
    protected boolean allowCosmeticPresetCreation;
    protected boolean usingCosmeticPresets;

    public CosmeticGui(Inventory inventory, Component title) {
        super(title, 352, 217);
        this.player = inventory.player;
    }

    /**
     * Add the buttons (and other controls) to the screen.
     */
    @Override
    public void init() {
        super.init();
        usingCosmeticPresets = false;//todo: !MPSClientConfig.useLegacyCosmeticSystem();
        if (usingCosmeticPresets) {
            if (Minecraft.getInstance().hasSingleplayerServer() && minecraft.getSingleplayerServer() != null && minecraft.getSingleplayerServer().getSingleplayerProfile() != null) {
                allowCosmeticPresetCreation = player.getName().getString().equals(minecraft.getSingleplayerServer().getSingleplayerProfile().name());
            } else {
                allowCosmeticPresetCreation = player.permissions().hasPermission(Permissions.COMMANDS_OWNER);
            }
        } else {
            allowCosmeticPresetCreation = false;
        }

        /** for selecting the item to manipulate ------------------------------------------------ */
        EquipmentSlot type;
        if (itemSelectFrame != null) {
            type = itemSelectFrame.selectedType().orElse(EquipmentSlot.HEAD);
        } else {
            type = EquipmentSlot.HEAD;
        }
        itemSelectFrame = new ModularItemSelectionFrame(new MusePoint2D(leftPos - 30, topPos), type);
        itemSelectFrame.refreshRects();
        addFrame(itemSelectFrame);

        /** renders the player ----------------------------------------------------------------- */
        renderframe = new EntityRenderFrame(leftPos + 220, topPos + 14, leftPos + 344, topPos + 86);
        renderframe.setLivingEntity(getMinecraft().player);
        renderframe.setAllowDrag(true);
        renderframe.setAllowZoom(true);
        renderframe.setGuiLeft(this.leftPos);
        renderframe.setGuiTop(this.topPos);

        addFrame(renderframe);

        /** for picking the colors ------------------------------------------------------------ */
        colorpicker = new ColorPickerFrame(itemSelectFrame, leftPos + 220, topPos + 91, leftPos + 344, topPos + 207);
        addFrame(colorpicker);

        /** for manipulating part selections --------------------------------------------------- */
        partframe = new ModelManipFrame(leftPos + 8, topPos + 14, leftPos + 211, topPos + 207, itemSelectFrame, colorpicker);
        addFrame(partframe);

        /** for selecting GUI ------------------------------------------------------------------ */
        tabSelectFrame = new TabSelectFrame(this.leftPos, this.topPos, this.imageWidth, player, 3);
        tabSelectFrame.setPosition(center());
        tabSelectFrame.setBottom(topPos);
        addFrame(tabSelectFrame);
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor gfx, int mouseX, int mouseY, float partialTicks) {
        super.extractRenderState(gfx, mouseX, mouseY, partialTicks);
        renderTooltip(gfx, mouseX, mouseY);
    }

    @Override
    public void extractBackground(GuiGraphicsExtractor gfx, int mouseX, int mouseY, float partialTick) {
        super.extractBackground(gfx, mouseX, mouseY, partialTick);
        int i = this.leftPos;
        int j = this.topPos;
        gfx.blit(RenderPipelines.GUI_TEXTURED, BACKGROUND, i, j, 0.0F, 0.0F, this.imageWidth, this.imageHeight, 512, 512);
    }

    @Override
    public void removed() {
        super.removed();
    }
}
