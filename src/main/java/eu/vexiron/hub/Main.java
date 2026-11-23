package eu.vexiron.hub;

import eu.vexiron.hub.commands.Commands;
import eu.vexiron.hub.entitys.Entitys;
import eu.vexiron.hub.features.boost.Boost;
import eu.vexiron.hub.events.Events;
import eu.vexiron.hub.world.Init;
import net.minestom.server.Auth;
import net.minestom.server.MinecraftServer;

import java.io.IOException;


public class Main {

    void main() throws IOException {
        // MinecraftServer hub = MinecraftServer.init(new Auth.Velocity(System.getenv("VELO_SECRET")));
        MinecraftServer hub = MinecraftServer.init(new Auth.Offline());

        Init.init(); // World Setup
        Events.register(); // Join Event
        Boost.register(); // Boost Feature
        Commands.register(); // Commands
        Entitys.register(); // Entitys


        hub.start("0.0.0.0", 25566);
    }
}