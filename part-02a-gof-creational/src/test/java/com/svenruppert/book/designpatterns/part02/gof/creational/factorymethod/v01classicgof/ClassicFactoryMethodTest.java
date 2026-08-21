package com.svenruppert.book.designpatterns.part02.gof.creational.factorymethod.v01classicgof;

import com.svenruppert.book.designpatterns.part02.gof.creational.factorymethod.HtmlDocument;
import com.svenruppert.book.designpatterns.part02.gof.creational.factorymethod.PdfDocument;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;

@DisplayName("Classic GoF Factory Method (template method with protected factory hook)")
class ClassicFactoryMethodTest {

    // The test lives in the same package as DocumentCreator so the protected
    // createDocument() hook is directly callable.

    @Test
    @DisplayName("PdfCreator's factory hook returns a PdfDocument")
    void pdfCreatorReturnsPdfDocument() {
        assertInstanceOf(PdfDocument.class, new PdfCreator().createDocument());
    }

    @Test
    @DisplayName("HtmlCreator's factory hook returns an HtmlDocument")
    void htmlCreatorReturnsHtmlDocument() {
        assertInstanceOf(HtmlDocument.class, new HtmlCreator().createDocument());
    }

    @Test
    @DisplayName("PdfCreator.process() runs the template method without throwing")
    void pdfCreatorProcessDoesNotThrow() {
        assertDoesNotThrow(() -> new PdfCreator().process());
    }

    @Test
    @DisplayName("HtmlCreator.process() runs the template method without throwing")
    void htmlCreatorProcessDoesNotThrow() {
        assertDoesNotThrow(() -> new HtmlCreator().process());
    }
}
