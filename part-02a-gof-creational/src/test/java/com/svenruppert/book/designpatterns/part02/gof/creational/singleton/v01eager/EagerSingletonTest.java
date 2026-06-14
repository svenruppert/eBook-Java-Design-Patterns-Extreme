package com.svenruppert.book.designpatterns.part02.gof.creational.singleton.v01eager;

import com.svenruppert.book.designpatterns.part02.gof.creational.singleton.ConcurrencyTestSupport;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;

@DisplayName("EagerSingleton")
class EagerSingletonTest {

    @Test
    @DisplayName("two getInstance() calls return the same reference")
    void sameReference() {
        assertSame(EagerSingleton.getInstance(), EagerSingleton.getInstance());
    }

    @Test
    @DisplayName("concurrent callers all observe a single instance")
    void singleInstanceUnderContention() {
        var instances = ConcurrencyTestSupport.collectInstances(EagerSingleton::getInstance);
        assertEquals(1, instances.size());
    }
}
