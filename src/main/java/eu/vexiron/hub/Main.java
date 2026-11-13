package eu.vexiron.hub;

import eu.vexiron.hub.features.boost.Boost;
import eu.vexiron.hub.events.Events;
import eu.vexiron.hub.world.Init;
import net.minestom.server.Auth;
import net.minestom.server.MinecraftServer;


public class Main {

    void main() {
        MinecraftServer hub = MinecraftServer.init(new Auth.Velocity(System.getenv("VELO_SECRET")));

        Init.init(); // World Setup
        Events.register(); // Join Event
        Boost.register(); // Boost Feature

        hub.start("0.0.0.0", 25566);
    }
}