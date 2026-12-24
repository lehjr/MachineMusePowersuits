package lehjr.powersuits.client.gui.module.tweak;

import lehjr.numina.client.gui.ContainerlessGui;
import lehjr.numina.client.gui.frame.ModularItemSelectionFrame;
import lehjr.numina.client.gui.geometry.MusePoint2D;
import lehjr.numina.client.gui.geometry.Rect;
import lehjr.powersuits.client.gui.common.TabSelectFrame;
import lehjr.powersuits.common.constants.MPSConstants;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EquipmentSlot;

public class ModuleTweakGui extends ContainerlessGui {
    Component MODULE_SELECTION_LABEL = Component.translatable("gui.powersuits.installed.modules");
    Component TINKER_FRAME_LABEL = Component.translatable("gui.powersuits.tinker");
    Component SUMMARY_FRAME_LABEL = Component.translatable(MPSConstants.GUI_EQUIPPED_TOTALS);

    public static final ResourceLocation BACKGROUND = ResourceLocation.fromNamespaceAndPath(MPSConstants.MOD_ID, "textures/gui/background/module_tweak.png");
    protected ModularItemSelectionFrame itemSelectFrame;
    protected ModuleSelectionFrame moduleSelectFrame;
    protected DetailedSummaryFrame summaryFrame;
    protected ModuleTweakFrame tweakFrame;
    protected TabSelectFrame tabSelectFrame;
    LocalPlayer player;

    public ModuleTweakGui(Component title) {
        super(title, 352, 217);
        this.minecraft = Minecraft.getInstance();
        this.player = Minecraft.getInstance().player;
    }

    @Override
    public void init() {
        super.init();
        clearFrames();

        EquipmentSlot type = (itemSelectFrame != null)
            ? itemSelectFrame.selectedType().orElse(EquipmentSlot.HEAD)
            : EquipmentSlot.HEAD;
        itemSelectFrame = new ModularItemSelectionFrame(new MusePoint2D(leftPos - 30, topPos), type);
        itemSelectFrame.refreshRects();
        addFrame(itemSelectFrame);

        tabSelectFrame = new TabSelectFrame(this.leftPos, this.topPos, this.imageWidth, player, 1);
        tabSelectFrame.setPosition(center());
        tabSelectFrame.setBottom(topPos);
        addFrame(tabSelectFrame);

        boolean keepOnReload = moduleSelectFrame != null;
        moduleSelectFrame = new ModuleSelectionFrame(itemSelectFrame, new Rect(leftPos + 8, topPos + 13, leftPos + 172, topPos + 207));
        moduleSelectFrame.loadModules(keepOnReload);
        addFrame(moduleSelectFrame);

        itemSelectFrame.setOnChanged(() -> {
            moduleSelectFrame.selectedModule = null;
            moduleSelectFrame.loadModules(false);
            tweakFrame.resetScroll();
        });

        summaryFrame = new DetailedSummaryFrame(new Rect(leftPos + 176, topPos + 12, leftPos + 344, topPos + 46),
            itemSelectFrame);
        addFrame(summaryFrame);

        tweakFrame = new ModuleTweakFrame(new Rect(leftPos + 176, topPos + 58, leftPos + 345, topPos + 208),
            itemSelectFrame,
            moduleSelectFrame);
        addFrame(tweakFrame);

        moduleSelectFrame.setDoOnNewSelect(doThis -> tweakFrame.setRefresh());
    }

    @Override
    public void render(GuiGraphics gfx, int mouseX, int mouseY, float partialTicks) {
        super.render(gfx, mouseX, mouseY, partialTicks);
        renderTooltip(gfx, mouseX, mouseY);
    }

    @Override
    public void renderBg(GuiGraphics gfx, int mouseX, int mouseY, float partialTick) {
        int i = this.leftPos;
        int j = this.topPos;
        gfx.blit(BACKGROUND, i, j, 0, 0, imageWidth, imageHeight, 512, 512);
    }

    @Override
    public void renderLabels(GuiGraphics gfx, int mouseX, int mouseY) {
        Font font = Minecraft.getInstance().font;

        gfx.drawString(font,
            this.MODULE_SELECTION_LABEL,
            leftPos + 12,
            topPos + 5,
            4210752,
            false);

        gfx.drawString(font,
            this.TINKER_FRAME_LABEL,
            leftPos + 184,
            topPos + 49,
            4210752,
            false);

        gfx.drawString(font,
            this.SUMMARY_FRAME_LABEL,
            leftPos + 184,
            topPos + 5,
            4210752,
            false);
    }
}
