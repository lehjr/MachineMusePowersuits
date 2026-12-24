package lehjr.powersuits.client.gui.keymap;

import com.mojang.blaze3d.platform.InputConstants;
import lehjr.numina.client.gui.ContainerlessGui;
import lehjr.numina.client.gui.geometry.MusePoint2D;
import lehjr.powersuits.client.control.KeyMappingReaderWriter;
import lehjr.powersuits.client.control.KeymappingKeyHandler;
import lehjr.powersuits.client.gui.common.TabSelectFrame;
import lehjr.powersuits.common.constants.MPSConstants;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Player;
import net.neoforged.neoforge.client.settings.KeyModifier;
import org.lwjgl.glfw.GLFW;

public class TinkerKeymapGui extends ContainerlessGui {
    public static final ResourceLocation BACKGROUND = ResourceLocation.fromNamespaceAndPath(MPSConstants.MOD_ID, "textures/gui/background/keybinds.png");
    TabSelectFrame tabSelectFrame;
    Player player;
    KeymapFrame kbFrame;

    public TinkerKeymapGui(Player player, Component titleIn) {
        super(titleIn, 352, 217);
        this.player = player;
        this.imageWidth = 352;
        this.imageHeight = 217;
        KeymappingKeyHandler.loadKeyBindings();
    }

    @Override
    public void init() {
        super.init();
        clearFrames();
        tabSelectFrame = new TabSelectFrame(this.leftPos, this.topPos, this.imageWidth, player, 2);
        tabSelectFrame.setPosition(center());
        tabSelectFrame.setBottom(topPos);
        addFrame(tabSelectFrame);

        MusePoint2D kbTL = new MusePoint2D(leftPos + 9, topPos + 9);
        kbFrame = new KeymapFrame(kbTL, kbTL.plus(334, 201));
        addFrame(kbFrame);
    }

    @Override
    public void renderBackground(GuiGraphics gfx, int mouseX, int mouseY, float partialTick) {
        super.renderBackground(gfx, mouseX, mouseY, partialTick);
        int i = this.leftPos;
        int j = this.topPos;
        gfx.blit(BACKGROUND, i, j, 0, 0, imageWidth, imageHeight, 512, 512);
    }

    private static KeyModifier getActiveModifierFromScreen() {
        if (Screen.hasControlDown())
            return KeyModifier.CONTROL;
        if (Screen.hasShiftDown())
            return KeyModifier.SHIFT;
        if (Screen.hasAltDown())
            return KeyModifier.ALT;
        return KeyModifier.NONE;
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (kbFrame.keybindingToRemap != null) {
            KeyModifier activeModifier = getActiveModifierFromScreen();
            kbFrame.keybindingToRemap.setKeyModifierAndCode(activeModifier, InputConstants.Type.MOUSE.getOrCreate(button));
            kbFrame.keybindingToRemap = null;
            KeyMapping.resetMapping();
            return true;
        }
        return super.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        if (kbFrame.keybindingToRemap != null) {
            if (keyCode == GLFW.GLFW_KEY_ESCAPE) {
                kbFrame.keybindingToRemap.setKeyModifierAndCode(KeyModifier.NONE, InputConstants.UNKNOWN);
            } else {
                InputConstants.Key key = InputConstants.getKey(keyCode, scanCode);
                KeyModifier modifier = getActiveModifierFromScreen();
                kbFrame.keybindingToRemap.setKeyModifierAndCode(modifier, key);
            }

            if (!KeyModifier.isKeyCodeModifier(kbFrame.keybindingToRemap.getKey())) {
                kbFrame.keybindingToRemap = null;
            }
            KeyMapping.resetMapping();
            return true;
        } else {
            return super.keyPressed(keyCode, scanCode, modifiers);
        }
    }

    @Override
    public void tick() {
        super.tick();
        if (!Minecraft.getInstance().isWindowActive()) {
            KeyMappingReaderWriter.INSTANCE.writeOutKeybindSetings();
            if (Minecraft.getInstance().options != null) {
                Minecraft.getInstance().options.save();
            }
        }
    }
}
