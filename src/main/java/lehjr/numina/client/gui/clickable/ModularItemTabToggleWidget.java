package lehjr.numina.client.gui.clickable;

import lehjr.numina.common.capabilities.inventory.modularitem.IModularItem;
import lehjr.numina.common.constants.NuminaSlotBackgrounds;
import lehjr.numina.common.registration.NuminaCapabilities;
import lehjr.numina.common.utils.ItemUtils;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;

import java.util.List;

/**
 * A left hand toggleable tab widget based on Minecraft's "RecipeBookTabButton"
 */
public class ModularItemTabToggleWidget extends Clickable {
    static final Identifier TAB = Identifier.withDefaultNamespace( "recipe_book/tab");
    static final Identifier SELECTED_TAB = Identifier.withDefaultNamespace("recipe_book/tab_selected");
    protected boolean isStateActive;
    private static final float ANIMATION_TIME = 15.0F;
    private float animationTime;

    ItemStack icon;
    EquipmentSlot type;

    public ModularItemTabToggleWidget(EquipmentSlot type) {
        super(0, 0, 35, 27, false);
        this.isStateActive = false;
        this.type = type;
        Player player = getMinecraft().player;
        assert player != null;
        ItemStack test = ItemUtils.getItemFromEntitySlot(player, type);
        IModularItem iModularItem = NuminaCapabilities.getModularItemOrModeChangingCapability(test, player.level());
        icon = iModularItem != null? test : ItemStack.EMPTY;
    }

    float scale = 1F;

    @Override
    public void extractRenderState(GuiGraphicsExtractor gfx, int mouseX, int mouseY, float partialTick) {
        if (this.containsPoint(mouseX, mouseY)) {
            this.animationTime = 15.0F;
        }

        if (this.animationTime > 0.0F) {
            scale = 1.0F + 0.1F * (float) Math.sin(this.animationTime / 15.0F * (float) Math.PI);
            gfx.pose().pushMatrix();
            gfx.pose().translate((float) (this.left() + 8), (float) (this.top() + 12));
            gfx.pose().scale(1.0F, scale);
            gfx.pose().translate((float) (-(this.left() + 8)), (float) (-(this.top() + 12)));
        }

        int i = (int) this.left();
        if (this.isStateActive) {
            i -= 2;
        }

        gfx.blitSprite(
            RenderPipelines.GUI_TEXTURED,
            isStateActive ? SELECTED_TAB : TAB,
            i,
            (int) this.top(),
            (int) this.width(),
            (int) this.height()
        );
        this.renderIcon(gfx);
        if (this.animationTime > 0.0F) {
            gfx.pose().popMatrix();
            this.animationTime -= partialTick;
        }
    }


    public void setStateActive(boolean active) {
        this.isStateActive = active;
    }

    public EquipmentSlot getSlotType() {
        return type;
    }

    /**
     * Renders the item icons for the tabs. Some tabs have 2 icons, some just one.
     */
    private void renderIcon(GuiGraphicsExtractor gfx) {
        int offset = -2;
        if (this.icon.isEmpty()) {
            Identifier textureLocation = NuminaSlotBackgrounds.getSlotSprite(type);
            assert textureLocation != null;
            gfx.blitSprite(
                RenderPipelines.GUI_TEXTURED,
                textureLocation,
                (int) left() + 10 + offset,
                (int) top() + 5,
                16,
                16
            );
        } else {
            gfx.item(icon, (int) left() + 9 + offset, (int) top() + 6);
            gfx.itemDecorations(Minecraft.getInstance().font, icon, (int) left() + 9 + offset, (int) top() + 6);
        }
    }


    @Override
    public List<Component> getToolTip(int x, int y) {
        assert Minecraft.getInstance().player != null;
        return ItemUtils.getItemFromEntitySlot(Minecraft.getInstance().player, type).getTooltipLines(
            Item.TooltipContext.of(Minecraft.getInstance().level),
            Minecraft.getInstance().player,
            Minecraft.getInstance().hasShiftDown() ? TooltipFlag.Default.ADVANCED : TooltipFlag.Default.NORMAL
        );
    }
}
