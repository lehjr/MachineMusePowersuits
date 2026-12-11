package lehjr.powersuits.common.registration;

import lehjr.powersuits.common.block.LuxCapacitorBlock;
import lehjr.powersuits.common.block.TinkerTable;
import lehjr.powersuits.common.constants.MPSConstants;
import lehjr.powersuits.common.constants.MPSRegistryNames;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

public class MPSBlocks {
    public static final DeferredRegister.Blocks MPS_BLOCKS = DeferredRegister.createBlocks(MPSConstants.MOD_ID);

    public static final DeferredBlock<TinkerTable> TINKER_TABLE_BLOCK = MPS_BLOCKS.registerBlock(
        MPSRegistryNames.TINKER_TABLE.getPath(),
        TinkerTable::new
    );

    public static final DeferredBlock<LuxCapacitorBlock> LUX_CAPACITOR_BLOCK = MPS_BLOCKS.registerBlock(
        MPSRegistryNames.LUX_CAPACITOR.getPath(),
        LuxCapacitorBlock::new
    );
}
