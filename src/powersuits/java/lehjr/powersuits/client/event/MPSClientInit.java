package lehjr.powersuits.client.event;

import lehjr.powersuits.client.guide.MPSGuide;
import lehjr.powersuits.common.constants.MPSConstants;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLConstructModEvent;

@Mod.EventBusSubscriber(modid = MPSConstants.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class MPSClientInit {
    @SubscribeEvent
    public static void onConstructMod(FMLConstructModEvent event) {
        MPSGuide.init();
    }
}