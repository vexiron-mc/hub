package eu.vexiron.hub;

import net.minestom.server.Auth;

public class Config {
    public static Auth serverAuth() {
        String env = System.getenv().getOrDefault("ENV", "LOCAL");

        if (env.equalsIgnoreCase("SERVER")) {
            String secret = System.getenv("VELO_SECRET");
            if (secret == null || secret.isBlank()) {
                throw new IllegalStateException("ENV=SERVER but VELO_SECRET is not set");
            }
            return new Auth.Velocity(secret);
        }
        return new Auth.Online();
    }
}