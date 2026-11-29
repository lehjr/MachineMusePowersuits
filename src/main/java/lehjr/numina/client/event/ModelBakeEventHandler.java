package lehjr.numina.client.event;

import lehjr.numina.client.model.helper.ModelSpecLoader;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.client.event.ModelEvent;

import java.util.ArrayList;
import java.util.List;

/**
 *  Caution:
 *  ResourceLocations are used here instead of ModelResourceLocations, as those will cause path and lookup issues,
 *  because they resolve to a BlockState. This behavior changes later on so be mindful
 */
public class ModelBakeEventHandler {
    public static void onAddAdditional(ModelEvent.RegisterAdditional e) {
        ModelSpecLoader.INSTANCE.parse();
        locations.forEach(e::register);
    }

    public static void addLocation(ResourceLocation location) {
        locations.add(location);
    }

    private static final List<ResourceLocation> locations = new ArrayList<>();

    public static BakedModel getBakedItemModel(ResourceLocation location) {
        return  Minecraft.getInstance().getItemRenderer().getItemModelShaper().getModelManager().getModel(location);
    }
}
