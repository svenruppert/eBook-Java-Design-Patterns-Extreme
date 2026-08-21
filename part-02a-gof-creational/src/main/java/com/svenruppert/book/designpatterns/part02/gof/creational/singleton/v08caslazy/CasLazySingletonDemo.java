package com.svenruppert.book.designpatterns.part02.gof.creational.singleton.v08caslazy;

public final class CasLazySingletonDemo {

    private CasLazySingletonDemo() {
    }

    public static void main(String[] args) {
        // Lock-free publication via compareAndSet. Several candidate instances may be
        // constructed under contention, but only one ever escapes the AtomicReference.
        CasLazySingleton first = CasLazySingleton.getInstance();
        CasLazySingleton second = CasLazySingleton.getInstance();

        System.out.println("First reference:  " + System.identityHashCode(first));
        System.out.println("Second reference: " + System.identityHashCode(second));
        System.out.println("Same identity:    " + (first == second));
    }
}
