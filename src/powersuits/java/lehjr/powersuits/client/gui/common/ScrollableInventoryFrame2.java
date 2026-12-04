package lehjr.powersuits.client.gui.common;

import lehjr.numina.client.gui.IContainerULOffSet;
import lehjr.numina.client.gui.clickable.ModularItemTabToggleWidget;
import lehjr.numina.client.gui.frame.InventoryFrame;
import lehjr.numina.client.gui.frame.ModularItemSelectionFrameContainered;
import lehjr.numina.client.gui.geometry.Rect;
import lehjr.numina.common.capabilities.inventory.modularitem.IModularItem;
import lehjr.powersuits.common.container.InstallSalvageMenu;
import lehjr.powersuits.common.network.MPSPackets;
import lehjr.powersuits.common.network.packets.serverbound.ContainerGuiOpenPacketServerBound;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.inventory.AbstractContainerMenu;
import org.lwjgl.glfw.GLFW;

import javax.annotation.Nonnull;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.IntStream;

public class ScrollableInventoryFrame2 <C extends AbstractContainerMenu> extends InventoryFrame implements IContainerULOffSet {
    ModularItemSelectionFrameContainered<InstallSalvageMenu> modularItemSelectionFrame;
    ModularItemTabToggleWidget selected;

    public ScrollableInventoryFrame2(C containerIn,
                                     Rect rect,
                                     @Nonnull ModularItemSelectionFrameContainered<InstallSalvageMenu> modularItemSelectionFrame,
                                     IContainerULOffSet.ulGetter ulgetter) {
        super(rect, containerIn, 9, getSlotIndexes(modularItemSelectionFrame), ulgetter);
        this.modularItemSelectionFrame = modularItemSelectionFrame;
        modularItemSelectionFrame.getSelectedTab().ifPresent(tab-> selected = tab);
    }

    static ArrayList<Integer> getSlotIndexes(ModularItemSelectionFrameContainered<InstallSalvageMenu> modularItemSelectionFrame) {
        ArrayList<Integer> ret = new ArrayList<>();
        IModularItem modularItem = modularItemSelectionFrame.getModularItemCapability();
        if(modularItem != null) {
            IntStream.range(0, modularItem.getSlots()).forEach(ret::add);
        }
        return ret;
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor gfx, int mouseX, int mouseY, float partialTick) {
        super.extractRenderState(gfx, mouseX, mouseY, partialTick);
    }

    @Override
    public void renderBackgroundRect(GuiGraphicsExtractor gfx, int mouseX, int mouseY, float partialTicks) {
        super.renderBackgroundRect(gfx, mouseX, mouseY, partialTicks);
    }

    @Override
    public void update(double mouseX, double mouseY) {
        modularItemSelectionFrame.getSelectedTab().ifPresent(tab->{
            if (selected != tab) {
                selected = tab;
                EquipmentSlot type = tab.getSlotType();
                Minecraft mc = Minecraft.getInstance();

                if (mc.screen == null) {
                    return;
                }
                double[] xPos = new double[1];
                double[] yPos = new double[1];
                long windowHandle = mc.getWindow().getWindow();
                GLFW.glfwGetCursorPos(windowHandle, xPos, yPos);
                MPSPackets.sendToServer(new ContainerGuiOpenPacketServerBound(type, true, xPos[0], yPos[0]));
            }
        });
        super.update(mouseX, mouseY);
    }

    @Override
    public List<Component> getToolTip(int i, int i1) {
        return super.getToolTip(i, i1);
    }
}
