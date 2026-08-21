package com.svenruppert.book.designpatterns.part02.gof.creational.builder.v03recordcompact;

public record Endpoint(String host, int port) {

    public Endpoint {
        if (host == null || host.isBlank()) {
            throw new IllegalArgumentException("host must not be blank");
        }
        if (port < 1 || port > 65_535) {
            throw new IllegalArgumentException("port out of valid range: " + port);
        }
    }
}
