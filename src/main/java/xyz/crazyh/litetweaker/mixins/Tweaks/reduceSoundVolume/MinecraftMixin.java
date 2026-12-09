package xyz.crazyh.litetweaker.mixins.Tweaks.reduceSoundVolume;

import net.minecraft.client.Minecraft;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import xyz.crazyh.litetweaker.config.TweaksToggle;
import xyz.crazyh.litetweaker.util.SoundUtils;

@Mixin(Minecraft.class)
public abstract class MinecraftMixin {
    @Inject(method = "runTick", at = @At("TAIL"))
    private void reset(CallbackInfo ci) {
        if (TweaksToggle.REDUCE_SOUND_VOLUME.getBooleanValue()) {
            SoundUtils.SOUND_COUNTER.clear();
        }
    }
}
