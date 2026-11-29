package eu.vexiron.hub;

import ch.qos.logback.classic.Logger;
import net.minestom.server.Auth;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;

import static net.minestom.server.MinecraftServer.LOGGER;

public class Config {
    public static Auth serverAuth() {
        Path file = Path.of("forwarding.secret");
        try {
            String secret = Files.readString(file).trim();
            if (secret.isBlank()) {
                throw new IllegalStateException(file + " is empty");
            }
            return new Auth.Velocity(secret);

        } catch (NoSuchFileException e) {
            LOGGER.warn("Server running in Offline mode");
            return new Auth.Offline();

        } catch (IOException e) {
            throw new IllegalStateException("Cannot read " + file.toAbsolutePath(), e);
        }
    }
}
