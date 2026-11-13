package eu.vexiron.hub.events;

import eu.vexiron.hub.world.Init;
import net.minestom.server.MinecraftServer;
import net.minestom.server.coordinate.Pos;
import net.minestom.server.event.player.AsyncPlayerConfigurationEvent;

public class Events {

    private static final Pos SPAWN = new Pos(0.5, 1, 0.5);

    public static void register() {
        MinecraftServer.getGlobalEventHandler().addListener(AsyncPlayerConfigurationEvent.class, event -> {
            event.setSpawningInstance(Init.getInstance());
            event.getPlayer().setRespawnPoint(SPAWN);
        });
    }
}