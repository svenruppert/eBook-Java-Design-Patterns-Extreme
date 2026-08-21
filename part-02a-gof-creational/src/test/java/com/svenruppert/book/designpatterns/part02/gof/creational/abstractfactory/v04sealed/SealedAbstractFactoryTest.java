package com.svenruppert.book.designpatterns.part02.gof.creational.abstractfactory.v04sealed;

import com.svenruppert.book.designpatterns.part02.gof.creational.abstractfactory.HtmlBody;
import com.svenruppert.book.designpatterns.part02.gof.creational.abstractfactory.HtmlHeader;
import com.svenruppert.book.designpatterns.part02.gof.creational.abstractfactory.PdfBody;
import com.svenruppert.book.designpatterns.part02.gof.creational.abstractfactory.PdfHeader;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DisplayName("SealedDocumentFactory (sealed alternative)")
class SealedAbstractFactoryTest {

    @Test
    @DisplayName("SealedDocumentFactory is sealed")
    void isSealed() {
        assertTrue(SealedDocumentFactory.class.isSealed());
    }

    @Test
    @DisplayName("permitted subclasses are exactly PdfDocumentFactory and HtmlDocumentFactory")
    void permittedSubclassesAreExactlyPdfAndHtml() {
        var permitted = Set.of(SealedDocumentFactory.class.getPermittedSubclasses());

        assertEquals(Set.of(PdfDocumentFactory.class, HtmlDocumentFactory.class), permitted);
    }

    @Test
    @DisplayName("the PDF concrete factory yields a PDF family through the sealed contract")
    void pdfFactoryProducesPdfFamily() {
        SealedDocumentFactory factory = new PdfDocumentFactory();

        assertInstanceOf(PdfHeader.class, factory.createHeader());
        assertInstanceOf(PdfBody.class, factory.createBody());
        assertFalse(factory.createBody() instanceof HtmlBody);
    }

    @Test
    @DisplayName("the HTML concrete factory yields an HTML family through the sealed contract")
    void htmlFactoryProducesHtmlFamily() {
        SealedDocumentFactory factory = new HtmlDocumentFactory();

        assertInstanceOf(HtmlHeader.class, factory.createHeader());
        assertInstanceOf(HtmlBody.class, factory.createBody());
        assertFalse(factory.createBody() instanceof PdfBody);
    }

    @Test
    @DisplayName("an exhaustive switch over the sealed hierarchy compiles without a default branch")
    void exhaustiveSwitchOverSealedHierarchy() {
        assertEquals("PDF", tag(new PdfDocumentFactory()));
        assertEquals("HTML", tag(new HtmlDocumentFactory()));
    }

    // Pattern-matching switch without a default — the compiler verifies exhaustiveness
    // because SealedDocumentFactory permits exactly PdfDocumentFactory and HtmlDocumentFactory.
    private static String tag(SealedDocumentFactory factory) {
        return switch (factory) {
            case PdfDocumentFactory pdf -> "PDF";
            case HtmlDocumentFactory html -> "HTML";
        };
    }
}
