package numina.common.loot;

import lehjr.numina.common.constants.NuminaConstants;
import lehjr.numina.common.registration.NuminaBlocks;
import lehjr.numina.common.registration.NuminaCodecs;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.loot.LootTableSubProvider;
import net.minecraft.data.loot.packs.VanillaBlockLoot;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.CopyComponentsFunction;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;

public class NuminaBlockLoot extends VanillaBlockLoot {
    public NuminaBlockLoot(LootTableSubProvider.Context context) {
        super(context);
    }

    @Override
    protected void generate() {
        this.add(NuminaBlocks.CHARGING_BASE_BLOCK.get(), createChargedInventoryLoot(NuminaBlocks.CHARGING_BASE_BLOCK.get()));
    }

    protected LootTable.Builder createChargedInventoryLoot(Block block) {
        return LootTable.lootTable().withPool(
            this.applyExplosionCondition(
                block,
                LootPool.lootPool()
                    .setRolls(ContextIntProviders.exactly(1))
                    .add(
                        LootItem.lootTableItem(block)
                            .apply(
                                CopyComponentsFunction.copyComponentsFromBlockEntity(LootContextParams.BLOCK_ENTITY)
                                    .include(DataComponents.CONTAINER)
                                    .include(NuminaCodecs.ENERGY)
                            )
                    )
            )
        );
    }

    @Override
    public Iterable<Block> getKnownBlocks() {
        return BuiltInRegistries.BLOCK.entrySet().stream()
            .filter(e -> e.getKey().identifier().getNamespace().equals(NuminaConstants.MOD_ID))
            .map(java.util.Map.Entry::getValue)
            .toList();
    }
}
