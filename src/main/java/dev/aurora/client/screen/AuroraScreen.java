
package dev.aurora.client.screen;

import dev.aurora.client.config.AuroraConfig;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public final class AuroraScreen extends Screen {
    private String tab = "Combat";
    private String expanded = "";
    private int left, top;

    private static final int PURPLE = 0xFF9B55FF;
    private static final int TEXT = 0xFFF0DFFF;
    private static final int MUTED = 0xFFAA91C8;
    private static final int PANEL = 0xF51A1029;
    private static final int CARD = 0xFF302044;
    private static final int ACTIVE = 0xFF573477;

    public AuroraScreen() {
        super(Text.literal("Aurora Client"));
    }

    @Override
    protected void init() {
        clearChildren();
        left = (width - 560) / 2;
        top = (height - 350) / 2;

        String[] tabs = {"Combat", "Visuals", "HUD", "Misc", "About"};
        for (int i = 0; i < tabs.length; i++) {
            final String name = tabs[i];
            int yy = top + 78 + i * 43;
            addAction(name, left + 14, yy, 125, 34, () -> {
                tab = name;
                expanded = "";
                init();
            });
        }

        int x = left + 158;
        int y = top + 78;
        int w = 382;

        if (tab.equals("Combat")) {
            module("KillAura", "killaura", AuroraConfig.killAura, x, y, w,
                () -> AuroraConfig.killAura = !AuroraConfig.killAura);
            y += 43;
            if (expanded.equals("killaura")) {
                setting("Range", AuroraConfig.killAuraRange + " blocks", x, y, w,
                    () -> AuroraConfig.killAuraRange =
                        AuroraConfig.killAuraRange >= 6 ? 2 : AuroraConfig.killAuraRange + 0.5);
                y += 31;
                setting("CPS", String.valueOf(AuroraConfig.killAuraCps), x, y, w,
                    () -> AuroraConfig.killAuraCps =
                        AuroraConfig.killAuraCps >= 20 ? 5 : AuroraConfig.killAuraCps + 1);
                y += 39;
            }

            module("TriggerBot", "trigger", AuroraConfig.triggerBot, x, y, w,
                () -> AuroraConfig.triggerBot = !AuroraConfig.triggerBot);
            y += 43;
            if (expanded.equals("trigger")) {
                setting("Range", AuroraConfig.triggerRange + " blocks", x, y, w,
                    () -> AuroraConfig.triggerRange =
                        AuroraConfig.triggerRange >= 6 ? 2 : AuroraConfig.triggerRange + 0.5);
                y += 31;
                setting("Delay", AuroraConfig.triggerDelay + " ms", x, y, w,
                    () -> AuroraConfig.triggerDelay =
                        AuroraConfig.triggerDelay >= 300 ? 0 : AuroraConfig.triggerDelay + 25);
                y += 31;
                toggle("Only Criticals", AuroraConfig.onlyCriticals, x, y, w,
                    () -> AuroraConfig.onlyCriticals = !AuroraConfig.onlyCriticals);
                y += 39;
            }

            module("AimAssist", "aimassist", AuroraConfig.aimAssist, x, y, w,
                () -> AuroraConfig.aimAssist = !AuroraConfig.aimAssist);
            y += 43;
            if (expanded.equals("aimassist")) {
                setting("FOV", AuroraConfig.aimFov + "°", x, y, w,
                    () -> AuroraConfig.aimFov =
                        AuroraConfig.aimFov >= 180 ? 30 : AuroraConfig.aimFov + 10);
                y += 31;
                setting("Speed", String.valueOf(AuroraConfig.aimSpeed), x, y, w,
                    () -> AuroraConfig.aimSpeed =
                        AuroraConfig.aimSpeed >= 10 ? 1 : AuroraConfig.aimSpeed + 1);
                y += 31;
                setting("Range", AuroraConfig.aimRange + " blocks", x, y, w,
                    () -> AuroraConfig.aimRange =
                        AuroraConfig.aimRange >= 6 ? 2 : AuroraConfig.aimRange + 0.5);
                y += 39;
            }

            module("AirStuck", "airstuck", AuroraConfig.airStuck, x, y, w,
                () -> AuroraConfig.airStuck = !AuroraConfig.airStuck);
            y += 43;
            module("ShiftTap", "shifttap", AuroraConfig.shiftTap, x, y, w,
                () -> AuroraConfig.shiftTap = !AuroraConfig.shiftTap);
        }

        if (tab.equals("Visuals")) {
            toggle("Hit particles", AuroraConfig.hitParticles, x, y, w,
                () -> AuroraConfig.hitParticles = !AuroraConfig.hitParticles);
        }

        if (tab.equals("HUD")) {
            toggle("Keystrokes HUD", AuroraConfig.keystrokes, x, y, w,
                () -> AuroraConfig.keystrokes = !AuroraConfig.keystrokes);
            toggle("Coordinates HUD", AuroraConfig.coordinates, x, y + 43, w,
                () -> AuroraConfig.coordinates = !AuroraConfig.coordinates);
            toggle("Welcome text", AuroraConfig.welcomeText, x, y + 86, w,
                () -> AuroraConfig.welcomeText = !AuroraConfig.welcomeText);
        }

        if (tab.equals("Misc")) {
            label("Aurora Client settings", x, y, w);
            label("More features coming soon", x, y + 43, w);
        }

        if (tab.equals("About")) {
            label("AURORA CLIENT v0.2.0", x, y, w);
            label("Purple edition", x, y + 43, w);
        }

        addAction("CLOSE", left + 158, top + 310, w, 26, this::close);
    }

    private void module(String name, String id, boolean enabled,
                        int x, int y, int w, Runnable action) {
        addAction(name + "   " + (enabled ? "ON" : "OFF"),
            x, y, w - 45, 34, () -> {
                action.run();
                AuroraConfig.save();
                init();
            });

        addAction(expanded.equals(id) ? "▲" : "▼",
            x + w - 40, y, 40, 34, () -> {
                expanded = expanded.equals(id) ? "" : id;
                init();
            });
    }

    private void toggle(String name, boolean enabled,
                        int x, int y, int w, Runnable action) {
        addAction(name + "   " + (enabled ? "ON" : "OFF"),
            x, y, w, 34, () -> {
                action.run();
                AuroraConfig.save();
                init();
            });
    }

    private void setting(String name, String value, int x, int y,
                         int w, Runnable action) {
        addAction(name + "     " + value + "     +",
            x + 12, y, w - 12, 27, () -> {
                action.run();
                AuroraConfig.save();
                init();
            });
    }

    private void label(String value, int x, int y, int w) {
        addAction(value, x, y, w, 34, () -> {});
    }

    private void addAction(String value, int x, int y, int w,
                           int h, Runnable action) {
        addDrawableChild(ButtonWidget.builder(Text.literal(value), b -> action.run())
            .dimensions(x, y, w, h).build());
    }

    @Override
    public void render(DrawContext c, int mx, int my, float delta) {
        renderBackground(c, mx, my, delta);

        c.fill(left, top, left + 560, top + 350, 0xE9080612);
        c.fill(left, top, left + 560, top + 4, PURPLE);
        c.fill(left + 8, top + 8, left + 552, top + 48, PANEL);
        c.fill(left + 8, top + 56, left + 148, top + 340, PANEL);
        c.fill(left + 153, top + 56, left + 552, top + 340, PANEL);
        c.fill(left + 149, top + 56, left + 151, top + 340, 0xFF7442A0);

        c.drawText(textRenderer, "AURORA CLIENT",
            left + 20, top + 21, 0xFFE1B7FF, false);
        c.drawText(textRenderer, "PURPLE EDITION  •  v0.2.0",
            left + 375, top + 21, MUTED, false);
        c.drawText(textRenderer, tab.toUpperCase(),
            left + 170, top + 64, TEXT, false);
        c.drawText(textRenderer, "MODULES",
            left + 22, top + 62, MUTED, false);
        c.drawText(textRenderer, "RIGHT SHIFT  •  OPEN MENU",
            left + 20, top + 326, MUTED, false);

        super.render(c, mx, my, delta);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
