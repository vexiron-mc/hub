package eu.vexiron.hub.world;

import net.hollowcube.polar.PolarLoader;
import net.minestom.server.MinecraftServer;
import net.minestom.server.instance.InstanceContainer;
import net.minestom.server.registry.RegistryKey;
import net.minestom.server.world.DimensionType;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;

public class Init {

    private static final int PRELOAD_RADIUS = 8; // Chunks
    public static InstanceContainer instance;

    public static void init() throws IOException {
        // Fullbright
        RegistryKey<DimensionType> hubDimension = MinecraftServer.getDimensionTypeRegistry()
                .register("hub", DimensionType.builder()
                        .ambientLight(2.0F)
                        .build());

        // Creates the Hub Instance
        instance = MinecraftServer.getInstanceManager()
                .createInstanceContainer(hubDimension);

        // World gen via Polar
        Path mapPath = Path.of("worlds", "hub.polar");
        PolarLoader loader;
        if (Files.exists(mapPath)) {
            loader = new PolarLoader(mapPath);
        } else {
            try (InputStream in = Init.class.getResourceAsStream("/worlds/hub.polar")) {
                if (in == null) throw new IllegalStateException("No world found (worlds/hub.polar)");
                loader = new PolarLoader(in);
            }
        }
        instance.setChunkLoader(loader);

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
