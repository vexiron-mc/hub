package eu.vexiron.hub.world;

import net.hollowcube.polar.PolarLoader;
import net.minestom.server.MinecraftServer;
import net.minestom.server.entity.*;
import net.minestom.server.instance.InstanceContainer;
import net.minestom.server.instance.Weather;
import net.minestom.server.registry.RegistryKey;
import net.minestom.server.world.DimensionType;

import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;

public class Init {

    private static final int PRELOAD_RADIUS = 8; // Chunks
    public static InstanceContainer instance;

    public static void init() throws IOException {
        // Fulbright
        RegistryKey<DimensionType> hubDimension = MinecraftServer.getDimensionTypeRegistry()
                .register("hub", DimensionType.builder()
                        .ambientLight(1.0F)
                        .build());

        // Creates the Hub Instance
        instance = MinecraftServer.getInstanceManager()
                .createInstanceContainer(hubDimension);

        // Lobby Generator
        Path mapPath = Path.of("worlds", "hub.polar").toAbsolutePath();

        PolarLoader loader = new PolarLoader(mapPath);
        loader.world().chunks();
        loader.world().chunkAt(-1, 0);
        instance.setChunkLoader(loader);

        instance.setTime(6000); // Noon
        instance.setWeather(Weather.CLEAR); // Clear

        // Chunk Preloading for faster Joining
        List<CompletableFuture<?>> loads = new ArrayList<>();
        for (int cx = -PRELOAD_RADIUS; cx <= PRELOAD_RADIUS; cx++) {
            for (int cz = -PRELOAD_RADIUS; cz <= PRELOAD_RADIUS; cz++) {
                loads.add(instance.loadChunk(cx, cz));
            }
        }
        CompletableFuture.allOf(loads.toArray(CompletableFuture[]::new)).join();

    }

    public static InstanceContainer getInstance() {
        return instance;
    }
}
