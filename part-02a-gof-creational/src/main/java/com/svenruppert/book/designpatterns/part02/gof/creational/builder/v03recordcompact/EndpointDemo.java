package com.svenruppert.book.designpatterns.part02.gof.creational.builder.v03recordcompact;

public final class EndpointDemo {

    private EndpointDemo() {
    }

    public static void main(String[] args) {
        // Two required fields, one invariant per field — a record with a compact
        // constructor beats writing a dedicated Builder.
        Endpoint endpoint = new Endpoint("api.example.com", 8443);
        System.out.println("Endpoint -> host=" + endpoint.host() + ", port=" + endpoint.port());

        try {
            new Endpoint(" ", 8443);
        } catch (IllegalArgumentException expected) {
            System.out.println("Blank host rejected: " + expected.getMessage());
        }

        try {
            new Endpoint("h", 0);
        } catch (IllegalArgumentException expected) {
            System.out.println("Port out of range rejected: " + expected.getMessage());
        }
    }
}
