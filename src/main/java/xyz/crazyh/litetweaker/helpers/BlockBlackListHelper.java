package xyz.crazyh.litetweaker.helpers;

import malilib.config.value.BlackWhiteList;
import malilib.util.restriction.UsageRestriction;
import net.minecraft.block.Block;
import net.minecraft.block.BlockSnow;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import xyz.crazyh.litetweaker.util.BlockListUtils;

import java.util.ArrayList;
import java.util.List;

public class BlockBlackListHelper {
    //perimeter wall helper
    private static final List<Block> periWallBLocks = new ArrayList<>();

    //disable block hit
    private static final UsageRestriction<Block> blockHitRestriction = new UsageRestriction<>();

    public static boolean checkTopBlockBlackListed(BlockPos pos) {
        WorldClient world = Minecraft.getMinecraft().world;

        BlockPos topPos = BlockListUtils.findHighestNonAirBlockPos(pos, world);
        Block topBlock = world.getBlockState(topPos).getBlock();

        return topBlock instanceof BlockSnow ? periWallBLocks.contains(world.getBlockState(topPos.offset(EnumFacing.DOWN)).getBlock()) : periWallBLocks.contains(topBlock);
    }

    public static boolean checkBlackListed(BlockPos pos) {
        WorldClient world = Minecraft.getMinecraft().world;

        boolean flag = true;

        try {
            flag = !blockHitRestriction.isAllowed(world.getBlockState(pos).getBlock());
        } catch (Exception e) {
            e.printStackTrace();
        }

        return flag;
    }

    public static void updateBlockHitRestriction(BlackWhiteList<Block> list) {
        blockHitRestriction.setListContents(list);
    }

    public static void updatePeriWallHelper(List<Block> list) {
        periWallBLocks.clear();
        periWallBLocks.addAll(list);
    }
}
