package dev.aurora.client;

import dev.aurora.client.config.AuroraConfig;
import dev.aurora.client.screen.AuroraScreen;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.util.Identifier;
import org.lwjgl.glfw.GLFW;

public final class AuroraClient implements ClientModInitializer {
    public static final String MOD_ID = "aurora_client";
    public static KeyBinding OPEN_MENU;

    @Override
    public void onInitializeClient() {
        AuroraConfig.load();
        KeyBinding.Category category = KeyBinding.Category.create(Identifier.of(MOD_ID, "main"));
        OPEN_MENU = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.aurora_client.open_menu",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_RIGHT_SHIFT,
                category
        ));
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (OPEN_MENU.wasPressed()) {
                if (client.currentScreen == null) client.setScreen(new AuroraScreen());
            }
        });
    }
}
