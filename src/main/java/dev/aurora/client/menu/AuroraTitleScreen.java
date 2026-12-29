
package dev.aurora.client.menu;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.TitleScreen;
import net.minecraft.client.gui.screen.multiplayer.MultiplayerScreen;
import net.minecraft.client.gui.screen.world.SelectWorldScreen;
import net.minecraft.text.Text;

public class AuroraTitleScreen extends Screen {

    private static final int PURPLE = 0xFF9B55FF;
    private static final int BUTTON = 0xCC21183D;
    private static final int HOVER = 0xFF59318A;

    private int buttonWidth = 180;
    private int buttonHeight = 28;
    private int startY;

    public AuroraTitleScreen() {
        super(Text.literal("Aurora Client"));
    }

    @Override
    protected void init() {
        startY = height / 2 - 5;
    }

    @Override
    public void render(DrawContext context, int mouseX,
                       int mouseY, float delta) {

        // Тёмный сине-фиолетовый фон
        context.fill(0, 0, width, height, 0xFF080D20);

        // Лёгкое затемнение по краям
        context.fill(0, 0, width, height, 0x44000000);

        // Логотип A
        context.drawCenteredTextWithShadow(
            textRenderer,
            Text.literal("A"),
            width / 2,
            height / 4,
            PURPLE
        );

        context.drawCenteredTextWithShadow(
            textRenderer,
            Text.literal("AURORA CLIENT"),
            width / 2,
            height / 4 + 42,
            0xFFE9D9FF
        );

        drawButton(context, mouseX, mouseY, "Singleplayer", 0);
        drawButton(context, mouseX, mouseY, "Multiplayer", 1);
        drawButton(context, mouseX, mouseY, "Account Manager", 2);
        drawButton(context, mouseX, mouseY, "Settings", 3);
        drawButton(context, mouseX, mouseY, "Exit", 4);

        super.render(context, mouseX, mouseY, delta);
    }

    private void drawButton(DrawContext context,
                            int mouseX, int mouseY,
                            String name, int index) {

        int x = (width - buttonWidth) / 2;
        int y = startY + index * 36;

        boolean hovered = mouseX >= x && mouseX <= x + buttonWidth
            && mouseY >= y && mouseY <= y + buttonHeight;

        context.fill(
            x, y, x + buttonWidth, y + buttonHeight,
            hovered ? HOVER : BUTTON
        );

        context.fill(
            x, y, x + buttonWidth, y + 2,
            PURPLE
        );

        context.drawCenteredTextWithShadow(
            textRenderer,
            Text.literal(name),
            width / 2,
            y + 10,
            0xFFFFFFFF
        );
    }

    @Override
    public boolean mouseClicked(double mouseX,
                                double mouseY, int button) {
        if (button != 0) {
            return super.mouseClicked(mouseX, mouseY, button);
        }

        int x = (width - buttonWidth) / 2;

        for (int i = 0; i < 5; i++) {
            int y = startY + i * 36;

            if (mouseX >= x && mouseX <= x + buttonWidth
                && mouseY >= y && mouseY <= y + buttonHeight) {

                switch (i) {
                    case 0 -> client.setScreen(new SelectWorldScreen(this));
                    case 1 -> client.setScreen(new MultiplayerScreen(this));
                    case 2 -> client.setScreen(new TitleScreen());
                    case 3 -> client.setScreen(new TitleScreen());
                    case 4 -> client.scheduleStop();
                }

                return true;
            }
        }

        return super.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
