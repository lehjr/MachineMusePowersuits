package lehjr.powersuits.common.entity;

import lehjr.numina.common.capabilities.inventory.modechanging.IModeChangingItem;
import lehjr.numina.common.capabilities.module.powermodule.IPowerModule;
import lehjr.numina.common.constants.ModuleProperties;
import lehjr.numina.common.registration.NuminaCapabilities;
import lehjr.powersuits.common.constants.MPSConstants;
import lehjr.powersuits.common.constants.MPSRegistryNames;
import lehjr.powersuits.common.registration.MPSEntities;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.ThrowableProjectile;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.common.IShearable;

import java.util.List;
import java.util.Random;

public class SpinningBladeEntity extends ThrowableProjectile {
    public static final int SIZE = 24;
    public static final float DEGREES_FROM_RADIANS = (float) Math.toDegrees(1);

    public double damage;
    public ItemStack shootingItem = ItemStack.EMPTY;

    public SpinningBladeEntity(EntityType<? extends ThrowableProjectile> entityType, Level level) {
        super(entityType, level);
        setNoGravity(true);
    }

    public SpinningBladeEntity(Level worldIn, LivingEntity shootingEntity) {
        super(MPSEntities.SPINNING_BLADE_ENTITY_TYPE.get(), worldIn);
        this.setOwner(shootingEntity);
        this.setNoGravity(true);

        if (shootingEntity instanceof Player player) {
            this.shootingItem = player.getInventory().getSelectedItem();
            IModeChangingItem mci = NuminaCapabilities.getModeChangingModularItem(this.shootingItem);

            damage = 0;
            if (mci != null) {
                int index = mci.findInstalledModule(MPSRegistryNames.BLADE_LAUNCHER_MODULE);
                if (index >= 0) {
                    IPowerModule pm = mci.getModuleCapability(mci.getStackInSlot(index));
                    if (pm != null) {
                        damage = pm.applyPropertyModifiers(ModuleProperties.BLADE_DAMAGE);
                    }
                }
            }
        }
        double speed = 1.0;

        Vec3 direction = shootingEntity.getLookAngle().normalize();
        this.setDeltaMovement(direction.multiply(speed, speed, speed));

        double r = 1;
        this.setPos(
            shootingEntity.getX(),
            shootingEntity.getY() + shootingEntity.getEyeHeight(),
            shootingEntity.getZ());

        this.setBoundingBox(new AABB(getX() - r, getY() - r, getZ() - r, getX() + r, getY() + r, getZ() + r));
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder pBuilder) {
    }

    @Override
    public void tick() {
        super.tick();
        if (this.tickCount > this.getMaxLifetime()) {
            this.discard();
        }
    }

    @Override
    protected void onHit(HitResult hitResult) {
        if (!(this.level() instanceof ServerLevel serverLevel)) {
            return;
        }

        if (hitResult.getType() == HitResult.Type.BLOCK) {
            BlockHitResult result = (BlockHitResult) hitResult;
            Block block = serverLevel.getBlockState(result.getBlockPos()).getBlock();
            if (block instanceof IShearable target && this.getOwner() instanceof Player player) {
                if (target.isShearable(player, this.shootingItem, serverLevel, result.getBlockPos())) {
                    List<ItemStack> drops = target.onSheared(player, this.shootingItem, serverLevel, result.getBlockPos());
                    Random rand = new Random();

                    for (ItemStack stack : drops) {
                        float f = 0.7F;
                        double d = rand.nextFloat() * f + (1.0F - f) * 0.5D;
                        double d1 = rand.nextFloat() * f + (1.0F - f) * 0.5D;
                        double d2 = rand.nextFloat() * f + (1.0F - f) * 0.5D;
                        ItemEntity entityitem = new ItemEntity(serverLevel, result.getBlockPos().getX() + d, result.getBlockPos().getY() + d1, result.getBlockPos().getZ() + d2, stack);
                        entityitem.setPickUpDelay(10);
                        serverLevel.addFreshEntity(entityitem);
                    }
                }
                serverLevel.destroyBlock(result.getBlockPos(), true);
            } else {
                this.discard();
            }
        } else if (hitResult.getType() == HitResult.Type.ENTITY && ((EntityHitResult) hitResult).getEntity() != getOwner()) {
            EntityHitResult result = (EntityHitResult) hitResult;
            Entity entity = result.getEntity();
            if (entity instanceof IShearable target && this.getOwner() instanceof Player player) {
                if (target.isShearable(player, this.shootingItem, serverLevel, entity.blockPosition())) {
                    List<ItemStack> drops = target.onSheared(player, this.shootingItem, serverLevel, entity.blockPosition());
                    Random rand = new Random();
                    for (ItemStack drop : drops) {
                        ItemEntity ent = entity.spawnAtLocation(serverLevel, drop, 1.0F);
                        if (ent != null) {
                            ent.setDeltaMovement(ent.getDeltaMovement().add(
                                (rand.nextFloat() - rand.nextFloat()) * 0.1F,
                                rand.nextFloat() * 0.05,
                                (rand.nextFloat() - rand.nextFloat()) * 0.1F
                            ));
                        }
                    }
                }
            } else {
                entity.hurtServer(serverLevel, this.damageSources().thrown(this, getOwner()), (float) damage);
            }
        }
    }

    public int getMaxLifetime() {
        return 200;
    }
}
