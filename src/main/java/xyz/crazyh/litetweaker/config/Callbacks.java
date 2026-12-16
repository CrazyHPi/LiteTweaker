package xyz.crazyh.litetweaker.config;

import net.minecraft.client.Minecraft;
import net.minecraft.client.network.NetHandlerPlayClient;
import xyz.crazyh.litetweaker.util.BlockBlackListHelper;
import xyz.crazyh.litetweaker.util.EntityUtils;
import xyz.crazyh.litetweaker.util.PacketDelayer;
import xyz.crazyh.litetweaker.util.RandomUtils;
import xyz.crazyh.litetweaker.util.SoundUtils;
import xyz.crazyh.litetweaker.util.autoInventoryProcess.DropPlayerInventory;

public class Callbacks {
    public static void init() {
        Hotkeys.OPEN_CONFIG_GUI.createCallbackForAction(Actions.OPEN_CONFIG_GUI);
        Hotkeys.CLEAR_GHOST_BLOCK.createCallbackForAction(Actions.CLEAR_GHOST_BLOCK);
        Hotkeys.REFRESH_INVENTORY.createCallbackForAction(Actions.REFRESH_INVENTORY);
        Hotkeys.TOGGLE_MAIN_HAND.createCallbackForAction(Actions.TOGGLE_MAIN_HAND);
        Hotkeys.CLEAR_GHOST_BLOCK_RC.createCallbackForAction(Actions.CLEAR_GHOST_BLOCK_RC);
        Hotkeys.SWAP_BLOCK.createCallbackForAction(Actions.SWAP_BLOCK);
        Hotkeys.TOGGLE_ELYTRA_FLYING.createCallbackForAction(Actions.TOGGLE_ELYTRA_FLYING);
        Hotkeys.DROP_INVENTORY.createCallbackForAction(Actions.DROP_INVENTORY);

        Configs.Generic.CUSTOM_TITLE.setValueLoadCallback(RandomUtils::changeTitle);
        Configs.Generic.CUSTOM_TITLE.setValueChangeCallback((newValue, oldValue) -> RandomUtils.changeTitle(newValue));

        Configs.Generic.PERIMETER_WALL_LIST.setValueLoadCallback(BlockBlackListHelper::updatePeriWallHelper);
        Configs.Generic.PERIMETER_WALL_LIST.setValueChangeCallback(((newValue, oldValue) -> BlockBlackListHelper.updatePeriWallHelper(newValue)));

        Configs.Generic.BLOCK_HIT_LIST.setValueLoadCallback(BlockBlackListHelper::updateBlockHitRestriction);
        Configs.Generic.BLOCK_HIT_LIST.setValueChangeCallback((newValue, oldValue) -> BlockBlackListHelper.updateBlockHitRestriction(newValue));

        Configs.Generic.ITEM_DROP_LIST.setValueLoadCallback(DropPlayerInventory::updateItemDropList);
        Configs.Generic.ITEM_DROP_LIST.setValueChangeCallback(((newValue, oldValue) -> DropPlayerInventory.updateItemDropList(newValue)));

        TweaksToggle.PACKET_DELAYER.getBooleanConfig().setValueChangeCallback((enabled, oldValue) -> {
            NetHandlerPlayClient connection = Minecraft.getMinecraft().getConnection();
            if (!enabled && connection != null && connection.getNetworkManager().isChannelOpen()) {
                ((PacketDelayer) connection).litetweaker$flushDelayedPackets();
            }
        });

        TweaksToggle.RAISE_SOUND_CHANNEL.getBooleanConfig().setValueLoadCallback(newValue -> RandomUtils.riseSoundChannel(newValue, false));
        TweaksToggle.RAISE_SOUND_CHANNEL.getBooleanConfig().setValueChangeCallback((newValue, oldValue) -> RandomUtils.riseSoundChannel(newValue, false));

        TweaksToggle.REDUCE_SOUND_VOLUME.getBooleanConfig().setValueChangeCallback(((newValue, oldValue) -> SoundUtils.SOUND_COUNTER.clear()));

        TweaksToggle.ALWAYS_RENDER_BARRIER_MODEL.getBooleanConfig().setValueChangeCallback((n, o) -> Minecraft.getMinecraft().renderGlobal.loadRenderers());
        TweaksToggle.ALWAYS_RENDER_STRUCTURE_VOID_MODEL.getBooleanConfig().setValueChangeCallback((n, o) -> Minecraft.getMinecraft().renderGlobal.loadRenderers());

        Configs.Generic.ENTITY_HIT_LIST.setValueLoadCallback(EntityUtils::updateEntityHitRestriction);
        Configs.Generic.ENTITY_HIT_LIST.setValueChangeCallback(((newValue, oldValue) -> EntityUtils.updateEntityHitRestriction(newValue)));
    }
}
