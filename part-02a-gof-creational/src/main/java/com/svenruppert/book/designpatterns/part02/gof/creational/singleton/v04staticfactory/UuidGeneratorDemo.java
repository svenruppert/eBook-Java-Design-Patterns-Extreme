package com.svenruppert.book.designpatterns.part02.gof.creational.singleton.v04staticfactory;

public final class UuidGeneratorDemo {

    private UuidGeneratorDemo() {
    }

    public static void main(String[] args) {
        IdGenerator generator = UuidGenerator.instance();

        System.out.println("Generator reference: " + System.identityHashCode(generator));
        System.out.println("Same reference:      " + (generator == UuidGenerator.instance()));
        System.out.println("First id:            " + generator.nextId());
        System.out.println("Second id:           " + generator.nextId());
    }
}
