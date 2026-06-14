package com.svenruppert.book.designpatterns.part02.gof.creational.singleton.v08caslazy;

import com.svenruppert.book.designpatterns.part02.gof.creational.singleton.ConcurrencyTestSupport;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;

@DisplayName("CasLazySingleton")
class CasLazySingletonTest {

    // Note: under contention several candidate instances may be created, but only one
    // is published via compareAndSet; every caller ultimately observes that single
    // published reference.

    @Test
    @DisplayName("two getInstance() calls return the same reference")
    void sameReference() {
        assertSame(CasLazySingleton.getInstance(), CasLazySingleton.getInstance());
    }

    @Test
    @DisplayName("concurrent callers all observe the single published instance")
    void singleInstanceUnderContention() {
        var instances = ConcurrencyTestSupport.collectInstances(CasLazySingleton::getInstance);
        assertEquals(1, instances.size());
    }
}
