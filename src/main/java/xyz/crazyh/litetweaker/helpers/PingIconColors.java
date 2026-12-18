package xyz.crazyh.litetweaker.helpers;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.renderer.texture.TextureUtil;
import net.minecraft.client.resources.IReloadableResourceManager;
import net.minecraft.client.resources.IResource;
import net.minecraft.client.resources.IResourceManager;
import xyz.crazyh.litetweaker.LiteTweaker;

import java.awt.image.BufferedImage;
import java.io.IOException;

public final class PingIconColors {
    private static final int[] COLORS = new int[6];

    static {
        IReloadableResourceManager resources = (IReloadableResourceManager) Minecraft.getMinecraft().getResourceManager();
        resources.registerReloadListener(PingIconColors::reload);
    }

    private PingIconColors() {}

    // Row order and thresholds from GuiPlayerTabOverlay.drawPing.
    public static int forPing(int ping) {
        if (ping < 0) return COLORS[5];
        if (ping < 150) return COLORS[0];
        if (ping < 300) return COLORS[1];
        if (ping < 600) return COLORS[2];
        if (ping < 1000) return COLORS[3];
        return COLORS[4];
    }

    private static void reload(IResourceManager manager) {
        for (int row = 0; row < COLORS.length; row++) {
            COLORS[row] = row == 5 ? 0xFF0000 : 0x00FF21;
        }
        try (IResource resource = manager.getResource(Gui.ICONS)) {
            BufferedImage icons = TextureUtil.readBufferedImage(resource.getInputStream());
            if (icons == null) return;
            for (int row = 0; row < COLORS.length; row++) {
                COLORS[row] = signalColor(icons, 176 + row * 8, COLORS[row]);
            }
        } catch (IOException e) {
            LiteTweaker.LOGGER.warn("Could not read ping icons, using vanilla colors", e);
        }
    }

    // Prefer bright, saturated pixels over inactive bars and shadows in the 10x8 sprite.
    private static int signalColor(BufferedImage icons, int top, int color) {
        int best = 0;
        for (int y = top * icons.getHeight() / 256; y < (top + 8) * icons.getHeight() / 256; y++) {
            for (int x = 0; x < 10 * icons.getWidth() / 256; x++) {
                int pixel = icons.getRGB(x, y);
                int r = pixel >> 16 & 255, g = pixel >> 8 & 255, b = pixel & 255;
                int bright = Math.max(r, Math.max(g, b));
                int dark = Math.min(r, Math.min(g, b));
                int score = (2 * bright - dark) * (pixel >>> 24);
                if (score > best) {
                    best = score;
                    color = pixel & 0xFFFFFF;
                }
            }
        }
        return color;
    }
}
