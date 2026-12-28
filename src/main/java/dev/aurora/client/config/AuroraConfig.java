package dev.aurora.client.config;

import net.fabricmc.loader.api.FabricLoader;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

public final class AuroraConfig {
    private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("aurora-client.properties");
    public static boolean hitParticles = true;
    public static boolean keystrokes = true;
    public static boolean coordinates = true;
    public static boolean welcomeText = true;

    private AuroraConfig() {}

    public static void load() {
        Properties p = new Properties();
        if (!Files.exists(FILE)) return;
        try (InputStream in = Files.newInputStream(FILE)) {
            p.load(in);
            hitParticles = Boolean.parseBoolean(p.getProperty("hitParticles", "true"));
            keystrokes = Boolean.parseBoolean(p.getProperty("keystrokes", "true"));
            coordinates = Boolean.parseBoolean(p.getProperty("coordinates", "true"));
            welcomeText = Boolean.parseBoolean(p.getProperty("welcomeText", "true"));
        } catch (IOException ignored) {}
    }

    public static void save() {
        Properties p = new Properties();
        p.setProperty("hitParticles", Boolean.toString(hitParticles));
        p.setProperty("keystrokes", Boolean.toString(keystrokes));
        p.setProperty("coordinates", Boolean.toString(coordinates));
        p.setProperty("welcomeText", Boolean.toString(welcomeText));
        try {
            Files.createDirectories(FILE.getParent());
            try (OutputStream out = Files.newOutputStream(FILE)) { p.store(out, "Aurora Client settings"); }
        } catch (IOException ignored) {}
    }
}
