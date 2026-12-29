package xyz.crazyh.litetweaker.mixins.Tweaks.clientTimeOverride;

import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.profiler.Profiler;
import net.minecraft.world.World;
import net.minecraft.world.WorldProvider;
import net.minecraft.world.storage.ISaveHandler;
import net.minecraft.world.storage.WorldInfo;
import org.spongepowered.asm.mixin.Mixin;
import xyz.crazyh.litetweaker.config.Configs;
import xyz.crazyh.litetweaker.config.TweaksToggle;

@Mixin(WorldClient.class)
public abstract class WorldClientMixin extends World {

    protected WorldClientMixin(ISaveHandler iSaveHandler, WorldInfo worldInfo, WorldProvider worldProvider, Profiler profiler, boolean bl) {
        super(iSaveHandler, worldInfo, worldProvider, profiler, bl);
    }

    @Override
    public float getCelestialAngle(float partialTicks) {
        if (TweaksToggle.CLIENT_TIME_OVERRIDE.getBooleanValue()) {
            return this.provider.calculateCelestialAngle(Configs.Generic.CLIENT_TIME.getIntegerValue(), 0.0F);
        }
        return super.getCelestialAngle(partialTicks);
    }
}
