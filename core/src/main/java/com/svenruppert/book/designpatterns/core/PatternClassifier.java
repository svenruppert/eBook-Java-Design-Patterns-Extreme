package com.svenruppert.book.designpatterns.core;

public final class PatternClassifier {

    private PatternClassifier() {
    }

    public static String describe(PatternFamily family) {
        return switch (family) {
            case PatternFamily.Creational(var name)    -> name + " — Creational";
            case PatternFamily.Structural(var name)    -> name + " — Structural";
            case PatternFamily.Behavioural(var name)   -> name + " — Behavioural";
            case PatternFamily.Concurrency(var name)   -> name + " — Concurrency";
            case PatternFamily.Architectural(var name) -> name + " — Architectural";
            case PatternFamily.Security(var name)      -> name + " — Security";
        };
    }
}
