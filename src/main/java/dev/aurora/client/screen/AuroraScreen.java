package dev.aurora.client.screen;

import dev.aurora.client.config.AuroraConfig;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public final class AuroraScreen extends Screen {
    private String tab = "Combat";
    private int left;
    private int top;

    public AuroraScreen() { super(Text.literal("Aurora Client")); }

    @Override
    protected void init() {
        clearChildren();
        left = (width - 360) / 2;
        top = (height - 230) / 2;
        int x = left + 18, y = top + 58, w = 156;
        addTab("Combat", x, y, w);
        addTab("Visuals", x + 164, y, w);
        addTab("HUD", x, y + 29, w);
        addTab("About", x + 164, y + 29, w);

        int cy = y + 68;
        if (tab.equals("Combat")) {
            addToggle("Hit particles", AuroraConfig.hitParticles, cy, 0);
        } else if (tab.equals("Visuals")) {
            addToggle("Visual effects", AuroraConfig.hitParticles, cy, 0);
        } else if (tab.equals("HUD")) {
            addToggle("Keystrokes HUD", AuroraConfig.keystrokes, cy, 1);
            addToggle("Coordinates HUD", AuroraConfig.coordinates, cy + 29, 2);
            addToggle("Welcome text", AuroraConfig.welcomeText, cy + 58, 3);
        } else {
            addDrawableChild(ButtonWidget.builder(Text.literal("Aurora Client v0.2.0"), b -> {})
                .dimensions(x, cy, 324, 22).build());
        }
        addDrawableChild(ButtonWidget.builder(Text.literal("Close"), b -> close())
            .dimensions(left + 18, top + 194, 324, 22).build());
    }

    private void addTab(String name, int x, int y, int w) {
        addDrawableChild(ButtonWidget.builder(Text.literal((tab.equals(name) ? "» " : "") + name), b -> {
            tab = name;
            init();
        }).dimensions(x, y, w, 22).build());
    }

    private void addToggle(String label, boolean state, int y, int setting) {
        addDrawableChild(ButtonWidget.builder(Text.literal(label + ": " + (state ? "ON" : "OFF")), b -> {
            switch (setting) {
                case 0 -> AuroraConfig.hitParticles = !AuroraConfig.hitParticles;
                case 1 -> AuroraConfig.keystrokes = !AuroraConfig.keystrokes;
                case 2 -> AuroraConfig.coordinates = !AuroraConfig.coordinates;
                case 3 -> AuroraConfig.welcomeText = !AuroraConfig.welcomeText;
                default -> { }
            }
            AuroraConfig.save();
            init();
        }).dimensions(left + 18, y, 324, 22).build());
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        renderBackground(context, mouseX, mouseY, delta);
        context.fill(left, top, left + 360, top + 230, 0xEE101A32);
        context.fill(left, top, left + 360, top + 3, 0xFF35C8FF);
        context.drawText(textRenderer, "AURORA", left + 18, top + 13, 0xFF75DFFF, false);
        context.drawText(textRenderer, "CLIENT  •  v0.2.0", left + 112, top + 14, 0xFFB7C9E8, false);
        context.fill(left + 18, top + 42, left + 342, top + 43, 0xFF304766);
        super.render(context, mouseX, mouseY, delta);
        context.drawText(textRenderer, "Right Shift  •  Open menu", left + 18, top + 218, 0xFF8198B8, false);
    }

    @Override
    public boolean shouldPause() { return false; }
}
