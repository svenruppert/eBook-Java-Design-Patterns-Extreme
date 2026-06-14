package com.svenruppert.book.designpatterns.part02.gof.creational.singleton.v08caslazy;

import java.util.concurrent.atomic.AtomicReference;

public final class CasLazySingleton {

    private static final AtomicReference<CasLazySingleton> INSTANCE = new AtomicReference<>();

    private CasLazySingleton() {
    }

    public static CasLazySingleton getInstance() {
        var existing = INSTANCE.get();
        if (existing != null) {
            return existing;
        }
        var candidate = new CasLazySingleton();
        return INSTANCE.compareAndSet(null, candidate) ? candidate : INSTANCE.get();
    }
}
