package com.svenruppert.book.designpatterns.part02.gof.creational.builder.v02fluentinner;

import java.time.Duration;

public final class ServerConfigDemo {

    private ServerConfigDemo() {
    }

    public static void main(String[] args) {
        // 1) Minimal usage — only the mandatory host, everything else defaults.
        ServerConfig defaults = ServerConfig.builder("api.example.com").build();
        print("Defaults",   defaults);

        // 2) Fluent chain overriding selected options.
        ServerConfig tweaked = ServerConfig.builder("internal")
                .port(8443)
                .tls(false)
                .connectTimeout(Duration.ofSeconds(2))
                .build();
        print("Tweaked",    tweaked);

        // 3) Validation lives in build() — broken input throws on the spot.
        try {
            ServerConfig.builder("  ").build();
        } catch (IllegalArgumentException expected) {
            System.out.println("Blank host rejected: " + expected.getMessage());
        }
    }

    private static void print(String label, ServerConfig config) {
        System.out.println(label + " -> host=" + config.host()
                + ", port=" + config.port()
                + ", connectTimeout=" + config.connectTimeout()
                + ", tls=" + config.tls());
    }
}
