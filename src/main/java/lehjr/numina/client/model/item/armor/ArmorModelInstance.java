package lehjr.numina.client.model.item.armor;

import net.minecraft.client.Minecraft;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;
import net.neoforged.neoforge.common.util.Lazy;

public class ArmorModelInstance {
    private static final Lazy<HighPolyArmor<HumanoidRenderState>> INSTANCE =
        Lazy.of(() -> new HighPolyArmor<>(Minecraft.getInstance().getEntityModels().bakeLayer(ModelLayers.PLAYER)));
    private static final Lazy<HighPolyArmor<HumanoidRenderState>> INSTANCE_SLIM =
        Lazy.of(() -> new HighPolyArmor<>(Minecraft.getInstance().getEntityModels().bakeLayer(ModelLayers.PLAYER_SLIM)));

    public static HighPolyArmor<HumanoidRenderState> getInstance() {
        return INSTANCE.get();
    }

    public static HighPolyArmor<HumanoidRenderState> getInstanceSlim() {
        return INSTANCE_SLIM.get();
    }
}
