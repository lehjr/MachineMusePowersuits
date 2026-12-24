package numina.common;

import lehjr.numina.common.base.NuminaLogger;
import lehjr.numina.common.constants.NuminaConstants;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.data.models.blockstates.BlockStateGenerator;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import numina.client.lang.NuminaLanguageProvider_DE_DE;
import numina.client.lang.NuminaLanguageProvider_EN_US;
import numina.client.lang.NuminaLanguageProvider_FR_CA;
import numina.client.lang.NuminaLanguageProvider_FR_FR;
import numina.client.lang.NuminaLanguageProvider_HE_IL;
import numina.client.lang.NuminaLanguageProvider_PT_BR;
import numina.client.lang.NuminaLanguageProvider_PT_PT;
import numina.client.lang.NuminaLanguageProvider_RU_RU;
import numina.client.lang.NuminaLanguageProvider_ZH_CN;
import numina.client.lang.NuminaLanguageProvider_ZH_TW;
import numina.client.model.block.NuminaBlockStateProvider;
import numina.client.model.item.NuminaItemModelProvider;
import numina.common.damage.HeatDamageDataGen;
import numina.common.loot.NuminaBlockLoot;
import numina.common.loot.NuminaBlockTagProvider;
import numina.common.recipes.NuminaRecipeGenerator;

import java.util.Collections;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;

@EventBusSubscriber(modid = NuminaConstants.MOD_ID)
public class NuminaDataGenerator {
    Consumer<BlockStateGenerator> blockStateOutput;

    @SubscribeEvent
    public static void gatherData(GatherDataEvent event) {
        NuminaLogger.logError("Hello from Numina Data generator");
        DataGenerator generator = event.getGenerator();
        PackOutput output = generator.getPackOutput();
        CompletableFuture<HolderLookup.Provider> lookupProvider = event.getLookupProvider();

        ExistingFileHelper helper = event.getExistingFileHelper();

        //Client side data generators
        //Client side data generators
        generator.addProvider(event.includeServer(), new NuminaLanguageProvider_DE_DE(output));
        generator.addProvider(event.includeServer(), new NuminaLanguageProvider_EN_US(output));
        generator.addProvider(event.includeServer(), new NuminaLanguageProvider_FR_FR(output));
        generator.addProvider(event.includeServer(), new NuminaLanguageProvider_FR_CA(output));
        generator.addProvider(event.includeServer(), new NuminaLanguageProvider_HE_IL(output));
        generator.addProvider(event.includeServer(), new NuminaLanguageProvider_PT_BR(output));
        generator.addProvider(event.includeServer(), new NuminaLanguageProvider_PT_PT(output));
        generator.addProvider(event.includeServer(), new NuminaLanguageProvider_RU_RU(output));
        generator.addProvider(event.includeServer(), new NuminaLanguageProvider_ZH_CN(output));
        generator.addProvider(event.includeServer(), new NuminaLanguageProvider_ZH_TW(output));

        generator.addProvider(event.includeClient(), new NuminaItemModelProvider(output, helper));
        generator.addProvider(event.includeClient(), new NuminaBlockStateProvider(output, helper));

        //Server side data generators
        generator.addProvider(event.includeServer(), new LootTableProvider(
                output,
                Collections.emptySet(),
                List.of(new LootTableProvider.SubProviderEntry(NuminaBlockLoot::new, LootContextParamSets.BLOCK)),
                lookupProvider));

        generator.addProvider(event.includeServer(), new NuminaBlockTagProvider(
                generator,
                lookupProvider,
                helper));

        NuminaLogger.logError("output: " + output.getOutputFolder().toAbsolutePath());

        generator.addProvider(event.includeServer(), new NuminaRecipeGenerator(output, lookupProvider));

        HeatDamageDataGen.onGatherData(event);
    }
}
