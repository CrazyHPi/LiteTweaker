package xyz.crazyh.litetweaker.mixins.Disables.disableSounds;

import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.SoundEvent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import xyz.crazyh.litetweaker.config.Configs;
import xyz.crazyh.litetweaker.config.DisableToggle;

@Mixin(WorldClient.class)
public abstract class WorldClientMixin {
    @Inject(method = "playSound(DDDLnet/minecraft/util/SoundEvent;Lnet/minecraft/util/SoundCategory;FFZ)V", at = @At("HEAD"), cancellable = true)
    private void cancelSound(double x, double y, double z, SoundEvent soundIn, SoundCategory category, float volume, float pitch, boolean distanceDelay, CallbackInfo ci) {
        if (DisableToggle.DISABLE_SOUNDS.getBooleanValue() && Configs.Generic.DISABLED_SOUND_LIST.getValue().contains(soundIn)) {
            ci.cancel();
        }
    }
}
