package com.svenruppert.book.designpatterns.part02.gof.creational.singleton.v11serializable;

import java.io.Serial;
import java.io.Serializable;

// Serialisable singleton with readResolve (@Serial since Java 14).
public final class SerializableSingleton implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    private static final SerializableSingleton INSTANCE = new SerializableSingleton();

    private SerializableSingleton() {
    }

    public static SerializableSingleton getInstance() {
        return INSTANCE;
    }

    @Serial
    private Object readResolve() {
        return INSTANCE;
    }
}
