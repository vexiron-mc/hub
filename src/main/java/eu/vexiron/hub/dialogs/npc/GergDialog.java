package eu.vexiron.hub.dialogs.npc;

import net.kyori.adventure.text.Component;
import net.minestom.server.dialog.*;

import java.util.List;

public class GergDialog {
    public static Dialog.MultiAction create() {
        DialogMetadata metadata = new DialogMetadata(
                Component.text("Gerg"),
                null,
                true,  // Can close with Escape
                false, // Don't pause the gam
                DialogAfterAction.CLOSE,
                List.of(new DialogBody.PlainMessage(
                        Component.text("Hello im Gerg, where do you wanna go."),
                        300
                )),
                List.of()
        );

        DialogActionButton joinHub = new DialogActionButton(
                Component.text("Hub"),
                null,
                180,
                new DialogAction.SuggestCommand("/server hub")
        );

        DialogActionButton joinElements3 = new DialogActionButton(
                Component.text("Elements 3"),
                null,
                180,
                new DialogAction.RunCommand("/server elements3")
        );

        DialogActionButton close = new DialogActionButton(
                Component.text("Close"),
                null,
                120,
                null
        );

        return new Dialog.MultiAction(
                metadata,
                List.of(joinHub, joinElements3),
                close,
                1
        );
    }
}
