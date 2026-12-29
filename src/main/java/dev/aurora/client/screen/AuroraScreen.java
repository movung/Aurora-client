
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

    public AuroraScreen() {
        super(Text.literal("Aurora Client"));
    }

    @Override
    protected void init() {
        clearChildren();

        left = (width - 540) / 2;
        top = (height - 340) / 2;

        int sx = left + 14;
        int sy = top + 65;

        addTab("Combat", sx, sy);
        addTab("Visuals", sx, sy + 38);
        addTab("HUD", sx, sy + 76);
        addTab("Misc", sx, sy + 114);
        addTab("About", sx, sy + 152);

        int x = left + 155;
        int y = top + 65;
        int w = 365;

        if (tab.equals("Combat")) {
            addModule("KillAura", "killaura", AuroraConfig.killAura,
                x, y, w, () -> AuroraConfig.killAura = !AuroraConfig.killAura);
            y += 42;

            if (expanded.equals("killaura")) {
                addSetting("Range: " + AuroraConfig.killAuraRange,
                    x, y, w, () -> AuroraConfig.killAuraRange =
                    AuroraConfig.killAuraRange >= 6 ? 2 : AuroraConfig.killAuraRange + 0.5);
                y += 28;
                addSetting("CPS: " + AuroraConfig.killAuraCps,
                    x, y, w, () -> AuroraConfig.killAuraCps =
                    AuroraConfig.killAuraCps >= 20 ? 5 : AuroraConfig.killAuraCps + 1);
                y += 36;
            }

            addModule("TriggerBot", "trigger", AuroraConfig.triggerBot,
                x, y, w, () -> AuroraConfig.triggerBot = !AuroraConfig.triggerBot);
            y += 42;

            if (expanded.equals("trigger")) {
                addSetting("Range: " + AuroraConfig.triggerRange,
                    x, y, w, () -> AuroraConfig.triggerRange =
                    AuroraConfig.triggerRange >= 6 ? 2 : AuroraConfig.triggerRange + 0.5);
                y += 28;
                addSetting("Delay: " + AuroraConfig.triggerDelay,
                    x, y, w, () -> AuroraConfig.triggerDelay =
                    AuroraConfig.triggerDelay >= 300 ? 0 : AuroraConfig.triggerDelay + 25);
                y += 28;
                addToggleSetting("Only Criticals", AuroraConfig.onlyCriticals,
                    x, y, w, () -> AuroraConfig.onlyCriticals = !AuroraConfig.onlyCriticals);
                y += 36;
            }

            addModule("AimAssist", "aimassist", AuroraConfig.aimAssist,
                x, y, w, () -> AuroraConfig.aimAssist = !AuroraConfig.aimAssist);
            y += 42;

            if (expanded.equals("aimassist")) {
                addSetting("FOV: " + AuroraConfig.aimFov,
                    x, y, w, () -> AuroraConfig.aimFov =
                    AuroraConfig.aimFov >= 180 ? 30 : AuroraConfig.aimFov + 10);
                y += 28;
                addSetting("Speed: " + AuroraConfig.aimSpeed,
                    x, y, w, () -> AuroraConfig.aimSpeed =
                    AuroraConfig.aimSpeed >= 10 ? 1 : AuroraConfig.aimSpeed + 1);
                y += 28;
                addSetting("Range: " + AuroraConfig.aimRange,
                    x, y, w, () -> AuroraConfig.aimRange =
                    AuroraConfig.aimRange >= 6 ? 2 : AuroraConfig.aimRange + 0.5);
                y += 36;
            }

            addModule("AirStuck", "airstuck", AuroraConfig.airStuck,
                x, y, w, () -> AuroraConfig.airStuck = !AuroraConfig.airStuck);
            y += 42;

            addModule("ShiftTap", "shifttap", AuroraConfig.shiftTap,
                x, y, w, () -> AuroraConfig.shiftTap = !AuroraConfig.shiftTap);
        }

        if (tab.equals("Visuals")) {
            addToggleSetting("Hit particles", AuroraConfig.hitParticles,
                x, y, w, () -> AuroraConfig.hitParticles = !AuroraConfig.hitParticles);
        }

        if (tab.equals("HUD")) {
            addToggleSetting("Keystrokes HUD", AuroraConfig.keystrokes,
                x, y, w, () -> AuroraConfig.keystrokes = !AuroraConfig.keystrokes);
            addToggleSetting("Coordinates HUD", AuroraConfig.coordinates,
                x, y + 38, w, () -> AuroraConfig.coordinates = !AuroraConfig.coordinates);
            addToggleSetting("Welcome text", AuroraConfig.welcomeText,
                x, y + 76, w, () -> AuroraConfig.welcomeText = !AuroraConfig.welcomeText);
        }

        if (tab.equals("Misc")) {
            addLabel("More Aurora settings coming soon", x, y, w);
        }

        if (tab.equals("About")) {
            addLabel("AURORA CLIENT v0.2.0", x, y, w);
        }

        addDrawableChild(ButtonWidget.builder(Text.literal("Close"), b -> close())
            .dimensions(left + 155, top + 300, 365, 24).build());
    }

    private void addTab(String name, int x, int y) {
        addDrawableChild(ButtonWidget.builder(
            Text.literal((tab.equals(name) ? "◆ " : "") + name),
            b -> {
                tab = name;
                expanded = "";
                init();
            }).dimensions(x, y, 125, 29).build());
    }

    private void addModule(String name, String id, boolean enabled,
                           int x, int y, int w, Runnable toggle) {
        addDrawableChild(ButtonWidget.builder(
            Text.literal(name + ": " + (enabled ? "ON" : "OFF")),
            b -> {
                toggle.run();
                AuroraConfig.save();
                init();
            }).dimensions(x, y, w - 42, 30).build());

        addDrawableChild(ButtonWidget.builder(
            Text.literal(expanded.equals(id) ? "▲" : "▼"),
            b -> {
                expanded = expanded.equals(id) ? "" : id;
                init();
            }).dimensions(x + w - 38, y, 38, 30).build());
    }

    private void addSetting(String label, int x, int y, int w, Runnable action) {
        addDrawableChild(ButtonWidget.builder(Text.literal(label + "  +"),
            b -> {
                action.run();
                AuroraConfig.save();
                init();
            }).dimensions(x + 12, y, w - 12, 24).build());
    }

    private void addToggleSetting(String label, boolean state,
                                  int x, int y, int w, Runnable action) {
        addDrawableChild(ButtonWidget.builder(
            Text.literal(label + ": " + (state ? "ON" : "OFF")),
            b -> {
                action.run();
                AuroraConfig.save();
                init();
            }).dimensions(x, y, w, 30).build());
    }

    private void addLabel(String label, int x, int y, int w) {
        addDrawableChild(ButtonWidget.builder(Text.literal(label), b -> {})
            .dimensions(x, y, w, 30).build());
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        renderBackground(context, mouseX, mouseY, delta);

        context.fill(left, top, left + 540, top + 340, 0xF5100922);
        context.fill(left, top, left + 540, top + 4, 0xFFAD45FF);
        context.fill(left, top + 45, left + 540, top + 46, 0xFF6930A8);
        context.fill(left + 143, top + 46, left + 144, top + 340, 0xFF512477);

        context.drawText(textRenderer, "AURORA CLIENT",
            left + 18, top + 17, 0xFFD49AFF, false);
        context.drawText(textRenderer, tab,
            left + 155, top + 48, 0xFFE2C2FF, false);

        super.render(context, mouseX, mouseY, delta);

        context.drawText(textRenderer, "RIGHT SHIFT  •  OPEN MENU",
            left + 18, top + 318, 0xFFB987E8, false);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
