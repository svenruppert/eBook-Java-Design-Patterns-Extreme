package com.svenruppert.book.designpatterns.part02.gof.creational.singleton.v04staticfactory;

import java.util.UUID;

public final class UuidGenerator implements IdGenerator {

    private static final UuidGenerator INSTANCE = new UuidGenerator();

    private UuidGenerator() {
    }

    public static IdGenerator instance() {
        return INSTANCE;
    }

    @Override
    public String nextId() {
        return UUID.randomUUID().toString();
    }
}
