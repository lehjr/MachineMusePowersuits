package numina.common;

import lehjr.numina.common.constants.NuminaConstants;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.data.event.GatherDataEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import numina.client.lang.*;
import numina.client.model.block.NuminaBlockStateProvider;
import numina.client.model.item.NuminaItemModelProvider;
import numina.common.damage.HeatDamageDataGen;
import numina.common.loot.NuminaBlockTagProvider;
import numina.common.loot.NuminaBockLoot;
import numina.common.recipes.NuminaRecipeGenerator;

import java.util.Collections;
import java.util.List;
import java.util.concurrent.CompletableFuture;

@Mod.EventBusSubscriber(modid = NuminaConstants.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class NuminaDataGenerator {
    @SubscribeEvent
    public static void gatherData(GatherDataEvent event) {
        DataGenerator generator = event.getGenerator();
        PackOutput output = generator.getPackOutput();
        CompletableFuture<HolderLookup.Provider> lookupProvider = event.getLookupProvider();

        ExistingFileHelper helper = event.getExistingFileHelper();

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
        generator.addProvider(event.includeServer(),
                new LootTableProvider(output,
                        Collections.emptySet(),
                List.of(new LootTableProvider.SubProviderEntry(NuminaBockLoot::new, LootContextParamSets.BLOCK))));

        generator.addProvider(event.includeServer(), new NuminaBlockTagProvider(
                generator,
                lookupProvider,
                helper));

        generator.addProvider(event.includeServer(), new NuminaRecipeGenerator(output));

        HeatDamageDataGen.onGatherData(event);
    }
}

