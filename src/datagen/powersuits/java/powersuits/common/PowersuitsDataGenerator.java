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
import powersuits.client.lang.MPSLanguageProvider_DE_DE;
import powersuits.client.lang.MPSLanguageProvider_EN_US;
import powersuits.client.lang.MPSLanguageProvider_FR_CA;
import powersuits.client.lang.MPSLanguageProvider_FR_FR;
import powersuits.client.lang.MPSLanguageProvider_HE_IL;
import powersuits.client.lang.MPSLanguageProvider_PT_BR;
import powersuits.client.lang.MPSLanguageProvider_PT_PT;
import powersuits.client.lang.MPSLanguageProvider_RU_RU;
import powersuits.client.lang.MPSLanguageProvider_ZH_CN;
import powersuits.client.lang.MPSLanguageProvider_ZH_TW;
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
        event.createProvider(MPSLanguageProvider_DE_DE::new);
        event.createProvider(MPSLanguageProvider_FR_CA::new);
        event.createProvider(MPSLanguageProvider_FR_FR::new);
        event.createProvider(MPSLanguageProvider_HE_IL::new);
        event.createProvider(MPSLanguageProvider_PT_BR::new);
        event.createProvider(MPSLanguageProvider_PT_PT::new);
        event.createProvider(MPSLanguageProvider_RU_RU::new);
        event.createProvider(MPSLanguageProvider_ZH_CN::new);
        event.createProvider(MPSLanguageProvider_ZH_TW::new);
        event.createProvider(MPSModelProvider::new);
        event.createProvider(MPSBlockTagProvider::new);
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
