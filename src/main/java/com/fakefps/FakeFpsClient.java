package com.fakefps;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class FakeFpsClient implements ClientModInitializer {
    public static final Logger LOGGER = LoggerFactory.getLogger("FakeFPS");
    private static int shownFps = 2748;
    private static long nextUpdate = 0L;

    @Override
    public void onInitializeClient() {
        FakeFpsConfig.load();
        HudElementRegistry.addLast(Identifier.fromNamespaceAndPath("fakefps", "fake_fps"),
            (graphics, deltaTracker) -> {
                Minecraft client = Minecraft.getInstance();
                if (!FakeFpsConfig.enabled || client.options.hideGui || client.screen != null) return;

                long now = System.currentTimeMillis();
                if (now >= nextUpdate) {
                    shownFps = FakeFpsConfig.randomFps();
                    nextUpdate = now + 1000L;
                }

                int width = client.getWindow().getGuiScaledWidth();
                int height = client.getWindow().getGuiScaledHeight();
                int textWidth = client.font.width("FPS: " + shownFps);
                int x = FakeFpsConfig.x;
                int y = FakeFpsConfig.y;

                switch (FakeFpsConfig.position) {
                    case "TOP_RIGHT" -> x = width - textWidth - FakeFpsConfig.x;
                    case "BOTTOM_LEFT" -> y = height - 10 - FakeFpsConfig.y;
                    case "BOTTOM_RIGHT" -> {
                        x = width - textWidth - FakeFpsConfig.x;
                        y = height - 10 - FakeFpsConfig.y;
                    }
                    default -> { }
                }

                graphics.text(client.font, "FPS: " + shownFps, x, y, 0xFFFFFFFF);
            });
    }
}
