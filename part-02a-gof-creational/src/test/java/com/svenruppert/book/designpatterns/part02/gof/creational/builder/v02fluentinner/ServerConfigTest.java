package com.svenruppert.book.designpatterns.part02.gof.creational.builder.v02fluentinner;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DisplayName("ServerConfig (fluent static inner Builder)")
class ServerConfigTest {

    @Test
    @DisplayName("a minimal builder yields the documented defaults")
    void minimalBuilderUsesDefaults() {
        ServerConfig config = ServerConfig.builder("api.example.com").build();

        assertEquals("api.example.com", config.host());
        assertEquals(443, config.port());
        assertEquals(Duration.ofSeconds(10), config.connectTimeout());
        assertTrue(config.tls());
    }

    @Test
    @DisplayName("a fluent chain overrides defaults in order")
    void fluentChainOverridesDefaults() {
        ServerConfig config = ServerConfig.builder("h").port(8443).tls(false).build();

        assertEquals("h", config.host());
        assertEquals(8443, config.port());
        assertFalse(config.tls());
        assertEquals(Duration.ofSeconds(10), config.connectTimeout());
    }

    @Test
    @DisplayName("a blank host is rejected")
    void blankHostIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> ServerConfig.builder(" ").build());
    }

    @Test
    @DisplayName("a null host is rejected")
    void nullHostIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> ServerConfig.builder(null).build());
    }

    @Test
    @DisplayName("a port at the lower out-of-range bound is rejected")
    void portTooLowIsRejected() {
        assertThrows(IllegalArgumentException.class,
                () -> ServerConfig.builder("h").port(0).build());
    }

    @Test
    @DisplayName("a port above the upper bound is rejected")
    void portTooHighIsRejected() {
        assertThrows(IllegalArgumentException.class,
                () -> ServerConfig.builder("h").port(70_000).build());
    }
}
