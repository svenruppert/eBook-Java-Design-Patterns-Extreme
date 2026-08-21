package com.svenruppert.book.designpatterns.part02.gof.creational.factorymethod.v02functional;

import com.svenruppert.book.designpatterns.part02.gof.creational.factorymethod.Document;
import com.svenruppert.book.designpatterns.part02.gof.creational.factorymethod.PdfDocument;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Supplier;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;

@DisplayName("DocumentService (Supplier-based factory method)")
class DocumentServiceTest {

    @Test
    @DisplayName("process() invokes the supplier exactly once and renders the document exactly once")
    void processInvokesSupplierAndRenderExactlyOnce() {
        var supplierCalls = new AtomicInteger();
        var renderCalls = new AtomicInteger();

        Supplier<Document> countingFactory = () -> {
            supplierCalls.incrementAndGet();
            return renderCalls::incrementAndGet;
        };

        new DocumentService(countingFactory).process();

        assertEquals(1, supplierCalls.get(), "the Supplier must be consulted once per process() call");
        assertEquals(1, renderCalls.get(), "the produced document must be rendered exactly once");
    }

    @Test
    @DisplayName("process() runs with a real PdfDocument::new reference without throwing")
    void processWithMethodReferenceDoesNotThrow() {
        assertDoesNotThrow(() -> new DocumentService(PdfDocument::new).process());
    }
}
