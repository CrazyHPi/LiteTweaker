package xyz.crazyh.litetweaker.config.listConfig;

import com.google.common.collect.ImmutableList;
import malilib.config.option.list.ValueListConfig;
import net.minecraft.util.SoundEvent;
import xyz.crazyh.litetweaker.util.SoundUtils;

import java.util.List;
import java.util.function.Function;

public class SoundListConfig extends ValueListConfig<SoundEvent> {

    public SoundListConfig(String name, ImmutableList<SoundEvent> defaultValues, Function<SoundEvent, String> toStringConverter, Function<String, SoundEvent> fromStringConverter) {
        super(name, defaultValues, toStringConverter, fromStringConverter);
    }

    public static SoundListConfig create(String name, List<SoundEvent> defaultValues) {
        return new SoundListConfig(name, ImmutableList.copyOf(defaultValues), SoundUtils::getSoundEventName, SoundUtils::getSoundEvent);
    }
}
