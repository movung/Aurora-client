package dev.aurora.client.screen;

import dev.aurora.client.config.AuroraConfig;
private void drawCard(
    DrawContext c, String name,
    int x, int y, int w, int h,
    int mouseX, int mouseY
) {
    boolean hover = mouseX >= x && mouseX <= x + w
        && mouseY >= y && mouseY <= y + h;

    // Непрозрачная карточка
    c.fill(x, y, x + w, y + h, hover ? HOVER : CARD);

    // Фиолетовая верхняя линия
    c.fill(x, y, x + w, y + 2, PURPLE);

    // Иконка
    c.fill(x + 9, y + 12, x + 31, y + 34, 0xFF49316B);

    c.drawCenteredTextWithShadow(
        textRenderer,
        Text.literal("✦"),
        x + 20, y + 18,
        0xFFFFFFFF
    );

    // Название — белый чёткий текст
    c.drawText(
        textRenderer,
        Text.literal(name),
        x + 38, y + 12,
        0xFFFFFFFF,
        true
    );

    // Описание
    c.drawText(
        textRenderer,
        Text.literal(description(name)),
        x + 10, y + 48,
        0xFFD8C9EC,
        true
    );

    // Переключатель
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
