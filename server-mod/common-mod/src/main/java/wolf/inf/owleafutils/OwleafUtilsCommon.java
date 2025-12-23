package wolf.inf.owleafutils;

import net.fabricmc.api.ModInitializer;

import net.minecraft.util.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import wolf.inf.owleafutils.common.registry.ModEntities;

public class OwleafUtilsCommon implements ModInitializer {
    public static final String MOD_ID = "owleafutils";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        LOGGER.info("Initializing Owleaf Utils Common");

        // Registrar entidades
        ModEntities.registerEntities();

        // Registrar atributos
        ModEntities.registerAttributes();

        LOGGER.info("Owleaf Utils Common initialized successfully!");
    }

    public static Identifier id(String path) {
        return Identifier.of(MOD_ID, path);
    }
}