package xyz.crazyh.litetweaker.util;

import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundEvent;

import java.util.ArrayList;
import java.util.List;

public class SoundUtils {
    public static SoundEvent getSoundEvent(String name) {
        return SoundEvent.REGISTRY.getObject(new ResourceLocation(name));
    }

    public static String getSoundEventName(SoundEvent soundEvent) {
        ResourceLocation name = SoundEvent.REGISTRY.getNameForObject(soundEvent);
        return name == null ? soundEvent.toString() : name.toString();
    }

    public static List<SoundEvent> getRegisteredSounds() {
        List<SoundEvent> events = new ArrayList<>();

        SoundEvent.REGISTRY.forEach(events::add);
        return events;
    }
}
