package dev.aurora.client.mixin;

import dev.aurora.client.menu.AuroraTitleScreen;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.TitleScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(MinecraftClient.class)
public class AuroraTitleMixin {

    @Inject(method = "setScreen", at = @At("HEAD"), cancellable = true)
    private void aurora$replaceTitleScreen(Screen screen, CallbackInfo ci) {
        if (screen != null && screen.getClass() == TitleScreen.class) {
            ci.cancel();
            MinecraftClient client = (MinecraftClient) (Object) this;
            client.setScreen(new AuroraTitleScreen());
        }
    }
}
