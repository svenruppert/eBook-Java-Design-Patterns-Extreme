package com.svenruppert.book.designpatterns.part02.gof.creational.singleton.v07doublechecked;

public final class DoubleCheckedSingletonDemo {

    private DoubleCheckedSingletonDemo() {
    }

    public static void main(String[] args) {
        // The first call takes the slow path (synchronised block); subsequent calls go
        // straight through the volatile read.
        DoubleCheckedSingleton first = DoubleCheckedSingleton.getInstance();
        DoubleCheckedSingleton second = DoubleCheckedSingleton.getInstance();

        System.out.println("First reference:  " + System.identityHashCode(first));
        System.out.println("Second reference: " + System.identityHashCode(second));
        System.out.println("Same identity:    " + (first == second));
    }
}
