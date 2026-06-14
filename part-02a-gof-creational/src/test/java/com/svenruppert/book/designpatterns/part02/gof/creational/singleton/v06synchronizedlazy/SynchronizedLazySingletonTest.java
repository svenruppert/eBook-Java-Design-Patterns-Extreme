package com.svenruppert.book.designpatterns.part02.gof.creational.singleton.v06synchronizedlazy;

import com.svenruppert.book.designpatterns.part02.gof.creational.singleton.ConcurrencyTestSupport;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;

@DisplayName("SynchronizedLazySingleton")
class SynchronizedLazySingletonTest {

    @Test
    @DisplayName("two getInstance() calls return the same reference")
    void sameReference() {
        assertSame(SynchronizedLazySingleton.getInstance(), SynchronizedLazySingleton.getInstance());
    }

    @Test
    @DisplayName("concurrent callers all observe a single instance")
    void singleInstanceUnderContention() {
        var instances = ConcurrencyTestSupport.collectInstances(SynchronizedLazySingleton::getInstance);
        assertEquals(1, instances.size());
    }
}
