package dev.aurora.client.config;

import net.fabricmc.loader.api.FabricLoader;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

public final class AuroraConfig {
    private static final Path FILE = FabricLoader.getInstance()
        .getConfigDir().resolve("aurora-client.properties");

    // Combat modules
    public static boolean killAura = false;
    public static boolean triggerBot = false;
    public static boolean aimAssist = false;
    public static boolean airStuck = false;
    public static boolean shiftTap = false;

    // KillAura settings
    public static double killAuraRange = 4.0;
    public static int killAuraCps = 10;
    public static boolean targetPlayers = true;
    public static boolean targetMobs = false;

    // TriggerBot settings
    public static double triggerRange = 3.5;
    public static int triggerDelay = 100;
    public static boolean onlyCriticals = false;

    // AimAssist settings
    public static double aimFov = 90.0;
    public static double aimSpeed = 5.0;
    public static double aimRange = 4.0;

    // Existing HUD settings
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

            killAura = Boolean.parseBoolean(p.getProperty("killAura", "false"));
            triggerBot = Boolean.parseBoolean(p.getProperty("triggerBot", "false"));
            aimAssist = Boolean.parseBoolean(p.getProperty("aimAssist", "false"));
            airStuck = Boolean.parseBoolean(p.getProperty("airStuck", "false"));
            shiftTap = Boolean.parseBoolean(p.getProperty("shiftTap", "false"));

            killAuraRange = Double.parseDouble(p.getProperty("killAuraRange", "4.0"));
            killAuraCps = Integer.parseInt(p.getProperty("killAuraCps", "10"));
            targetPlayers = Boolean.parseBoolean(p.getProperty("targetPlayers", "true"));
            targetMobs = Boolean.parseBoolean(p.getProperty("targetMobs", "false"));

            triggerRange = Double.parseDouble(p.getProperty("triggerRange", "3.5"));
            triggerDelay = Integer.parseInt(p.getProperty("triggerDelay", "100"));
            onlyCriticals = Boolean.parseBoolean(p.getProperty("onlyCriticals", "false"));

            aimFov = Double.parseDouble(p.getProperty("aimFov", "90.0"));
            aimSpeed = Double.parseDouble(p.getProperty("aimSpeed", "5.0"));
            aimRange = Double.parseDouble(p.getProperty("aimRange", "4.0"));

            hitParticles = Boolean.parseBoolean(p.getProperty("hitParticles", "true"));
            keystrokes = Boolean.parseBoolean(p.getProperty("keystrokes", "true"));
            coordinates = Boolean.parseBoolean(p.getProperty("coordinates", "true"));
            welcomeText = Boolean.parseBoolean(p.getProperty("welcomeText", "true"));

        } catch (IOException | NumberFormatException ignored) {}
    }

    public static void save() {
        Properties p = new Properties();

        p.setProperty("killAura", Boolean.toString(killAura));
        p.setProperty("triggerBot", Boolean.toString(triggerBot));
        p.setProperty("aimAssist", Boolean.toString(aimAssist));
        p.setProperty("airStuck", Boolean.toString(airStuck));
        p.setProperty("shiftTap", Boolean.toString(shiftTap));

        p.setProperty("killAuraRange", Double.toString(killAuraRange));
        p.setProperty("killAuraCps", Integer.toString(killAuraCps));
        p.setProperty("targetPlayers", Boolean.toString(targetPlayers));
        p.setProperty("targetMobs", Boolean.toString(targetMobs));

        p.setProperty("triggerRange", Double.toString(triggerRange));
        p.setProperty("triggerDelay", Integer.toString(triggerDelay));
        p.setProperty("onlyCriticals", Boolean.toString(onlyCriticals));

        p.setProperty("aimFov", Double.toString(aimFov));
        p.setProperty("aimSpeed", Double.toString(aimSpeed));
        p.setProperty("aimRange", Double.toString(aimRange));

        p.setProperty("hitParticles", Boolean.toString(hitParticles));
        p.setProperty("keystrokes", Boolean.toString(keystrokes));
        p.setProperty("coordinates", Boolean.toString(coordinates));
        p.setProperty("welcomeText", Boolean.toString(welcomeText));

        try {
            Files.createDirectories(FILE.getParent());
            try (OutputStream out = Files.newOutputStream(FILE)) {
                p.store(out, "Aurora Client settings");
            }
        } catch (IOException ignored) {}
    }
}
