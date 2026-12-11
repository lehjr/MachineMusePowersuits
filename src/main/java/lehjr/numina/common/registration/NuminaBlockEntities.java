package lehjr.numina.common.registration;

import lehjr.numina.common.blockentity.ChargingBaseBlockEntity;
import lehjr.numina.common.constants.NuminaConstants;
import lehjr.numina.common.constants.NuminaRegistryNames;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class NuminaBlockEntities {
    public static final DeferredRegister<BlockEntityType<?>> BLOCKENTITY_TYPES =
        DeferredRegister.create(BuiltInRegistries.BLOCK_ENTITY_TYPE, NuminaConstants.MOD_ID);

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<ChargingBaseBlockEntity>> CHARGING_BASE_BLOCK_ENTITY =
        BLOCKENTITY_TYPES.register(NuminaRegistryNames.CHARGING_BASE_REGNAME.getPath(),
            () -> new BlockEntityType<>(ChargingBaseBlockEntity::new, NuminaBlocks.CHARGING_BASE_BLOCK.get()));
}
