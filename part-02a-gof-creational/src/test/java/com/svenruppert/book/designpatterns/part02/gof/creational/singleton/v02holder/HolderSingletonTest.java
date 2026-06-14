package com.svenruppert.book.designpatterns.part02.gof.creational.singleton.v02holder;

import com.svenruppert.book.designpatterns.part02.gof.creational.singleton.ConcurrencyTestSupport;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;

@DisplayName("HolderSingleton")
class HolderSingletonTest {

    @Test
    @DisplayName("two getInstance() calls return the same reference")
    void sameReference() {
        assertSame(HolderSingleton.getInstance(), HolderSingleton.getInstance());
    }

    @Test
    @DisplayName("concurrent callers all observe a single instance")
    void singleInstanceUnderContention() {
        var instances = ConcurrencyTestSupport.collectInstances(HolderSingleton::getInstance);
        assertEquals(1, instances.size());
    }
}
