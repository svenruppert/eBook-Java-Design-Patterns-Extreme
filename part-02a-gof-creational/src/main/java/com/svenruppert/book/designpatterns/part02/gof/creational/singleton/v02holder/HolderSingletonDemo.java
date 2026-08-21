package com.svenruppert.book.designpatterns.part02.gof.creational.singleton.v02holder;

public final class HolderSingletonDemo {

    private HolderSingletonDemo() {
    }

    public static void main(String[] args) {
        // The nested Holder class loads on first call — initialisation is lazy
        // yet thread-safe by virtue of the class-loading lock.
        HolderSingleton first = HolderSingleton.getInstance();
        HolderSingleton second = HolderSingleton.getInstance();

        System.out.println("First reference:  " + System.identityHashCode(first));
        System.out.println("Second reference: " + System.identityHashCode(second));
        System.out.println("Same identity:    " + (first == second));
    }
}
