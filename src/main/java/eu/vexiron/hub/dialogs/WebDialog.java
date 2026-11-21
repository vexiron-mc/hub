package eu.vexiron.hub.dialogs;

import net.kyori.adventure.text.Component;
import net.minestom.server.dialog.Dialog;
import net.minestom.server.dialog.DialogAction;
import net.minestom.server.dialog.DialogActionButton;
import net.minestom.server.dialog.DialogAfterAction;
import net.minestom.server.dialog.DialogBody;
import net.minestom.server.dialog.DialogMetadata;

import java.util.List;

public final class WebDialog {

    public static Dialog.MultiAction create() {
        DialogMetadata metadata = new DialogMetadata(
                Component.text("Vexiron Website"),
                null,
                true,  // Can close with Escape
                false, // Don't pause the gam
                DialogAfterAction.CLOSE,
                List.of(new DialogBody.PlainMessage(
                        Component.text("View our Website."),
                        300
                )),
                List.of()
        );

        DialogActionButton joinDiscord = new DialogActionButton(
                Component.text("View Website"),
                null,
                180,
                new DialogAction.OpenUrl("https://vexiron.eu")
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