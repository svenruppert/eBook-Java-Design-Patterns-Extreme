package com.svenruppert.book.designpatterns.part02.gof.creational.singleton.v10guarded;

// Defence against a reflection attack on the private constructor.
public final class GuardedSingleton {

    private static final GuardedSingleton INSTANCE = new GuardedSingleton();

    private GuardedSingleton() {
        if (INSTANCE != null) {
            throw new IllegalStateException("instance already created");
        }
    }

    public static GuardedSingleton getInstance() {
        return INSTANCE;
    }
}
