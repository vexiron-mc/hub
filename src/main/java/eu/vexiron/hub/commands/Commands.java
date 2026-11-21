package eu.vexiron.hub.commands;

import net.minestom.server.MinecraftServer;

public class Commands {
    public static void register() {
        MinecraftServer.getCommandManager().register(new Discord(), new Website());
    }
}
