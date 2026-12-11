package lehjr.powersuits.common.item.module.weapon;

import lehjr.numina.common.capabilities.inventory.modechanging.IModeChangingItem;
import lehjr.numina.common.capabilities.module.chargable.IChargeableModule;
import lehjr.numina.common.capabilities.module.powermodule.ModuleCategory;
import lehjr.numina.common.capabilities.module.powermodule.ModuleTarget;
import lehjr.numina.common.capabilities.module.rightclick.IRightClickModule;
import lehjr.numina.common.capabilities.module.tickable.PlayerTickModule;
import lehjr.numina.common.constants.ModuleProperties;
import lehjr.numina.common.registration.NuminaCapabilities;
import lehjr.numina.common.utils.ElectricItemUtils;
import lehjr.numina.common.utils.HeatUtils;
import lehjr.numina.common.utils.MathUtils;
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
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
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
import org.jspecify.annotations.Nullable;

public class SonicWeaponModule extends AbstractPowerModule {
    public static final String TAG_TARGET_ID = "sonicTargetId";
    public static final String TAG_CHARGE_TICKS = "sonicChargeTicks";
    public static final int MAX_CHARGE_TICKS = 60;
    public static final int MIN_CHARGE_TICKS = 15;
    public static final double RANGE = 28.0;

    public SonicWeaponModule(Properties properties) {
        super(properties);
    }

    @Override
    public int getUseDuration(ItemStack stack, LivingEntity entity) {
        return MAX_CHARGE_TICKS;
    }

    public static class RightClickie extends PlayerTickModule implements IRightClickModule, IChargeableModule {
        public RightClickie(ItemStack module) {
            super(module, ModuleCategory.WEAPON, ModuleTarget.TOOLONLY);
            addBaseProperty(ModuleProperties.ENERGY_PER_TICK, WeaponModuleConfig.sonicWeaponEnergyPerTickBase, "FE");
            addBaseProperty(ModuleProperties.TOTAL_IMPULSE, WeaponModuleConfig.sonicWeaponTotalImpulseBase, "Ns");
            addBaseProperty(ModuleProperties.HEAT_EMISSION, WeaponModuleConfig.sonicWeaponHeatEmissionBase, "");
            addTradeoffProperty(ModuleProperties.AMPERAGE, ModuleProperties.ENERGY_PER_TICK, WeaponModuleConfig.sonicWeaponEnergyPerTickAmperageMultiplier, "FE");
            addTradeoffProperty(ModuleProperties.AMPERAGE, ModuleProperties.TOTAL_IMPULSE, WeaponModuleConfig.sonicWeaponTotalImpulseAmperageMultiplier, "Ns");
            addTradeoffProperty(ModuleProperties.AMPERAGE, ModuleProperties.HEAT_EMISSION, WeaponModuleConfig.sonicWeaponHeatEmissionAmperageMultiplier, "");
        }

        @Override
        public float getChargePercent(ItemStack host, LivingEntity user) {
            int chargeTicks = TagUtils.getModuleInt(getModule(), TAG_CHARGE_TICKS);
            return chargeTicks > 0 ? Math.min(chargeTicks, (float) MAX_CHARGE_TICKS) / MAX_CHARGE_TICKS : 0.0F;
        }

        @Override
        public boolean onPlayerTickActive(Player player, Level level, ItemStack host, int moduleIndex) {
            int targetId = TagUtils.getModuleInt(getModule(), TAG_TARGET_ID);
            int chargeTicks = TagUtils.getModuleInt(getModule(), TAG_CHARGE_TICKS);

            if (targetId <= 0 && chargeTicks <= 0) {
                return false;
            }

            if (level.isClientSide()) {
                return false;
            }

            IModeChangingItem mci = NuminaCapabilities.getModeChangingModularItem(host);
            boolean isHoldingActive = player.isUsingItem()
                && mci != null
                && mci.getActiveMode() == moduleIndex;

            Entity targetEntity = level.getEntity(targetId);
            if (!isHoldingActive
                || !(targetEntity instanceof LivingEntity target)
                || !target.isAlive()
                || player.distanceToSqr(target) > RANGE * RANGE
                || !player.hasLineOfSight(target)
                || ElectricItemUtils.getPlayerEnergy(player) < getEnergyUsage()) {
                clearTargetState();
                return true;
            }

            ElectricItemUtils.drainPlayerEnergy(player, getEnergyUsage(), false);
            HeatUtils.heatPlayer(player, applyPropertyModifiers(ModuleProperties.HEAT_EMISSION) * 0.25);

            int nextTicks = Math.min(MAX_CHARGE_TICKS, chargeTicks + 1);
            if (nextTicks % 10 == 1 && level instanceof ServerLevel serverLevel) {
                float pitch = 0.8F + 0.6F * ((float) nextTicks / MAX_CHARGE_TICKS);
                serverLevel.playSound(null, player.blockPosition(), SoundEvents.GUARDIAN_ATTACK, SoundSource.PLAYERS, 0.7F, pitch);
            }

            this.module = TagUtils.setModuleInt(getModule(), TAG_CHARGE_TICKS, nextTicks);
            return true;
        }

        @Override
        public boolean onPlayerTickInactive(Player player, Level level, ItemStack host, int moduleIndex) {
            int targetId = TagUtils.getModuleInt(getModule(), TAG_TARGET_ID);
            int chargeTicks = TagUtils.getModuleInt(getModule(), TAG_CHARGE_TICKS);
            if (targetId > 0 || chargeTicks > 0) {
                clearTargetState();
                return true;
            }
            return false;
        }

        @Override
        public InteractionResult use(ItemStack host, Level level, Player player, InteractionHand hand) {
            if (hand != InteractionHand.MAIN_HAND) {
                return InteractionResult.PASS;
            }
            IModeChangingItem mci = NuminaCapabilities.getModeChangingModularItem(host);
            if (mci == null) {
                return InteractionResult.PASS;
            }

            if (ElectricItemUtils.getPlayerEnergy(player) <= getEnergyUsage()) {
                return InteractionResult.FAIL;
            }

            LivingEntity target = findTarget(player, RANGE);
            if (target == null) {
                return InteractionResult.FAIL;
            }

            if (!level.isClientSide()) {
                int moduleIndex = mci.findInstalledModule(getModule());
                if (mci.isSlotValid(moduleIndex)) {
                    ItemStack updated = TagUtils.setModuleInt(getModule(), TAG_TARGET_ID, target.getId());
                    updated = TagUtils.setModuleInt(updated, TAG_CHARGE_TICKS, 1);
                    mci.updateModuleInSlot(moduleIndex, updated);
                    player.setItemSlot(hand.asEquipmentSlot(), mci.getModularItemStack());
                }
                level.playSound(null, player.blockPosition(), SoundEvents.GUARDIAN_ATTACK, SoundSource.PLAYERS, 0.8F, 0.8F);
            }

            player.startUsingItem(hand);
            return InteractionResult.CONSUME;
        }

        @Override
        public void releaseUsing(ItemStack host, Level level, LivingEntity livingEntity, int timeLeft) {
            if (!(livingEntity instanceof Player player) || level.isClientSide()) {
                return;
            }
            IModeChangingItem mci = NuminaCapabilities.getModeChangingModularItem(host);
            if (mci == null) {
                return;
            }

            int moduleIndex = mci.findInstalledModule(getModule());
            int targetId = TagUtils.getModuleInt(getModule(), TAG_TARGET_ID);
            int chargeTicks = TagUtils.getModuleInt(getModule(), TAG_CHARGE_TICKS);

            if (targetId > 0 && chargeTicks >= MIN_CHARGE_TICKS && level instanceof ServerLevel serverLevel) {
                Entity target = level.getEntity(targetId);
                if (target instanceof LivingEntity livingTarget && livingTarget.isAlive()) {
                    fireSonicBlast(player, serverLevel, livingTarget, (float) chargeTicks / MAX_CHARGE_TICKS);
                }
            }

            if (mci.isSlotValid(moduleIndex)) {
                ItemStack cleared = TagUtils.setModuleInt(getModule(), TAG_TARGET_ID, -1);
                cleared = TagUtils.setModuleInt(cleared, TAG_CHARGE_TICKS, 0);
                mci.updateModuleInSlot(moduleIndex, cleared);
                player.setItemSlot(player.getUsedItemHand().asEquipmentSlot(), mci.getModularItemStack());
            }
        }

        @Override
        public ItemStack finishUsingItem(ItemStack host, Level level, LivingEntity livingEntity) {
            if (livingEntity instanceof Player player) {
                IModeChangingItem mci = NuminaCapabilities.getModeChangingModularItem(host);
                if (mci != null && !level.isClientSide()) {
                    int moduleIndex = mci.findInstalledModule(getModule());
                    int targetId = TagUtils.getModuleInt(getModule(), TAG_TARGET_ID);
                    if (targetId > 0 && level instanceof ServerLevel serverLevel) {
                        Entity target = level.getEntity(targetId);
                        if (target instanceof LivingEntity livingTarget && livingTarget.isAlive()) {
                            fireSonicBlast(player, serverLevel, livingTarget, 1.0F);
                        }
                    }
                    if (mci.isSlotValid(moduleIndex)) {
                        ItemStack cleared = TagUtils.setModuleInt(getModule(), TAG_TARGET_ID, -1);
                        cleared = TagUtils.setModuleInt(cleared, TAG_CHARGE_TICKS, 0);
                        mci.updateModuleInSlot(moduleIndex, cleared);
                        player.setItemSlot(player.getUsedItemHand().asEquipmentSlot(), mci.getModularItemStack());
                    }
                }
            }
            return host;
        }

        private void fireSonicBlast(Player player, ServerLevel serverLevel, LivingEntity target, float chargeScale) {
            float clampedScale = (float) MathUtils.clampDouble(chargeScale, 0.25, 1.0);
            float damage = (float) ((applyPropertyModifiers(ModuleProperties.TOTAL_IMPULSE) / 100.0) * clampedScale);
            double knockback = (damage / 16.0) * clampedScale;
            Vec3 start = player.getEyePosition(1.0F);
            Vec3 end = target.getPosition(1.0F).add(0.0, target.getBbHeight() * 0.5, 0.0);
            Vec3 delta = end.subtract(start);
            double dist = delta.length();
            Vec3 dir = dist > 1.0E-6 ? delta.scale(1.0 / dist) : player.getLookAngle();
            // Sonic boom particles along the beam path
            int steps = Math.min((int) Math.ceil(dist), 32);
            for (int i = 1; i <= steps; i++) {
                Vec3 pos = start.add(dir.scale((dist * i) / steps));
                serverLevel.sendParticles(ParticleTypes.SONIC_BOOM, pos.x, pos.y, pos.z, 1, 0.0, 0.0, 0.0, 0.0);
            }
            serverLevel.playSound(null, player.blockPosition(), SoundEvents.WARDEN_SONIC_BOOM, SoundSource.PLAYERS, 1.2F, 1.1F);
            if (target.hurtServer(serverLevel, player.damageSources().sonicBoom(player), damage)) {
                target.push(dir.x * knockback, Math.max(0.15, Math.abs(dir.y) + 0.2) * knockback, dir.z * knockback);
                target.addEffect(new MobEffectInstance(MobEffects.SLOWNESS, (int) (60 * clampedScale), 1));
            }
            HeatUtils.heatPlayer(player, applyPropertyModifiers(ModuleProperties.HEAT_EMISSION) * 2.0 * clampedScale);
        }

        private void clearTargetState() {
            this.module = TagUtils.setModuleInt(getModule(), TAG_TARGET_ID, -1);
            this.module = TagUtils.setModuleInt(getModule(), TAG_CHARGE_TICKS, 0);
        }

        @Nullable
        public static LivingEntity findTarget(Player player, double maxRange) {
            Vec3 eyePos = player.getEyePosition(1.0F);
            Vec3 lookVec = player.getViewVector(1.0F);
            Vec3 endPos = eyePos.add(lookVec.scale(maxRange));
            HitResult blockHit = player.pick(maxRange, 1.0F, false);
            double effectiveRangeSq = maxRange * maxRange;
            if (blockHit.getType() != HitResult.Type.MISS) {
                effectiveRangeSq = blockHit.getLocation().distanceToSqr(eyePos);
            }
            AABB searchBox = player.getBoundingBox().expandTowards(lookVec.scale(maxRange)).inflate(1.25);
            EntityHitResult entityHit = ProjectileUtil.getEntityHitResult(
                player,
                eyePos,
                endPos,
                searchBox,
                entity -> entity instanceof LivingEntity && !entity.isSpectator() && entity.isPickable(),
                effectiveRangeSq
            );
            if (entityHit != null && entityHit.getEntity() instanceof LivingEntity living) {
                return living;
            }
            return null;
        }

        @Override
        public int getTier() {
            return 3;
        }

        @Override
        public String getModuleGroup() {
            return "";
        }

        @Override
        public boolean isAllowed() {
            return WeaponModuleConfig.sonicWeaponIsAllowed;
        }

        @Override
        public double getEnergyUsage() {
            return applyPropertyModifiers(ModuleProperties.ENERGY_PER_TICK);
        }
    }
}
