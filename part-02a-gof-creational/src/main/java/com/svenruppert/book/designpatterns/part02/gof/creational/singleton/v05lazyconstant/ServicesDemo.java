package com.svenruppert.book.designpatterns.part02.gof.creational.singleton.v05lazyconstant;

import com.svenruppert.book.designpatterns.part02.gof.creational.singleton.RuleEngine;

public final class ServicesDemo {

    private ServicesDemo() {
    }

    public static void main(String[] args) {
        // First access triggers the LazyConstant supplier; later calls reuse the same instance.
        RuleEngine first = Services.ruleEngine();
        RuleEngine second = Services.ruleEngine();

        System.out.println("First reference:  " + System.identityHashCode(first));
        System.out.println("Second reference: " + System.identityHashCode(second));
        System.out.println("Same identity:    " + (first == second));
    }
}
