
package dev.aurora.client.screen;

import dev.aurora.client.config.AuroraConfig;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

public final class AuroraScreen extends Screen {

    private String tab = "Combat";
    private String search = "";
    private int scroll = 0;

    private int left, top, panelW, panelH;

    private static final int PURPLE = 0xFFB36BFF;
    private static final int BG = 0xFF100D20;
    private static final int CARD = 0xFF241638;
    private static final int HOVER = 0xFF49306B;
    private static final int WHITE = 0xFFF4E9FF;
    private static final int MUTED = 0xFFB5A4D0;

    public AuroraScreen() {
        super(Text.literal("Aurora Client"));
    }

    @Override
    protected void init() {
        panelW = Math.min(540, width - 40);
        panelH = Math.min(300, height - 30);

        left = (width - panelW) / 2;
        top = (height - panelH) / 2;
    }

    private String[] modules() {
        return switch (tab) {
            case "Combat" -> new String[]{
                "KillAura", "TriggerBot", "AimAssist",
                "AirStuck", "ShiftTap"
            };
            case "Visuals" -> new String[]{
                "Hit particles"
            };
            case "HUD" -> new String[]{
                "Keystrokes HUD",
                "Coordinates HUD",
                "Welcome text"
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
            case "KillAura" -> "Combat settings";
            case "TriggerBot" -> "Target settings";
            case "AimAssist" -> "Aim settings";
            case "AirStuck" -> "Movement settings";
            case "ShiftTap" -> "Movement settings";
            case "Hit particles" -> "Visual effects";
            case "Keystrokes HUD" -> "Show pressed keys";
            case "Coordinates HUD" -> "Show coordinates";
            case "Welcome text" -> "Welcome message";
            default -> "Aurora Client";
        };
    }

    private void drawCard(
        DrawContext c, String name,
        int x, int y, int w, int h,
        int mouseX, int mouseY
    ) {
        boolean hover = mouseX >= x && mouseX <= x + w
            && mouseY >= y && mouseY <= y + h;

        c.fill(x, y, x + w, y + h, hover ? HOVER : CARD);
        c.fill(x, y, x + w, y + 2, PURPLE);

        c.fill(x + 9, y + 12, x + 31, y + 34, 0xFF49316B);

        c.drawCenteredTextWithShadow(
            textRenderer, Text.literal("✦"),
            x + 20, y + 18, PURPLE
        );

        c.drawText(
            textRenderer, name,
            x + 38, y + 12, WHITE, false
        );

        c.drawText(
            textRenderer, description(name),
            x + 10, y + 48, MUTED, false
        );

        if (!name.equals("Coming soon")
            && !name.equals("Aurora Client v0.2.0")) {

            boolean on = enabled(name);

            int sx = x + w - 42;
            int sy = y + 12;

            c.fill(
                sx, sy, sx + 34, sy + 18,
                on ? PURPLE : 0xFF51475F
            );

            int knobX = on ? sx + 19 : sx + 2;

            c.fill(
                knobX, sy + 2,
                knobX + 13, sy + 16,
                0xFFFFFFFF
            );
        }
    }

    @Override
    public void render(
        DrawContext c, int mouseX, int mouseY, float delta
    ) {
        // Сначала стандартный фон Minecraft
        super.render(c, mouseX, mouseY, delta);

        // Затем полностью непрозрачный фон Aurora
        c.fill(0, 0, width, height, 0xFF080614);

        // Основное окно
        c.fill(left, top, left + panelW, top + panelH, BG);
        c.fill(left, top, left + panelW, top + 3, PURPLE);

        // Шапка
        c.fill(
            left + 7, top + 8,
            left + panelW - 7, top + 45,
            0xFF211733
        );

        c.drawText(
            textRenderer, "✦ AURORA CLIENT",
            left + 15, top + 22, WHITE, false
        );

        c.drawText(
            textRenderer, "PURPLE EDITION",
            left + panelW - 120, top + 22,
            MUTED, false
        );

        // Закрытие
        c.drawText(
            textRenderer, "X",
            left + panelW - 19, top + 14,
            PURPLE, false
        );

        // Боковая панель
        int sideX = left + 8;
        int sideY = top + 53;

        c.fill(
            sideX, sideY,
            sideX + 105, top + panelH - 9,
            0xFF201832
        );

        c.drawText(
            textRenderer, "MENU",
            sideX + 10, sideY + 9,
            MUTED, false
        );

        String[] tabs = {
            "Combat", "Visuals", "HUD", "Misc", "About"
        };

        for (int i = 0; i < tabs.length; i++) {
            int yy = sideY + 27 + i * 36;
            boolean selected = tab.equals(tabs[i]);

            if (selected) {
                c.fill(
                    sideX + 5, yy,
                    sideX + 100, yy + 29,
                    0xFF503475
                );

                c.fill(
                    sideX + 5, yy,
                    sideX + 8, yy + 29,
                    PURPLE
                );
            }

            c.drawText(
                textRenderer, tabs[i],
                sideX + 13, yy + 10,
                selected ? WHITE : MUTED, false
            );
        }

        // Заголовок раздела
        int contentX = left + 125;
        int contentY = top + 83;
        int contentW = panelW - 137;

        c.drawText(
            textRenderer, tab,
            contentX, top + 59, WHITE, false
        );

        // Поиск
        int searchX = left + panelW - 112;
        int searchY = top + 54;

        c.fill(
            searchX, searchY,
            searchX + 100, searchY + 22,
            0xFF29203D
        );

        c.drawText(
            textRenderer,
            search.isEmpty() ? "Search..." : search,
            searchX + 5, searchY + 7,
            MUTED, false
        );

        // Карточки
        String[] list = modules();

        int gap = 7;
        int cardW = (contentW - gap) / 2;
        int cardH = 68;

        int shown = 0;

        for (String name : list) {
            if (!search.isEmpty()
                && !name.toLowerCase().contains(search.toLowerCase())) {
                continue;
            }

            int col = shown % 2;
            int row = shown / 2;

            int x = contentX + col * (cardW + gap);
            int y = contentY + row * (cardH + gap) - scroll;

            if (y + cardH > contentY && y < top + panelH - 10) {
                drawCard(
                    c, name, x, y,
                    cardW, cardH, mouseX, mouseY
                );
            }

            shown++;
        }

        c.drawText(
            textRenderer, "RIGHT SHIFT  •  AURORA",
            left + 13, top + panelH - 18,
            MUTED, false
        );
    }

    private boolean inside(
        int mx, int my,
        int x, int y, int w, int h
    ) {
        return mx >= x && mx <= x + w
            && my >= y && my <= y + h;
    }

    @Override
    public boolean mouseClicked(
        double mouseX, double mouseY, int button
    ) {
        if (button != 0) {
            return super.mouseClicked(mouseX, mouseY, button);
        }

        int mx = (int) mouseX;
        int my = (int) mouseY;

        if (inside(
            mx, my,
            left + panelW - 25, top + 7, 25, 30
        )) {
            close();
            return true;
        }

        int sideX = left + 8;
        int sideY = top + 80;

        String[] tabs = {
            "Combat", "Visuals", "HUD", "Misc", "About"
        };

        for (int i = 0; i < tabs.length; i++) {
            int yy = sideY + i * 36;

            if (inside(mx, my, sideX + 5, yy, 95, 29)) {
                tab = tabs[i];
                scroll = 0;
                search = "";
                return true;
            }
        }

        int searchX = left + panelW - 112;
        int searchY = top + 54;

        if (inside(mx, my, searchX, searchY, 100, 22)) {
            search = "";
            return true;
        }

        int contentX = left + 125;
        int contentY = top + 83;
        int contentW = panelW - 137;

        int gap = 7;
        int cardW = (contentW - gap) / 2;
        int cardH = 68;

        String[] list = modules();
        int shown = 0;

        for (String name : list) {
            if (!search.isEmpty()
                && !name.toLowerCase().contains(search.toLowerCase())) {
                continue;
            }

            int col = shown % 2;
            int row = shown / 2;

            int x = contentX + col * (cardW + gap);
            int y = contentY + row * (cardH + gap) - scroll;

            if (inside(mx, my, x, y, cardW, cardH)) {
                if (name.equals("Coming soon")
                    || name.equals("Aurora Client v0.2.0")) {
                    return true;
                }

                toggle(name);
                return true;
            }

            shown++;
        }

        return super.mouseClicked(mouseX, mouseY, button);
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
    public boolean keyPressed(
        int keyCode, int scanCode, int modifiers
    ) {
        if (keyCode == GLFW.GLFW_KEY_BACKSPACE
            && !search.isEmpty()) {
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
    public boolean mouseScrolled(
        double mouseX, double mouseY,
        double horizontalAmount, double verticalAmount
    ) {
        scroll = Math.max(
            0, Math.min(300,
            scroll - (int) (verticalAmount * 25))
        );

        return true;
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
