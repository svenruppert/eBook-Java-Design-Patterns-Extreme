package com.svenruppert.book.designpatterns.part02.gof.creational.builder.v04recordbuilder;

import java.time.Duration;
import java.util.Set;

public record ServerProfile(String host,
                            int port,
                            Duration connectTimeout,
                            boolean tls,
                            Set<String> allowedCiphers) {

    public ServerProfile {
        if (host == null || host.isBlank()) {
            throw new IllegalArgumentException("host must not be blank");
        }
        allowedCiphers = Set.copyOf(allowedCiphers);
    }

    public static Builder builder(String host) {
        return new Builder(host);
    }

    public static Builder from(ServerProfile profile) {
        return builder(profile.host())
                .port(profile.port())
                .connectTimeout(profile.connectTimeout())
                .tls(profile.tls())
                .allowedCiphers(profile.allowedCiphers());
    }

    public static final class Builder {

        private final String host;
        private int port = 443;
        private Duration connectTimeout = Duration.ofSeconds(10);
        private boolean tls = true;
        private Set<String> allowedCiphers = Set.of();

        private Builder(String host) {
            this.host = host;
        }

        public Builder port(int port) {
            this.port = port;
            return this;
        }

        public Builder connectTimeout(Duration connectTimeout) {
            this.connectTimeout = connectTimeout;
            return this;
        }

        public Builder tls(boolean tls) {
            this.tls = tls;
            return this;
        }

        public Builder allowedCiphers(Set<String> allowedCiphers) {
            this.allowedCiphers = Set.copyOf(allowedCiphers);
            return this;
        }

        public ServerProfile build() {
            return new ServerProfile(host, port, connectTimeout, tls, allowedCiphers);
        }
    }
}
