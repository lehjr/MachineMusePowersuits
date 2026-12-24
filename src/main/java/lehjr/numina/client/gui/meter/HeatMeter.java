package lehjr.numina.client.gui.meter;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.math.Axis;
import lehjr.numina.client.config.IMeterConfig;
import lehjr.numina.common.constants.NuminaIcons;
import lehjr.numina.common.math.Color;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.inventory.InventoryMenu;
import net.minecraft.world.level.material.Fluids;
import net.neoforged.neoforge.client.extensions.common.IClientFluidTypeExtensions;
import net.neoforged.neoforge.fluids.FluidStack;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.Callable;

public class HeatMeter {
    final FluidStack fluidStack = new FluidStack(Fluids.FLOWING_LAVA, 1000);
    final ResourceLocation TEXTURE_LOCATION = IClientFluidTypeExtensions.of(Fluids.FLOWING_LAVA).getFlowingTexture(fluidStack);

    final int xsize = 32;
    final int ysize = 8;

    Callable<IMeterConfig> config;

    public HeatMeter(Callable<IMeterConfig> config) {
        this.config = config;
    }

    private HeatMeter() {
        this.config = () -> new IMeterConfig() {};
    }

    public TextureAtlasSprite getTexture() {
        return Minecraft.getInstance().getTextureAtlas(InventoryMenu.BLOCK_ATLAS).apply(TEXTURE_LOCATION);
    }

    IMeterConfig getConfig() {
        try {
            return config.call();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new IMeterConfig() {};
    }

    public void draw(GuiGraphics gfx, float xpos, float ypos, float value) {
        float debugValue = getConfig().getDebugValue();
        if (debugValue > 0.0F) {
            value = debugValue;
        }

        value = Mth.clamp(value, 0.0F, 1.0F);

        drawFluid(gfx, xpos, ypos, value, getTexture());
        drawAdditional(gfx, xpos, ypos, value);
        drawGlass(gfx, xpos, ypos);
    }

    public void drawAdditional(GuiGraphics gfx, float xpos, float ypos, float value) {
    }

    public void drawFluid(GuiGraphics gfx, float left, float top, float value, @Nullable TextureAtlasSprite icon) {
        value = Mth.clamp(value, 0.0F, 1.0F);
        if (value <= 0.0F) {
            return;
        }
        if (icon == null) {
            icon = getTexture();
        }

        Color barColor = getConfig().getBarColor();
        int x = Math.round(left);
        int y = Math.round(top);
        int filledWidth = Math.round(xsize * value);
        if (filledWidth <= 0) {
            return;
        }

        gfx.enableScissor(x, y, x + filledWidth, y + ysize);
        for (int tileX = x; tileX < x + filledWidth; tileX += 8) {
            gfx.blit(tileX, y, 0, 8, ysize, icon, barColor.r, barColor.g, barColor.b, barColor.a);
        }
        gfx.disableScissor();
    }

    public void drawGlass(GuiGraphics gfx, float left, float top) {
        Color glassColor = getConfig().getGlassColor();
        int x = Math.round(left);
        int y = Math.round(top);
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        gfx.pose().pushPose();
        gfx.pose().translate(x + xsize, y, 0.0F);
        gfx.pose().mulPose(Axis.ZP.rotationDegrees(90.0F));
        gfx.setColor(glassColor.r, glassColor.g, glassColor.b, glassColor.a);
        gfx.blit(NuminaIcons.meterglass, 0, 0, 0, 0, ysize, xsize, ysize, xsize);
        gfx.setColor(1.0F, 1.0F, 1.0F, 1.0F);
        gfx.pose().popPose();
    }
}
