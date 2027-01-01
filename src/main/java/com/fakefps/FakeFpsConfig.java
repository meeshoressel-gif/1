package com.fakefps;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.concurrent.ThreadLocalRandom;

public final class FakeFpsConfig {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("fakefps.json");

    public static boolean enabled = true;
    public static int minFps = 2000;
    public static int maxFps = 3000;
    public static int x = 8;
    public static int y = 8;
    public static String position = "TOP_LEFT";

    private FakeFpsConfig() {}

    public static int randomFps() {
        int low = Math.min(minFps, maxFps);
        int high = Math.max(minFps, maxFps);
        return ThreadLocalRandom.current().nextInt(low, high + 1);
    }

    public static void load() {
        if (!Files.exists(FILE)) return;
        try {
            Data d = GSON.fromJson(Files.readString(FILE), Data.class);
            if (d == null) return;
            enabled = d.enabled;
            minFps = Math.max(1, d.minFps);
            maxFps = Math.max(1, d.maxFps);
            x = Math.max(0, d.x);
            y = Math.max(0, d.y);
            position = d.position == null ? "TOP_LEFT" : d.position;
        } catch (Exception e) {
            FakeFpsClient.LOGGER.error("Could not load FakeFPS config", e);
        }
    }

    public static void save() {
        try {
            Data d = new Data();
            d.enabled = enabled; d.minFps = minFps; d.maxFps = maxFps;
            d.x = x; d.y = y; d.position = position;
            Files.createDirectories(FILE.getParent());
            Files.writeString(FILE, GSON.toJson(d));
        } catch (IOException e) {
            FakeFpsClient.LOGGER.error("Could not save FakeFPS config", e);
        }
    }

    private static final class Data {
        boolean enabled = true;
        int minFps = 2000, maxFps = 3000, x = 8, y = 8;
        String position = "TOP_LEFT";
    }
}
