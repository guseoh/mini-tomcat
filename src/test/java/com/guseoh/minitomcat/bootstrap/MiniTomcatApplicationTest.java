package com.guseoh.minitomcat.bootstrap;

import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.time.Duration;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatCode;
import static org.junit.jupiter.api.Assertions.assertTimeout;

class MiniTomcatApplicationTest {

    @Test
    void mainRunsWithoutException() {
        assertThatCode(() -> MiniTomcatApplication.main(new String[0]))
                .doesNotThrowAnyException();
    }

    @Test
    void mainReturnsPromptlyAndShowsStage0Message() {
        PrintStream originalOut = System.out;
        ByteArrayOutputStream output = new ByteArrayOutputStream();

        try {
            System.setOut(new PrintStream(output, true, StandardCharsets.UTF_8));

            assertTimeout(Duration.ofSeconds(1), () -> MiniTomcatApplication.main(new String[0]));
        } finally {
            System.setOut(originalOut);
        }

        assertThat(output.toString(StandardCharsets.UTF_8))
                .contains("Stage 0")
                .contains("HTTP server is not started yet");
    }
}
