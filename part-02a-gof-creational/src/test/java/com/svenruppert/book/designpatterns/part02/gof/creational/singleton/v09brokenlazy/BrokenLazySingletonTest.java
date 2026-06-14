package com.svenruppert.book.designpatterns.part02.gof.creational.singleton.v09brokenlazy;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("BrokenLazySingleton (demonstration only)")
class BrokenLazySingletonTest {

    @Test
    @Disabled("deliberately not thread-safe — demonstrates the hazard")
    @DisplayName("documents that the broken variant cannot be safely shared between threads")
    void documentationOnly() {
        // Left intentionally blank: any assertion on instance identity would be flaky.
        // The class exists purely to illustrate the textbook race condition.
    }
}
