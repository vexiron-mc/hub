package eu.vexiron.hub.events;

import eu.vexiron.hub.dialogs.npc.GergDialog;
import eu.vexiron.hub.entitys.tags.NpcTags;
import eu.vexiron.hub.features.boost.Boost;
import eu.vexiron.hub.world.Init;
import net.kyori.adventure.text.Component;
import net.minestom.server.MinecraftServer;
import net.minestom.server.coordinate.Pos;
import net.minestom.server.entity.GameMode;
import net.minestom.server.event.player.AsyncPlayerConfigurationEvent;
import net.minestom.server.event.player.PlayerBlockInteractEvent;
import net.minestom.server.event.player.PlayerEntityInteractEvent;
import net.minestom.server.instance.block.Block;
import net.minestom.server.network.packet.server.common.ServerLinksPacket;

import javax.swing.*;

public final class Events {

    private static final Pos SPAWN = new Pos(0.5, 200.0, 0.5);

    public static void register() {
        // Join Event
        MinecraftServer.getGlobalEventHandler().addListener(AsyncPlayerConfigurationEvent.class, event -> {
            event.setSpawningInstance(Init.getInstance());
            event.getPlayer().setRespawnPoint(SPAWN);
            event.getPlayer().setGameMode(GameMode.ADVENTURE);

            // Server Link
            event.getPlayer().sendPacket(new ServerLinksPacket(
                    // Discord
                    new ServerLinksPacket.Entry(
                            Component.text("Website"),
                            "https://vexiron.eu/"
                    ),
                    // Website
                    new ServerLinksPacket.Entry(
                            Component.text("Discord"),
                            "https://dc.vexiron.eu/"
                    )
            ));
        });

        // Block interaction Diamond_block
        MinecraftServer.getGlobalEventHandler().addListener(PlayerBlockInteractEvent.class, event -> {
            if (event.getBlock() == Block.REINFORCED_DEEPSLATE) {
                Boost.redeem(event.getPlayer());
            }
        });

        MinecraftServer.getGlobalEventHandler().addListener(PlayerEntityInteractEvent.class, playerEntityInteractEvent ->{
            if ("gerg".equals(playerEntityInteractEvent.getTarget().getTag(NpcTags.ID))) {
                playerEntityInteractEvent.getPlayer().showDialog(GergDialog.create());
            }
        });
    }
}