package xyz.crazyh.litetweaker.mixins.Tweaks.alwaysRenderModels;

import net.minecraft.block.Block;
import net.minecraft.client.renderer.BlockModelShapes;
import net.minecraft.init.Blocks;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

import java.util.Arrays;

@Mixin(BlockModelShapes.class)
public abstract class MixinBlockModelShapes {
    @ModifyArg(
            method = "registerAllBlocks",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/client/renderer/BlockModelShapes;registerBuiltInBlocks([Lnet/minecraft/block/Block;)V"
            )
    )
    private Block[] loadInvisibleBlockModels(Block[] builtIns) {
        // Vanilla skips JSON models for built-ins. OSL supplies both blockstates on every reload.
        return Arrays.stream(builtIns)
                .filter(block -> block != Blocks.BARRIER && block != Blocks.STRUCTURE_VOID)
                .toArray(Block[]::new);
    }
}
