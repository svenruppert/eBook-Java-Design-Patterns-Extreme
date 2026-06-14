package com.svenruppert.book.designpatterns.part02.gof.creational.singleton.v11serializable;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

import static org.junit.jupiter.api.Assertions.assertSame;

@DisplayName("SerializableSingleton")
class SerializableSingletonTest {

    @Test
    @DisplayName("deserialisation returns the canonical instance via readResolve")
    void deserialisationReturnsCanonicalInstance() throws Exception {
        var canonical = SerializableSingleton.getInstance();

        var bytes = new ByteArrayOutputStream();
        try (var out = new ObjectOutputStream(bytes)) {
            out.writeObject(canonical);
        }

        Object read;
        try (var in = new ObjectInputStream(new ByteArrayInputStream(bytes.toByteArray()))) {
            read = in.readObject();
        }

        assertSame(canonical, read);
    }
}
