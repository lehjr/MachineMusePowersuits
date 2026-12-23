package powersuits.common;

import lehjr.powersuits.common.constants.MPSConstants;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.data.event.GatherDataEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import powersuits.client.lang.*;
import powersuits.client.model.block.MPSBlockModelProvider;
import powersuits.client.model.block.MPSBlockStateProvider;
import powersuits.client.model.item.MPSItemModelProvider;
import powersuits.common.loot.MPSBlockLoot;
import powersuits.common.loot.MPSBlockTagProvider;
import powersuits.common.recipes.MPSRecipeGenerator;

import java.util.Collections;
import java.util.List;
import java.util.concurrent.CompletableFuture;

@Mod.EventBusSubscriber(modid = MPSConstants.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class PowersuitsDataGenerator {

    @SubscribeEvent
    public static void gatherData(GatherDataEvent event) {
        DataGenerator generator = event.getGenerator();
        PackOutput output = generator.getPackOutput();
        CompletableFuture<HolderLookup.Provider> lookupProvider = event.getLookupProvider();
        ExistingFileHelper helper = event.getExistingFileHelper();

        //Client side data generators
        generator.addProvider(event.includeClient(), new MPSLanguageProvider_EN_US(output));
        generator.addProvider(event.includeClient(), new MPSLanguageProvider_DE_DE(output));
        generator.addProvider(event.includeClient(), new MPSLanguageProvider_FR_CA(output));
        generator.addProvider(event.includeClient(), new MPSLanguageProvider_FR_FR(output));
        generator.addProvider(event.includeClient(), new MPSLanguageProvider_HE_IL(output));
        generator.addProvider(event.includeClient(), new MPSLanguageProvider_PT_BR(output));
        generator.addProvider(event.includeClient(), new MPSLanguageProvider_PT_PT(output));
        generator.addProvider(event.includeClient(), new MPSLanguageProvider_RU_RU(output));
        generator.addProvider(event.includeClient(), new MPSLanguageProvider_ZH_CN(output));
        generator.addProvider(event.includeClient(), new MPSLanguageProvider_ZH_TW(output));

        generator.addProvider(event.includeClient(), new MPSItemModelProvider(output, helper));
        generator.addProvider(event.includeClient(), new MPSBlockModelProvider(output, helper));
        generator.addProvider(event.includeClient(), new MPSBlockStateProvider(output, helper));

        //Server side data generators
//        generator.addProvider(event.includeServer(), new MPSLootTableProvider(generator));
        generator.addProvider(event.includeServer(), new MPSBlockTagProvider(output, lookupProvider, helper));

        generator.addProvider(event.includeServer(), new LootTableProvider(
                output,
                Collections.emptySet(),
                List.of(new LootTableProvider.SubProviderEntry(MPSBlockLoot::new, LootContextParamSets.BLOCK))));

        generator.addProvider(event.includeServer(), new MPSRecipeGenerator(output));
    }
}
