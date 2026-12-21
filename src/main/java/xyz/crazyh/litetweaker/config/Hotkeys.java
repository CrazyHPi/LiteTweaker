package xyz.crazyh.litetweaker.config;

import com.google.common.collect.ImmutableList;
import malilib.config.option.HotkeyConfig;
import malilib.input.KeyBindSettings;

import java.util.List;

public class Hotkeys {
    public static final HotkeyConfig CLEAR_GHOST_BLOCK = new HotkeyConfig("clearGhostBlock", "", KeyBindSettings.INGAME_MODIFIER);
    public static final HotkeyConfig CLEAR_GHOST_BLOCK_RC = new HotkeyConfig("clearGhostBlockRightClick", "", KeyBindSettings.INGAME_MODIFIER);

    public static final HotkeyConfig DROP_INVENTORY = new HotkeyConfig("dropInventory", "", KeyBindSettings.INGAME_MODIFIER);
    public static final HotkeyConfig OPEN_CONFIG_GUI = new HotkeyConfig("openConfigGui", "END");
    public static final HotkeyConfig REFRESH_INVENTORY = new HotkeyConfig("refreshInventory", "", KeyBindSettings.INGAME_MODIFIER);
    public static final HotkeyConfig SWAP_BLOCK = new HotkeyConfig("swapBlock", "", KeyBindSettings.INGAME_MODIFIER);
    public static final HotkeyConfig TOGGLE_ELYTRA_FLYING = new HotkeyConfig("stopElytraFlying", "", KeyBindSettings.INGAME_MODIFIER);
    public static final HotkeyConfig TOGGLE_MAIN_HAND = new HotkeyConfig("toggleMainHand", "", KeyBindSettings.INGAME_MODIFIER);
    public static final HotkeyConfig TICK_STEP_N = new HotkeyConfig("tickStepN", "", KeyBindSettings.INGAME_MODIFIER);

    public static final HotkeyConfig DEBUG = new HotkeyConfig("debug", "", KeyBindSettings.INGAME_MODIFIER);

    public static final List<HotkeyConfig> HOTKEY_LIST = ImmutableList.of(
            CLEAR_GHOST_BLOCK,
            CLEAR_GHOST_BLOCK_RC,
            DROP_INVENTORY,
            OPEN_CONFIG_GUI,
            REFRESH_INVENTORY,
            SWAP_BLOCK,
            TOGGLE_ELYTRA_FLYING,
            TOGGLE_MAIN_HAND,
            TICK_STEP_N,

            DEBUG
    );
}
