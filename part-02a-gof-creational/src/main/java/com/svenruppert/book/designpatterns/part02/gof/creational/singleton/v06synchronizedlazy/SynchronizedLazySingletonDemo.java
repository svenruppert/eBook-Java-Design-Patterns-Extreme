package com.svenruppert.book.designpatterns.part02.gof.creational.singleton.v06synchronizedlazy;

public final class SynchronizedLazySingletonDemo {

    private SynchronizedLazySingletonDemo() {
    }

    public static void main(String[] args) {
        SynchronizedLazySingleton first = SynchronizedLazySingleton.getInstance();
        SynchronizedLazySingleton second = SynchronizedLazySingleton.getInstance();

        System.out.println("First reference:  " + System.identityHashCode(first));
        System.out.println("Second reference: " + System.identityHashCode(second));
        System.out.println("Same identity:    " + (first == second));
    }
}
