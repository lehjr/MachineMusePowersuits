package lehjr.powersuits.client.gui.module.select;

import com.mojang.blaze3d.platform.Window;
import lehjr.numina.client.gui.ContainerlessGui;
import lehjr.numina.client.gui.geometry.MusePoint2D;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;

public class GuiModeSelector extends ContainerlessGui {
    Player player;
    RadialModeSelectionFrame radialSelect;

    public GuiModeSelector(Player player, Component titleIn) {
        super(titleIn);
        this.player = player;
        Window screen = Minecraft.getInstance().getWindow();
        this.imageWidth = Math.min(screen.getGuiScaledWidth() - 50, 500);
        this.imageHeight = Math.min(screen.getGuiScaledHeight() - 50, 300);
    }

    /**
     * Add the buttons (and other controls) to the screen.
     */
    @Override
    public void init() {
        super.init();
        radialSelect = new RadialModeSelectionFrame(
            new MusePoint2D(absX(-0.5), absY(-0.5)),
            new MusePoint2D(absX(0.5), absY(0.5)),
            player, 0);
        addFrame(radialSelect);
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor gfx, int mouseX, int mouseY, float partialTick) {
        super.extractRenderState(gfx, mouseX, mouseY, partialTick);
    }

    @Override
    public boolean keyReleased(KeyEvent event) {
        if (getMinecraft().options.keyHotbarSlots[player.getInventory().getSelectedSlot()].matches(event)) {
            this.player.closeContainer();
            return true;
        }
        return super.keyReleased(event);
    }

    @Override
    public void tick() {
        super.tick();
        if (!getMinecraft().isWindowActive()) {
            this.player.closeContainer();
        }
    }
}
