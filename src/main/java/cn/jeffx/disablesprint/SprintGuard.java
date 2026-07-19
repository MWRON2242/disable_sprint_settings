package cn.jeffx.disablesprint;

import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.EventPriority;
import net.minecraftforge.eventbus.api.SubscribeEvent;

public final class SprintGuard {
    private SprintGuard() {
    }

    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void onPlayerTick(TickEvent.PlayerTickEvent event) {
        if (event.player.isSprinting()) {
            event.player.setSprinting(false);
        }
    }
}
