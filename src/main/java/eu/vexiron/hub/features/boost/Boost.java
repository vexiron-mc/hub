package eu.vexiron.hub.features.boost;

import net.kyori.adventure.key.Key;
import net.kyori.adventure.sound.Sound;
import net.kyori.adventure.text.Component;
import net.minestom.server.MinecraftServer;
import net.minestom.server.coordinate.Pos;
import net.minestom.server.coordinate.Vec;
import net.minestom.server.entity.Player;
import net.minestom.server.event.player.PlayerBlockInteractEvent;
import net.minestom.server.event.player.PlayerInputEvent;
import net.minestom.server.instance.block.Block;

import java.util.concurrent.atomic.AtomicBoolean;

public class Boost {
    public Boost() {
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
                player.playSound(Sound.sound(Key.key("entity.firework_rocket.twinkle_far"),
                        Sound.Source.PLAYER, 1.0f, 1.0f));
                player.sendActionBar(Component.text("You used your Boost!"));

            }
        });

        MinecraftServer.getGlobalEventHandler().addListener(PlayerBlockInteractEvent.class, event -> {
            if (!boost.get() && event.getBlock() == Block.DIAMOND_BLOCK) {
                boost.set(true);
                Player player = event.getPlayer();
                player.playSound(Sound.sound(Key.key("entity.item.pickup"),
                        Sound.Source.PLAYER, 1.0f, 1.0f));
                player.sendActionBar(Component.text("You have redeemed a free boost"));
            }
        });
    }
}
