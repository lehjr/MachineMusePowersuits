package lehjr.numina.client.gui.meter;

import lehjr.numina.client.config.IMeterConfig;
import lehjr.numina.client.gui.geometry.NuminaGuiShapes;
import lehjr.numina.common.math.Color;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.navigation.ScreenRectangle;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.data.AtlasIds;
import net.minecraft.resources.Identifier;

import java.util.concurrent.Callable;

public class EnergyMeter extends HeatMeter {
    final Identifier TEXTURE_LOCATION = Identifier.withDefaultNamespace("block/water_flow");

    public EnergyMeter(Callable<IMeterConfig> config) {
        super(config);
    }

    @Override
    public TextureAtlasSprite getTexture() {
        return Minecraft.getInstance().getAtlasManager().getAtlasOrThrow(AtlasIds.BLOCKS).getSprite(TEXTURE_LOCATION);
    }

    @Override
    public void drawAdditional(GuiGraphicsExtractor gfx, float xpos, float ypos, float value) {
        if (value > 0) {
            ScreenRectangle bounds = new ScreenRectangle(Math.round(xpos), Math.round(ypos), xsize, ysize);
            NuminaGuiShapes.submitLightning(
                gfx,
                xpos + xsize * value,
                (float) (ypos + ysize * (Math.random() / 2F + 0.25)),
                xpos,
                (float) (ypos + ysize * (Math.random() / 2F + 0.25)),
                Color.WHITE,
                1.0F,
                4,
                1.0F,
                bounds
            );
        }
    }
}
