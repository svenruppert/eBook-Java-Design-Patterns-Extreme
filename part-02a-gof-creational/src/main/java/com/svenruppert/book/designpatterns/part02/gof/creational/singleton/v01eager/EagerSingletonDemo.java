package com.svenruppert.book.designpatterns.part02.gof.creational.singleton.v01eager;

public final class EagerSingletonDemo {

    private EagerSingletonDemo() {
    }

    public static void main(String[] args) {
        EagerSingleton first = EagerSingleton.getInstance();
        EagerSingleton second = EagerSingleton.getInstance();

        System.out.println("First reference:  " + System.identityHashCode(first));
        System.out.println("Second reference: " + System.identityHashCode(second));
        System.out.println("Same identity:    " + (first == second));
    }
}
