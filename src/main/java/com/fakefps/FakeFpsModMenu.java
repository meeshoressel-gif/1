package com.fakefps;

import com.terraformersmc.modmenu.api.ConfigScreenFactory;
import com.terraformersmc.modmenu.api.ModMenuApi;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public final class FakeFpsModMenu implements ModMenuApi {
    @Override
    public ConfigScreenFactory<?> getModConfigScreenFactory() {
        return parent -> new FakeFpsConfigScreen(parent);
    }

    private static final class FakeFpsConfigScreen extends Screen {
        private final Screen parent;

        protected FakeFpsConfigScreen(Screen parent) {
            super(Component.literal("FakeFPS Settings"));
            this.parent = parent;
        }

        @Override
        protected void init() {
            int center = this.width / 2;
            int top = this.height / 4;

            this.addRenderableWidget(net.minecraft.client.gui.components.Button.builder(
                Component.literal("Display: " + (FakeFpsConfig.enabled ? "ON" : "OFF")), button -> {
                    FakeFpsConfig.enabled = !FakeFpsConfig.enabled;
                    button.setMessage(Component.literal("Display: " + (FakeFpsConfig.enabled ? "ON" : "OFF")));
                    FakeFpsConfig.save();
                }).bounds(center - 100, top, 200, 20).build());

            this.addRenderableWidget(net.minecraft.client.gui.components.Button.builder(
                Component.literal("Position: " + FakeFpsConfig.position.replace('_', ' ')), button -> {
                    String[] positions = {"TOP_LEFT", "TOP_RIGHT", "BOTTOM_LEFT", "BOTTOM_RIGHT"};
                    int index = 0;
                    for (int i = 0; i < positions.length; i++) if (positions[i].equals(FakeFpsConfig.position)) index = i;
                    FakeFpsConfig.position = positions[(index + 1) % positions.length];
                    button.setMessage(Component.literal("Position: " + FakeFpsConfig.position.replace('_', ' ')));
                    FakeFpsConfig.save();
                }).bounds(center - 100, top + 26, 200, 20).build());

            this.addRenderableWidget(net.minecraft.client.gui.components.Button.builder(
                Component.literal("Minimum FPS: " + FakeFpsConfig.minFps), button -> {
                    FakeFpsConfig.minFps = FakeFpsConfig.minFps >= 2900 ? 1000 : FakeFpsConfig.minFps + 100;
                    if (FakeFpsConfig.maxFps < FakeFpsConfig.minFps) FakeFpsConfig.maxFps = FakeFpsConfig.minFps;
                    button.setMessage(Component.literal("Minimum FPS: " + FakeFpsConfig.minFps));
                    FakeFpsConfig.save();
                }).bounds(center - 100, top + 52, 200, 20).build());

            this.addRenderableWidget(net.minecraft.client.gui.components.Button.builder(
                Component.literal("Maximum FPS: " + FakeFpsConfig.maxFps), button -> {
                    FakeFpsConfig.maxFps = FakeFpsConfig.maxFps >= 4000 ? 2000 : FakeFpsConfig.maxFps + 100;
                    if (FakeFpsConfig.minFps > FakeFpsConfig.maxFps) FakeFpsConfig.minFps = FakeFpsConfig.maxFps;
                    button.setMessage(Component.literal("Maximum FPS: " + FakeFpsConfig.maxFps));
                    FakeFpsConfig.save();
                }).bounds(center - 100, top + 78, 200, 20).build());

            this.addRenderableWidget(net.minecraft.client.gui.components.Button.builder(
                Component.literal("Horizontal offset: " + FakeFpsConfig.x), button -> {
                    FakeFpsConfig.x = (FakeFpsConfig.x + 4) % 100;
                    button.setMessage(Component.literal("Horizontal offset: " + FakeFpsConfig.x));
                    FakeFpsConfig.save();
                }).bounds(center - 100, top + 104, 200, 20).build());

            this.addRenderableWidget(net.minecraft.client.gui.components.Button.builder(
                Component.literal("Vertical offset: " + FakeFpsConfig.y), button -> {
                    FakeFpsConfig.y = (FakeFpsConfig.y + 4) % 100;
                    button.setMessage(Component.literal("Vertical offset: " + FakeFpsConfig.y));
                    FakeFpsConfig.save();
                }).bounds(center - 100, top + 130, 200, 20).build());

            this.addRenderableWidget(net.minecraft.client.gui.components.Button.builder(
                Component.literal("Done"), button -> this.onClose())
                .bounds(center - 100, top + 164, 200, 20).build());
        }

        @Override
        public void onClose() {
            FakeFpsConfig.save();
            this.minecraft.setScreen(parent);
        }
    }
}
