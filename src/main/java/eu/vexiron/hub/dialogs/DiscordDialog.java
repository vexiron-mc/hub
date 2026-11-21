package eu.vexiron.hub.dialogs;

import net.kyori.adventure.text.Component;
import net.minestom.server.dialog.Dialog;
import net.minestom.server.dialog.DialogAction;
import net.minestom.server.dialog.DialogActionButton;
import net.minestom.server.dialog.DialogAfterAction;
import net.minestom.server.dialog.DialogBody;
import net.minestom.server.dialog.DialogMetadata;

import java.util.List;

public final class DiscordDialog {

    public static Dialog.MultiAction create() {
        DialogMetadata metadata = new DialogMetadata(
                Component.text("Vexiron Discord"),
                null,
                true,  // Can close with Escape
                false, // Don't pause the gam
                DialogAfterAction.CLOSE,
                List.of(new DialogBody.PlainMessage(
                        Component.text("Join our Discord for updates, help, and community."),
                        300
                )),
                List.of()
        );

        DialogActionButton joinDiscord = new DialogActionButton(
                Component.text("Join Discord"),
                null,
                180,
                new DialogAction.OpenUrl("https://dc.vexiron.eu")
        );

        DialogActionButton close = new DialogActionButton(
                Component.text("Close"),
                null,
                120,
                null
        );

        return new Dialog.MultiAction(
                metadata,
                List.of(joinDiscord),
                close,
                1
        );
    }
}