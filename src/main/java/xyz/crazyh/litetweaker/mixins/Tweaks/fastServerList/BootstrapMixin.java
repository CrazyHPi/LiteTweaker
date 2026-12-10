package xyz.crazyh.litetweaker.mixins.Tweaks.fastServerList;

import io.netty.bootstrap.Bootstrap;
import io.netty.channel.ChannelFuture;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import xyz.crazyh.litetweaker.config.TweaksToggle;

import java.net.SocketAddress;

@Mixin(value = Bootstrap.class, remap = false)
public abstract class BootstrapMixin {
    // Original idea: https://blog.fallenbreath.me/zh-CN/2026/minecraft-server-connection-speedup/

    // Mojang's patchy adds this method to Netty. Plain Netty does not have it.
    @Inject(method = "checkAddress(Ljava/net/SocketAddress;)Lio/netty/channel/ChannelFuture;", at = @At("HEAD"), cancellable = true, require = 0)
    private void skipBlockingAddressCheck(SocketAddress remoteAddress, CallbackInfoReturnable<ChannelFuture> cir) {
        if (TweaksToggle.FAST_SERVER_LIST.getBooleanValue()) {
            // Returning null lets Bootstrap connect without loading the blocklist or resolving the IP's hostname.
            cir.setReturnValue(null);
        }
    }
}
