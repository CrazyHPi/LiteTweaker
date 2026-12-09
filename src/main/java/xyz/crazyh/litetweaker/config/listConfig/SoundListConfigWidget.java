package xyz.crazyh.litetweaker.config.listConfig;

import malilib.gui.config.ConfigWidgetContext;
import malilib.gui.widget.button.BaseValueListEditButton;
import malilib.gui.widget.button.GenericButton;
import malilib.gui.widget.list.entry.DataListEntryWidgetData;
import malilib.gui.widget.list.entry.config.list.BaseValueListConfigWidget;
import malilib.util.StringUtils;
import net.minecraft.init.SoundEvents;
import net.minecraft.util.SoundEvent;
import xyz.crazyh.litetweaker.util.SoundUtils;

public class SoundListConfigWidget extends BaseValueListConfigWidget<SoundEvent, SoundListConfig> {
    public SoundListConfigWidget(SoundListConfig config, DataListEntryWidgetData constructData, ConfigWidgetContext ctx) {
        super(config, constructData, ctx);
    }

    @Override
    protected GenericButton createButton(int width, int height, SoundListConfig config, ConfigWidgetContext ctx) {
        String title = StringUtils.translate("litetweaker.title.screen.sound_list_edit", this.config.getDisplayName());

        return new BaseValueListEditButton<>(
                width,
                height,
                config,
                this::updateWidgetState,
                () -> SoundEvents.UI_BUTTON_CLICK,
                SoundUtils::getRegisteredSounds,
                SoundUtils::getSoundEventName,
                null,
                title
        );
    }
}
