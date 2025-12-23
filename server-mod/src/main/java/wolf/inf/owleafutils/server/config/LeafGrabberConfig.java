package wolf.inf.owleafutils.server.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.fabricmc.loader.api.FabricLoader;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class LeafGrabberConfig {
    private static final Logger LOGGER = LoggerFactory.getLogger(LeafGrabberConfig.class);
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final File CONFIG_FILE = new File(
            FabricLoader.getInstance().getConfigDir().toFile(),
            "owleafutils.json"
    );
    public float grabRange = 3.0f;
    public int grabCooldown = 200;
    public float damagePerTick = 1.0f;

    public SpawnConfig spawnConfig = new SpawnConfig();

    public static class SpawnConfig {
        public int weight = 10;
        public int minGroupSize = 1;
        public int maxGroupSize = 2;
        public String[] biomes = {
                "minecraft:dark_forest",
                "minecraft:forest",
                "minecraft:birch_forest"
        };
    }

    public static LeafGrabberConfig load() {
        if (CONFIG_FILE.exists()) {
            try (FileReader reader = new FileReader(CONFIG_FILE)) {
                return GSON.fromJson(reader, LeafGrabberConfig.class);
            } catch (IOException e) {
                LOGGER.error("Failed to load configuration file", e);
            }
        }
        LeafGrabberConfig config = new LeafGrabberConfig();
        config.save();
        return config;
    }

    public void save() {
        try (FileWriter writer = new FileWriter(CONFIG_FILE)) {
            GSON.toJson(this, writer);
        } catch (IOException e) {
            LOGGER.error("Failed to save configuration file", e);
        }
    }
}