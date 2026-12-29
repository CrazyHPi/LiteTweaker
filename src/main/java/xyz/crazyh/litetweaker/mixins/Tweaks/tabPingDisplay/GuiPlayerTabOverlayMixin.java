package xyz.crazyh.litetweaker.mixins.Tweaks.tabPingDisplay;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiPlayerTabOverlay;
import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraft.client.network.NetworkPlayerInfo;
import net.minecraft.scoreboard.ScoreObjective;
import net.minecraft.scoreboard.Scoreboard;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.LocalCapture;
import xyz.crazyh.litetweaker.config.TweaksToggle;
import xyz.crazyh.litetweaker.helpers.PingIconColors;

import java.util.List;

@Mixin(GuiPlayerTabOverlay.class)
public abstract class GuiPlayerTabOverlayMixin {

//    private static int PING_TEXT_RENDER_OFFSET = -13;
//    private static int PLAYER_ICON_WIDTH = 9;
//    private static int EXTRA_WIDTH = 25;

    @Shadow
    @Final
    private Minecraft mc;

    @ModifyConstant(method = "renderPlayerlist", constant = @Constant(intValue = 13))
    private int addWidth(int constant) {
        if (TweaksToggle.TAB_PING_DISPLAY.getBooleanValue()) {
//            return constant + EXTRA_WIDTH;
            return constant + 25;
        } else {
            return constant;
        }
    }

    @Inject(
            method = "renderPlayerlist",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/client/gui/GuiPlayerTabOverlay;drawPing(IIILnet/minecraft/client/network/NetworkPlayerInfo;)V"
            ),
            locals = LocalCapture.CAPTURE_FAILEXCEPTION
    )
    private void renderPing(int width, Scoreboard scoreboardIn, ScoreObjective scoreObjectiveIn, CallbackInfo ci,
                            NetHandlerPlayClient nethandlerplayclient, List list, int i, int j, int l3, int i4, int j4, boolean flag, int l, int i1, int j1, int k1, int l1, List list1, List list2, int k4, int l4, int i5, int j2, int k2, NetworkPlayerInfo networkplayerinfo1) {
        //shamelessly stolen from: https://github.com/vladmarica/better-ping-display/tree/1.12.2

        if (TweaksToggle.TAB_PING_DISPLAY.getBooleanValue()) {
            int ping = networkplayerinfo1.getResponseTime();
            String value = Integer.toString(ping);
//            int unitX = i1 + j2 + PING_TEXT_RENDER_OFFSET - (flag ? PLAYER_ICON_WIDTH : 0) - mc.fontRenderer.getStringWidth("ms");
            int unitX = i1 + j2 + (-13) - (flag ? 9 : 0) - mc.fontRenderer.getStringWidth("ms");
            mc.fontRenderer.drawStringWithShadow(value, unitX - mc.fontRenderer.getStringWidth(value), k2, PingIconColors.forPing(ping));
            mc.fontRenderer.drawStringWithShadow("ms", unitX, k2, 0xA0A0A0);
        }
    }

}
