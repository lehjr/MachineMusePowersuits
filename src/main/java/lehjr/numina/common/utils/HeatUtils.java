package lehjr.numina.common.utils;

import lehjr.numina.common.capabilities.heat.IHeatStorage;
import lehjr.numina.common.constants.NuminaRegistryNames;
import lehjr.numina.common.registration.NuminaCapabilities;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.biome.Biome;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent;

import javax.annotation.Nonnull;
import java.util.HashMap;
import java.util.Map;

/**
 * Handler for heating and cooling.
 * Note: values can be read on either logical side, but should only be set server side
 */
public class HeatUtils {
    public record PlayerHeat(double currentHeat, double maxHeat) {}

    public static PlayerHeat getPlayerHeat(LivingEntity entity) {
        double currentHeat = 0;
        double maxHeat = 0;

        Map<EquipmentSlot, IHeatStorage> heatCapMap = getHeatCapMap(entity);
        for (Map.Entry<EquipmentSlot, IHeatStorage> entry : heatCapMap.entrySet()) {
            currentHeat += entry.getValue().getHeatStored();
            maxHeat += entry.getValue().getMaxHeatStored();
        }

        return new PlayerHeat(currentHeat, maxHeat);
    }

    public static float getEnvironmentalCooling(@Nonnull Player player) {
        if (player.isInLava()) {
            return 0.0F;
        }

        BlockPos pos = player.blockPosition();
        Biome biome = player.level().getBiome(pos).value();
        float temp = biome.getBaseTemperature();

        // Maps biome base temperature (0.0 -> 2.0) to cooling factor (1.0 -> 0.0)
        float cool = Math.max(0.0F, (2.0F - temp) / 2.0F);

        if (player.isInWater()) {
            cool += 0.5F;
        }

        // High altitude bonus
        if (pos.getY() > 128) {
            cool += 0.5F;
        }

        // Hot arid biomes (deserts/badlands) radiate heat rapidly at night
        if (!player.level().isBrightOutside() && !biome.hasPrecipitation() && temp >= 1.5F) {
            cool += 0.8F;
        }

        // Standing in active rain
        if (biome.hasPrecipitation()
            && player.level().isRaining()
            && player.level().canSeeSky(pos.above())) {
            cool += 0.2F;
        }

        return cool;
    }

    public static double coolPlayer(LivingEntity entity, double coolJoules) {
        if (entity.level().isClientSide() || !(coolJoules > 0)) {
            return 0;
        }

        double coolingLeft = coolJoules;
        if (entity instanceof Player player) {
            int size = player.getInventory().getContainerSize();
            ItemStack activeUseStack = entity.isUsingItem() ? entity.getUseItem() : ItemStack.EMPTY;

            for (int i = 0; i != size; i++) {
                if (!(coolingLeft > 0)) {
                    break;
                }
                ItemStack stack = player.getInventory().getItem(i);
                if (stack.isEmpty()) {
                    continue;
                }
                // Skip whichever stack (mainhand OR offhand) is actively being used
                if (!activeUseStack.isEmpty() && (stack == activeUseStack || ItemStack.matches(stack, activeUseStack))) {
                    continue;
                }
                coolingLeft -= coolItem(stack, coolingLeft);
            }
        } else {
            for (EquipmentSlot slot : EquipmentSlot.values()) {
                if (!(coolingLeft > 0)) {
                    break;
                }
                if (entity.isUsingItem() && entity.getUsedItemHand() == InteractionHand.MAIN_HAND && slot == EquipmentSlot.MAINHAND) {
                    continue;
                }
                if (entity.isUsingItem() && entity.getUsedItemHand() == InteractionHand.OFF_HAND && slot == EquipmentSlot.OFFHAND) {
                    continue;
                }
                coolingLeft -= coolItem(ItemUtils.getItemFromEntitySlot(entity, slot), coolingLeft);
            }
        }
        return coolJoules - coolingLeft;
    }

    /**
     * Should only be called server side
     */
    public static double heatPlayer(LivingEntity entity, double heatJoules) {
        if (entity.level().isClientSide() || !(heatJoules > 0)) {
            return 0;
        }

        double heatLeftToGive = heatJoules;
        for (EquipmentSlot slot : EquipmentSlot.values()) {
            if (!(heatLeftToGive > 0)) {
                break;
            }
            heatLeftToGive -= heatItem(ItemUtils.getItemFromEntitySlot(entity, slot), heatLeftToGive);
        }

        if (heatLeftToGive > 0) {
            entity.hurt(overheat(entity), (float) heatLeftToGive);
        }

        return heatLeftToGive;
    }

    /**
     * Heats the player's equipment and puts out player >>IF<< the equipment's
     * temperature is below the max threshold.
     */
    @SubscribeEvent
    public static void heatEntity(LivingIncomingDamageEvent event) {
        if (event.getSource().is(DamageTypeTags.IS_FIRE) && event.getEntity() instanceof Player player) {
            if (player.level().isClientSide()) {
                return;
            }

            final double originalHeatToGive = Math.round(event.getAmount());
            if (!(originalHeatToGive > 0)) {
                return;
            }
            double heatLeftToGive = originalHeatToGive;

            Map<EquipmentSlot, IHeatStorage> heatCapMap = getHeatCapMap(player);
            if (heatCapMap.isEmpty()) {
                return;
            }

            for (Map.Entry<EquipmentSlot, IHeatStorage> entry : heatCapMap.entrySet()) {
                if (!(heatLeftToGive > 0)) {
                    break;
                }
                IHeatStorage iHeatStorage = entry.getValue();
                heatLeftToGive -= iHeatStorage.receiveHeat(heatLeftToGive, false);
            }

            // If equipped modular items absorbed any heat, cancel the raw fire/lava attack
            if (originalHeatToGive - heatLeftToGive > 0) {
                event.setCanceled(true);

                if (!(heatLeftToGive > 0)) {
                    player.clearFire();
                } else {
                    player.hurt(overheat(player), (float) heatLeftToGive);
                }
            }
        }
    }

    static Map<EquipmentSlot, IHeatStorage> getHeatCapMap(LivingEntity entity) {
        Map<EquipmentSlot, IHeatStorage> capMap = new HashMap<>();
        for (EquipmentSlot slot : EquipmentSlot.values()) {
            ItemStack stack = ItemUtils.getItemFromEntitySlot(entity, slot);
            IHeatStorage cap = stack.getCapability(NuminaCapabilities.HEAT);
            if (cap != null) {
                capMap.put(slot, cap);
            }
        }
        return capMap;
    }

    public static double heatItem(ItemStack stack, double value) {
        IHeatStorage iHeatStorage = stack.getCapability(NuminaCapabilities.HEAT);
        if (iHeatStorage != null) {
            return iHeatStorage.receiveHeat(value, false);
        }
        return 0;
    }

    public static double coolItem(ItemStack stack, double value) {
        IHeatStorage iHeatStorage = stack.getCapability(NuminaCapabilities.HEAT);
        if (iHeatStorage != null) {
            return iHeatStorage.extractHeat(value, false);
        }
        return 0;
    }

    public static final ResourceKey<DamageType> OVERHEAT_DAMAGE = ResourceKey.create(Registries.DAMAGE_TYPE, NuminaRegistryNames.OVERHEAT_DAMAGE_REGANAME);

    public static DamageSource overheat(LivingEntity target) {
        return new DamageSource(target.level().registryAccess().lookupOrThrow(Registries.DAMAGE_TYPE).getOrThrow(OVERHEAT_DAMAGE));
    }
}
