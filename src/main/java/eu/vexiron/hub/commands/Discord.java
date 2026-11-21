package eu.vexiron.hub.commands;

import eu.vexiron.hub.dialogs.DiscordDialog;
import net.minestom.server.command.builder.Command;
import net.minestom.server.entity.Player;

public class Discord extends Command {
    public Discord () {
        super("discord", "dc");
        setDefaultExecutor(((sender, _) -> {
            if (sender instanceof Player player) {
                player.showDialog(DiscordDialog.create());
            } else {
                sender.sendMessage("Error 1000");
            }
        }));
    }
}