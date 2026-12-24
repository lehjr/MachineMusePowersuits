package lehjr.powersuits.common.item.module.environmental;

import lehjr.numina.common.capabilities.module.powermodule.ModuleCategory;
import lehjr.numina.common.capabilities.module.powermodule.ModuleTarget;
import lehjr.numina.common.capabilities.module.tickable.PlayerTickModule;
import lehjr.numina.common.constants.ModuleProperties;
import lehjr.numina.common.utils.ElectricItemUtils;
import lehjr.powersuits.common.config.module.EnvironmentalModuleConfig;
import lehjr.powersuits.common.item.module.AbstractPowerModule;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;

public class MagnetModule extends AbstractPowerModule {
    public MagnetModule(Properties properties) {
        super(properties);
    }

    public static class Ticker extends PlayerTickModule {
        public Ticker(ItemStack module) {
            super(module, ModuleCategory.SPECIAL, ModuleTarget.TORSOONLY);
            addBaseProperty(ModuleProperties.RADIUS, EnvironmentalModuleConfig.magnetModuleRadiusBase, "m");
            addBaseProperty(ModuleProperties.ENERGY_CONSUMPTION, EnvironmentalModuleConfig.magnetModuleEnergyConsumptionBase, "FE");
            addTradeoffProperty(ModuleProperties.RADIUS, ModuleProperties.ENERGY_CONSUMPTION, EnvironmentalModuleConfig.magnetModuleEnergyConsumptionRadiusMultiplier);
            addIntTradeoffProperty(ModuleProperties.RADIUS, ModuleProperties.RADIUS, EnvironmentalModuleConfig.magnetModuleRadiusMultiplier, "m", 1, 0);
        }

        @Override
        public int getTier() {
            return 1;
        }

        @Override
        public boolean isAllowed() {
            return EnvironmentalModuleConfig.magnetModuleIsAllowed;
        }

        @Override
        public boolean onPlayerTickActive(Player player, Level level, ItemStack stack, int moduleIndex) {
            double energyUsage = getEnergyUsage();
            if (Double.compare(ElectricItemUtils.getPlayerEnergy(player), energyUsage) == 1) {
                boolean isServerSide = !level.isClientSide();

                if ((level.getGameTime() % 20) == 0 && isServerSide) {
                    ElectricItemUtils.drainPlayerEnergy(player, energyUsage, false);
                }

                int range = (int) applyPropertyModifiers(ModuleProperties.RADIUS);
                AABB bounds = player.getBoundingBox().inflate(range);

                for (ItemEntity e : level.getEntitiesOfClass(ItemEntity.class, bounds)) {
                    if (e.isAlive() && !e.getItem().isEmpty() && !e.hasPickUpDelay()) {
                        if (isServerSide) {
                            double dx = player.getX() - e.getX();
                            double dy = (player.getY() + 0.5D) - e.getY();
                            double dz = player.getZ() - e.getZ();

                            double length = Math.sqrt(dx * dx + dy * dy + dz * dz);
                            if (Double.compare(length, 1.0E-4D) == 1) {
                                double pullSpeed = 0.65D;
                                double vx = (dx / length) * pullSpeed + player.getDeltaMovement().x;
                                double vy = (dy / length) * pullSpeed + player.getDeltaMovement().y * 0.1D;
                                double vz = (dz / length) * pullSpeed + player.getDeltaMovement().z;

                                e.setDeltaMovement(vx, vy, vz);
                                e.needsSync = true;
                                if (e.horizontalCollision) {
                                    e.setDeltaMovement(e.getDeltaMovement().add(0, 0.35D, 0));
                                }
                            }
                        } else if (level.getRandom().nextInt(20) == 0) {
                            float pitch = 0.85F - level.getRandom().nextFloat() * 0.3F;
                            level.playLocalSound(e.getX(), e.getY(), e.getZ(), SoundEvents.ENDERMAN_TELEPORT, SoundSource.PLAYERS, 0.6F, pitch, true);
                        }
                    }
                }
            }
            return false;
        }

        @Override
        public double getEnergyUsage() {
            return applyPropertyModifiers(ModuleProperties.ENERGY_CONSUMPTION);
        }
    }
}
