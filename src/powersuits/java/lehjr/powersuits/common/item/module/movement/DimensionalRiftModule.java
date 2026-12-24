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
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.border.WorldBorder;
import net.minecraft.world.level.dimension.DimensionType;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.portal.DimensionTransition;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

import javax.annotation.Nonnull;
import java.util.Optional;

public class DimensionalRiftModule extends AbstractPowerModule {
    static boolean isOutsideWorldBounds(Level world, BlockPos pos) {
        if (world == null || pos == null) {
            return true;
        }
        return pos.getY() <= world.getMinBuildHeight() || pos.getY() >= world.getMaxBuildHeight() - 1;
    }

    public static Optional<BlockPos> findSafeLocation(BlockPos targetPos, ServerLevel level, Player entity) {
        WorldBorder worldborder = level.getWorldBorder();
        final int minY = level.getMinBuildHeight() + 1;
        final int ceilingLimit = Math.min(level.getMaxBuildHeight(), level.getMinBuildHeight() + level.getLogicalHeight()) - 2;

        for (BlockPos.MutableBlockPos mutablePos : BlockPos.spiralAround(targetPos, 16, Direction.EAST, Direction.SOUTH)) {
            if (!worldborder.isWithinBounds(mutablePos)) {
                continue;
            }
            int topY = Math.min(ceilingLimit, level.getHeight(Heightmap.Types.MOTION_BLOCKING, mutablePos.getX(), mutablePos.getZ()));
            for (int y = topY; y >= minY; --y) {
                mutablePos.setY(y);
                if (level.isEmptyBlock(mutablePos)) {
                    int airTop = y;
                    while (y > minY && level.isEmptyBlock(mutablePos.move(Direction.DOWN))) {
                        --y;
                    }
                    int airHeight = airTop - y;
                    if (airHeight >= 2 && y + 2 <= ceilingLimit) {
                        mutablePos.setY(y);
                        if (canTeleportTo(level, mutablePos, entity)) {
                            return Optional.of(mutablePos.immutable());
                        }
                    }
                }
            }
        }

        // Safe fallback: carve a 1x2 pocket with a solid floor if no open cavern was found
        BlockPos fallback = new BlockPos(targetPos.getX(), Mth.clamp(targetPos.getY(), minY + 1, ceilingLimit - 2), targetPos.getZ());
        if (!worldborder.isWithinBounds(fallback)) {
            return Optional.empty();
        }
        if (level.getBlockState(fallback).is(Blocks.BEDROCK) || level.getBlockState(fallback.above()).is(Blocks.BEDROCK)) {
            return Optional.empty();
        }

        BlockPos floorPos = fallback.below();
        BlockState floorState = level.getBlockState(floorPos);
        if (!floorState.blocksMotion() && !floorState.is(Blocks.BEDROCK)) {
            level.setBlockAndUpdate(floorPos, Blocks.NETHERRACK.defaultBlockState());
        }
        level.removeBlock(fallback, false);
        level.removeBlock(fallback.above(), false);
        return Optional.of(fallback);
    }

    private static boolean canTeleportTo(Level world, BlockPos pos, Player playerEntity) {
        if (isOutsideWorldBounds(world, pos)) {
            return false;
        }
        BlockState belowState = world.getBlockState(pos.below());
        if (!belowState.blocksMotion() || !belowState.isSolidRender(world, pos.below())) {
            return false;
        }
        AABB targetBox = playerEntity.getDimensions(playerEntity.getPose()).makeBoundingBox(pos.getX() + 0.5, pos.getY(), pos.getZ() + 0.5);
        return world.noCollision(playerEntity, targetBox);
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
        public InteractionResultHolder<ItemStack> use(@Nonnull ItemStack itemStackIn, Level worldIn, Player playerIn, InteractionHand hand) {
            if (!isModuleOnline()) {
                return InteractionResultHolder.pass(itemStackIn);
            }

            if (!playerIn.isPassenger() && !playerIn.isVehicle() && !worldIn.isClientSide()) {
                MinecraftServer server = playerIn.getServer();
                if (server == null) {
                    return InteractionResultHolder.fail(itemStackIn);
                }

                ServerLevel targetLevel;
                if (worldIn.dimension().equals(Level.NETHER)) {
                    targetLevel = server.getLevel(Level.OVERWORLD);
                } else if (worldIn.dimension().equals(Level.OVERWORLD)) {
                    targetLevel = server.getLevel(Level.NETHER);
                } else {
                    targetLevel = null;
                }

                if (targetLevel != null && playerIn.canChangeDimensions(worldIn, targetLevel)) {
                    double coordScale = DimensionType.getTeleportationScale(worldIn.dimensionType(), targetLevel.dimensionType());
                    WorldBorder border = targetLevel.getWorldBorder();
                    BlockPos scaledPos = border.clampToBounds(playerIn.getX() * coordScale, playerIn.getY(), playerIn.getZ() * coordScale);

                    double energyConsumption = getEnergyUsage();
                    double playerEnergy = ElectricItemUtils.getPlayerEnergy(playerIn);
                    if (Double.compare(playerEnergy, energyConsumption) != -1) {
                        Optional<BlockPos> targetPos = findSafeLocation(scaledPos, targetLevel, playerIn);
                        if (targetPos.isPresent()) {
                            DimensionTransition transition = new DimensionTransition(targetLevel, targetPos.get().getBottomCenter(), Vec3.ZERO,
                                playerIn.getYRot(), playerIn.getXRot(), false, DimensionTransition.PLAY_PORTAL_SOUND);

                            playerIn.changeDimension(transition);
                            ElectricItemUtils.drainPlayerEnergy(playerIn, energyConsumption, false);
                            HeatUtils.heatPlayer(playerIn, applyPropertyModifiers(ModuleProperties.HEAT_GENERATION));
                            return InteractionResultHolder.success(itemStackIn);
                        }
                    }
                }
                return InteractionResultHolder.fail(itemStackIn);
            }
            return InteractionResultHolder.pass(itemStackIn);
        }

        @Override
        public boolean isModuleOnline() {
            return true;
        }

        @Override
        public double getEnergyUsage() {
            return applyPropertyModifiers(ModuleProperties.ENERGY_CONSUMPTION);
        }
    }
}
