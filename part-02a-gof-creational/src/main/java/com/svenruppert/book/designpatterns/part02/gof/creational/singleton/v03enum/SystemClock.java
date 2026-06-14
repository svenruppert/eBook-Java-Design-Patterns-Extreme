package com.svenruppert.book.designpatterns.part02.gof.creational.singleton.v03enum;

public enum SystemClock implements Clock {
    INSTANCE;

    @Override
    public long currentTimeMillis() {
        return System.currentTimeMillis();
    }
}
