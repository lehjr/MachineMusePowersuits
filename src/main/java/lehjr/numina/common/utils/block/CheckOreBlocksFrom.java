package lehjr.numina.common.utils.block;

import net.minecraft.core.BlockPos;
import net.minecraft.core.NonNullList;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.common.Tags;

import java.util.ArrayDeque;
import java.util.HashSet;
import java.util.Objects;
import java.util.Queue;
import java.util.Set;
import java.util.stream.IntStream;

public class CheckOreBlocksFrom extends CheckBlocksFrom {
    static final TagKey<Block> ORE_TAG = Tags.BlockItems.ORES.block();
    static final String ORE_TAG_PATH_PREFIX = ORE_TAG.location().getPath().concat("/");
    static final String ORE_TAG_DOMAIN = ORE_TAG.location().getNamespace();
    NonNullList<TagKey<Block>> oreKeys = NonNullList.create();

    public CheckOreBlocksFrom(BlockPos startPos, int blockLimit) {
        super(startPos, blockLimit);
    }

    public static boolean matchesOreOrBlock(BlockState candidate, BlockState target) {
        if (target.isAir() || candidate.isAir()) {
            return false;
        }
        if (candidate.getBlock() == target.getBlock()) {
            return true;
        }
        return target.tags().anyMatch(tag ->
            Objects.equals(ORE_TAG_DOMAIN, tag.location().getNamespace())
                && tag.location().getPath().startsWith(ORE_TAG_PATH_PREFIX)
                && candidate.is(tag)
        );
    }

    @Override
    public NonNullList<BlockPos> startCheck(Level level) {
        oreKeys = getOreTagList(startPos, level);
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
            for (int dx : IntStream.rangeClosed(-1, 1).toArray()) {
                for (int dy : IntStream.rangeClosed(-1, 1).toArray()) {
                    for (int dz : IntStream.rangeClosed(-1, 1).toArray()) {
                        if (dx == 0 && dy == 0 && dz == 0) {
                            continue;
                        }
                        if (matches.size() >= blockLimit) {
                            break;
                        }
                        BlockPos next = current.offset(dx, dy, dz);
                        if (!visited.add(next) || startPos.distSqr(next) > 400.0) {
                            continue;
                        }
                        if (isMatch(next, level)) {
                            matches.add(next);
                            queue.add(next);
                        }
                    }
                }
            }
        }
        return matches;
    }

    NonNullList<TagKey<Block>> getOreTagList(BlockPos pos, Level level) {
        NonNullList<TagKey<Block>> retList = NonNullList.create();
        level.getBlockState(pos).tags().forEach(blockTagKey -> {
            if (Objects.equals(ORE_TAG_DOMAIN, blockTagKey.location().getNamespace())
                && blockTagKey.location().getPath().startsWith(ORE_TAG_PATH_PREFIX)) {
                retList.add(blockTagKey);
            }
        });
        return retList;
    }

    @Override
    protected boolean isMatch(BlockPos pos, Level level) {
        BlockState state2 = level.getBlockState(pos);
        if (state2.isAir()) {
            return false;
        }
        if (super.isMatch(pos, level)) {
            return true;
        }
        for (TagKey<Block> key : oreKeys) {
            if (state2.is(key)) {
                return true;
            }
        }
        return false;
    }
}
