package xyz.crazyh.litetweaker;

import malilib.registry.Registry;
import net.minecraft.client.Minecraft;
import net.ornithemc.osl.entrypoints.api.client.ClientModInitializer;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.opengl.Display;
import xyz.crazyh.litetweaker.config.InitHandler;
import xyz.crazyh.litetweaker.helpers.*;
import xyz.crazyh.litetweaker.util.*;
import xyz.crazyh.litetweaker.helpers.autoInventoryProcess.DropPlayerInventory;

public class LiteTweaker implements ClientModInitializer {
    public static final Logger LOGGER = LogManager.getLogger(Reference.MOD_NAME);

    /**
     * Fabric Loader preLaunch entrypoint
     */
    public void preLaunch() {
        IconStorage.init();
    }

    /**
     * Called by the OSL entrypoint system very early in the client initialisation cycle,
     * before the game is fully initialised.
     */
    @Override
    public void initClient() {
        Registry.INITIALIZATION_DISPATCHER.registerInitializationHandler(new InitHandler());
    }

    /**
     * Called at the end of every client world tick.
     *
     * @param minecraft    Minecraft instance
     * @param inGame       True if in-game, false if in the menu
     * @param clock        True if this is a new tick, otherwise false if it's a regular frame
     */
    public static void onTick(Minecraft minecraft, boolean inGame, boolean clock) {
        // Alt-tabbing with pauseOnLostFocus disabled can leave the cursor grabbed.
        if (!inGame || !minecraft.inGameHasFocus || !Display.isActive()) {
            RawInput.reset();
        }
        AntiGhostBlock.autoClearGhostBlock(inGame, clock);
        RefreshInventory.autoRefreshInv(inGame, clock);
        AutoFish.autoReUseFishingRod(minecraft, inGame, clock);
        RandomUtils.cancelPlayerFall(minecraft, inGame, clock);
        DropPlayerInventory.autoDropInventory(inGame, clock);
        //RandomUtils.tryToSwap(inGame, clock);
    }

    public static void onJoinGame() {
        RawInput.reset();
    }

    /**
     * Called before the client sends a chat message to the server.
     * This is invoked regardless of whether the message is actually sent successfully.
     *
     * @param message the chat message about to be sent
     */
    public static void onChatMessage(String message) {

    }

    /**
     * Called before the client sends a client-side command (chat message starting with a slash).
     * This is invoked regardless of whether the command is actually sent successfully.
     *
     * @param command the command about to be sent
     */
    public static void onClientCommand(String command) {
        RandomUtils.recordTickStep(command);
    }

}
