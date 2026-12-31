package gg.nexus.client;

import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Properties;

final class NexusConfig {
    private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("nexus.properties");
    static final Map<String, Map<String, Boolean>> CATEGORIES = new LinkedHashMap<>();
    static final Map<String, Boolean> MODULES = new LinkedHashMap<>();

    static {
        add("WORLD & LIGHT", "Sky", "Ambience", "Mist", "Haze", "Weather", "Afterglow",
                "Radiance", "Shockwave", "Glass", "Bokeh", "Cyberspace", "Chroma",
                "Cute World", "Time", "Block Outline", "Custom Crosshair", "Low Fire");
        add("COSMETICS", "Wings", "Halo", "Aura", "Cape", "3D Skins", "Trail",
                "Jump Circles", "Knives", "Emotes");
        add("PLAYER", "Purxiy Garage", "Stream Pro", "Spotify Player");
        add("HUD", "Active Modules", "Armor Status", "Clock", "Coordinates", "CPS",
                "Direction", "FPS", "Hotbar", "Inventory", "Keystrokes", "Keystrokes Display",
                "Memory", "Notifications", "Ping", "Potion Effects", "Region Map",
                "Server", "Session Time", "Watermark", "HUD Hider");
        add("CLIENT", "Interface", "Main Menu", "Configs", "Keybinds", "Sound", "Profile", "Friends");
        add("SEASONAL", "Christmas Hat", "Christmas Radio", "Snowy Menus", "Winter Menu");
    }

    private static void add(String category, String... names) {
        Map<String, Boolean> modules = new LinkedHashMap<>();
        for (String name : names) {
            modules.put(name, false);
            MODULES.put(name, false);
        }
        CATEGORIES.put(category, modules);
    }

    private NexusConfig() {}

    static void load() {
        if (!Files.exists(FILE)) return;
        Properties properties = new Properties();
        try (InputStream input = Files.newInputStream(FILE)) {
            properties.load(input);
            MODULES.replaceAll((name, value) ->
                    Boolean.parseBoolean(properties.getProperty(name, value.toString())));
            CATEGORIES.values().forEach(category ->
                    category.replaceAll((name, value) -> MODULES.getOrDefault(name, false)));
        } catch (IOException exception) {
            System.err.println("[NEXUS] Could not load config: " + exception.getMessage());
        }
    }

    static void save() {
        Properties properties = new Properties();
        MODULES.forEach((name, enabled) -> properties.setProperty(name, enabled.toString()));
        try {
            Files.createDirectories(FILE.getParent());
            try (OutputStream output = Files.newOutputStream(FILE)) {
                properties.store(output, "NEXUS Client settings");
            }
        } catch (IOException exception) {
            System.err.println("[NEXUS] Could not save config: " + exception.getMessage());
        }
    }
}
