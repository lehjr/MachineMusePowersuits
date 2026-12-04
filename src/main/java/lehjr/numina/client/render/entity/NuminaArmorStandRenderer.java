package lehjr.numina.client.render.entity;

import lehjr.numina.common.constants.NuminaConstants;
import net.minecraft.client.renderer.entity.ArmorStandRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.state.ArmorStandRenderState;
import net.minecraft.resources.Identifier;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;

@OnlyIn(Dist.CLIENT)
public class NuminaArmorStandRenderer extends ArmorStandRenderer {
    public NuminaArmorStandRenderer(EntityRendererProvider.Context manager) {
        super(manager);
    }

    @Override
    public Identifier getTextureLocation(ArmorStandRenderState state) {
        return NuminaConstants.TEXTURE_ARMOR_STAND;
    }
}
