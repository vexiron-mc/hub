package eu.vexiron.hub;

import net.kyori.adventure.key.Key;
import net.kyori.adventure.sound.Sound;
import net.kyori.adventure.text.Component;
import net.minestom.server.Auth;
import net.minestom.server.MinecraftServer;
import net.minestom.server.color.Color;
import net.minestom.server.coordinate.Pos;
import net.minestom.server.coordinate.Vec;
import net.minestom.server.entity.Player;
import net.minestom.server.event.player.AsyncPlayerConfigurationEvent;
import net.minestom.server.event.player.PlayerBlockInteractEvent;
import net.minestom.server.event.player.PlayerInputEvent;
import net.minestom.server.instance.InstanceContainer;
import net.minestom.server.instance.block.Block;
import net.minestom.server.registry.RegistryKey;
import net.minestom.server.world.DimensionType;
import net.minestom.server.world.attribute.EnvironmentAttribute;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.atomic.AtomicBoolean;

public class Main {
    private static final Pos SPAWN = new Pos(0.5, 0, 0.5);
    private static final int PRELOAD_RADIUS = 8;

    void main() {
        MinecraftServer hub = MinecraftServer.init(new Auth.Velocity(System.getenv("VELO_SECRET")));

        RegistryKey<DimensionType> hubDimension = MinecraftServer.getDimensionTypeRegistry()
                .register("hub", DimensionType.builder()
                        .ambientLight(1.0F)
                        .setAttribute(EnvironmentAttribute.AMBIENT_LIGHT_COLOR, Color.WHITE)
                        .build());

        InstanceContainer instance = MinecraftServer.getInstanceManager()
                .createInstanceContainer(hubDimension);

        instance.setGenerator(unit -> {
            unit.modifier().fillHeight(-1, 0, Block.DIAMOND_BLOCK);
        });

        List<CompletableFuture<?>> loads = new ArrayList<>();
        for (int cx = -PRELOAD_RADIUS; cx <= PRELOAD_RADIUS; cx++) {
            for (int cz = -PRELOAD_RADIUS; cz <= PRELOAD_RADIUS; cz++) {
                loads.add(instance.loadChunk(cx, cz));
            }
        }
        CompletableFuture.allOf(loads.toArray(CompletableFuture[]::new)).join();

        MinecraftServer.getGlobalEventHandler().addListener(AsyncPlayerConfigurationEvent.class, event -> {
            event.setSpawningInstance(instance);
            event.getPlayer().setRespawnPoint(SPAWN);
        });

        AtomicBoolean boost = new AtomicBoolean(false);
        MinecraftServer.getGlobalEventHandler().addListener(PlayerInputEvent.class, event -> {

            if (boost.get() && event.hasPressedJumpKey()) {
                Player player = event.getPlayer();
                Pos pos = player.getPosition();
                double yaw = Math.toRadians(pos.yaw());

                Vec direction = new Vec(
                        -Math.sin(yaw),
                        0,
                        Math.cos(yaw)
                );
                Vec velocity = direction.mul(20.0).withY(20.0);
                player.setVelocity(velocity);

                boost.set(false);
                player.playSound(Sound.sound(Key.key("entity.firework_rocket.twinkle_far"), Sound.Source.PLAYER, 1.0f, 1.0f));
                player.sendActionBar(Component.text("You used your Boost!"));

            }
        });

        MinecraftServer.getGlobalEventHandler().addListener(PlayerBlockInteractEvent.class, event -> {
            if (!boost.get() && event.getBlock() == Block.DIAMOND_BLOCK) {
                boost.set(true);
                Player player = event.getPlayer();
                player.playSound(Sound.sound(Key.key("entity.item.pickup"), Sound.Source.PLAYER, 1.0f, 1.0f));
                player.sendActionBar(Component.text("You have redeemed a free boost"));
            }
        });

        hub.start("0.0.0.0", 25566);
    }
}