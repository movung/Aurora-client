
package dev.aurora.client.screen;

import dev.aurora.client.config.AuroraConfig;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

public final class AuroraScreen extends Screen {

    private static final float UI_SCALE = 0.80f;

    private static final int PURPLE = 0xFFB66CFF;
    private static final int WHITE = 0xFFF7F0FF;
    private static final int MUTED = 0xFFB5A7C9;
    private static final int PANEL = 0xE8171025;
    private static final int CARD = 0xE9292038;
    private static final int HOVER = 0xFF403052;
    private static final int OFF = 0xFF554B60;

    private String search = "";
    private boolean searchFocused = false;

    private final String[][] categories = {
        {"COMBAT", "KillAura", "TriggerBot", "AimAssist", "AirStuck", "ShiftTap"},
        {"MOVEMENT", "Sprint", "Speed", "Fly", "LongJump"},
        {"VISUALS", "Hit particles", "Fullbright", "ESP", "Tracers"},
        {"PLAYER", "AutoEat", "NoFall", "FastPlace"},
        {"MISC", "Keystrokes HUD", "Coordinates HUD", "Welcome text"}
    };

    private int panelX;
    private int panelY;
    private int panelW;
    private int panelH;

    public AuroraScreen() {
        super(Text.literal("Aurora Client"));
    }

    @Override
    protected void init() {
        panelW = Math.min(width - 24, 900);
        panelH = Math.min(height - 24, 430);

        panelX = (width - panelW) / 2;
        panelY = (height - panelH) / 2;
    }

    private boolean enabled(String name) {
        return switch (name) {
            case "KillAura" -> AuroraConfig.killAura;
            case "TriggerBot" -> AuroraConfig.triggerBot;
            case "AimAssist" -> AuroraConfig.aimAssist;
            case "AirStuck" -> AuroraConfig.airStuck;
            case "ShiftTap" -> AuroraConfig.shiftTap;
            case "Hit particles" -> AuroraConfig.hitParticles;
            case "Keystrokes HUD" -> AuroraConfig.keystrokes;
            case "Coordinates HUD" -> AuroraConfig.coordinates;
            case "Welcome text" -> AuroraConfig.welcomeText;
            default -> false;
        };
    }

    private boolean available(String name) {
        return switch (name) {
            case "KillAura", "TriggerBot", "AimAssist",
                 "AirStuck", "ShiftTap", "Hit particles",
                 "Keystrokes HUD", "Coordinates HUD",
                 "Welcome text" -> true;
            default -> false;
        };
    }

    private void toggle(String name) {
        switch (name) {
            case "KillAura" -> AuroraConfig.killAura = !AuroraConfig.killAura;
            case "TriggerBot" -> AuroraConfig.triggerBot = !AuroraConfig.triggerBot;
            case "AimAssist" -> AuroraConfig.aimAssist = !AuroraConfig.aimAssist;
            case "AirStuck" -> AuroraConfig.airStuck = !AuroraConfig.airStuck;
            case "ShiftTap" -> AuroraConfig.shiftTap = !AuroraConfig.shiftTap;
            case "Hit particles" -> AuroraConfig.hitParticles = !AuroraConfig.hitParticles;
            case "Keystrokes HUD" -> AuroraConfig.keystrokes = !AuroraConfig.keystrokes;
            case "Coordinates HUD" -> AuroraConfig.coordinates = !AuroraConfig.coordinates;
            case "Welcome text" -> AuroraConfig.welcomeText = !AuroraConfig.welcomeText;
            default -> { return; }
        }
        AuroraConfig.save();
    }

    private boolean inside(double mx, double my,
                          int x, int y, int w, int h) {
        return mx >= x && mx <= x + w
            && my >= y && my <= y + h;
    }

    private void drawPanel(DrawContext c, int x, int y,
                           int w, int h) {
        c.fill(x, y, x + w, y + h, PANEL);
        c.fill(x, y, x + w, y + 2, PURPLE);
        c.fill(x, y + h - 1, x + w, y + h, 0xFF49305F);
    }

    private void drawModule(DrawContext c, String name,
                            int x, int y, int w,
                            int mouseX, int mouseY) {
        boolean hover = inside(mouseX, mouseY, x, y, w, 37);
        boolean active = enabled(name);
        boolean usable = available(name);

        c.fill(x, y, x + w, y + 37, hover ? HOVER : CARD);

        c.fill(x + 7, y + 8, x + 27, y + 28,
               usable ? 0xFF493264 : 0xFF30283A);

        c.drawText(textRenderer, "✦",
                   x + 13, y + 14, PURPLE, false);

        c.drawText(textRenderer, name,
                   x + 34, y + 13, usable ? WHITE : MUTED, false);

        if (usable) {
            int sx = x + w - 35;
            int sy = y + 10;

            c.fill(sx, sy, sx + 27, sy + 16,
                   active ? PURPLE : OFF);

            int knob = active ? sx + 15 : sx + 2;

            c.fill(knob, sy + 2, knob + 10, sy + 14,
                   0xFFFFFFFF);
        } else {
            c.drawText(textRenderer, "SOON",
                       x + w - 38, y + 14,
                       0xFF93869F, false);
        }
    }

    @Override
    public void render(DrawContext c, int mouseX,
                       int mouseY, float delta) {

        super.render(c, mouseX, mouseY, delta);

        var matrices = c.getMatrices();
        matrices.push();

        float offsetX = width * (1.0f - UI_SCALE) / 2.0f;
        float offsetY = height * (1.0f - UI_SCALE) / 2.0f;

        matrices.translate(offsetX, offsetY, 0);
        matrices.scale(UI_SCALE, UI_SCALE, 1.0f);

        int scaledMouseX = (int) ((mouseX - offsetX) / UI_SCALE);
        int scaledMouseY = (int) ((mouseY - offsetY) / UI_SCALE);

        c.fill(panelX, panelY,
               panelX + panelW, panelY + panelH,
               0xD9080612);

        c.fill(panelX, panelY,
               panelX + panelW, panelY + 3, PURPLE);

        c.fill(panelX + 8, panelY + 9,
               panelX + panelW - 8, panelY + 49,
               0xFF21172F);

        c.drawText(textRenderer, "✦ AURORA CLIENT",
                   panelX + 18, panelY + 19,
                   WHITE, false);

        c.drawText(textRenderer, "PURPLE EDITION  •  1.21.4",
                   panelX + 155, panelY + 20,
                   MUTED, false);

        c.drawText(textRenderer, "X",
                   panelX + panelW - 24, panelY + 19,
                   PURPLE, false);

        int searchW = Math.min(150, panelW / 4);
        int searchX = panelX + panelW - searchW - 42;
        int searchY = panelY + 14;

        c.fill(searchX, searchY,
               searchX + searchW, searchY + 27,
               0xFF30243D);

        c.drawText(textRenderer,
                   search.isEmpty() ? "Search..." : search,
                   searchX + 7, searchY + 9,
                   WHITE, false);

        int gap = 7;
        int startX = panelX + 10;
        int startY = panelY + 61;
        int availableW = panelW - 20;
        int colW = (availableW - gap * 4) / 5;

        for (int col = 0; col < categories.length; col++) {
            int x = startX + col * (colW + gap);

            drawPanel(c, x, startY, colW, panelH - 92);

            c.drawText(textRenderer, categories[col][0],
                       x + 8, startY + 11,
                       PURPLE, false);

            c.fill(x + 7, startY + 29,
                   x + colW - 7, startY + 30,
                   0xFF57406D);

            int y = startY + 39;

            for (int i = 1; i < categories[col].length; i++) {
                String name = categories[col][i];

                if (!search.isEmpty()
                    && !name.toLowerCase().contains(
                        search.toLowerCase())) {
                    continue;
                }

                drawModule(c, name, x + 6, y,
                           colW - 12, scaledMouseX, scaledMouseY);

                y += 43;
            }
        }

        int configY = panelY + panelH - 51;

        c.fill(panelX + 10, configY,
               panelX + panelW - 10, configY + 38,
               0xFF21172F);

        c.drawText(textRenderer, "CONFIG MANAGER",
                   panelX + 20, configY + 14,
                   PURPLE, false);

        c.drawText(textRenderer, "Default",
                   panelX + 145, configY + 14,
                   WHITE, false);

        c.drawText(textRenderer, "SAVE",
                   panelX + panelW - 125, configY + 14,
                   MUTED, false);

        c.drawText(textRenderer, "LOAD",
                   panelX + panelW - 75, configY + 14,
                   MUTED, false);

        c.drawText(textRenderer, "RIGHT SHIFT  •  AURORA",
                   panelX + 12, panelY + panelH - 9,
                   MUTED, false);

        matrices.pop();
    }

    @Override
    public boolean mouseClicked(double mouseX,
                                double mouseY, int button) {
        double offsetX = width * (1.0 - UI_SCALE) / 2.0;
        double offsetY = height * (1.0 - UI_SCALE) / 2.0;

        mouseX = (mouseX - offsetX) / UI_SCALE;
        mouseY = (mouseY - offsetY) / UI_SCALE;

        if (button != 0) {
            return super.mouseClicked(mouseX, mouseY, button);
        }

        if (inside(mouseX, mouseY,
                   panelX + panelW - 35,
                   panelY + 8, 30, 40)) {
            close();
            return true;
        }

        int searchW = Math.min(150, panelW / 4);
        int searchX = panelX + panelW - searchW - 42;

        searchFocused = inside(mouseX, mouseY,
                               searchX, panelY + 14,
                               searchW, 27);

        int gap = 7;
        int startX = panelX + 10;
        int startY = panelY + 61;
        int availableW = panelW - 20;
        int colW = (availableW - gap * 4) / 5;

        for (int col = 0; col < categories.length; col++) {
            int x = startX + col * (colW + gap);
            int y = startY + 39;

            for (int i = 1; i < categories[col].length; i++) {
                String name = categories[col][i];

                if (!search.isEmpty()
                    && !name.toLowerCase().contains(
                        search.toLowerCase())) {
                    continue;
                }

                if (inside(mouseX, mouseY,
                           x + 6, y, colW - 12, 37)) {
                    if (available(name)) {
                        toggle(name);
                    }
                    return true;
                }

                y += 43;
            }
        }

        return true;
    }

    @Override
    public boolean charTyped(char chr, int modifiers) {
        if (searchFocused && !Character.isISOControl(chr)) {
            search += chr;
            return true;
        }
        return super.charTyped(chr, modifiers);
    }

    @Override
    public boolean keyPressed(int keyCode,
                              int scanCode, int modifiers) {
        if (keyCode == GLFW.GLFW_KEY_ESCAPE) {
            close();
            return true;
        }

        if (searchFocused &&
            keyCode == GLFW.GLFW_KEY_BACKSPACE &&
            !search.isEmpty()) {
            search = search.substring(0, search.length() - 1);
            return true;
        }

        return super.keyPressed(keyCode, scanCode, modifiers);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
