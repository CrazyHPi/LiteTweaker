package xyz.crazyh.litetweaker.mixins.Tweaks.placementOffset;

import net.minecraft.client.Minecraft;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(Minecraft.class)
public abstract class MinecraftMixin {
    /*@Shadow public RayTraceResult objectMouseOver;

    @ModifyArg(
            method = "rightClickMouse",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/client/multiplayer/PlayerControllerMP;processRightClickBlock(Lnet/minecraft/client/entity/EntityPlayerSP;Lnet/minecraft/client/multiplayer/WorldClient;Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/util/EnumFacing;Lnet/minecraft/util/math/Vec3d;Lnet/minecraft/util/EnumHand;)Lnet/minecraft/util/EnumActionResult;"
            )
    )
    private BlockPos offset(BlockPos posIn) {
        if (TweaksToggle.PLACEMENT_OFFSET.getBooleanValue()) {
            EnumFacing offsetSide = this.objectMouseOver.sideHit;
            return posIn.offset(EnumFacing.UP).offset(offsetSide);
        }

        return posIn;
    }*/
}
