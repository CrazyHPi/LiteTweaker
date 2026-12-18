package xyz.crazyh.litetweaker.util;

import net.minecraft.block.BlockAir;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.chunk.Chunk;

public class BlockListUtils {
    public static BlockPos findHighestNonAirBlockPos(BlockPos pos, World world) {

        Chunk chunk = world.getChunk(pos);
        BlockPos pos1;

        for (pos1 = new BlockPos(pos.getX(), chunk.getTopFilledSegment() + 16, pos.getZ()); pos1.getY() >= 0; pos1 = pos1.down()) {
            if (!(chunk.getBlockState(pos1).getBlock() instanceof BlockAir)) {
                break;
            }
        }

        return pos1;
    }
}
