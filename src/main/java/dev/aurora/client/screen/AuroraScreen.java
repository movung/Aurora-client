
package dev.aurora.client.screen;

import dev.aurora.client.config.AuroraConfig;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

public final class AuroraScreen extends Screen {
    private String tab = "Combat";
    private String search = "";
    private String expanded = "";

    private int left, top, panelW, panelH;
    private int scroll = 0;

    private static final int PURPLE = 0xFFB36BFF;
    private static final int BG = 0xF5100D20;
    private static final int CARD = 0xE9282042;
    private static final int CARD_HOVER = 0xFF443064;
    private static final int WHITE = 0xFFF4E9FF;
    private static final int MUTED = 0xFFB5A4D0;
    private static final int BLUE_PURPLE = 0xFF8650D8;

    public AuroraScreen() {
        super(Text.literal("Aurora Client"));
    }

    @Override
    protected void init() {
        panelW = Math.min(760, width - 24);
        panelH = Math.min(480, height - 24);
        left = (width - panelW) / 2;
        top = (height - panelH) / 2;
    }

    private String[] modules() {
        return switch (tab) {
            case "Combat" -> new String[]{
                "KillAura", "TriggerBot", "AimAssist", "AirStuck", "ShiftTap"
            };
            case "Visuals" -> new String[]{"Hit particles"};
            case "HUD" -> new String[]{
                "Keystrokes HUD", "Coordinates HUD", "Welcome text"
            };
            case "Misc" -> new String[]{"Coming soon"};
            default -> new String[]{"Aurora Client v0.2.0"};
        };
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
        }
        AuroraConfig.save();
    }

    private String description(String name) {
        return switch (name) {
            case "KillAura" -> "Combat module settings";
            case "TriggerBot" -> "Attack when a target is in sight";
            case "AimAssist" -> "Aim assistance settings";
            case "AirStuck" -> "Air movement settings";
            case "ShiftTap" -> "Movement settings";
            case "Hit particles" -> "Visual hit effects";
            case "Keystrokes HUD" -> "Show pressed movement keys";
            case "Coordinates HUD" -> "Show player coordinates";
            case "Welcome text" -> "Show welcome message";
            default -> "Aurora Client";
        };
    }

    private void drawCard(DrawContext c, String name, int x, int y, int w, int h,
                          int mouseX, int mouseY) {
        boolean hover = mouseX >= x && mouseX <= x + w
            && mouseY >= y && mouseY <= y + h;

        c.fill(x, y, x + w, y + h, hover ? CARD_HOVER : CARD);
        c.fill(x, y, x + w, y + 2, PURPLE);
        c.fill(x + 12, y + 14, x + 43, y + 45, 0xFF49316B);

        c.drawCenteredTextWithShadow(
            textRenderer, Text.literal("✦"), x + 27, y + 23, PURPLE
        );

        c.drawText(textRenderer, name, x + 52, y + 17, WHITE, false);
        c.drawText(textRenderer, description(name),
            x + 14, y + 57, MUTED, false);

        if (!name.equals("Coming soon") &&
            !name.equals("Aurora Client v0.2.0")) {
            boolean on = enabled(name);

            int sx = x + w - 56;
            int sy = y + 16;

            c.fill(sx, sy, sx + 42, sy + 22,
                on ? BLUE_PURPLE : 0xFF51475F);

            int knobX = on ? sx + 23 : sx + 3;
            c.fill(knobX, sy + 3, knobX + 16, sy + 19, 0xFFFFFFFF);

            c.drawText(textRenderer, "⚙", x + w - 31,
                y + 65, PURPLE, false);
        }
    }

    @Override
    public void render(DrawContext c, int mouseX, int mouseY, float delta) {
        renderBackground(c, mouseX, mouseY, delta);

        c.fill(left, top, left + panelW, top + panelH, BG);

        // Header
        c.fill(left, top, left + panelW, top + 4, PURPLE);
        c.fill(left + 8, top + 8, left + panelW - 8, top + 62,
            0xFF211733);

        c.drawText(textRenderer, "✦ AURORA CLIENT",
            left + 22, top + 27, WHITE, false);
        c.drawText(textRenderer, "PURPLE EDITION  •  v0.2.0",
            left + panelW - 205, top + 27, MUTED, false);

        // Search field
        int searchX = left + panelW - 350;
        int searchY = top + 75;
        c.fill(searchX, searchY, searchX + 185, searchY + 27,
            0xFF29203D);
        c.drawText(textRenderer,
            search.isEmpty() ? "Search..." : search,
            searchX + 10, searchY + 9, MUTED, false);

        // Sidebar
        int sideX = left + 12;
        int sideY = top + 72;
        c.fill(sideX, sideY, sideX + 145, top + panelH - 12,
            0xFF201832);

        c.drawText(textRenderer, "CATEGORIES",
            sideX + 13, sideY + 13, MUTED, false);

        String[] tabs = {
            "Combat", "Visuals", "HUD", "Misc", "About"
        };

        for (int i = 0; i < tabs.length; i++) {
            int yy = sideY + 36 + i * 42;
            boolean selected = tab.equals(tabs[i]);

            if (selected) {
                c.fill(sideX + 7, yy, sideX + 138, yy + 34,
                    0xFF503475);
                c.fill(sideX + 7, yy, sideX + 10, yy + 34, PURPLE);
            }

            c.drawText(textRenderer, tabs[i],
                sideX + 17, yy + 12,
                selected ? WHITE : MUTED, false);
        }

        // Main content
        int contentX = left + 170;
        int contentY = top + 115;
        int contentW = panelW - 190;

        c.drawText(textRenderer, tab,
            contentX, top + 88, WHITE, false);

        String[] list = modules();
        int cardGap = 12;
        int cardW = (contentW - cardGap) / 2;
        int cardH = 100;

        int shown = 0;
        for (String name : list) {
            if (!search.isEmpty() &&
                !name.toLowerCase().contains(search.toLowerCase())) {
                continue;
            }

            int col = shown % 2;
            int row = shown / 2;
            int x = contentX + col * (cardW + cardGap);
            int y = contentY + row * (cardH + 12) - scroll;

            if (y + cardH > contentY - 5 &&
                y < top + panelH - 20) {
                drawCard(c, name, x, y, cardW, cardH, mouseX, mouseY);
            }
            shown++;
        }

        c.drawText(textRenderer, "RIGHT SHIFT  •  AURORA MENU",
            left + 20, top + panelH - 24, MUTED, false);

        super.render(c, mouseX, mouseY, delta);
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (button != 0) return super.mouseClicked(mouseX, mouseY, button);

        int mx = (int) mouseX;
        int my = (int) mouseY;

        if (mx > left + panelW - 30 && my < top + 60) {
            close();
            return true;
        }

        int sideX = left + 12;
        int sideY = top + 108;

        String[] tabs = {"Combat", "Visuals", "HUD", "Misc", "About"};

        for (int i = 0; i < tabs.length; i++) {
            int yy = sideY + i * 42;
            if (inside(mx, my, sideX + 7, yy, 131, 34)) {
                tab = tabs[i];
                scroll = 0;
                search = "";
                return true;
            }
        }

        int searchX = left + panelW - 350;
        int searchY = top + 75;
        if (inside(mx, my, searchX, searchY, 185, 27)) {
            search = "";
            return true;
        }

        int contentX = left + 170;
        int contentY = top + 115;
        int contentW = panelW - 190;
        int gap = 12;
        int cardW = (contentW - gap) / 2;
        int cardH = 100;

        String[] list = modules();
        int shown = 0;

        for (String name : list) {
            if (!search.isEmpty() &&
                !name.toLowerCase().contains(search.toLowerCase())) {
                continue;
            }

            int col = shown % 2;
            int row = shown / 2;
            int x = contentX + col * (cardW + gap);
            int y = contentY + row * (cardH + gap) - scroll;

            if (inside(mx, my, x, y, cardW, cardH)) {
                if (name.equals("Coming soon") ||
                    name.equals("Aurora Client v0.2.0")) {
                    return true;
                }

                if (mx >= x + cardW - 42 && my >= y + 55) {
                    expanded = name;
                    return true;
                }

                toggle(name);
                return true;
            }
            shown++;
        }

        return super.mouseClicked(mouseX, mouseY, button);
    }

    private boolean inside(int mx, int my, int x, int y, int w, int h) {
        return mx >= x && mx <= x + w && my >= y && my <= y + h;
    }

    @Override
    public boolean charTyped(char chr, int modifiers) {
        if (!Character.isISOControl(chr)) {
            search += chr;
            return true;
        }
        return super.charTyped(chr, modifiers);
    }

    @Override
    public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        if (keyCode == GLFW.GLFW_KEY_BACKSPACE && !search.isEmpty()) {
            search = search.substring(0, search.length() - 1);
            return true;
        }
        if (keyCode == GLFW.GLFW_KEY_ESCAPE) {
            close();
            return true;
        }
        return super.keyPressed(keyCode, scanCode, modifiers);
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY,
                                 double horizontalAmount, double verticalAmount) {
        scroll = Math.max(0, scroll - (int) (verticalAmount * 35));
        return true;
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
