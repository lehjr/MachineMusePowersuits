package lehjr.numina.client.gui.meter;

import lehjr.numina.client.config.IMeterConfig;
import lehjr.numina.common.constants.NuminaConstants;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.data.AtlasIds;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;

import javax.annotation.Nullable;
import java.util.concurrent.Callable;

public class HeatMeter {
    final Identifier TEXTURE_LOCATION = Identifier.withDefaultNamespace("block/lava_flow");

    final int xsize = 32;
    final int ysize = 8;

    Callable<IMeterConfig> config;

    public HeatMeter(Callable<IMeterConfig>config) {
        this.config = config;
    }

    private HeatMeter() {
        this.config = () -> new IMeterConfig() {};
    }

    public TextureAtlasSprite getTexture() {
        return Minecraft.getInstance().getAtlasManager().getAtlasOrThrow(AtlasIds.BLOCKS).getSprite(TEXTURE_LOCATION);
    }

    IMeterConfig getConfig() {
        try {
            return config.call();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new IMeterConfig() {};
    }

    public void draw(GuiGraphicsExtractor gfx, float xpos, float ypos, float value) {
        float debugValue = getConfig().getDebugValue();
        if (debugValue > 0.0F) {
            value = debugValue;
        }

        value = Mth.clamp(value, 0.0F, 1.0F);

        drawFluid(gfx, xpos, ypos, value, getTexture());
        drawAdditional(gfx, xpos, ypos, value);
        drawGlass(gfx, xpos, ypos);
    }


    public void drawAdditional(GuiGraphicsExtractor gfx, float xpos, float ypos, float value) {
    }

    public void drawFluid(GuiGraphicsExtractor gfx, float left, float top, float value, @Nullable TextureAtlasSprite icon) {
        value = Mth.clamp(value, 0.0F, 1.0F);
        if (value <= 0.0F) {
            return;
        }
        if (icon == null) {
            icon = getTexture();
        }

        int argb = getConfig().getBarColor().getARGBInt();
        int x = Math.round(left);
        int y = Math.round(top);
        int filledWidth = Math.round(xsize * value);
        if (filledWidth <= 0) {
            return;
        }

        gfx.enableScissor(x, y, x + filledWidth, y + ysize);
        for (int tileX = x; tileX < x + filledWidth; tileX += 8) {
            gfx.blitSprite(RenderPipelines.GUI_TEXTURED, icon, tileX, y, 8, ysize, argb);
        }
        gfx.disableScissor();
    }

    /**
     *
     */
    public void drawGlass(GuiGraphicsExtractor gfx, float left, float top) {
        int glassColor = getConfig().getGlassColor().getARGBInt();
        gfx.pose().pushMatrix();
        gfx.pose().translate(left + xsize, top);
        gfx.pose().rotate((float) (Math.PI / 2.0));
        gfx.blit(
            RenderPipelines.GUI_TEXTURED,
            NuminaConstants.GLASS_TEXTURE,
            0,
            0,
            0.0F,
            0.0F,
            ysize,
            xsize,
            ysize,
            xsize,
            glassColor
        );
        gfx.pose().popMatrix();
    }
}
