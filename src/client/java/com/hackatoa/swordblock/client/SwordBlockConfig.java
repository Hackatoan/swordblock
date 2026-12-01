package com.hackatoa.swordblock.client;

import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

// Remembers the two toggle keys' state across restarts in config/swordblock.properties.
// The file is only written after a toggle key is pressed, so untouched installs keep the defaults.
public final class SwordBlockConfig {
    private SwordBlockConfig() {}

    private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("swordblock.properties");

    public static void load() {
        if (!Files.isRegularFile(FILE)) return;
        Properties props = new Properties();
        try (Reader reader = Files.newBufferedReader(FILE)) {
            props.load(reader);
        } catch (IOException | IllegalArgumentException e) {
            return; // unreadable file: keep defaults
        }
        SwordBlockState.enabled = Boolean.parseBoolean(props.getProperty("enabled", "true"));
        SwordBlockState.hideShields = Boolean.parseBoolean(props.getProperty("hideShields", "true"));
    }

    public static void save() {
        Properties props = new Properties();
        props.setProperty("enabled", Boolean.toString(SwordBlockState.enabled));
        props.setProperty("hideShields", Boolean.toString(SwordBlockState.hideShields));
        try {
            Files.createDirectories(FILE.getParent());
            try (Writer writer = Files.newBufferedWriter(FILE)) {
                props.store(writer, "SwordBlock toggle state");
            }
        } catch (IOException ignored) {
            // best effort; the toggle still applies for this session
        }
    }
}
