package xyz.crazyh.litetweaker.util;

import com.google.common.collect.ImmutableList;
import malilib.config.value.BaseOptionListConfigValue;

public class DropContainerType extends BaseOptionListConfigValue {
    public static final DropContainerType SHULKER = new DropContainerType("shulker", "litetweaker.label.auto_drop_container_type.shulker");
    public static final DropContainerType ALL = new DropContainerType("all", "litetweaker.label.auto_drop_container_type.all");

    public static final ImmutableList<DropContainerType> VALUES = ImmutableList.of(
            SHULKER,
            ALL
    );

    public DropContainerType(String name, String translationKey) {
        super(name, translationKey);
    }
}
