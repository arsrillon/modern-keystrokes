package net.marblock.keystrokes.config;

import net.fabricmc.loader.api.FabricLoader;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

public class KeystrokesConfig {
    public static int x = 25;
    public static int y = 10;
    public static float scale = 1.0f;
    public static boolean showFPS = true;
    public static boolean showCPS = true;
    public static boolean showSpace = true;
    public static boolean showKeys = true;
    public static boolean showPing = true;
    public static boolean isEnabled = true;
    public static boolean rgbEnabled = true;
    public static int colorIndex = 0;

    public record ColorPreset(String translationKey, int color) {
    }

    public static final ColorPreset[] COLOR_PRESETS = {
            new ColorPreset("modern-keystrokes.color.white", 0xFFFFFFFF),
            new ColorPreset("modern-keystrokes.color.red", 0xFFFF3333),
            new ColorPreset("modern-keystrokes.color.gold", 0xFFFFAA00),
            new ColorPreset("modern-keystrokes.color.yellow", 0xFFFFFF55),
            new ColorPreset("modern-keystrokes.color.green", 0xFF55FF55),
            new ColorPreset("modern-keystrokes.color.aqua", 0xFF55FFFF),
            new ColorPreset("modern-keystrokes.color.blue", 0xFF5555FF),
            new ColorPreset("modern-keystrokes.color.purple", 0xFF9933FF)
    };

    private static final Path CONFIG_PATH = FabricLoader.getInstance().getConfigDir().resolve("modern-keystrokes.properties");

    public static ColorPreset getSelectedColorPreset() {
        if (colorIndex < 0 || colorIndex >= COLOR_PRESETS.length) {
            return COLOR_PRESETS[0];
        }
        return COLOR_PRESETS[colorIndex];
    }

    public static void cycleColor() {
        colorIndex = (colorIndex + 1) % COLOR_PRESETS.length;
    }

    public static void save() {
        Properties props = new Properties();
        props.setProperty("x", String.valueOf(x));
        props.setProperty("y", String.valueOf(y));
        props.setProperty("scale", String.valueOf(scale));
        props.setProperty("showFPS", String.valueOf(showFPS));
        props.setProperty("showCPS", String.valueOf(showCPS));
        props.setProperty("showSpace", String.valueOf(showSpace));
        props.setProperty("showKeys", String.valueOf(showKeys));
        props.setProperty("showPing", String.valueOf(showPing));
        props.setProperty("isEnabled", String.valueOf(isEnabled));
        props.setProperty("rgbEnabled", String.valueOf(rgbEnabled));
        props.setProperty("colorIndex", String.valueOf(colorIndex));

        try (OutputStream out = Files.newOutputStream(CONFIG_PATH)) {
            props.store(out, "Modern Keystrokes Configuration");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void load() {
        if (!Files.exists(CONFIG_PATH)) return;

        Properties props = new Properties();
        try (InputStream in = Files.newInputStream(CONFIG_PATH)) {
            props.load(in);
            x = Integer.parseInt(props.getProperty("x", "25"));
            y = Integer.parseInt(props.getProperty("y", "10"));
            scale = Float.parseFloat(props.getProperty("scale", "1.0"));
            showFPS = Boolean.parseBoolean(props.getProperty("showFPS", "true"));
            showCPS = Boolean.parseBoolean(props.getProperty("showCPS", "true"));
            showSpace = Boolean.parseBoolean(props.getProperty("showSpace", "true"));
            showKeys = Boolean.parseBoolean(props.getProperty("showKeys", "true"));
            showPing = Boolean.parseBoolean(props.getProperty("showPing", "true"));
            isEnabled = Boolean.parseBoolean(props.getProperty("isEnabled", "true"));
            rgbEnabled = Boolean.parseBoolean(props.getProperty("rgbEnabled", "true"));
            try {
                colorIndex = Integer.parseInt(props.getProperty("colorIndex", "0"));
            } catch (NumberFormatException e) {
                colorIndex = 0;
            }
            if (colorIndex < 0 || colorIndex >= COLOR_PRESETS.length) {
                colorIndex = 0;
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
