package lehjr.numina.client.screen;

import lehjr.numina.client.config.NuminaClientConfig;
import lehjr.numina.client.gui.meter.EnergyMeter;
import lehjr.numina.common.constants.NuminaConstants;
import lehjr.numina.common.container.ChargingBaseMenu;
import lehjr.numina.common.utils.StringUtils;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Inventory;

public class ChargingBaseScreen extends AbstractContainerScreen<ChargingBaseMenu> {
    public static final Identifier BACKGROUND = Identifier.fromNamespaceAndPath(NuminaConstants.MOD_ID, "textures/gui/container/chargingbase.png");
    static final Component ENERGYSTRING = Component.translatable("numina.energy").append(": ");
    EnergyMeter energyMeter;

    public ChargingBaseScreen(ChargingBaseMenu menu, Inventory inventory, Component title) {
        super(menu, inventory, title);
        energyMeter = new EnergyMeter(NuminaClientConfig::getEnergyMeterConfig);
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor gfx, int mouseX, int mouseY, float partialTick) {
        super.extractRenderState(gfx, mouseX, mouseY, partialTick);
        energyMeter.draw(gfx, 71 + leftPos, 58 + topPos, menu.getEnergyForMeter());
        this.extractTooltip(gfx, mouseX, mouseY);
    }

    @Override
    public void extractBackground(GuiGraphicsExtractor gfx, int mouseX, int mouseY, float partialTick) {
        int i = this.leftPos;
        int j = this.topPos;
        gfx.blit(RenderPipelines.GUI_TEXTURED, BACKGROUND, i, j, 0.0F, 0.0F, this.imageWidth, this.imageHeight, 256, 256);
    }

    @Override
    protected void extractLabels(GuiGraphicsExtractor gfx, int mouseX, int mouseY) {
        super.extractLabels(gfx, mouseX, mouseY);
        gfx.text(this.font,
            ENERGYSTRING,
            (imageWidth - 102 - font.width(ENERGYSTRING)),
            this.imageHeight - 108,
            0xFF404040, false);

        String energyString = StringUtils.formatNumberShort(menu.getEnergy()) + " FE";

        gfx.text(this.font,
            Component.literal(energyString),
            imageWidth - 71,
            this.imageHeight - 108,
            0xFF404040, false);
    }
}
