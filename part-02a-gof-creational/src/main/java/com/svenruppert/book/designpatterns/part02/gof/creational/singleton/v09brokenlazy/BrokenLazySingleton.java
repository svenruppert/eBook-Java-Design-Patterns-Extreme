package com.svenruppert.book.designpatterns.part02.gof.creational.singleton.v09brokenlazy;

// Deliberately broken — NOT thread-safe. For demonstration purposes only.
public final class BrokenLazySingleton {

    private static BrokenLazySingleton instance;

    private BrokenLazySingleton() {
    }

    public static BrokenLazySingleton getInstance() {
        if (instance == null) {
            instance = new BrokenLazySingleton();
        }
        return instance;
    }
}
