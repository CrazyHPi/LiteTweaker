package xyz.crazyh.litetweaker.mixins.Disables.disableUnknownWarnings;

import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import net.minecraft.client.network.NetHandlerPlayClient;
import org.apache.logging.log4j.Logger;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import xyz.crazyh.litetweaker.config.DisableToggle;

@Mixin(NetHandlerPlayClient.class)
public abstract class NetHandlerPlayClientMixin {
    // "Received passengers for unknown entity"
    @WrapWithCondition(
            method = "handleSetPassengers",
            at = @At(
                    value = "INVOKE",
                    target = "Lorg/apache/logging/log4j/Logger;warn(Ljava/lang/String;)V"
            )
    )
    private boolean unknownPassenger(Logger instance, String string) {
        return !DisableToggle.DISABLE_UNKNOWN_WARNINGS.getBooleanValue();
    }

    // "Skipping Entity with id {}"
    @WrapWithCondition(
            method = "handleSpawnMob",
            at = @At(
                    value = "INVOKE",
                    target = "Lorg/apache/logging/log4j/Logger;warn(Ljava/lang/String;Ljava/lang/Object;)V"
            )
    )
    private boolean spawnMob(Logger instance, String string, Object o) {
        return !DisableToggle.DISABLE_UNKNOWN_WARNINGS.getBooleanValue();
    }
}
