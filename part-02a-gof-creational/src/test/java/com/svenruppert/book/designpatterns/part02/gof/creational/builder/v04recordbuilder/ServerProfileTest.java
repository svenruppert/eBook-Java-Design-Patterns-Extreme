package com.svenruppert.book.designpatterns.part02.gof.creational.builder.v04recordbuilder;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.Duration;
import java.util.HashSet;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DisplayName("ServerProfile (record with Builder and copy-builder)")
class ServerProfileTest {

    @Test
    @DisplayName("a minimal builder yields the documented defaults")
    void minimalBuilderUsesDefaults() {
        ServerProfile profile = ServerProfile.builder("h").build();

        assertEquals("h", profile.host());
        assertEquals(443, profile.port());
        assertEquals(Duration.ofSeconds(10), profile.connectTimeout());
        assertTrue(profile.tls());
        assertTrue(profile.allowedCiphers().isEmpty());
    }

    @Test
    @DisplayName("allowedCiphers() returns an unmodifiable defensive copy of the input set")
    void allowedCiphersAreDefensivelyCopied() {
        Set<String> mutableInput = new HashSet<>();
        mutableInput.add("TLS_AES_128_GCM_SHA256");

        ServerProfile profile = ServerProfile.builder("h").allowedCiphers(mutableInput).build();

        // Mutating the original set after build() must not affect the stored profile.
        mutableInput.add("TLS_CHACHA20_POLY1305_SHA256");
        assertEquals(1, profile.allowedCiphers().size());
        assertTrue(profile.allowedCiphers().contains("TLS_AES_128_GCM_SHA256"));

        // The returned view is itself unmodifiable thanks to Set.copyOf.
        assertThrows(UnsupportedOperationException.class,
                () -> profile.allowedCiphers().add("x"));
    }

    @Test
    @DisplayName("the copy-builder differs only in the port — every other component is preserved")
    void copyBuilderOverridesOnlyOneComponent() {
        ServerProfile original = ServerProfile.builder("h")
                .port(8443)
                .tls(false)
                .connectTimeout(Duration.ofSeconds(30))
                .allowedCiphers(Set.of("TLS_AES_128_GCM_SHA256"))
                .build();

        ServerProfile derived = ServerProfile.from(original).port(9999).build();

        assertNotSame(original, derived);
        assertNotEquals(original, derived);
        assertEquals(9999, derived.port());

        assertEquals(original.host(), derived.host());
        assertEquals(original.connectTimeout(), derived.connectTimeout());
        assertEquals(original.tls(), derived.tls());
        assertEquals(original.allowedCiphers(), derived.allowedCiphers());

        // The original instance is untouched.
        assertEquals(8443, original.port());
    }

    @Test
    @DisplayName("the canonical constructor enforces the host invariant — regardless of build path")
    void canonicalConstructorEnforcesHostInvariant() {
        assertThrows(IllegalArgumentException.class,
                () -> new ServerProfile(" ", 443, Duration.ofSeconds(10), true, Set.of()));
    }

    @Test
    @DisplayName("an empty cipher set survives the round-trip and stays the canonical empty set")
    void emptyCiphersSurviveRoundTrip() {
        ServerProfile profile = ServerProfile.builder("h").build();

        assertSame(Set.of(), profile.allowedCiphers(),
                "Set.copyOf(Set.of()) returns the canonical empty set");
    }
}
