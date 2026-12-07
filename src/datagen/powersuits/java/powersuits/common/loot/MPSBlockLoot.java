package powersuits.common.loot;

import lehjr.powersuits.common.registration.MPSBlocks;
import net.minecraft.data.loot.LootTableSubProvider;
import net.minecraft.data.loot.packs.VanillaBlockLoot;
import net.minecraft.world.level.block.Block;

import java.util.Collections;

public class MPSBlockLoot extends VanillaBlockLoot {
    public MPSBlockLoot(LootTableSubProvider.Context context) {
        super(context);
    }

    @Override
    protected void generate() {
        this.dropSelf(MPSBlocks.TINKER_TABLE_BLOCK.get());
    }

    @Override
    public Iterable<Block> getKnownBlocks() {
        // Only the Tinker table should be harvestable
        return Collections.singleton(MPSBlocks.TINKER_TABLE_BLOCK.get());
    }
}
