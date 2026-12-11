package lehjr.numina.common.registration;

import lehjr.numina.common.block.ChargingBase;
import lehjr.numina.common.constants.NuminaConstants;
import lehjr.numina.common.constants.NuminaRegistryNames;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

public class NuminaBlocks {
    public static final DeferredRegister.Blocks NUMINA_BLOCKS = DeferredRegister.createBlocks(NuminaConstants.MOD_ID);
    public static final DeferredBlock<ChargingBase> CHARGING_BASE_BLOCK = NUMINA_BLOCKS.registerBlock(NuminaRegistryNames.CHARGING_BASE_REGNAME.getPath(), ChargingBase::new);
}
