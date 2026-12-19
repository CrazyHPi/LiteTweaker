package xyz.crazyh.litetweaker.mixins.Tweaks.clientInvalidBlockEntityFix;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import xyz.crazyh.litetweaker.config.TweaksToggle;

@Mixin(World.class)
public abstract class WorldClientMixin {
    @Shadow
    @Final
    public boolean isRemote;

    @Inject(
            method = "setTileEntity",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/World;addTileEntity(Lnet/minecraft/tileentity/TileEntity;)Z"
            ),
            cancellable = true
    )
    private void nukeInvalidTileEntity(BlockPos pos, TileEntity tileEntityIn, CallbackInfo ci) {
        if (TweaksToggle.CLIENT_INVALID_BE_FIX.getBooleanValue()) {
            if (this.isRemote && !tileEntityIn.hasWorld()) {
                ci.cancel();
            }
        }
    }
}
