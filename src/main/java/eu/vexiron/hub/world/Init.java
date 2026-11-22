package eu.vexiron.hub.world;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.minestom.server.MinecraftServer;
import net.minestom.server.color.Color;
import net.minestom.server.component.DataComponents;
import net.minestom.server.coordinate.Pos;
import net.minestom.server.entity.*;
import net.minestom.server.entity.metadata.villager.VillagerMeta;
import net.minestom.server.instance.Instance;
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

        // Villager Spawn
        Pos spawnPosition = new Pos(-1.5D,0.5D,3.5D, 210f, 0f);
        Entity villager = new Entity(EntityType.VILLAGER);
        VillagerMeta meta = (VillagerMeta) villager.getEntityMeta();
        villager.set(DataComponents.CUSTOM_NAME,
                Component.text("Gerg", NamedTextColor.WHITE));
        villager.setCustomNameVisible(true);
        meta.setVillagerData(new VillagerMeta.VillagerData(
                VillagerType.PLAINS,
                VillagerProfession.LIBRARIAN,
                VillagerMeta.Level.JOURNEYMAN
        ));

        villager.setInstance(instance, spawnPosition);
    }

    public static InstanceContainer getInstance() {
        return instance;
    }
}
