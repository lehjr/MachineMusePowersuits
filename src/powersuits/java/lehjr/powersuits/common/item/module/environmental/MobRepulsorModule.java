package lehjr.powersuits.common.item.module.environmental;

import lehjr.numina.common.capabilities.module.powermodule.ModuleCategory;
import lehjr.numina.common.capabilities.module.powermodule.ModuleTarget;
import lehjr.numina.common.capabilities.module.tickable.PlayerTickModule;
import lehjr.numina.common.constants.ModuleProperties;
import lehjr.numina.common.utils.ElectricItemUtils;
import lehjr.powersuits.common.config.module.EnvironmentalModuleConfig;
import lehjr.powersuits.common.item.module.AbstractPowerModule;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.boss.enderdragon.EnderDragon;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public class MobRepulsorModule extends AbstractPowerModule {
    public MobRepulsorModule(Properties properties) {
        super(properties);
    }

    public static class Ticker extends PlayerTickModule {
        public Ticker(ItemStack module) {
            super(module, ModuleCategory.ENVIRONMENTAL, ModuleTarget.TORSOONLY);
            addBaseProperty(ModuleProperties.ENERGY_CONSUMPTION, EnvironmentalModuleConfig.mobReulsorModuleEnergyConsumptionBase, "FE");
        }

        @Override
        public int getTier() {
            return 1;
        }

        @Override
        public boolean isAllowed() {
            return EnvironmentalModuleConfig.mobRepulsorModuleIsAllowed;
        }

        @Override
        public double getEnergyUsage() {
            return applyPropertyModifiers(ModuleProperties.ENERGY_CONSUMPTION);
        }

        @Override
        public boolean onPlayerTickActive(Player player, Level level, ItemStack item, int moduleIndex) {
            if (level.isClientSide()) {
                return false;
            }
            double energyConsumption = getEnergyUsage();
            if (Double.compare(ElectricItemUtils.getPlayerEnergy(player), energyConsumption) == 1) {
                if (level.getGameTime() % 20 == 0) {
                    ElectricItemUtils.drainPlayerEnergy(player, energyConsumption, false);
                }
                repulse(level, player);
            }
            return false;
        }

        public void repulse(Level world, Player player) {
            AABB area = player.getBoundingBox().inflate(5.0D);
            for (Entity entity : world.getEntities(player, area, e -> (e instanceof Mob || e instanceof Projectile) && !(e instanceof EnderDragon))) {
                push(entity, player);
            }
        }

        private void push(Entity entity, Player player) {
            Vec3 diff = entity.position().subtract(player.position());
            double dist = diff.horizontalDistance();
            double pushX = Double.compare(dist, 1e-4D) == 1 ? (diff.x / dist) * 0.22D : 0.22D;
            double pushZ = Double.compare(dist, 1e-4D) == 1 ? (diff.z / dist) * 0.22D : 0.0D;
            Vec3 motion = entity.getDeltaMovement();
            entity.setDeltaMovement(motion.x + pushX, Math.max(motion.y, 0.12D), motion.z + pushZ);
            entity.needsSync = true;
        }
    }
}
