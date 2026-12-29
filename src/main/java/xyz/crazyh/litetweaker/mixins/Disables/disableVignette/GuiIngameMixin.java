package xyz.crazyh.litetweaker.mixins.Disables.disableVignette;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.client.gui.GuiIngame;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import xyz.crazyh.litetweaker.config.DisableToggle;

@Mixin(GuiIngame.class)
public abstract class GuiIngameMixin {
    @ModifyExpressionValue(
            method = "renderGameOverlay",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/client/Minecraft;isFancyGraphicsEnabled()Z"
            )
    )
    private boolean disableVignette(boolean original) {
        return original && !DisableToggle.DISABLE_VIGNETTING.getBooleanValue();
    }
}
