package lehjr.numina.common.utils.block;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.NonNullList;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;

import java.util.ArrayDeque;
import java.util.HashSet;
import java.util.Queue;
import java.util.Set;
import java.util.stream.IntStream;

public class CheckBlocksFrom {
    public final BlockPos startPos;
    public final int blockLimit;

    public CheckBlocksFrom(BlockPos startPos, int blockLimit) {
        this.startPos = startPos.immutable();
        this.blockLimit = blockLimit;
    }

    protected boolean isMatch(BlockPos pos, Level level) {
        if (pos.equals(startPos)) {
            return true;
        }
        Block startBlock = level.getBlockState(startPos).getBlock();
        return startBlock == level.getBlockState(pos).getBlock();
    }

    public NonNullList<BlockPos> startCheck(Level level) {
        NonNullList<BlockPos> matches = NonNullList.create();
        if (blockLimit <= 0 || !isMatch(startPos, level)) {
            return matches;
        }

        Set<BlockPos> visited = new HashSet<>();
        Queue<BlockPos> queue = new ArrayDeque<>();

        visited.add(startPos);
        queue.add(startPos);
        matches.add(startPos);

        while (!queue.isEmpty() && matches.size() < blockLimit && visited.size() < 1000) {
            BlockPos current = queue.poll();
            for (Direction direction : Direction.values()) {
                if (matches.size() >= blockLimit) {
                    break;
                }
                BlockPos next = current.relative(direction);
                if (!visited.add(next) || startPos.distSqr(next) > 400.0) {
                    continue;
                }
                if (isMatch(next, level)) {
                    matches.add(next);
                    queue.add(next);
                }
            }
        }
        return matches;
    }
}
