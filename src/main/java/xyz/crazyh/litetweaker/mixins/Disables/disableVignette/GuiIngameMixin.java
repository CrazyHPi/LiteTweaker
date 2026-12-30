package xyz.crazyh.litetweaker.mixins.Disables.disableVignette;

import net.minecraft.client.gui.GuiIngame;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GlStateManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import xyz.crazyh.litetweaker.config.DisableToggle;

@Mixin(GuiIngame.class)
public abstract class GuiIngameMixin {
    @Inject(method = "renderVignette", at = @At("HEAD"), cancellable = true)
    private void disableVignette(float lightLevel, ScaledResolution scaledRes, CallbackInfo ci) {
        if (DisableToggle.DISABLE_VIGNETTING.getBooleanValue()) {
            // copied from vanilla
            GlStateManager.enableDepth();
            GlStateManager.tryBlendFuncSeparate(
                    GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA, GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ZERO
            );
            ci.cancel();
        }
    }
}
