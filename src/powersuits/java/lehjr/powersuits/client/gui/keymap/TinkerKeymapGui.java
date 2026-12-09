package lehjr.powersuits.client.gui.keymap;

import com.mojang.blaze3d.platform.InputConstants;
import lehjr.numina.client.gui.ContainerlessGui;
import lehjr.numina.client.gui.geometry.MusePoint2D;
import lehjr.powersuits.client.control.KeyMappingReaderWriter;
import lehjr.powersuits.client.control.KeymappingKeyHandler;
import lehjr.powersuits.client.gui.common.TabSelectFrame;
import lehjr.powersuits.common.constants.MPSConstants;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Player;
import net.neoforged.neoforge.client.settings.KeyModifier;

/**
 * Fixme: buttons rendering on top of module icons and their label/text
 */
public class TinkerKeymapGui extends ContainerlessGui {
    public static final Identifier BACKGROUND = Identifier.fromNamespaceAndPath(MPSConstants.MOD_ID, "textures/gui/background/keybinds.png");
    TabSelectFrame tabSelectFrame;
    Player player;
    KeymapFrame kbFrame;

    public TinkerKeymapGui(Player player, Component titleIn) {
        super(titleIn, 352, 217);
        this.player = player;
        this.imageWidth = 352;
        this.imageHeight = 217;
//        KeymappingKeyHandler.checkCapabitiesForMoreModules();
    }

    /**
     * Add the buttons (and other controls) to the screen.
     */
    @Override
    public void init() {
        super.init();
        tabSelectFrame = new TabSelectFrame(this.leftPos, this.topPos, this.imageWidth, player, 2);
        tabSelectFrame.setPosition(center());
        tabSelectFrame.setBottom(topPos);
        addFrame(tabSelectFrame);

        MusePoint2D kbTL = new MusePoint2D(leftPos + 9, topPos + 9);
        kbFrame = new KeymapFrame(kbTL, kbTL.plus(334, 201));
        addFrame(kbFrame);
    }

    @Override
    public void extractBackground(GuiGraphicsExtractor gfx, int mouseX, int mouseY, float partialTick) {
        super.extractBackground(gfx, mouseX, mouseY, partialTick);
        int i = this.leftPos;
        int j = this.topPos;
        gfx.blit(RenderPipelines.GUI_TEXTURED, BACKGROUND, i, j, 0.0F, 0.0F, imageWidth, imageHeight, 512, 512);
    }

    @Override
    public boolean mouseClicked(MouseButtonEvent event, boolean doubleClick) {
        if (kbFrame.keybindingToRemap != null) {
            var modifiers = KeyModifier.getActiveModifiers();
            KeyModifier activeModifier = modifiers.isEmpty() ? KeyModifier.NONE : modifiers.getFirst();
            kbFrame.keybindingToRemap.setKeyModifierAndCode(activeModifier, InputConstants.Type.MOUSE.getOrCreate(event.button()));
            kbFrame.keybindingToRemap = null;
            net.minecraft.client.KeyMapping.resetMapping();
            return true;
        }
        return super.mouseClicked(event, doubleClick);
    }

    @Override
    public boolean mouseReleased(MouseButtonEvent event) {
        return super.mouseReleased(event);
    }

    private static KeyModifier getModifierFromEvent(KeyEvent event) {
        if (event.hasControlDown()) return KeyModifier.CONTROL;
        if (event.hasShiftDown()) return KeyModifier.SHIFT;
        if (event.hasAltDown()) return KeyModifier.ALT;
        return KeyModifier.NONE;
    }

    @Override
    public boolean keyPressed(KeyEvent event) {
        if (kbFrame.keybindingToRemap != null) {
            if (event.isEscape()) {
                kbFrame.keybindingToRemap.setKeyModifierAndCode(KeyModifier.NONE, InputConstants.UNKNOWN);
            } else {
                InputConstants.Key key = InputConstants.getKey(event);
                KeyModifier modifier = getModifierFromEvent(event);
                kbFrame.keybindingToRemap.setKeyModifierAndCode(modifier, key);
            }
            if (!KeyModifier.isKeyCodeModifier(kbFrame.keybindingToRemap.getKey())) {
                kbFrame.keybindingToRemap = null;
            }
            net.minecraft.client.KeyMapping.resetMapping();
            return true;
        } else {
            return super.keyPressed(event);
        }
    }
}
