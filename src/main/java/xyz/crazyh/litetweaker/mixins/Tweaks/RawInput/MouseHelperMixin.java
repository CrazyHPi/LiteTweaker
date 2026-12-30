package xyz.crazyh.litetweaker.mixins.Tweaks.RawInput;

import net.minecraft.util.MouseHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import xyz.crazyh.litetweaker.config.TweaksToggle;
import xyz.crazyh.litetweaker.helpers.RawInput;

@Mixin(MouseHelper.class)
public abstract class MouseHelperMixin {
    @Inject(method = "mouseXYChange", at = @At("TAIL"))
    private void onMouseXYChange(CallbackInfo ci) {
        if (TweaksToggle.RAW_INPUT.getBooleanValue()) {
            RawInput.update((MouseHelper) (Object) this);
        } else {
            RawInput.reset();
        }
    }

    @Inject(method = "grabMouseCursor", at = @At("TAIL"))
    private void onGrabMouseCursor(CallbackInfo ci) {
        RawInput.reset();
    }
}
