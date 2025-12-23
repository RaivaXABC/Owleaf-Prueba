package wolf.inf.owleafutils.server;

import net.fabricmc.api.DedicatedServerModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import wolf.inf.owleafutils.server.config.LeafGrabberConfig;
import wolf.inf.owleafutils.server.world.SpawnRegistry;

public class OwleafUtilsServer implements DedicatedServerModInitializer {
    public static final Logger LOGGER = LoggerFactory.getLogger("owleafutils-server");
    public static LeafGrabberConfig CONFIG;

    @Override
    public void onInitializeServer() {
        CONFIG = LeafGrabberConfig.load();
        if (CONFIG.spawnConfig != null) {
            SpawnRegistry.registerSpawns();
        }
    }
}