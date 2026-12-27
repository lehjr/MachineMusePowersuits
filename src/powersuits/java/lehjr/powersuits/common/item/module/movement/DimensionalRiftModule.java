package lehjr.powersuits.common.item.module.movement;

import lehjr.numina.common.capabilities.module.powermodule.ModuleCategory;
import lehjr.numina.common.capabilities.module.powermodule.ModuleTarget;
import lehjr.numina.common.capabilities.module.rightclick.RightClickModule;
import lehjr.numina.common.constants.ModuleProperties;
import lehjr.numina.common.utils.ElectricItemUtils;
import lehjr.numina.common.utils.HeatUtils;
import lehjr.powersuits.common.config.module.MovementModuleConfig;
import lehjr.powersuits.common.item.module.AbstractPowerModule;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.border.WorldBorder;
import net.minecraft.world.level.dimension.DimensionType;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.portal.TeleportTransition;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

import javax.annotation.Nonnull;
import java.util.Optional;

/**
 * Created by Eximius88 on 2/3/14.
 */
public class DimensionalRiftModule extends AbstractPowerModule {
    public DimensionalRiftModule(Properties properties) {
        super(properties);
    }

    public static class RightClickie extends RightClickModule {
        public RightClickie(@Nonnull ItemStack module) {
            super(module, ModuleCategory.MOVEMENT, ModuleTarget.TOOLONLY);
            addBaseProperty(ModuleProperties.HEAT_GENERATION, MovementModuleConfig.dimensionalRiftModuleHeatGenerationBase);
            addBaseProperty(ModuleProperties.ENERGY_CONSUMPTION, MovementModuleConfig.dimensionalRiftModuleEnergyConsumptionBase);
        }

        @Override
        public int getTier() {
            return 1;
        }

        @Override
        public boolean isAllowed() {
            return MovementModuleConfig.dimensionalRiftModuleIsAllowed;
        }

        @Override
        public boolean isModuleOnline() {
            return true;
        }

        @Override
        public InteractionResult use(@Nonnull ItemStack itemStackIn, Level worldIn, Player playerIn, InteractionHand hand) {
            if (!isModuleOnline()) {
                return InteractionResult.PASS;
            }

            if (!playerIn.isPassenger() && !playerIn.isVehicle() && worldIn instanceof ServerLevel serverWorld) {
                ServerLevel targetLevel = null;
                if (worldIn.dimension() == Level.NETHER) {
                    targetLevel = serverWorld.getServer().getLevel(Level.OVERWORLD);
                } else if (worldIn.dimension() == Level.OVERWORLD) {
                    targetLevel = serverWorld.getServer().getLevel(Level.NETHER);
                }

                if (targetLevel != null && playerIn.canTeleport(worldIn, targetLevel)) {
                    double coordScale = DimensionType.getTeleportationScale(worldIn.dimensionType(), targetLevel.dimensionType());
                    WorldBorder border = targetLevel.getWorldBorder();
                    BlockPos scaledPos = border.clampToBounds(
                        playerIn.getX() * coordScale,
                        playerIn.getY(),
                        playerIn.getZ() * coordScale
                    );

                    double energyConsumption = getEnergyUsage();
                    double playerEnergy = ElectricItemUtils.getPlayerEnergy(playerIn);
                    if (Double.compare(playerEnergy, energyConsumption) != -1) {
                        Optional<BlockPos> targetPos = findSafeLocation(scaledPos, targetLevel, playerIn);
                        if (targetPos.isPresent()) {
                            TeleportTransition transition = new TeleportTransition(
                                targetLevel,
                                Vec3.atBottomCenterOf(targetPos.get()),
                                Vec3.ZERO,
                                playerIn.getYRot(),
                                playerIn.getXRot(),
                                TeleportTransition.PLAY_PORTAL_SOUND
                            );

                            playerIn.teleport(transition);
                            ElectricItemUtils.drainPlayerEnergy(playerIn, energyConsumption, false);
                            HeatUtils.heatPlayer(playerIn, applyPropertyModifiers(ModuleProperties.HEAT_GENERATION));
                            return InteractionResult.SUCCESS;
                        }
                    }
                }
                return InteractionResult.FAIL;
            }
            return InteractionResult.PASS;
        }

        @Override
        public double getEnergyUsage() {
            return applyPropertyModifiers(ModuleProperties.ENERGY_CONSUMPTION);
        }
    }

    static boolean isOutsideWorldBounds(Level world, BlockPos pos) {
        if (world == null || pos == null) {
            return true;
        }
        return pos.getY() <= world.getMinY() || pos.getY() >= world.getMaxY() - 1;
    }

    public static Optional<BlockPos> findSafeLocation(BlockPos targetPos, ServerLevel level, Player entity) {
        WorldBorder worldborder = level.getWorldBorder();
        final int minY = level.getMinY() + 1;
        final int ceilingLimit = level.dimension() == Level.NETHER
            ? 120
            : Math.min(level.getMaxY(), level.getMinY() + level.getLogicalHeight()) - 2;

        for (BlockPos.MutableBlockPos mutablePos : BlockPos.spiralAround(targetPos, 16, Direction.EAST, Direction.SOUTH)) {
            if (!worldborder.isWithinBounds(mutablePos)) {
                continue;
            }

            int startY = level.dimension() == Level.NETHER
                ? ceilingLimit
                : Math.min(ceilingLimit, level.getHeight(Heightmap.Types.MOTION_BLOCKING, mutablePos.getX(), mutablePos.getZ()));

            for (int y = startY; y >= minY; --y) {
                mutablePos.setY(y);
                if (canTeleportTo(level, mutablePos, entity)) {
                    return Optional.of(mutablePos.immutable());
                }
            }
        }

        // Safe fallback: carve a 1x2 pocket with a solid floor if no open cavern was found
        BlockPos fallback = new BlockPos(
            targetPos.getX(),
            Mth.clamp(targetPos.getY(), minY + 1, ceilingLimit - 2),
            targetPos.getZ()
        );
        if (!worldborder.isWithinBounds(fallback)) {
            return Optional.empty();
        }
        if (level.getBlockState(fallback).is(Blocks.BEDROCK) || level.getBlockState(fallback.above()).is(Blocks.BEDROCK)) {
            return Optional.empty();
        }

        BlockPos floorPos = fallback.below();
        BlockState floorState = level.getBlockState(floorPos);
        if (floorState.getCollisionShape(level, floorPos).isEmpty() && !floorState.is(Blocks.BEDROCK)) {
            level.setBlockAndUpdate(floorPos, Blocks.NETHERRACK.defaultBlockState());
        }
        level.removeBlock(fallback, false);
        level.removeBlock(fallback.above(), false);
        return Optional.of(fallback);
    }

    private static boolean canTeleportTo(Level level, BlockPos pos, Player playerEntity) {
        if (!isOutsideWorldBounds(level, pos)) {
            BlockPos belowPos = pos.below();
            BlockState belowState = level.getBlockState(belowPos);
            AABB targetBox = playerEntity.getDimensions(playerEntity.getPose()).makeBoundingBox(pos.getX() + 0.5, pos.getY(), pos.getZ() + 0.5);
            return !belowState.getCollisionShape(level, belowPos).isEmpty()
                && belowState.isSolidRender()
                && level.noCollision(playerEntity, targetBox);
        }
        return false;
    }
}
