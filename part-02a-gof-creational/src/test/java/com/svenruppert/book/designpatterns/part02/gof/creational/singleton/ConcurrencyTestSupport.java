package com.svenruppert.book.designpatterns.part02.gof.creational.singleton;

import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executors;
import java.util.function.Supplier;

public final class ConcurrencyTestSupport {

    public static final int DEFAULT_TASK_COUNT = 10_000;

    private ConcurrencyTestSupport() {
    }

    public static <T> Set<T> collectInstances(Supplier<? extends T> supplier) {
        return collectInstances(supplier, DEFAULT_TASK_COUNT);
    }

    public static <T> Set<T> collectInstances(Supplier<? extends T> supplier, int taskCount) {
        Set<T> instances = Collections.synchronizedSet(
                Collections.newSetFromMap(new IdentityHashMap<T, Boolean>()));
        var startGate = new CountDownLatch(1);
        try (var executor = Executors.newVirtualThreadPerTaskExecutor()) {
            for (int i = 0; i < taskCount; i++) {
                executor.submit(() -> {
                    try {
                        startGate.await();
                        instances.add(supplier.get());
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }
                });
            }
            startGate.countDown();
        }
        return instances;
    }
}
