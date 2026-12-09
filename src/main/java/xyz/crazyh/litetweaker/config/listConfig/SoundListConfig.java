package xyz.crazyh.litetweaker.config.listConfig;

import com.google.common.collect.ImmutableList;
import malilib.config.option.list.ValueListConfig;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundEvent;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

public class SoundListConfig extends ValueListConfig<SoundEvent> {

    public SoundListConfig(String name, ImmutableList<SoundEvent> defaultValues, Function<SoundEvent, String> toStringConverter, Function<String, SoundEvent> fromStringConverter) {
        super(name, defaultValues, toStringConverter, fromStringConverter);
    }

    public static SoundListConfig create(String name, List<SoundEvent> defaultValues) {
        return new SoundListConfig(name, ImmutableList.copyOf(defaultValues), SoundListConfig::getSoundEventName, SoundListConfig::getSoundEvent);
    }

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
