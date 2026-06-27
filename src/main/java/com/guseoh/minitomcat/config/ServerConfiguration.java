package com.guseoh.minitomcat.config;

public record ServerConfiguration(int port) {

    public static final int DEFAULT_PORT = 8080;
    private static final int MIN_PORT = 1;
    private static final int MAX_PORT = 65_535;

    public ServerConfiguration {
        if (port < MIN_PORT || port > MAX_PORT) {
            throw new IllegalArgumentException(
                    "Port must be between " + MIN_PORT + " and " + MAX_PORT + ": " + port
            );
        }
    }

    public static ServerConfiguration defaults() {
        return new ServerConfiguration(DEFAULT_PORT);
    }
}
