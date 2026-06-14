package com.svenruppert.book.designpatterns.part02.gof.creational.singleton.v07doublechecked;

public final class DoubleCheckedSingleton {

    private static volatile DoubleCheckedSingleton instance;

    private DoubleCheckedSingleton() {
    }

    public static DoubleCheckedSingleton getInstance() {
        var result = instance;
        if (result == null) {
            synchronized (DoubleCheckedSingleton.class) {
                result = instance;
                if (result == null) {
                    result = new DoubleCheckedSingleton();
                    instance = result;
                }
            }
        }
        return result;
    }
}
