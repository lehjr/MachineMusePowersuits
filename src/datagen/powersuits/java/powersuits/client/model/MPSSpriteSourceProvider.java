//package lehjr.powersuits.client.data;
//
//import lehjr.numina.common.constants.NuminaConstants;
//import lehjr.powersuits.common.constants.MPSConstants;
//import net.minecraft.client.renderer.texture.atlas.sources.SingleFile;
//import net.minecraft.core.HolderLookup;
//import net.minecraft.data.AtlasIds;
//import net.minecraft.data.PackOutput;
//import net.minecraft.resources.Identifier;
//import net.neoforged.neoforge.client.data.SpriteSourceProvider;
//
//import java.util.Optional;
//import java.util.concurrent.CompletableFuture;
//
//public class MPSSpriteSourceProvider extends SpriteSourceProvider {
//
//    public MPSSpriteSourceProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
//        super(output, lookupProvider, MPSConstants.MOD_ID);
//    }
//
//    @Override
//    protected void gather() {
//        SourceList itemAtlas = atlas(AtlasIds.ITEMS);
////        addSingle(itemAtlas, Identifier.fromNamespaceAndPath(MPSConstants.MOD_ID, "block/luxdark"));
////        addSingle(itemAtlas, Identifier.fromNamespaceAndPath(MPSConstants.MOD_ID, "block/luxlight"));
////        addSingle(itemAtlas, Identifier.fromNamespaceAndPath(NuminaConstants.MOD_ID, "block/white"));
//    }
//
//    private static void addSingle(SourceList atlas, Identifier id) {
//        atlas.addSource(new SingleFile(id, Optional.empty()));
//    }
//}
