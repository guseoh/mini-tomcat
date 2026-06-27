package com.guseoh.minitomcat.config;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class ServerConfigurationTest {

    @Test
    void defaultsUsePort8080() {
        ServerConfiguration configuration = ServerConfiguration.defaults();

        assertThat(configuration.port()).isEqualTo(8080);
    }

    @Test
    void port1IsAllowed() {
        ServerConfiguration configuration = new ServerConfiguration(1);

        assertThat(configuration.port()).isEqualTo(1);
    }

    @Test
    void port65535IsAllowed() {
        ServerConfiguration configuration = new ServerConfiguration(65_535);

        assertThat(configuration.port()).isEqualTo(65_535);
    }

    @Test
    void port0IsRejected() {
        assertInvalidPort(0);
    }

    @Test
    void negativePortIsRejected() {
        assertInvalidPort(-1);
    }

    @Test
    void port65536IsRejected() {
        assertInvalidPort(65_536);
    }

    private static void assertInvalidPort(int port) {
        assertThatThrownBy(() -> new ServerConfiguration(port))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("Port")
                .hasMessageContaining("1")
                .hasMessageContaining("65535")
                .hasMessageContaining(String.valueOf(port));
    }
}
