package com.everest.mixin;

import com.everest.config.Configs;
import com.everest.config.DonationConfig;
import com.everest.screen.DonationScreen;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.TitleScreen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.ClickableWidget;
import net.minecraft.client.gui.widget.TexturedButtonWidget;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = TitleScreen.class, priority = 2000)
public class TitleScreenMixin {
    @Inject(method = "init", at = @At("TAIL"))
    private void addCustomButton(CallbackInfo ci) {
        if (Configs.config.enabled) {
            TitleScreen screen = (TitleScreen) (Object) this;
            ClickableWidget languageButton = null;

            for (var widget : screen.children()) {
                if (widget instanceof TexturedButtonWidget button &&
                        button.getWidth() == 20 && button.getHeight() == 20) {
                    languageButton = button;
                    break;
                }
            }

            if (languageButton != null) {
                screen.addDrawableChild(
                        new TexturedButtonWidget(
                                languageButton.getX() - 24,
                                languageButton.getY(),
                                20, 20,
                                0, 0, 20,
                                new Identifier("donation", "textures/gui/donation.png"),
                                32, 32,
                                (button) -> MinecraftClient.getInstance().setScreen(new DonationScreen()),
                                Text.translatable("donation.button.tooltip")
                        )
                );
            }
        }
    }
}