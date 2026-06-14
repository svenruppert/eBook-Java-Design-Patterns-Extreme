package com.svenruppert.book.designpatterns.part02.gof.creational.singleton.v12compositionroot;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertSame;

@DisplayName("ApplicationContext (composition root)")
class ApplicationContextTest {

    @Test
    @DisplayName("within a single context, ruleEngine() and auditLog() return stable references")
    void stableReferencesWithinContext() {
        var context = new ApplicationContext();

        assertSame(context.ruleEngine(), context.ruleEngine());
        assertSame(context.auditLog(), context.auditLog());
        assertSame(context.ruleEngine(), context.auditLog().ruleEngine());
    }

    @Test
    @DisplayName("two separate contexts yield distinct rule engines — no global state")
    void separateContextsAreIndependent() {
        var first = new ApplicationContext();
        var second = new ApplicationContext();

        assertNotSame(first.ruleEngine(), second.ruleEngine());
        assertNotSame(first.auditLog(), second.auditLog());
    }
}
