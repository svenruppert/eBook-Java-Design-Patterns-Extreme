package com.svenruppert.book.designpatterns.part02.gof.creational.factorymethod.v03registry;

import com.svenruppert.book.designpatterns.part02.gof.creational.factorymethod.HtmlDocument;
import com.svenruppert.book.designpatterns.part02.gof.creational.factorymethod.PdfDocument;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

@DisplayName("DocumentRegistry (parameterised factory keyed by enum)")
class DocumentRegistryTest {

    @Test
    @DisplayName("create(PDF) yields a PdfDocument")
    void createPdfYieldsPdfDocument() {
        var registry = new DocumentRegistry();
        assertInstanceOf(PdfDocument.class, registry.create(DocumentType.PDF));
    }

    @Test
    @DisplayName("create(HTML) yields an HtmlDocument")
    void createHtmlYieldsHtmlDocument() {
        var registry = new DocumentRegistry();
        assertInstanceOf(HtmlDocument.class, registry.create(DocumentType.HTML));
    }

    @Test
    @DisplayName("two create() calls for the same type yield distinct instances")
    void twoCreateCallsYieldDistinctInstances() {
        var registry = new DocumentRegistry();
        assertNotSame(registry.create(DocumentType.PDF), registry.create(DocumentType.PDF));
    }

    @Test
    @DisplayName("create(null) hits the guard branch and throws IllegalArgumentException")
    void createNullTypeIsRejected() {
        var registry = new DocumentRegistry();
        assertThrows(IllegalArgumentException.class, () -> registry.create(null));
    }
}
