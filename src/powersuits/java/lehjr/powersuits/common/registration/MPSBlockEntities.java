package lehjr.powersuits.common.registration;

import lehjr.powersuits.common.blockentity.LuxCapacitorBlockEntity;
import lehjr.powersuits.common.blockentity.TinkerTableBlockEntity;
import lehjr.powersuits.common.constants.MPSConstants;
import lehjr.powersuits.common.constants.MPSRegistryNames;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class MPSBlockEntities {
    public static final DeferredRegister<BlockEntityType<?>> MPS_BLOCKENTITY_TYPES = DeferredRegister.create(BuiltInRegistries.BLOCK_ENTITY_TYPE, MPSConstants.MOD_ID);

    public static final Supplier<BlockEntityType<TinkerTableBlockEntity>> TINKER_TABLE_BLOCKENTITY_TYPE = MPS_BLOCKENTITY_TYPES.register(MPSRegistryNames.TINKER_TABLE.getPath(),
        () -> new BlockEntityType<>(TinkerTableBlockEntity::new, MPSBlocks.TINKER_TABLE_BLOCK.get()));

    public static final Supplier<BlockEntityType<LuxCapacitorBlockEntity>> LUX_CAP_BLOCK_ENTITY_TYPE = MPS_BLOCKENTITY_TYPES.register(MPSRegistryNames.LUX_CAPACITOR.getPath(),
        () -> new BlockEntityType<>(LuxCapacitorBlockEntity::new, MPSBlocks.LUX_CAPACITOR_BLOCK.get()));
}
