package numina.common;

import lehjr.numina.common.base.NuminaLogger;
import lehjr.numina.common.constants.NuminaConstants;
import lehjr.numina.common.utils.HeatUtils;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.world.damagesource.DamageEffects;
import net.minecraft.world.damagesource.DamageScaling;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.damagesource.DeathMessageType;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.neoforged.neoforge.data.event.GatherDataRegistryEntriesEvent;
import numina.client.lang.NuminaLanguageProvider_EN_US;
import numina.client.model.NuminaModelProvider;
import numina.common.loot.NuminaBlockLoot;
import numina.common.loot.NuminaBlockTagProvider;
import numina.common.recipes.NuminaRecipeGenerator;

import java.util.Set;
import java.util.List;

@EventBusSubscriber(modid = NuminaConstants.MOD_ID)
public class NuminaDataGenerator {

    @SubscribeEvent
    public static void gatherClientData(GatherDataEvent.Client event) {
        NuminaLogger.logError("Hello from Numina Client Data generator");
        event.createProvider(NuminaLanguageProvider_EN_US::new);
        event.createProvider(NuminaModelProvider::new);
    }

    @SubscribeEvent
    public static void gatherServerData(GatherDataEvent.Server event) {
        NuminaLogger.logError("Hello from Numina Server Data generator");
        event.createProvider(NuminaBlockTagProvider::new);
    }

    @SubscribeEvent
    public static void gatherRegistryEntries(GatherDataRegistryEntriesEvent event) {
        NuminaLogger.logError("Hello from Numina Registry Data generator");

        // Recipes + Recipe Advancements
        event.add(RecipeProvider.asBootstrap(NuminaRecipeGenerator::new));

        // Block Loot Tables
        event.add(
            Registries.LOOT_TABLE,
            new LootTableProvider(
                Set.of(),
                List.of(new LootTableProvider.SubProviderEntry(NuminaBlockLoot::new, LootContextParamSets.BLOCK))
            )
        );

        // Overheat Damage Type
        event.add(Registries.DAMAGE_TYPE, bootstrap ->
            bootstrap.register(
                HeatUtils.OVERHEAT_DAMAGE,
                new DamageType(
                    HeatUtils.OVERHEAT_DAMAGE.identifier() + ".damage",
                    DamageScaling.WHEN_CAUSED_BY_LIVING_NON_PLAYER,
                    0.1F,
                    DamageEffects.HURT,
                    DeathMessageType.DEFAULT
                )
            )
        );
    }
}
