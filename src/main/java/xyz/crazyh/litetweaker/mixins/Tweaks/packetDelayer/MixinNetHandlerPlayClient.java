package xyz.crazyh.litetweaker.mixins.Tweaks.packetDelayer;

import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.CPacketHeldItemChange;
import net.minecraft.network.play.client.CPacketInput;
import net.minecraft.network.play.client.CPacketPlayerDigging;
import net.minecraft.network.play.client.CPacketPlayerTryUseItem;
import net.minecraft.network.play.client.CPacketPlayerTryUseItemOnBlock;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import xyz.crazyh.litetweaker.config.TweaksToggle;
import xyz.crazyh.litetweaker.fakes.PacketDelayer;

import java.util.ArrayDeque;
import java.util.Queue;

@Mixin(NetHandlerPlayClient.class)
public abstract class MixinNetHandlerPlayClient implements PacketDelayer {
    @Shadow
    public abstract void sendPacket(Packet<?> packet);

    @Unique
    private final Queue<Packet<?>> litetweaker$delayedPackets = new ArrayDeque<>();

    @Inject(method = "sendPacket", at = @At("HEAD"), cancellable = true)
    private void delayPacket(Packet<?> packet, CallbackInfo ci) {
        if (!TweaksToggle.PACKET_DELAYER.getBooleanValue()) {
            return;
        }

        Class<?> type = packet.getClass();
        if (type == CPacketPlayerDigging.class
                || type == CPacketInput.class
                || type == CPacketPlayerTryUseItemOnBlock.class
                || type == CPacketPlayerTryUseItem.class
                || type == CPacketHeldItemChange.class) {
            this.litetweaker$delayedPackets.add(packet);
            ci.cancel();
        }
    }

    @Override
    public void litetweaker$flushDelayedPackets() {
        while (!this.litetweaker$delayedPackets.isEmpty()) {
            this.sendPacket(this.litetweaker$delayedPackets.remove());
        }
    }
}
