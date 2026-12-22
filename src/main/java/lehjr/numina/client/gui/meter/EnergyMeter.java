package lehjr.numina.client.gui.meter;

import lehjr.numina.client.config.IMeterConfig;
import lehjr.numina.client.gui.geometry.NuminaGuiShapes;
import lehjr.numina.common.math.Color;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.navigation.ScreenRectangle;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.inventory.InventoryMenu;
import net.minecraft.world.level.material.Fluids;
import net.minecraftforge.client.extensions.common.IClientFluidTypeExtensions;
import net.minecraftforge.fluids.FluidStack;

import java.util.concurrent.Callable;

public class EnergyMeter extends HeatMeter {
    final FluidStack fluidStack = new FluidStack(Fluids.FLOWING_WATER, 1000);
    final ResourceLocation TEXTURE_LOCATION = IClientFluidTypeExtensions.of(Fluids.FLOWING_WATER).getFlowingTexture(fluidStack);

    public EnergyMeter(Callable<IMeterConfig> config) {
        super(config);
    }

    @Override
    public TextureAtlasSprite getTexture() {
        return Minecraft.getInstance().getTextureAtlas(InventoryMenu.BLOCK_ATLAS).apply(TEXTURE_LOCATION);
    }

    @Override
    public void drawAdditional(GuiGraphics gfx, float xpos, float ypos, float value) {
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
