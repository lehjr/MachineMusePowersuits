package lehjr.numina.common.utils;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;

public final class PlayerUtils {
    private PlayerUtils() {
    }

    public static void resetFloatKickTicks(Player player) {
        if (player instanceof ServerPlayer serverPlayer && serverPlayer.connection != null) {
            serverPlayer.connection.aboveGroundTickCount = 0;
        }
    }

    public static void teleportEntity(Player playerIn, HitResult rayTraceResult) {
        if (rayTraceResult != null && playerIn instanceof ServerPlayer player && player.connection != null) {
            if (player.connection.getConnection().isConnected()) {
                switch (rayTraceResult.getType()) {
                case ENTITY -> player.teleportTo(
                    rayTraceResult.getLocation().x,
                    rayTraceResult.getLocation().y,
                    rayTraceResult.getLocation().z
                );
                case BLOCK -> {
                    double hitx = rayTraceResult.getLocation().x;
                    double hity = rayTraceResult.getLocation().y;
                    double hitz = rayTraceResult.getLocation().z;
                    switch (((BlockHitResult) rayTraceResult).getDirection()) {
                    case DOWN -> hity -= 2.0;
                    case UP -> {
                    }
                    case NORTH -> hitz -= 0.5;
                    case SOUTH -> hitz += 0.5;
                    case WEST -> hitx -= 0.5;
                    case EAST -> hitx += 0.5;
                    }
                    player.teleportTo(hitx, hity, hitz);
                }
                default -> {
                }
                }
            }
        }
    }
}
