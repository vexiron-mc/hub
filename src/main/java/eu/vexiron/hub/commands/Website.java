package eu.vexiron.hub.commands;

import eu.vexiron.hub.dialogs.WebDialog;
import net.minestom.server.command.builder.Command;
import net.minestom.server.entity.Player;

public class Website extends Command {
    public Website () {
        super("website", "web");
        setDefaultExecutor(((sender, _) -> {
            if (sender instanceof Player player) {
                player.showDialog(WebDialog.create());
            } else {
                sender.sendMessage("Error 1000");
            }
        }));
    }
}