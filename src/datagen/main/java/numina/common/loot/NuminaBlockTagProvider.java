package numina.common.loot;

import lehjr.numina.common.constants.NuminaConstants;
import lehjr.numina.common.registration.NuminaBlocks;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.BlockTags;
import net.neoforged.neoforge.common.data.BlockTagsProvider;

import java.util.concurrent.CompletableFuture;

public class NuminaBlockTagProvider extends BlockTagsProvider {
    public NuminaBlockTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(output, lookupProvider, NuminaConstants.MOD_ID);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        tag(BlockTags.MINEABLE_WITH_PICKAXE).add(NuminaBlocks.CHARGING_BASE_BLOCK.key());
    }
}
