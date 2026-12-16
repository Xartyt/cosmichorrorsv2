package com.cosmichorror.client;

import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

public final class Settings {
    private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("cosmichorror-client.properties");

    public static void load() {
        if (!Files.exists(FILE)) return;
        try (var in = Files.newBufferedReader(FILE)) {
            Properties p = new Properties();
            p.load(in);
            ClientState.safeMode = Boolean.parseBoolean(p.getProperty("safeMode", "false"));
        } catch (IOException ignored) {}
    }

    public static void save() {
        try {
            Properties p = new Properties();
            p.setProperty("safeMode", Boolean.toString(ClientState.safeMode));
            try (var out = Files.newBufferedWriter(FILE)) {
                p.store(out, "CosmicHorror client settings");
            }
        } catch (IOException ignored) {}
    }

    private Settings() {}
}
