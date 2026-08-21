package com.svenruppert.book.designpatterns.part02.gof.creational.builder.v04recordbuilder;

import java.time.Duration;
import java.util.HashSet;
import java.util.Set;

public final class ServerProfileDemo {

    private ServerProfileDemo() {
    }

    public static void main(String[] args) {
        // 1) Build from scratch with a fluent Builder.
        Set<String> mutableCiphers = new HashSet<>();
        mutableCiphers.add("TLS_AES_128_GCM_SHA256");

        ServerProfile original = ServerProfile.builder("api.example.com")
                .port(8443)
                .tls(true)
                .connectTimeout(Duration.ofSeconds(5))
                .allowedCiphers(mutableCiphers)
                .build();

        // Defensive copy — mutating the input set after build() does not leak in.
        mutableCiphers.add("TLS_CHACHA20_POLY1305_SHA256");
        System.out.println("Original cipher count after external mutation: "
                + original.allowedCiphers().size());

        // 2) Copy-builder — derive a new profile that differs in one field.
        ServerProfile derived = ServerProfile.from(original).port(9999).build();

        System.out.println("Original port: " + original.port());
        System.out.println("Derived port:  " + derived.port());
        System.out.println("Host preserved: " + original.host().equals(derived.host()));
        System.out.println("TLS preserved:  " + (original.tls() == derived.tls()));
        System.out.println("Ciphers preserved: " + original.allowedCiphers().equals(derived.allowedCiphers()));
    }
}
