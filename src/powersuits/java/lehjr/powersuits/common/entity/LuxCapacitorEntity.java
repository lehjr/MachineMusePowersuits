package lehjr.powersuits.common.entity;

import lehjr.numina.common.math.Color;
import lehjr.powersuits.common.block.LuxCapacitorBlock;
import lehjr.powersuits.common.blockentity.LuxCapacitorBlockEntity;
import lehjr.powersuits.common.registration.MPSBlocks;
import lehjr.powersuits.common.registration.MPSEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.ThrowableProjectile;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.entity.IEntityWithComplexSpawn;
import org.jetbrains.annotations.Nullable;

public class LuxCapacitorEntity extends ThrowableProjectile implements IEntityWithComplexSpawn {
    private static final EntityDataAccessor<Integer> COLOR = SynchedEntityData.defineId(LuxCapacitorEntity.class, EntityDataSerializers.INT);

    public LuxCapacitorEntity(EntityType<? extends LuxCapacitorEntity> entityType, Level world) {
        super(entityType, world);
        this.setNoGravity(true);
    }

    public LuxCapacitorEntity(Level level, LivingEntity shootingEntity, Color color) {
        super(MPSEntities.LUX_CAPACITOR_ENTITY_TYPE.get(), level);
        this.setOwner(shootingEntity);
        this.setUpEntity(shootingEntity, color);
    }

    public void setColor(Color color) {
        if (color == null) {
            color = LuxCapacitorBlock.defaultColor;
        }
        this.entityData.set(COLOR, color.getARGBInt());
    }

    public Color getColor() {
        return Color.fromARGB(this.entityData.get(COLOR));
    }

    public void setUpEntity(LivingEntity shootingEntity, Color color) {
        this.setNoGravity(true);
        setColor(color);
        Vec3 direction = shootingEntity.getLookAngle().normalize();
        double speed = 1.0;
        double radius = 0.4375;

        double xPos = shootingEntity.getX();
        double yPos = shootingEntity.getEyeY() - 0.1D;
        double zPos = shootingEntity.getZ();

        this.setPos(xPos, yPos, zPos);
        this.setDeltaMovement(direction.x * speed, direction.y * speed, direction.z * speed);
        this.setBoundingBox(new AABB(getX() - radius, getY() - 0.0625, getZ() - radius, getX() + radius, getY() + 0.0625, getZ() + radius));
    }

    @Nullable
    BlockPlaceContext getUseContext(BlockHitResult hitResult) {
        if (this.getOwner() instanceof Player player) {
            return new BlockPlaceContext(
                new UseOnContext(
                    player,
                    player.getUsedItemHand(),
                    hitResult));
        }
        return null;
    }

    @Override
    protected void onHit(HitResult hitResult) {
        if (this.level().isClientSide()) {
            return;
        }

        if (!(this.getOwner() instanceof Player)) {
            this.remove(RemovalReason.DISCARDED);
            return;
        }

        if (this.isAlive() && hitResult.getType() == HitResult.Type.BLOCK) {
            BlockHitResult blockRayTrace = (BlockHitResult) hitResult;
            place(blockRayTrace);
        }
        this.remove(RemovalReason.DISCARDED);
    }

    public boolean place(BlockHitResult blockRayTrace) {
        Direction dir = blockRayTrace.getDirection().getOpposite();
        int x = blockRayTrace.getBlockPos().getX() - dir.getStepX();
        int y = blockRayTrace.getBlockPos().getY() - dir.getStepY();
        int z = blockRayTrace.getBlockPos().getZ() - dir.getStepZ();
        BlockPos blockPos = new BlockPos(x, y, z);

        BlockPlaceContext context = getUseContext(blockRayTrace);
        if (context == null) {
            return false;
        }

        BlockState blockstateToSet = MPSBlocks.LUX_CAPACITOR_BLOCK.get().getStateForPlacement(context);
        if (blockstateToSet == null) {
            return false;
        } else if (!level().setBlock(blockPos, blockstateToSet, Block.UPDATE_ALL)) {
            return false;
        } else {
            Level level = level();
            Player player = (Player) this.getOwner();
            BlockState blockstateCurrent = level.getBlockState(blockPos);

            if (blockstateCurrent.is(blockstateToSet.getBlock())) {
                this.updateCustomBlockEntityTag(level, player, blockPos);
            }
            SoundType soundtype = blockstateCurrent.getSoundType(level, blockPos, player);
            level.playSound(player, blockPos, soundtype.getPlaceSound(), SoundSource.BLOCKS, (soundtype.getVolume() + 1.0F) * 0.5F, soundtype.getPitch() * 0.8F);
            level.gameEvent(GameEvent.BLOCK_PLACE, blockPos, GameEvent.Context.of(player, blockstateCurrent));
            return true;
        }
    }

    public boolean updateCustomBlockEntityTag(Level level, @Nullable Player player, BlockPos pos) {
        if (level.getServer() == null) {
            return false;
        }
        BlockEntity blockEntity = level.getBlockEntity(pos);
        if (blockEntity instanceof LuxCapacitorBlockEntity luxBlockEntity) {
            luxBlockEntity.setColor(this.entityData.get(COLOR));
            luxBlockEntity.setChanged();
            level.sendBlockUpdated(pos, blockEntity.getBlockState(), blockEntity.getBlockState(), Block.UPDATE_ALL);
            return true;
        }
        return false;
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        builder.define(COLOR, 0);
    }

    @Override
    public void tick() {
        super.tick();
        if (this.tickCount > 40) {
            this.remove(RemovalReason.DISCARDED);
        }
    }

    @Override
    public void writeSpawnData(RegistryFriendlyByteBuf buffer) {
        buffer.writeInt(this.entityData.get(COLOR));
    }

    @Override
    public void readSpawnData(RegistryFriendlyByteBuf additionalData) {
        this.entityData.set(COLOR, additionalData.readInt());
    }
}
