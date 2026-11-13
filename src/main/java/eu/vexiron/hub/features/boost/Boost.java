package eu.vexiron.hub.features.boost;

import net.kyori.adventure.key.Key;
import net.kyori.adventure.sound.Sound;
import net.kyori.adventure.text.Component;
import net.minestom.server.MinecraftServer;
import net.minestom.server.coordinate.Vec;
import net.minestom.server.entity.Player;
import net.minestom.server.event.player.PlayerInputEvent;
import net.minestom.server.tag.Tag;

public final class Boost {

    private static final Tag<Boolean> BOOST = Tag.Boolean("boost");

    // Registers jump listener
    public static void register() {
        MinecraftServer.getGlobalEventHandler().addListener(PlayerInputEvent.class, event -> {
            Player player = event.getPlayer();

            if (!hasBoost(player) || !event.hasPressedJumpKey()) return;

            double yaw = Math.toRadians(player.getPosition().yaw());
            Vec direction = new Vec(-Math.sin(yaw), 0, Math.cos(yaw));

            player.setVelocity(direction.mul(20.0).withY(20.0));
            player.setTag(BOOST, false);

            player.playSound(Sound.sound(Key.key("entity.firework_rocket.twinkle_far"),
                    Sound.Source.PLAYER, 1.0f, 1.0f));
            player.sendActionBar(Component.text("You used your Boost!"));
        });
    }

    // Redeem a "free" Boost on interact event with Diamond_block
    public static void redeem(Player player) {
        if (hasBoost(player)) return;

        player.setTag(BOOST, true);
        player.playSound(Sound.sound(Key.key("entity.item.pickup"),
                Sound.Source.PLAYER, 1.0f, 1.0f));
        player.sendActionBar(Component.text("You have redeemed a free boost"));
    }

    public static boolean hasBoost(Player player) {
        return Boolean.TRUE.equals(player.getTag(BOOST));
    }
}