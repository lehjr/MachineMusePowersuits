package powersuits.common;

import lehjr.powersuits.common.constants.MPSConstants;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.neoforged.neoforge.data.event.GatherDataRegistryEntriesEvent;
import powersuits.client.lang.MPSLanguageProvider_EN_US;
import powersuits.client.model.MPSModelProvider;
import powersuits.common.loot.MPSBlockLoot;
import powersuits.common.loot.MPSBlockTagProvider;
import powersuits.common.recipes.MPSRecipeGenerator;

import java.util.List;
import java.util.Set;

@EventBusSubscriber(modid = MPSConstants.MOD_ID)
public class PowersuitsDataGenerator {

    @SubscribeEvent
    public static void gatherClientData(GatherDataEvent.Client event) {
        event.createProvider(MPSLanguageProvider_EN_US::new);
        event.createProvider(MPSModelProvider::new);
//        event.createProvider(MPSSpriteSourceProvider::new);
    }

    @SubscribeEvent
    public static void gatherServerData(GatherDataEvent.Server event) {
        event.createProvider(MPSBlockTagProvider::new);
    }

    @SubscribeEvent
    public static void gatherRegistryEntries(GatherDataRegistryEntriesEvent event) {
        event.add(RecipeProvider.asBootstrap(MPSRecipeGenerator::new));

        event.add(
            Registries.LOOT_TABLE,
            new LootTableProvider(
                Set.of(),
                List.of(new LootTableProvider.SubProviderEntry(MPSBlockLoot::new, LootContextParamSets.BLOCK))
            )
        );
    }
}
