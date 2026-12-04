package lehjr.numina.client.gui.meter;

import lehjr.numina.client.config.IMeterConfig;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.data.AtlasIds;
import net.minecraft.resources.Identifier;
import net.minecraft.world.inventory.InventoryMenu;

import java.util.concurrent.Callable;

public class PlasmaChargeMeter extends HeatMeter {
    final Identifier TEXTURE_LOCATION = Identifier.withDefaultNamespace("block/water_flow");

    public PlasmaChargeMeter(Callable<IMeterConfig> config) {
        super(config);
    }

    @Override
    public TextureAtlasSprite getTexture() {
        return Minecraft.getInstance().getAtlasManager().getAtlasOrThrow(AtlasIds.BLOCKS).getSprite(TEXTURE_LOCATION);
    }
}
