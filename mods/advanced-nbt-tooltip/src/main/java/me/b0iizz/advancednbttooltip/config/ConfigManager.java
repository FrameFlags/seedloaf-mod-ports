package me.b0iizz.advancednbttooltip.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import me.b0iizz.advancednbttooltip.AdvancedNBTTooltips;
import net.fabricmc.loader.api.FabricLoader;
import java.nio.file.Files;
import java.nio.file.Path;

public class ConfigManager {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final Path CONFIG_FILE = FabricLoader.getInstance().getConfigDir().resolve("advancednbttooltip.json");
    private static Config config;
    
    public static Config getConfig() {
        if (config == null) {
            load();
        }
        return config;
    }
    
    public static void load() {
        try {
            if (Files.exists(CONFIG_FILE)) {
                String json = Files.readString(CONFIG_FILE);
                config = GSON.fromJson(json, Config.class);
                if (config == null) {
                    config = new Config();
                }
            } else {
                config = new Config();
                save();
            }
        } catch (Exception e) {
            AdvancedNBTTooltips.LOGGER.error("Failed to load config", e);
            config = new Config();
        }
    }
    
    public static void save() {
        try {
            Files.createDirectories(CONFIG_FILE.getParent());
            String json = GSON.toJson(config);
            Files.writeString(CONFIG_FILE, json);
        } catch (Exception e) {
            AdvancedNBTTooltips.LOGGER.error("Failed to save config", e);
        }
    }
}
