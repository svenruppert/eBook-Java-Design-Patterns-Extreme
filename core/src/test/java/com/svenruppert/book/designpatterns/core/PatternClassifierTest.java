package com.svenruppert.book.designpatterns.core;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

@DisplayName("PatternClassifier")
class PatternClassifierTest {

    @Test
    @DisplayName("classifies a creational pattern")
    void classifiesCreational() {
        var result = PatternClassifier.describe(new PatternFamily.Creational("Builder"));
        assertEquals("Builder — Creational", result);
    }

    @Test
    @DisplayName("classifies a concurrency pattern")
    void classifiesConcurrency() {
        var result = PatternClassifier.describe(new PatternFamily.Concurrency("Virtual Thread per Task"));
        assertEquals("Virtual Thread per Task — Concurrency", result);
    }

    @Test
    @DisplayName("classifies a security pattern")
    void classifiesSecurity() {
        var result = PatternClassifier.describe(new PatternFamily.Security("Secure by Default"));
        assertEquals("Secure by Default — Security", result);
    }
}
