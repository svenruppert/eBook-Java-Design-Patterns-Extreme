package com.svenruppert.book.designpatterns.part02.gof.creational.singleton.v11serializable;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public final class SerializableSingletonDemo {

    private SerializableSingletonDemo() {
    }

    public static void main(String[] args) throws IOException, ClassNotFoundException {
        SerializableSingleton canonical = SerializableSingleton.getInstance();

        var bytes = new ByteArrayOutputStream();
        try (var out = new ObjectOutputStream(bytes)) {
            out.writeObject(canonical);
        }

        SerializableSingleton roundTripped;
        try (var in = new ObjectInputStream(new ByteArrayInputStream(bytes.toByteArray()))) {
            roundTripped = (SerializableSingleton) in.readObject();
        }

        System.out.println("Canonical reference:    " + System.identityHashCode(canonical));
        System.out.println("Round-tripped reference: " + System.identityHashCode(roundTripped));
        System.out.println("Same identity (readResolve worked): " + (canonical == roundTripped));
    }
}
