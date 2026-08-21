package com.svenruppert.book.designpatterns.part02.gof.creational.singleton.v03enum;

public final class SystemClockDemo {

    private SystemClockDemo() {
    }

    public static void main(String[] args) {
        Clock clock = SystemClock.INSTANCE;

        System.out.println("Enum constant count: " + SystemClock.values().length);
        System.out.println("Clock reading 1:     " + clock.currentTimeMillis());
        System.out.println("Clock reading 2:     " + clock.currentTimeMillis());
        System.out.println("Same enum constant:  " + (SystemClock.INSTANCE == SystemClock.INSTANCE));
    }
}
