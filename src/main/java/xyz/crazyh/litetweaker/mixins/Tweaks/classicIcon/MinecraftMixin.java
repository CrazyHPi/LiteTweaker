package xyz.crazyh.litetweaker.mixins.Tweaks.classicIcon;

import net.minecraft.client.Minecraft;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import xyz.crazyh.litetweaker.helpers.IconStorage;

import java.io.InputStream;

@Mixin(Minecraft.class)
public abstract class MinecraftMixin {
    @Shadow
    protected abstract void setWindowIcon();

    @ModifyArg(
            method = "setWindowIcon",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/client/Minecraft;readImageToBuffer(Ljava/io/InputStream;)Ljava/nio/ByteBuffer;",
                    ordinal = 0
            )
    )
    private InputStream icon16x(InputStream imageStream) {
        return IconStorage.getResource("icon_16x16.png");
    }

    @ModifyArg(
            method = "setWindowIcon",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/client/Minecraft;readImageToBuffer(Ljava/io/InputStream;)Ljava/nio/ByteBuffer;",
                    ordinal = 1
            )
    )
    private InputStream icon32x(InputStream imageStream) {
        return IconStorage.getResource("icon_32x32.png");
    }
}
