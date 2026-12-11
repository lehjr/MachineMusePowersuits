package lehjr.powersuits.client.event;

import lehjr.powersuits.common.constants.MPSConstants;
import lehjr.powersuits.common.constants.MPSRegistryNames;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.model.geometry.QuadCollection;
import net.minecraft.resources.Identifier;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ModelEvent;
import net.neoforged.neoforge.client.model.standalone.SimpleUnbakedStandaloneModel;
import net.neoforged.neoforge.client.model.standalone.StandaloneModelKey;
import org.jetbrains.annotations.Nullable;

@EventBusSubscriber(modid = MPSConstants.MOD_ID, value = Dist.CLIENT)
public class MPSModelBakeEventHandler {
    public static final Identifier PLASMA_BALL_LOCATION = Identifier.fromNamespaceAndPath(MPSConstants.MOD_ID, "item/" + MPSRegistryNames.PLASMA_BALL.getPath());
    public static final StandaloneModelKey<QuadCollection> plasmaBall = new StandaloneModelKey<>(() -> PLASMA_BALL_LOCATION.toString());

    @SubscribeEvent
    public static void onRegisterStandalone(ModelEvent.RegisterStandalone event) {
        event.register(plasmaBall, SimpleUnbakedStandaloneModel.quadCollection(PLASMA_BALL_LOCATION));
    }

    @Nullable
    public static QuadCollection getBakedModel(StandaloneModelKey<QuadCollection> key) {
        return Minecraft.getInstance().getModelManager().getStandaloneModel(key);
    }
}
