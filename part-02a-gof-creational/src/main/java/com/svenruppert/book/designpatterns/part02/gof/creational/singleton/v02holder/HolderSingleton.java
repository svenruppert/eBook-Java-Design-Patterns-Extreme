package com.svenruppert.book.designpatterns.part02.gof.creational.singleton.v02holder;

public final class HolderSingleton {

    private HolderSingleton() {
    }

    public static HolderSingleton getInstance() {
        return Holder.INSTANCE;
    }

    private static final class Holder {
        private static final HolderSingleton INSTANCE = new HolderSingleton();
    }
}
