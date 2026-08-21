package com.svenruppert.book.designpatterns.part02.gof.creational.singleton.v09brokenlazy;

public final class BrokenLazySingletonDemo {

    private BrokenLazySingletonDemo() {
    }

    public static void main(String[] args) {
        // WARNING: single-threaded use will appear to "work" — the cached instance is
        // returned on every subsequent call. Concurrent use is a textbook race; refer to
        // the @Disabled test in this package for documentation.
        BrokenLazySingleton first = BrokenLazySingleton.getInstance();
        BrokenLazySingleton second = BrokenLazySingleton.getInstance();

        System.out.println("First reference:  " + System.identityHashCode(first));
        System.out.println("Second reference: " + System.identityHashCode(second));
        System.out.println("Same identity:    " + (first == second));
        System.out.println("Reminder:         NOT thread-safe; do not deploy.");
    }
}
