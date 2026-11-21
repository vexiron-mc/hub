package eu.vexiron.hub.world;

import net.minestom.server.MinecraftServer;
import net.minestom.server.color.Color;
import net.minestom.server.instance.InstanceContainer;
import net.minestom.server.instance.block.Block;
import net.minestom.server.registry.RegistryKey;
import net.minestom.server.world.DimensionType;
import net.minestom.server.world.attribute.EnvironmentAttribute;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;

public class Init {

    private static final int PRELOAD_RADIUS = 8; // Chunks
    private static InstanceContainer instance;

    public static void init() {
        // Fulbright
        RegistryKey<DimensionType> hubDimension = MinecraftServer.getDimensionTypeRegistry()
                .register("hub", DimensionType.builder()
                        .ambientLight(1.0F)
                        .setAttribute(EnvironmentAttribute.AMBIENT_LIGHT_COLOR, Color.WHITE)
                        .build());

        // Creates the Hub Instance
        instance = MinecraftServer.getInstanceManager()
                .createInstanceContainer(hubDimension);
        
        // Flat Diamond_BlOCK world
        instance.setGenerator(unit -> unit.modifier().fillHeight(-1, 0, Block.DIAMOND_BLOCK));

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
