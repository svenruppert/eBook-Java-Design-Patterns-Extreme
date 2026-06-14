package com.svenruppert.book.designpatterns.part02.gof.creational.singleton.v05lazyconstant;

import com.svenruppert.book.designpatterns.part02.gof.creational.singleton.RuleEngine;

import java.lang.LazyConstant;

// Preview (JEP 526): java.lang.LazyConstant; requires --enable-preview.
public final class Services {

    private static final LazyConstant<RuleEngine> ENGINE = LazyConstant.of(RuleEngine::new);

    private Services() {
    }

    public static RuleEngine ruleEngine() {
        return ENGINE.get();
    }
}
