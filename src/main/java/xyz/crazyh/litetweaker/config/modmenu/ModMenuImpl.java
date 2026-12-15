package xyz.crazyh.litetweaker.config.modmenu;

import com.terraformersmc.modmenu.api.ConfigScreenFactory;
import com.terraformersmc.modmenu.api.ModMenuApi;
import malilib.gui.BaseScreen;
import xyz.crazyh.litetweaker.gui.ConfigScreen;

public class ModMenuImpl implements ModMenuApi {
    @Override
    public ConfigScreenFactory<?> getModConfigScreenFactory() {
        return (screen) -> {
            BaseScreen cfgScreen = ConfigScreen.create();
            cfgScreen.setParent(screen);
            return cfgScreen;
        };
    }
}
