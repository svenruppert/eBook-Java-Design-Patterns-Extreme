package com.svenruppert.book.designpatterns.part02.gof.creational.builder.v02fluentinner;

import java.time.Duration;

public final class ServerConfig {

    private final String host;
    private final int port;
    private final Duration connectTimeout;
    private final boolean tls;

    private ServerConfig(Builder builder) {
        this.host = builder.host;
        this.port = builder.port;
        this.connectTimeout = builder.connectTimeout;
        this.tls = builder.tls;
    }

    public String host() {
        return host;
    }

    public int port() {
        return port;
    }

    public Duration connectTimeout() {
        return connectTimeout;
    }

    public boolean tls() {
        return tls;
    }

    public static Builder builder(String host) {
        return new Builder(host);
    }

    public static final class Builder {

        private final String host;
        private int port = 443;
        private Duration connectTimeout = Duration.ofSeconds(10);
        private boolean tls = true;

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

        public ServerConfig build() {
            if (host == null || host.isBlank()) {
                throw new IllegalArgumentException("host must not be blank");
            }
            if (port < 1 || port > 65_535) {
                throw new IllegalArgumentException("port out of valid range: " + port);
            }
            return new ServerConfig(this);
        }
    }
}
