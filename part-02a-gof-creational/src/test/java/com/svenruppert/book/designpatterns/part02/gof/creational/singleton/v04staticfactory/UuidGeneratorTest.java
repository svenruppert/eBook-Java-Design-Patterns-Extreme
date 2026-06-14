package com.svenruppert.book.designpatterns.part02.gof.creational.singleton.v04staticfactory;

import com.svenruppert.book.designpatterns.part02.gof.creational.singleton.ConcurrencyTestSupport;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertSame;

@DisplayName("UuidGenerator")
class UuidGeneratorTest {

    @Test
    @DisplayName("instance() returns the same IdGenerator reference")
    void sameReference() {
        IdGenerator first = UuidGenerator.instance();
        IdGenerator second = UuidGenerator.instance();
        assertSame(first, second);
    }

    @Test
    @DisplayName("nextId() yields non-null and pairwise distinct ids")
    void distinctIds() {
        String a = UuidGenerator.instance().nextId();
        String b = UuidGenerator.instance().nextId();
        assertNotNull(a);
        assertNotNull(b);
        assertNotEquals(a, b);
    }

    @Test
    @DisplayName("concurrent callers all observe a single instance")
    void singleInstanceUnderContention() {
        var instances = ConcurrencyTestSupport.collectInstances(UuidGenerator::instance);
        assertEquals(1, instances.size());
    }
}
