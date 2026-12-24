package lehjr.numina.client.render.item;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.util.Mth;
import net.minecraft.world.item.ItemStack;

public final class OfflineModuleRenderer {
    private OfflineModuleRenderer() {}

    public static void renderDimmedItem(GuiGraphicsExtractor gfx, ItemStack stack, int x, int y, float brightness) {
        if (stack.isEmpty()) {
            return;
        }
        gfx.item(stack, x, y);
        float clamped = Mth.clamp(brightness, 0.0F, 1.0F);
        int alpha = Math.round((1.0F - clamped) * 255.0F);
        if (alpha > 0) {
            gfx.fill(x, y, x + 16, y + 16, alpha << 24);
        }
    }
}
