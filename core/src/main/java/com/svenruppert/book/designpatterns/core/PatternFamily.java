package com.svenruppert.book.designpatterns.core;

public sealed interface PatternFamily
        permits PatternFamily.Creational,
                PatternFamily.Structural,
                PatternFamily.Behavioural,
                PatternFamily.Concurrency,
                PatternFamily.Architectural,
                PatternFamily.Security {

    String displayName();

    record Creational(String displayName) implements PatternFamily {}
    record Structural(String displayName) implements PatternFamily {}
    record Behavioural(String displayName) implements PatternFamily {}
    record Concurrency(String displayName) implements PatternFamily {}
    record Architectural(String displayName) implements PatternFamily {}
    record Security(String displayName) implements PatternFamily {}
}
