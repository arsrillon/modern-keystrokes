package net.marblock.keystrokes.gui;

import net.marblock.keystrokes.ModernKeystrokesClient;
import net.marblock.keystrokes.config.KeystrokesConfig;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.AbstractSliderButton;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

import java.util.Locale;

public class SettingsScreen extends Screen {
    private Button colorButton;

    public SettingsScreen() {
        super(Component.translatable("modern-keystrokes.settings.title"));
    }

    @Override
    protected void init() {
        int centerX = this.width / 2;

        int btnW = 100;
        int btnH = 20;
        int gap = 4;

        int currentY = 33;

        this.addRenderableWidget(Button.builder(toggleMessage("modern-keystrokes.settings.mod", KeystrokesConfig.isEnabled), b -> {
            KeystrokesConfig.isEnabled = !KeystrokesConfig.isEnabled;
            b.setMessage(toggleMessage("modern-keystrokes.settings.mod", KeystrokesConfig.isEnabled));
        }).bounds(centerX - btnW - gap, currentY, btnW, btnH).build());

        this.addRenderableWidget(Button.builder(toggleMessage("modern-keystrokes.settings.fps", KeystrokesConfig.showFPS), b -> {
            KeystrokesConfig.showFPS = !KeystrokesConfig.showFPS;
            b.setMessage(toggleMessage("modern-keystrokes.settings.fps", KeystrokesConfig.showFPS));
        }).bounds(centerX + gap, currentY, btnW, btnH).build());

        currentY += btnH + gap;

        this.addRenderableWidget(Button.builder(toggleMessage("modern-keystrokes.settings.cps", KeystrokesConfig.showCPS), b -> {
            KeystrokesConfig.showCPS = !KeystrokesConfig.showCPS;
            b.setMessage(toggleMessage("modern-keystrokes.settings.cps", KeystrokesConfig.showCPS));
        }).bounds(centerX - btnW - gap, currentY, btnW, btnH).build());

        this.addRenderableWidget(Button.builder(toggleMessage("modern-keystrokes.settings.keys", KeystrokesConfig.showKeys), b -> {
            KeystrokesConfig.showKeys = !KeystrokesConfig.showKeys;
            b.setMessage(toggleMessage("modern-keystrokes.settings.keys", KeystrokesConfig.showKeys));
        }).bounds(centerX + gap, currentY, btnW, btnH).build());

        currentY += btnH + gap;

        this.addRenderableWidget(Button.builder(toggleMessage("modern-keystrokes.settings.space", KeystrokesConfig.showSpace), b -> {
            KeystrokesConfig.showSpace = !KeystrokesConfig.showSpace;
            b.setMessage(toggleMessage("modern-keystrokes.settings.space", KeystrokesConfig.showSpace));
        }).bounds(centerX - btnW - gap, currentY, btnW, btnH).build());

        this.addRenderableWidget(Button.builder(toggleMessage("modern-keystrokes.settings.ping", KeystrokesConfig.showPing), b -> {
            KeystrokesConfig.showPing = !KeystrokesConfig.showPing;
            b.setMessage(toggleMessage("modern-keystrokes.settings.ping", KeystrokesConfig.showPing));
        }).bounds(centerX + gap, currentY, btnW, btnH).build());

        currentY += btnH + gap;

        this.addRenderableWidget(Button.builder(toggleMessage("modern-keystrokes.settings.rgb", KeystrokesConfig.rgbEnabled), b -> {
            KeystrokesConfig.rgbEnabled = !KeystrokesConfig.rgbEnabled;
            b.setMessage(toggleMessage("modern-keystrokes.settings.rgb", KeystrokesConfig.rgbEnabled));
            if (this.colorButton != null) {
                this.colorButton.active = !KeystrokesConfig.rgbEnabled;
            }
        }).bounds(centerX - btnW - gap, currentY, btnW, btnH).build());

        this.colorButton = this.addRenderableWidget(Button.builder(colorMessage(), b -> {
            KeystrokesConfig.cycleColor();
            b.setMessage(colorMessage());
        }).bounds(centerX + gap, currentY, btnW, btnH).build());
        this.colorButton.active = !KeystrokesConfig.rgbEnabled;

        currentY += btnH + 8;
        int sliderW = 200;

        double currentXVal = Math.max(0.0, Math.min(1.0, (double) KeystrokesConfig.x / Math.max(1, this.width - 65)));
        this.addRenderableWidget(new PositionSlider(centerX - sliderW / 2, currentY, sliderW, btnH, currentXVal, false));

        currentY += btnH + gap;

        double currentYVal = Math.max(0.0, Math.min(1.0, (double) KeystrokesConfig.y / Math.max(1, this.height - 85)));
        this.addRenderableWidget(new PositionSlider(centerX - sliderW / 2, currentY, sliderW, btnH, currentYVal, true));

        currentY += btnH + gap;

        double currentScaleVal = Math.max(0.0, Math.min(1.0, (KeystrokesConfig.scale - 0.5) / 1.0));
        this.addRenderableWidget(new ScaleSlider(centerX - sliderW / 2, currentY, sliderW, btnH, currentScaleVal));

        int bottomY = this.height - 28;

        this.addRenderableWidget(Button.builder(Component.translatable("modern-keystrokes.settings.reset_position"), b -> {
            KeystrokesConfig.x = 25;
            KeystrokesConfig.y = 10;
            KeystrokesConfig.scale = 1.0f;
            this.rebuildWidgets();
        }).bounds(centerX - btnW - gap, bottomY, btnW, btnH).build());

        this.addRenderableWidget(Button.builder(Component.translatable("modern-keystrokes.settings.save_exit"), b -> {
            KeystrokesConfig.save();
            this.onClose();
        }).bounds(centerX + gap, bottomY, btnW, btnH).build());
    }

    private Component toggleMessage(String key, boolean enabled) {
        return Component.translatable(key, Component.translatable(
                enabled ? "modern-keystrokes.settings.status.on" : "modern-keystrokes.settings.status.off"));
    }

    private Component colorMessage() {
        return Component.translatable("modern-keystrokes.settings.color",
                Component.translatable(KeystrokesConfig.getSelectedColorPreset().translationKey()));
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTick) {
        super.extractRenderState(guiGraphics, mouseX, mouseY, partialTick);

        guiGraphics.centeredText(this.font, this.title, this.width / 2, 15, 0xFFFFFF);

        if (ModernKeystrokesClient.renderer != null) {
            ModernKeystrokesClient.renderer.render(guiGraphics, partialTick);
        }
    }

    @Override
    public void onClose() {
        KeystrokesConfig.save();
        super.onClose();
    }

    private class PositionSlider extends AbstractSliderButton {
        private final boolean isYAxis;

        public PositionSlider(int x, int y, int width, int height, double initialValue, boolean isYAxis) {
            super(x, y, width, height, Component.empty(), initialValue);
            this.isYAxis = isYAxis;
            this.updateMessage();
        }

        @Override
        protected void updateMessage() {
            int max = isYAxis ? Math.max(1, SettingsScreen.this.height - 85) : Math.max(1, SettingsScreen.this.width - 65);
            int currentValue = (int) (this.value * max);
            this.setMessage(Component.translatable(
                    isYAxis ? "modern-keystrokes.settings.slider.y" : "modern-keystrokes.settings.slider.x",
                    currentValue));
        }

        @Override
        protected void applyValue() {
            int max = isYAxis ? Math.max(1, SettingsScreen.this.height - 85) : Math.max(1, SettingsScreen.this.width - 65);
            int pixelValue = (int) (this.value * max);

            if (isYAxis) {
                KeystrokesConfig.y = pixelValue;
            } else {
                KeystrokesConfig.x = pixelValue;
            }
        }
    }

    private static class ScaleSlider extends AbstractSliderButton {
        public ScaleSlider(int x, int y, int width, int height, double initialValue) {
            super(x, y, width, height, Component.empty(), initialValue);
            this.updateMessage();
        }

        @Override
        protected void updateMessage() {
            float currentScale = (float) (0.5 + this.value * 1.0);
            this.setMessage(Component.translatable("modern-keystrokes.settings.slider.scale",
                    String.format(Locale.ROOT, "%.2fx", currentScale)));
        }

        @Override
        protected void applyValue() {
            KeystrokesConfig.scale = (float) (0.5 + this.value * 1.0);
        }
    }
}