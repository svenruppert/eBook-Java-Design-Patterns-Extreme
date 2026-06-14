package com.svenruppert.book.designpatterns.part02.gof.creational.singleton.v03enum;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DisplayName("SystemClock (enum singleton)")
class SystemClockTest {

    @Test
    @DisplayName("INSTANCE is the only enum constant")
    void singleConstant() {
        assertSame(SystemClock.INSTANCE, SystemClock.INSTANCE);
        assertEquals(1, SystemClock.values().length);
    }

    @Test
    @DisplayName("currentTimeMillis() returns a positive value")
    void currentTimeMillisIsPositive() {
        assertTrue(SystemClock.INSTANCE.currentTimeMillis() > 0L);
    }

    @Test
    @DisplayName("reflection cannot create another enum constant")
    void reflectionCannotInstantiateEnum() throws NoSuchMethodException {
        var ctor = SystemClock.class.getDeclaredConstructor(String.class, int.class);
        ctor.setAccessible(true);
        assertThrows(IllegalArgumentException.class, () -> ctor.newInstance("X", 99));
    }
}
