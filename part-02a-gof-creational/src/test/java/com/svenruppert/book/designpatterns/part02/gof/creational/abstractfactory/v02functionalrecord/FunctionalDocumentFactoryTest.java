package com.svenruppert.book.designpatterns.part02.gof.creational.abstractfactory.v02functionalrecord;

import com.svenruppert.book.designpatterns.part02.gof.creational.abstractfactory.HtmlBody;
import com.svenruppert.book.designpatterns.part02.gof.creational.abstractfactory.HtmlHeader;
import com.svenruppert.book.designpatterns.part02.gof.creational.abstractfactory.PdfBody;
import com.svenruppert.book.designpatterns.part02.gof.creational.abstractfactory.PdfHeader;
import com.svenruppert.book.designpatterns.part02.gof.creational.abstractfactory.v01classic.DocumentFactory;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertNotSame;

@DisplayName("FunctionalDocumentFactory (record over Suppliers)")
class FunctionalDocumentFactoryTest {

    @Test
    @DisplayName("pdf() returns a DocumentFactory that yields a PDF family")
    void pdfFactoryProducesPdfFamily() {
        DocumentFactory factory = FunctionalDocumentFactory.pdf();

        assertInstanceOf(DocumentFactory.class, factory);
        assertInstanceOf(PdfHeader.class, factory.createHeader());
        assertInstanceOf(PdfBody.class, factory.createBody());
        assertFalse(factory.createBody() instanceof HtmlBody);
    }

    @Test
    @DisplayName("html() returns a DocumentFactory that yields an HTML family")
    void htmlFactoryProducesHtmlFamily() {
        DocumentFactory factory = FunctionalDocumentFactory.html();

        assertInstanceOf(DocumentFactory.class, factory);
        assertInstanceOf(HtmlHeader.class, factory.createHeader());
        assertInstanceOf(HtmlBody.class, factory.createBody());
        assertFalse(factory.createBody() instanceof PdfBody);
    }

    @Test
    @DisplayName("successive createHeader() calls on the same factory yield distinct instances")
    void successiveCallsYieldDistinctInstances() {
        DocumentFactory factory = FunctionalDocumentFactory.pdf();

        assertNotSame(factory.createHeader(), factory.createHeader(),
                "Suppliers must create a new product on every invocation");
    }
}
