package dev.aurora.client.mixin;

import dev.aurora.client.menu.AuroraTitleScreen;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.TitleScreen;
import net.minecraft.client.MinecraftClient;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(TitleScreen.class)
public class AuroraTitleMixin {

    @Inject(method = "init", at = @At("HEAD"), cancellable = true)
    private void aurora$openCustomMenu(CallbackInfo ci) {
        ci.cancel();
        MinecraftClient.getInstance().setScreen(
            new AuroraTitleScreen()
        );
    }
}
