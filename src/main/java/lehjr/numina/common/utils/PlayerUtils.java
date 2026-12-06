package lehjr.numina.common.utils;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import org.gradle.internal.impldep.org.eclipse.jgit.annotations.NonNull;

import javax.annotation.Nonnull;

public class PlayerUtils {
    public static void resetFloatKickTicks(Player player) {
        if (player instanceof ServerPlayer) {
            ((ServerPlayer) player).connection.aboveGroundTickCount = 0;
        }
    }

    public static void teleportEntity(Player Player, HitResult rayTraceResult) {
        if (Player instanceof ServerPlayer player) {
            if (player.connection.getConnection().isConnected()) {
                switch (rayTraceResult.getType()) {
                    case ENTITY:
                        player.teleportTo(rayTraceResult.getLocation().x, rayTraceResult.getLocation().y, rayTraceResult.getLocation().z);
                        break;
                    case BLOCK:
                        double hitx = rayTraceResult.getLocation().x;
                        double hity = rayTraceResult.getLocation().y;
                        double hitz = rayTraceResult.getLocation().z;
                        switch (((BlockHitResult)rayTraceResult).getDirection()) {
                            case DOWN: // Bottom
                                hity -= 2;
                                break;
                            case UP: // Top
                                // hity += 1;
                                break;
                            case NORTH: // North
                                hitx -= 0.5;
                                break;
                            case SOUTH: // South
                                hitx += 0.5;
                                break;
                            case WEST: // West
                                hitz += 0.5;
                                break;
                            case EAST: // East
                                hitz -= 0.5;
                                break;
                        }

                        player.teleportTo(hitx, hity, hitz);
                        break;
                    default:
                        break;

                }
            }
        }
    }

    public static float getPlayerCoolingBasedOnMaterial(@NonNull Player player) {
        Level level = player.level();
        if (player.isInLava()) {
            return 0;
        }

        Holder<Biome> biomeHolder = level.getBiome(player.blockPosition());
        Biome biome = biomeHolder.value();

        // Algorithm that returns a value from 0.0 -> 1.0. Biome base temperature is from 0.0 -> 2.0
        float cool = (2.0F - biome.getBaseTemperature()) / 2.0F;

        if (player.isInWater()) {
            cool += 0.5F;
        }

        // If high in the air, increase cooling
        if (player.getBlockY() > 128) {
            cool += 0.5F;
        }

        // If nighttime and in a hot dry biome (desert/badlands), increase cooling
        if (level.isDarkOutside() && !biome.hasPrecipitation() && biome.getBaseTemperature() >= 1.5F) {
            cool += 0.8F;
        }

        // Check for rain and if player is in the rain
        if (biome.hasPrecipitation()
            && level.isRaining()
            && level.canSeeSky(player.blockPosition().above())) {
            cool += 0.2F;
        }
        return cool;
    }
}
