package lehjr.powersuits.common.item.module.weapon;

import lehjr.numina.common.capabilities.module.powermodule.ModuleCategory;
import lehjr.numina.common.capabilities.module.powermodule.ModuleTarget;
import lehjr.numina.common.capabilities.module.rightclick.IRightClickModule;
import lehjr.numina.common.capabilities.module.tickable.PlayerTickModule;
import lehjr.numina.common.utils.ElectricItemUtils;
import lehjr.numina.common.utils.HeatUtils;
import lehjr.numina.common.utils.TagUtils;
import lehjr.powersuits.common.config.module.WeaponModuleConfig;
import lehjr.powersuits.common.constants.MPSConstants;
import lehjr.powersuits.common.item.module.AbstractPowerModule;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;

import javax.annotation.Nonnull;
import org.jspecify.annotations.Nullable;

public class RailgunModule extends AbstractPowerModule {

    public RailgunModule(Properties properties) {
        super(properties);
    }

    public static class Ticker extends PlayerTickModule implements IRightClickModule {

        public Ticker(ItemStack module) {
            super(module, ModuleCategory.WEAPON, ModuleTarget.TOOLONLY);
            addBaseProperty(MPSConstants.TOTAL_IMPULSE, WeaponModuleConfig.railgunTotalImpulseBase, "Ns");
            addBaseProperty(MPSConstants.ENERGY_CONSUMPTION, WeaponModuleConfig.railgunEnergyConsumptionBase, "FE");
            addBaseProperty(MPSConstants.HEAT_EMISSION, WeaponModuleConfig.railgunHeatEmissionBase, "");
            addTradeoffProperty(MPSConstants.VOLTAGE, MPSConstants.TOTAL_IMPULSE, WeaponModuleConfig.railgunTotalImpulseVoltageMultiplier);
            addTradeoffProperty(MPSConstants.VOLTAGE, MPSConstants.ENERGY_CONSUMPTION, WeaponModuleConfig.railgunEnergyConsumptionVoltageMultiplier);
            addTradeoffProperty(MPSConstants.VOLTAGE, MPSConstants.HEAT_EMISSION, WeaponModuleConfig.railgunHeatEmissionVoltageMultiplier);
        }

        @Override
        public boolean onPlayerTickActive(Player player, Level level, @Nonnull ItemStack itemStackIn, int moduleIndex) {
            return onPlayerTickInactive(player, level, itemStackIn,  moduleIndex);
        }

        @Override
        public boolean onPlayerTickInactive(Player player, Level level, @NotNull ItemStack itemStackIn, int moduleIndex) {
            double timer = TagUtils.getModularItemDouble(itemStackIn, MPSConstants.COOLDOWN_TIMER);
            if (timer > 0) {
                TagUtils.setModularItemDouble(itemStackIn, MPSConstants.COOLDOWN_TIMER, timer - 1 > 0 ? timer - 1 : 0);
                return true;
            }
            return false;
        }

        @Override
        public InteractionResult use(ItemStack itemStack, Level level, Player player, InteractionHand hand) {
            if (hand == InteractionHand.MAIN_HAND) {
                double range = 200;
                double timer = TagUtils.getModularItemDouble(itemStack, MPSConstants.COOLDOWN_TIMER);
                double energyConsumption = getEnergyUsage();
                if (ElectricItemUtils.getPlayerEnergy(player) > energyConsumption && timer == 0) {
                    HitResult hitResult = rayTrace(player, range);
                    float damage = (float) (applyPropertyModifiers(MPSConstants.TOTAL_IMPULSE) / 100.0);
                    double knockback = damage / 20.0;
                    Vec3 lookVec = player.getLookAngle();

                    if (level instanceof ServerLevel serverLevel) {
                        ElectricItemUtils.drainPlayerEnergy(player, (int) energyConsumption, false);
                        TagUtils.setModularItemDouble(itemStack, MPSConstants.COOLDOWN_TIMER, 15);
                        HeatUtils.heatPlayer(player, applyPropertyModifiers(MPSConstants.HEAT_EMISSION));

                        if (hitResult != null) {
                            switch (hitResult.getType()) {
                            case MISS -> serverLevel.playSound(null, player.blockPosition(), SoundEvents.ARROW_SHOOT, SoundSource.PLAYERS, 0.5F, 0.4F / ((float) Math.random() * 0.4F + 0.8F));
                            case BLOCK -> {
                                drawParticleStreamTo(player, serverLevel, hitResult.getLocation().x, hitResult.getLocation().y, hitResult.getLocation().z);
                                serverLevel.playSound(null, player.blockPosition(), SoundEvents.GENERIC_EXPLODE.value(), SoundSource.PLAYERS, 0.5F, 0.4F / ((float) Math.random() * 0.4F + 0.8F));
                            }
                            case ENTITY -> {
                                drawParticleStreamTo(player, serverLevel, hitResult.getLocation().x, hitResult.getLocation().y, hitResult.getLocation().z);
                                serverLevel.playSound(null, player.blockPosition(), SoundEvents.GENERIC_EXPLODE.value(), SoundSource.PLAYERS, 0.5F, 0.4F / ((float) Math.random() * 0.4F + 0.8F));
                                if (hitResult instanceof EntityHitResult entityHitResult) {
                                    Entity entity = entityHitResult.getEntity();
                                    if (entity instanceof LivingEntity livingEntity) {
                                        DamageSource damageSource = player.damageSources().playerAttack(player);
                                        if (livingEntity.hurtServer(serverLevel, damageSource, (int) damage)) {
                                            livingEntity.push(lookVec.x * knockback, Math.abs(lookVec.y + 0.2f) * knockback, lookVec.z * knockback);
                                        }
                                    }
                                }
                            }
                            }
                        }
                    }

                    if (hitResult != null) {
                        player.push(-lookVec.x * knockback, Math.abs(-lookVec.y + 0.2f) * knockback, -lookVec.z * knockback);
                    }
                }
                player.startUsingItem(hand);
                return InteractionResult.SUCCESS;
            }
            return InteractionResult.PASS;
        }
        @Override
        public int getTier() {
            return 2;
        }

        @Override
        public String getModuleGroup() {
            return "";
        }

        @Override
        public boolean isAllowed() {
            return WeaponModuleConfig.railgunIsAllowed;
        }

        @Override
        public void releaseUsing(ItemStack stack, Level levelIn, LivingEntity entityLiving, int timeLeft) {
            IRightClickModule.super.releaseUsing(stack, levelIn, entityLiving, timeLeft);
        }

        @Override
        public double getEnergyUsage() {
            return applyPropertyModifiers(MPSConstants.ENERGY_CONSUMPTION);
        }

        @Nullable
        public HitResult rayTrace(Player player, double attackRange) {
            float pPartialTicks = 1.0F;
            HitResult hitResult = null;

            double pickRange = player.getPickRadius();
            Vec3 eyePositionVec = player.getEyePosition(pPartialTicks);
            double range;
            range = Math.max(pickRange, attackRange);
            pickRange = range;
            hitResult = player.pick(range, pPartialTicks, false);
            range *= range;
            if (hitResult.getType() != HitResult.Type.MISS) { // Add != MISS to ensure Attack Range is not clamped at the value of Reach Distance.
                range = hitResult.getLocation().distanceToSqr(eyePositionVec);
            }

            Vec3 viewVector = player.getViewVector(1.0F);
            Vec3 vec32 = eyePositionVec.add(viewVector.x * pickRange, viewVector.y * pickRange, viewVector.z * pickRange);
            AABB aabb = player.getBoundingBox().expandTowards(viewVector.scale(pickRange)).inflate(1.0D, 1.0D, 1.0D);
            EntityHitResult entityhitresult = ProjectileUtil.
                    getEntityHitResult(player, eyePositionVec, vec32, aabb,
                            (entity) -> !entity.isSpectator() && entity.isPickable(), range);

            if (entityhitresult != null && entityhitresult.getEntity() instanceof LivingEntity) {
                Vec3 entityHitLocation = entityhitresult.getLocation();
                double d2 = eyePositionVec.distanceToSqr(entityHitLocation);
                if (d2 < range) {
                    hitResult = entityhitresult;
                }
            }
            return hitResult;
        }

        public void drawParticleStreamTo(Player source, Level level, double x, double y, double z) {
            Vec3 direction = source.getLookAngle().normalize();
            double xoffset = 1.3f;
            double yoffset = -.2;
            double zoffset = 0.3f;
            Vec3 horzdir = direction.normalize();
            horzdir = new Vec3(horzdir.x, 0, horzdir.z);
            horzdir = horzdir.normalize();
            double cx = source.position().x + direction.x * xoffset - direction.y * horzdir.x * yoffset - horzdir.z * zoffset;
            double cy = source.position().y + source.getEyeHeight() + direction.y * xoffset + (1 - Math.abs(direction.y)) * yoffset;
            double cz = source.position().z + direction.z * xoffset - direction.y * horzdir.z * yoffset + horzdir.x * zoffset;
            double dx = x - cx;
            double dy = y - cy;
            double dz = z - cz;
            double ratio = Math.sqrt(dx * dx + dy * dy + dz * dz);

            while (Math.abs(cx - x) > Math.abs(dx / ratio)) {
                level.addParticle(ParticleTypes.MYCELIUM, cx, cy, cz, 0.0D, 0.0D, 0.0D);
                cx += dx * 0.1 / ratio;
                cy += dy * 0.1 / ratio;
                cz += dz * 0.1 / ratio;
            }
        }
    }

    @Override
    public int getUseDuration(ItemStack stack, LivingEntity entity) {
        return 25;
    }
}
