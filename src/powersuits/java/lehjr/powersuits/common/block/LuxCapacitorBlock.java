package lehjr.powersuits.common.block;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import lehjr.numina.common.math.Color;
import lehjr.powersuits.common.blockentity.LuxCapacitorBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.DirectionalBlock;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.SimpleWaterloggedBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jspecify.annotations.Nullable;

public class LuxCapacitorBlock extends DirectionalBlock implements SimpleWaterloggedBlock, EntityBlock {
    public static final BooleanProperty WATERLOGGED = BlockStateProperties.WATERLOGGED;
    public static final Color defaultColor = new Color(0.4F, 0.2F, 0.9F);

    protected static final VoxelShape EAST_AABB = Block.box(0, 1, 1, 4, 15, 15);
    protected static final VoxelShape WEST_AABB = Block.box(12, 1, 1, 16, 15, 15);
    protected static final VoxelShape SOUTH_AABB = Block.box(1, 1, 0.0, 15, 15, 4);
    protected static final VoxelShape NORTH_AABB = Block.box(1, 1, 12, 15, 15, 16);
    protected static final VoxelShape UP_AABB = Block.box(1, 0.0, 1, 15, 4, 15);
    protected static final VoxelShape DOWN_AABB = Block.box(1, 12, 1, 15, 16.0, 15);

    public LuxCapacitorBlock(Properties properties) {
        super(properties
            .strength(0.05F, 10.0F)
            .sound(SoundType.METAL)
            .dynamicShape()
            .lightLevel((state) -> 15));
        registerDefaultState(this.stateDefinition.any()
            .setValue(FACING, Direction.UP)
            .setValue(WATERLOGGED, false));
    }

    @Nullable
    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        if (context.canPlace()) {
            FluidState ifluidstate = context.getLevel().getFluidState(context.getClickedPos());
            BlockState state = this
                .defaultBlockState()
                .setValue(FACING, context.getNearestLookingDirection().getOpposite())
                .setValue(WATERLOGGED, ifluidstate.getType() == Fluids.WATER);

            if (canPlace(context, state)) {
                return state;
            }

            for (Direction facing : context.getNearestLookingDirections()) {
                state = state.setValue(LuxCapacitorBlock.FACING, facing);
                if (canPlace(context, state)) {
                    return state;
                }
            }
        }
        return null;
    }

    @Override
    public FluidState getFluidState(BlockState pState) {
        return pState.getValue(WATERLOGGED) ? Fluids.WATER.getSource(false) : super.getFluidState(pState);
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(FACING).add(WATERLOGGED);
    }

    @Override
    public VoxelShape getShape(BlockState state, BlockGetter plevel, BlockPos pos, CollisionContext context) {
        return switch (state.getValue(FACING)) {
            default -> DOWN_AABB;
            case UP -> UP_AABB;
            case NORTH -> NORTH_AABB;
            case SOUTH -> SOUTH_AABB;
            case WEST -> WEST_AABB;
            case EAST -> EAST_AABB;
        };
    }

    @Nullable
    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new LuxCapacitorBlockEntity(pos, state);
    }

    private boolean canAttachTo(BlockGetter blockGetter, BlockPos pos, Direction direction) {
        BlockState blockstate = blockGetter.getBlockState(pos);
        return blockstate.isFaceSturdy(blockGetter, pos, direction);
    }

    @Override
    public boolean canSurvive(BlockState state, LevelReader levelReader, BlockPos pos) {
        Direction direction = state.getValue(FACING);
        return this.canAttachTo(levelReader, pos.relative(direction.getOpposite()), direction);
    }

    protected boolean canPlace(BlockPlaceContext context, BlockState state) {
        Player player = context.getPlayer();
        CollisionContext collisioncontext = player == null ? CollisionContext.empty() : CollisionContext.of(player);
        return (canSurvive(state, context.getLevel(), context.getClickedPos())) && context.getLevel().isUnobstructed(state, context.getClickedPos(), collisioncontext);
    }
}
