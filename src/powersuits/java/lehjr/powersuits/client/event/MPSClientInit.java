package lehjr.powersuits.client.event;

import lehjr.powersuits.client.guide.MPSGuide;
import lehjr.powersuits.common.constants.MPSConstants;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;

@Mod(value = MPSConstants.MOD_ID, dist = Dist.CLIENT)
public class MPSClientInit {
    public MPSClientInit(IEventBus modEventBus, ModContainer modContainer) {
        MPSGuide.init();
    }
}
