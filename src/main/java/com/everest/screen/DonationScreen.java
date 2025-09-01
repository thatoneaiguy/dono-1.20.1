package com.everest.screen;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ConfirmLinkScreen;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.OrderedText;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.Util;

import java.net.URI;
import java.util.List;

public class DonationScreen extends Screen {
    private static final int BUTTON_WIDTH = 200;
    private static final int BUTTON_HEIGHT = 20;
    private static final int BUTTON_SPACING = 10;

    public DonationScreen() {
        super(Text.literal("Donate"));
    }

    @Override
    protected void init() {
        super.init();

        int centerX = this.width / 2;
        int bottomY = this.height - 40;

        addDrawableChild(ButtonWidget.builder(Text.literal("Done"), b -> this.close())
                .dimensions(centerX - BUTTON_WIDTH / 2, bottomY, BUTTON_WIDTH, BUTTON_HEIGHT)
                .build());

        int totalWidth = BUTTON_WIDTH * 2 + BUTTON_SPACING;
        int startX = centerX - totalWidth / 2;
        int y = bottomY - BUTTON_HEIGHT - 5;

        addDrawableChild(ButtonWidget.builder(Text.literal("Donate to Parkinson's"), b -> {
                    MinecraftClient.getInstance().setScreen(new ConfirmLinkScreen(
                            confirm -> {
                                if (confirm) {
                                    try {
                                        java.awt.Desktop.getDesktop().browse(new java.net.URI("https://www.parkinsons.org.uk/donate"));
                                    } catch (Exception e) {
                                        e.printStackTrace();
                                    }
                                }
                                MinecraftClient.getInstance().setScreen(this);
                            },
                            "https://www.parkinsons.org.uk/donate",
                            true
                    ));
                })
                .dimensions(startX, y, BUTTON_WIDTH, BUTTON_HEIGHT)
                .build());

        // Button 2
        addDrawableChild(ButtonWidget.builder(Text.literal("Donate to MSA"), b -> {
                    MinecraftClient.getInstance().setScreen(new ConfirmLinkScreen(
                            confirm -> {
                                if (confirm) {
                                    try {
                                        java.awt.Desktop.getDesktop().browse(new java.net.URI("https://www.msatrust.org.uk/get-involved/donate/"));
                                    } catch (Exception e) {
                                        e.printStackTrace();
                                    }
                                }
                                MinecraftClient.getInstance().setScreen(this);
                            },
                            "https://www.msatrust.org.uk/get-involved/donate/",
                            true
                    ));
                })
                .dimensions(startX + BUTTON_WIDTH + BUTTON_SPACING, y, BUTTON_WIDTH, BUTTON_HEIGHT)
                .build());
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        this.renderBackground(context);

        String notice = "This button can be disabled in the config of the mod \"Donation\"";

        float scale = 0.7f;

        context.getMatrices().push();
        context.getMatrices().scale(scale, scale, 1f);
        int textWidth = this.textRenderer.getWidth(notice);
        int x = (int)((this.width / scale) - textWidth - 10);
        int y = (int)(10 / scale);

        context.drawTextWithShadow(this.textRenderer,
                Text.literal(notice).formatted(Formatting.ITALIC).asOrderedText(),
                x, y, 0xAAAAAA);

        context.getMatrices().pop();

        String text = "\\p" +
                "Recently, my grandfather was diagnosed with MSA and Parkinson's diseases.\n" +
                "These are two neurodegenerative diseases that currently have no cure.\\p" +
                "If you would like to donate, click one of the buttons below, and then send e.everest a DM on Discord with whatever you want me to tell him.\n" +
                "Ideally, you could also send how much was donated so we can tell him how much we have donated.\\p" +
                "If you would like to send him a message, just DM me; you don't need to donate.\n" +
                "Thank you!";

        drawMultilineText(context, text, 20, 20, this.width - 40, 0xFFFFFF);

        super.render(context, mouseX, mouseY, delta);
    }

    private void drawMultilineText(DrawContext context, String text, int x, int y, int maxWidth, int color) {
        String[] paragraphs = text.split("\\\\p");

        for (String paragraph : paragraphs) {
            List<OrderedText> lines = this.textRenderer.wrapLines(Text.literal(paragraph.trim()), maxWidth);

            for (OrderedText line : lines) {
                context.drawTextWithShadow(this.textRenderer, line, x, y, color);
                y += this.textRenderer.fontHeight + 2;
            }

            y += this.textRenderer.fontHeight + 2;
        }
    }

}
