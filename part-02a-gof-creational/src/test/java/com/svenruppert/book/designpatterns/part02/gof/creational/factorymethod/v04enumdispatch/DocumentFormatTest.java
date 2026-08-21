package com.svenruppert.book.designpatterns.part02.gof.creational.factorymethod.v04enumdispatch;

import com.svenruppert.book.designpatterns.part02.gof.creational.factorymethod.HtmlDocument;
import com.svenruppert.book.designpatterns.part02.gof.creational.factorymethod.PdfDocument;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertNotSame;

// The test lives in the same package as DocumentFormat so the package-private
// create() hook is directly callable.
@DisplayName("DocumentFormat (enum with constant-specific creation)")
class DocumentFormatTest {

    @Test
    @DisplayName("exactly two constants are defined")
    void exactlyTwoConstants() {
        assertEquals(2, DocumentFormat.values().length);
    }

    @Test
    @DisplayName("DocumentFormat.PDF.create() yields a PdfDocument")
    void pdfCreatesPdfDocument() {
        assertInstanceOf(PdfDocument.class, DocumentFormat.PDF.create());
    }

    @Test
    @DisplayName("DocumentFormat.HTML.create() yields an HtmlDocument")
    void htmlCreatesHtmlDocument() {
        assertInstanceOf(HtmlDocument.class, DocumentFormat.HTML.create());
    }

    @Test
    @DisplayName("two create() calls on the same constant yield distinct instances")
    void twoCreateCallsYieldDistinctInstances() {
        assertNotSame(DocumentFormat.PDF.create(), DocumentFormat.PDF.create());
    }
}
