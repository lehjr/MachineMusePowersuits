package lehjr.powersuits.common.event;

import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.EventPriority;
import net.minecraftforge.eventbus.api.SubscribeEvent;

/**
 * Created by Claire Semple on 9/8/2014.
 * <p>
 * Ported to Java by lehjr on 10/24/16.
 */
public class PlayerEventHandler {
    @SubscribeEvent(priority = EventPriority.NORMAL)
    public static void onPlayerUpdate(TickEvent.PlayerTickEvent event) {
        if(event.phase == TickEvent.Phase.END) {
            MovementManager.playerMovementTick(event.player, event.player.level());
        }
    }
}