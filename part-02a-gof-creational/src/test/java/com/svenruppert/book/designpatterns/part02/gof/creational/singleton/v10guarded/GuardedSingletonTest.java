package com.svenruppert.book.designpatterns.part02.gof.creational.singleton.v10guarded;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.lang.reflect.InvocationTargetException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

@DisplayName("GuardedSingleton")
class GuardedSingletonTest {

    @Test
    @DisplayName("getInstance() yields a stable, non-null reference")
    void getInstanceWorks() {
        assertNotNull(GuardedSingleton.getInstance());
        assertSame(GuardedSingleton.getInstance(), GuardedSingleton.getInstance());
    }

    @Test
    @DisplayName("a reflective second constructor call is rejected by the guard")
    void reflectionTriggersGuard() throws NoSuchMethodException {
        GuardedSingleton.getInstance();
        var ctor = GuardedSingleton.class.getDeclaredConstructor();
        ctor.setAccessible(true);

        var thrown = assertThrows(InvocationTargetException.class, ctor::newInstance);
        var cause = thrown.getCause();
        assertInstanceOf(IllegalStateException.class, cause);
        assertEquals("instance already created", cause.getMessage());
    }
}
