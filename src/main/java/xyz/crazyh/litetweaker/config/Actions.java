package xyz.crazyh.litetweaker.config;

import malilib.action.Action;
import malilib.action.NamedAction;
import malilib.action.ParameterizedAction;
import malilib.action.util.ActionUtils;
import malilib.listener.EventListener;
import xyz.crazyh.litetweaker.Reference;
import xyz.crazyh.litetweaker.gui.ConfigScreen;
import xyz.crazyh.litetweaker.helpers.AntiGhostBlock;
import xyz.crazyh.litetweaker.util.RandomUtils;
import xyz.crazyh.litetweaker.helpers.RefreshInventory;
import xyz.crazyh.litetweaker.helpers.autoInventoryProcess.DropPlayerInventory;

public class Actions {
    public static final NamedAction OPEN_CONFIG_GUI = register("openConfigScreen", ConfigScreen::open);
    public static final NamedAction CLEAR_GHOST_BLOCK = register("clearGhostBlock", AntiGhostBlock::clearGBLeftWithMsg);
    public static final NamedAction CLEAR_GHOST_BLOCK_RC = register("clearGhostBlockRightClick", AntiGhostBlock::clearGBRightWithMsg);
    public static final NamedAction REFRESH_INVENTORY = register("refreshInventory", RefreshInventory::refreshInv);
    public static final NamedAction TOGGLE_MAIN_HAND = register("toggleMainHand", RandomUtils::swapMainHand);
    public static final NamedAction SWAP_BLOCK = register("swapBlock", RandomUtils::swapBlock);
    public static final NamedAction TOGGLE_ELYTRA_FLYING = register("stopElytraFlying", RandomUtils::toggleElytraFlying);
    public static final NamedAction DROP_INVENTORY = register("dropInventory", DropPlayerInventory::dropInventory);
    public static final NamedAction TICK_STEP_N = register("tickStepN", RandomUtils::replayTickStep);

    public static void init() {
        for (TweaksToggle tweak : TweaksToggle.VALUES) {
            ActionUtils.registerBooleanConfigActions(Reference.MOD_INFO, tweak.getBooleanConfig(), tweak.getKeyBind());
        }

        for (DisableToggle disable : DisableToggle.VALUES) {
            ActionUtils.registerBooleanConfigActions(Reference.MOD_INFO, disable.getBooleanConfig(), disable.getKeyBind());
        }

        ActionUtils.registerBooleanConfigActions(Configs.Generic.OPTIONS);
    }

    //register
    private static NamedAction register(String name, EventListener action) {
        return ActionUtils.register(Reference.MOD_INFO, name, action);
    }

    private static NamedAction register(String name, Action action) {
        return ActionUtils.register(Reference.MOD_INFO, name, action);
    }

    private static NamedAction register(String name, ParameterizedAction action) {
        return ActionUtils.register(Reference.MOD_INFO, name, action);
    }


}
