package com.svenruppert.book.designpatterns.part02.gof.creational.builder.v03recordcompact;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

@DisplayName("Endpoint (record with compact-constructor validation)")
class EndpointTest {

    @Test
    @DisplayName("a valid endpoint exposes its components via accessors")
    void validEndpointExposesComponents() {
        Endpoint endpoint = new Endpoint("api.example.com", 8443);

        assertEquals("api.example.com", endpoint.host());
        assertEquals(8443, endpoint.port());
    }

    @Test
    @DisplayName("a blank host is rejected by the compact constructor")
    void blankHostIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> new Endpoint(" ", 8443));
    }

    @Test
    @DisplayName("an out-of-range port is rejected by the compact constructor")
    void portOutOfRangeIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> new Endpoint("h", 0));
    }
}
