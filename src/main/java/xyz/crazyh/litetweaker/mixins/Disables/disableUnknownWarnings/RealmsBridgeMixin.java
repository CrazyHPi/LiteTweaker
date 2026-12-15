package xyz.crazyh.litetweaker.mixins.Disables.disableUnknownWarnings;

import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import net.minecraft.realms.RealmsBridge;
import org.apache.logging.log4j.Logger;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import xyz.crazyh.litetweaker.config.DisableToggle;

@Mixin(RealmsBridge.class)
public abstract class RealmsBridgeMixin {
    // "Realms module missing"
    @WrapWithCondition(
            method = "switchToRealms",
            at = @At(
                    value = "INVOKE",
                    target = "Lorg/apache/logging/log4j/Logger;error(Ljava/lang/String;)V"
            )
    )
    private boolean noRealms(Logger instance, String string) {
        return !DisableToggle.DISABLE_UNKNOWN_WARNINGS.getBooleanValue();
    }

    @WrapWithCondition(
            method = "getNotificationScreen",
            at = @At(
                    value = "INVOKE",
                    target = "Lorg/apache/logging/log4j/Logger;error(Ljava/lang/String;)V"
            )
    )
    private boolean noRealms1(Logger instance, String string) {
        return !DisableToggle.DISABLE_UNKNOWN_WARNINGS.getBooleanValue();
    }

    // "Failed to load Realms module", exception
    @WrapWithCondition(
            method = "switchToRealms",
            at = @At(
                    value = "INVOKE",
                    target = "Lorg/apache/logging/log4j/Logger;error(Ljava/lang/String;Ljava/lang/Throwable;)V"
            )
    )
    private boolean noRealms2(Logger instance, String string, Throwable throwable) {
        return !DisableToggle.DISABLE_UNKNOWN_WARNINGS.getBooleanValue();
    }

    @WrapWithCondition(
            method = "getNotificationScreen",
            at = @At(
                    value = "INVOKE",
                    target = "Lorg/apache/logging/log4j/Logger;error(Ljava/lang/String;Ljava/lang/Throwable;)V"
            )
    )
    private boolean noRealms3(Logger instance, String string, Throwable throwable) {
        return !DisableToggle.DISABLE_UNKNOWN_WARNINGS.getBooleanValue();
    }
}
