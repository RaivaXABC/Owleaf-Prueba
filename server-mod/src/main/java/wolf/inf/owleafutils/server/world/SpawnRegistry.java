package wolf.inf.owleafutils.server.world;

import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;
import net.minecraft.world.biome.Biome;
import wolf.inf.owleafutils.common.registry.ModEntities;
import wolf.inf.owleafutils.server.OwleafUtilsServer;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public final class SpawnRegistry {

    private SpawnRegistry() {
        throw new UnsupportedOperationException("Utility class");
    }
    public static void registerSpawns() {
        List<RegistryKey<Biome>> biomeKeys = parseBiomes();

        if (biomeKeys.isEmpty()) {
            return;
        }

        BiomeModifications.addSpawn(
                BiomeSelectors.includeByKey(biomeKeys),
                SpawnGroup.MONSTER,
                ModEntities.LEAF_GRABBER,
                OwleafUtilsServer.CONFIG.spawnConfig.weight,
                OwleafUtilsServer.CONFIG.spawnConfig.minGroupSize,
                OwleafUtilsServer.CONFIG.spawnConfig.maxGroupSize
        );
    }
    private static List<RegistryKey<Biome>> parseBiomes() {
        return Arrays.stream(OwleafUtilsServer.CONFIG.spawnConfig.biomes)
                .map(SpawnRegistry::parseBiomeId)
                .filter(key -> key != null)
                .collect(Collectors.toList());
    }
    private static RegistryKey<Biome> parseBiomeId(String biomeId) {
        try {
            Identifier id = Identifier.of(biomeId);
            return RegistryKey.of(RegistryKeys.BIOME, id);
        } catch (Exception e) {
            OwleafUtilsServer.LOGGER.warn("Invalid biome ID in configuration: {}", biomeId);
            return null;
        }
    }
}