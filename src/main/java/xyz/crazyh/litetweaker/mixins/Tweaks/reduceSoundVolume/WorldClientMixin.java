package xyz.crazyh.litetweaker.mixins.Tweaks.reduceSoundVolume;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.audio.PositionedSoundRecord;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.SoundEvent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import xyz.crazyh.litetweaker.config.TweaksToggle;
import xyz.crazyh.litetweaker.util.SoundUtils;

@Mixin(WorldClient.class)
public abstract class WorldClientMixin {
    @Inject(method = "playSound(DDDLnet/minecraft/util/SoundEvent;Lnet/minecraft/util/SoundCategory;FFZ)V", at = @At("HEAD"))
    private void recordSound(double x, double y, double z, SoundEvent soundIn, SoundCategory category, float volume, float pitch, boolean distanceDelay, CallbackInfo ci) {
        if (TweaksToggle.REDUCE_SOUND_VOLUME.getBooleanValue()) {
            int prev = SoundUtils.SOUND_COUNTER.getOrDefault(soundIn, 0) + 1;
            SoundUtils.SOUND_COUNTER.put(soundIn, prev);
        }
    }

    @WrapOperation(
            method = "playSound(DDDLnet/minecraft/util/SoundEvent;Lnet/minecraft/util/SoundCategory;FFZ)V",
            at = @At(
                    value = "NEW",
                    target = "net/minecraft/client/audio/PositionedSoundRecord"
            )
    )
    private PositionedSoundRecord reduceVolume(SoundEvent soundEvent, SoundCategory soundCategory, float f, float g, float h, float i, float j, Operation<PositionedSoundRecord> original) {
        if (TweaksToggle.REDUCE_SOUND_VOLUME.getBooleanValue() && SoundUtils.SOUND_COUNTER.getOrDefault(soundEvent, 0) > 5) {
            return original.call(soundEvent, soundCategory, f * 0.01f, g, h, i, j);
        }

        return original.call(soundEvent, soundCategory, f, g, h, i, j);
    }

}
