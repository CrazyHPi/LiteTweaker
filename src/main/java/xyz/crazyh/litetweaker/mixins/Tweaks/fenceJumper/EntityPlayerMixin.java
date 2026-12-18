package xyz.crazyh.litetweaker.mixins.Tweaks.fenceJumper;

import net.minecraft.block.Block;
import net.minecraft.block.BlockFence;
import net.minecraft.block.BlockFenceGate;
import net.minecraft.block.BlockWall;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import xyz.crazyh.litetweaker.config.TweaksToggle;

import java.util.ArrayList;
import java.util.List;

@Mixin(EntityPlayer.class)
public abstract class EntityPlayerMixin {
    // Peaks at about 1.59 blocks, clearing the fence for three ticks.
    @Unique private static final double FENCE_JUMP_MOTION = 0.48;

    @Inject(method = "jump", at = @At("RETURN"))
    private void fenceJumper(CallbackInfo ci) {
        if (!((Object) this instanceof EntityPlayerSP) || !TweaksToggle.FENCE_JUMPER.getBooleanValue()) {
            return;
        }

        EntityPlayerSP player = (EntityPlayerSP) (Object) this;
        if (!player.onGround || player.capabilities.isFlying || player.motionY >= FENCE_JUMP_MOTION
                || (player.moveForward == 0 && player.moveStrafing == 0)) {
            return;
        }

        if (isMovingTowardsFence(player)) {
            player.motionY = FENCE_JUMP_MOTION;
        }
    }

    @Unique
    private static boolean isMovingTowardsFence(EntityPlayerSP player) {
        Vec3d movement = new Vec3d(player.moveStrafing, 0, player.moveForward)
                .rotateYaw((float) -Math.toRadians(player.rotationYaw)).normalize().scale(1.5);
        AxisAlignedBB path = player.getEntityBoundingBox().expand(movement.x, 0, movement.z);
        BlockPos min = new BlockPos(path.minX, path.minY, path.minZ);
        BlockPos max = new BlockPos(path.maxX, path.minY, path.maxZ);
        List<AxisAlignedBB> boxes = new ArrayList<>();
        for (BlockPos pos : BlockPos.getAllInBoxMutable(min, max)) {
            IBlockState state = player.world.getBlockState(pos);
            Block block = state.getBlock();
            if (block instanceof BlockFence || block instanceof BlockFenceGate || block instanceof BlockWall) {
                state.addCollisionBoxToList(player.world, pos, path, boxes, player, false);
            }
        }

        // Trace just above a normal jump, accounting for the player's width on diagonal approaches.
        Vec3d start = player.getPositionVector().add(0, 1.26, 0);
        Vec3d end = start.add(movement);
        double radius = player.width / 2;
        for (AxisAlignedBB box : boxes) {
            if (box.grow(radius, 0, radius).calculateIntercept(start, end) != null) {
                return true;
            }
        }
        return false;
    }
}
