package lehjr.numina.common.utils;

import com.mojang.blaze3d.vertex.VertexConsumer;
import lehjr.numina.client.gui.geometry.SwirlyMuseCircle;
import lehjr.numina.common.math.Color;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.world.item.ItemStack;
import org.joml.Matrix4f;
import org.jspecify.annotations.NonNull;

public enum IconUtils {
    INSTANCE;

    /**
     * Does the rotating green circle around the selection, e.g. in GUI.
     */
    public static void drawCircleAround(SwirlyMuseCircle selectionCircle, GuiGraphicsExtractor gfx, double xoffset, double yoffset, double radius) {
        selectionCircle.draw(gfx, (float) radius, xoffset, yoffset);
    }

    public static TextureManager getTextureManager() {
        return Minecraft.getInstance().getTextureManager();
    }

    public static void drawItemAt(GuiGraphicsExtractor gfx, double x, double y, @NonNull ItemStack itemStack, Color color) {
        if (!itemStack.isEmpty()) {
            gfx.item(itemStack, (int) x, (int) y);
            gfx.itemDecorations(StringUtils.getFontRenderer(), itemStack, (int) x, (int) y, null);
        }
    }

    public static void drawModuleAt(GuiGraphicsExtractor gfx, double x, double y, @NonNull ItemStack itemStack, boolean active) {
        if (!itemStack.isEmpty()) {
            int ix = (int) Math.round(x);
            int iy = (int) Math.round(y);
            gfx.item(itemStack, ix, iy);
            gfx.itemDecorations(StringUtils.getFontRenderer(), itemStack, ix, iy, null);
            if (!active) {
                gfx.fill(ix, iy, ix + 16, iy + 16, Color.DARK_GRAY.withAlpha(0.5F).getARGBInt());
            }
        }
    }

    // Lightning ---------------------------------------------------------------------------------------
    public static void drawMPDLightning(GuiGraphicsExtractor gfx, float x1, float y1, float z1, float x2, float y2, float z2, Color color, double displacement, double detail) {
        if (displacement < detail) {
            int ix1 = Math.round(Math.min(x1, x2));
            int iy1 = Math.round(Math.min(y1, y2));
            int ix2 = Math.round(Math.max(x1, x2));
            int iy2 = Math.round(Math.max(y1, y2));
            if (ix1 == ix2) ix2++;
            if (iy1 == iy2) iy2++;
            gfx.fill(ix1, iy1, ix2, iy2, color.getARGBInt());
        } else {
            float midX = (x1 + x2) * 0.5F + (float) ((Math.random() - 0.5) * displacement);
            float midY = (y1 + y2) * 0.5F + (float) ((Math.random() - 0.5) * displacement);
            float midZ = (z1 + z2) * 0.5F + (float) ((Math.random() - 0.5) * displacement);
            drawMPDLightning(gfx, x1, y1, z1, midX, midY, midZ, color, displacement * 0.5F, detail);
            drawMPDLightning(gfx, midX, midY, midZ, x2, y2, z2, color, displacement * 0.5F, detail);
        }
    }

    public static void drawLightningTextured(VertexConsumer bufferIn, Matrix4f matrix4f, float x1, float y1, float z1, float x2, float y2, float z2,
        Color color, TextureAtlasSprite icon, float textureWidth, float textureHeight) {
        float minV = icon.getV0();
        float maxV = icon.getV1();
        float uSize = icon.getU1() - icon.getU0();

        float tx = x2 - x1, ty = y2 - y1, tz = z2 - z1;
        float ax, ay, az;
        float bx, by, bz;
        float cx = 0, cy = 0, cz = 0;
        float jagfactor = 0.3F;
        while (Math.abs(cx) < Math.abs(tx) && Math.abs(cy) < Math.abs(ty) && Math.abs(cz) < Math.abs(tz)) {
            ax = x1 + cx;
            ay = y1 + cy;
            az = z1 + cz;
            cx += (float) (Math.random() * tx * jagfactor - 0.1 * tx);
            cy += (float) (Math.random() * ty * jagfactor - 0.1 * ty);
            cz += (float) (Math.random() * tz * jagfactor - 0.1 * tz);
            bx = x1 + cx;
            by = y1 + cy;
            bz = z1 + cz;

            int index = getRandomNumber(0, 50);
            float minU = icon.getU0() + uSize * (index * 0.2F);
            float maxU = minU + uSize * 0.2F;

            drawLightningBetweenPointsFast(bufferIn, matrix4f, ax, ay, az, bx, by, bz, color, minU, maxU, minV, maxV);
        }
    }

    static int getRandomNumber(int min, int max) {
        return (int) ((Math.random() * (max - min)) + min);
    }

    static void drawLightningBetweenPointsFast(VertexConsumer bufferIn, Matrix4f matrix4f, float x1, float y1, float z1, float x2, float y2, float z2,
        Color color, float minU, float maxU, float minV, float maxV) {
        float px = (y1 - y2) * 0.125F;
        float py = (x2 - x1) * 0.125F;

        bufferIn.addVertex(matrix4f, x1 - px, y1 - py, z1)
            .setColor(color.r, color.g, color.b, color.a)
            .setUv(minU, minV)
            .setLight(0x00F000F0);

        bufferIn.addVertex(matrix4f, x1 + px, y1 + py, z1)
            .setColor(color.r, color.g, color.b, color.a)
            .setUv(maxU, minV)
            .setLight(0x00F000F0);

        bufferIn.addVertex(matrix4f, x2 - px, y2 - py, z2)
            .setColor(color.r, color.g, color.b, color.a)
            .setUv(minU, maxV)
            .setLight(0x00F000F0);

        bufferIn.addVertex(matrix4f, x2 + px, y2 + py, z2)
            .setColor(color.r, color.g, color.b, color.a)
            .setUv(maxU, maxV)
            .setLight(0x00F000F0);
    }
}
