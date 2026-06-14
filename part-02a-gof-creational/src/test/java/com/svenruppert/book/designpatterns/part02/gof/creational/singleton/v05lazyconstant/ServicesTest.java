package com.svenruppert.book.designpatterns.part02.gof.creational.singleton.v05lazyconstant;

import com.svenruppert.book.designpatterns.part02.gof.creational.singleton.ConcurrencyTestSupport;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.lang.LazyConstant;
import java.util.concurrent.atomic.AtomicInteger;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;

@DisplayName("Services (LazyConstant, JEP 526 preview)")
class ServicesTest {

    @Test
    @DisplayName("ruleEngine() returns the same reference on every call")
    void ruleEngineIsStable() {
        assertSame(Services.ruleEngine(), Services.ruleEngine());
    }

    @Test
    @DisplayName("concurrent callers all observe a single rule engine")
    void singleInstanceUnderContention() {
        var instances = ConcurrencyTestSupport.collectInstances(Services::ruleEngine);
        assertEquals(1, instances.size());
    }

    @Test
    @DisplayName("LazyConstant runs its supplier at most once and only on demand")
    void lazyConstantInitialisesAtMostOnce() {
        var counter = new AtomicInteger();
        LazyConstant<String> value = LazyConstant.of(() -> {
            counter.incrementAndGet();
            return "x";
        });

        assertEquals(0, counter.get(), "supplier must not run before the first get()");

        value.get();
        value.get();
        value.get();

        assertEquals(1, counter.get(), "supplier must run at most once");
    }
}
