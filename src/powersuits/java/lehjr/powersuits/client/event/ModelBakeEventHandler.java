package lehjr.powersuits.client.event;

import lehjr.powersuits.client.model.block.LuxCapacitorItemModel;
import lehjr.powersuits.common.constants.MPSConstants;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.model.geometry.QuadCollection;
import net.minecraft.core.Direction;
import net.minecraft.resources.Identifier;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.client.event.ModelEvent;
import net.neoforged.neoforge.client.event.RegisterItemModelsEvent;
import net.neoforged.neoforge.client.model.standalone.SimpleUnbakedStandaloneModel;
import net.neoforged.neoforge.client.model.standalone.StandaloneModelKey;
import org.jetbrains.annotations.Nullable;

import java.util.HashMap;
import java.util.Map;

public enum ModelBakeEventHandler {
    INSTANCE;

    public static final Identifier PLASMA_BALL_LOCATION = Identifier.fromNamespaceAndPath(MPSConstants.MOD_ID, "item/" + MPSConstants.PLASMA_BALL.getPath());
    public static final StandaloneModelKey<QuadCollection> plasmaBall = new StandaloneModelKey<>(() -> PLASMA_BALL_LOCATION.toString());

    public static final Map<StandaloneModelKey<QuadCollection>, Identifier> locations = new HashMap<>();

    public static StandaloneModelKey<QuadCollection> registerStandaloneModel(Identifier modelLocation) {
        StandaloneModelKey<QuadCollection> key = new StandaloneModelKey<>(modelLocation::toString);
        locations.put(key, modelLocation);
        return key;
    }

    @SubscribeEvent
    public static void onRegisterStandalone(ModelEvent.RegisterStandalone event) {
        event.register(plasmaBall, SimpleUnbakedStandaloneModel.quadCollection(PLASMA_BALL_LOCATION));
        locations.forEach((key, location) ->
            event.register(key, SimpleUnbakedStandaloneModel.quadCollection(location))
        );
    }

    @SubscribeEvent
    public static void onRegisterItemModels(RegisterItemModelsEvent event) {
        event.register(
            Identifier.fromNamespaceAndPath(MPSConstants.MOD_ID, "lux_capacitor"),
            LuxCapacitorItemModel.Unbaked.MAP_CODEC
        );
        // Register PowerFist custom ItemModel / SpecialModelRenderer here once ported
    }

    @Nullable
    public QuadCollection getBakedModel(StandaloneModelKey<QuadCollection> key) {
        return Minecraft.getInstance().getModelManager().getStandaloneModel(key);
    }

    public enum DIR {
        DOWN(Direction.DOWN),
        UP(Direction.UP),
        NORTH(Direction.NORTH),
        SOUTH(Direction.SOUTH),
        WEST(Direction.WEST),
        EAST(Direction.EAST),
        NONE(null);

        public final Direction direction;

        DIR(Direction direction) {
            this.direction = direction;
        }
    }
}
