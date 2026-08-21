package com.svenruppert.book.designpatterns.part02.gof.creational.abstractfactory.v01classic;

import com.svenruppert.book.designpatterns.part02.gof.creational.abstractfactory.HtmlBody;
import com.svenruppert.book.designpatterns.part02.gof.creational.abstractfactory.HtmlHeader;
import com.svenruppert.book.designpatterns.part02.gof.creational.abstractfactory.PdfBody;
import com.svenruppert.book.designpatterns.part02.gof.creational.abstractfactory.PdfHeader;
import com.svenruppert.book.designpatterns.part02.gof.creational.abstractfactory.v04sealed.HtmlDocumentFactory;
import com.svenruppert.book.designpatterns.part02.gof.creational.abstractfactory.v04sealed.PdfDocumentFactory;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;

@DisplayName("Classic Abstract Factory (open interface)")
class ClassicAbstractFactoryTest {

    @Test
    @DisplayName("PdfDocumentFactory is a DocumentFactory and yields a PDF family")
    void pdfFactoryIsAbstractFactoryAndProducesPdfFamily() {
        var factory = new PdfDocumentFactory();

        assertInstanceOf(DocumentFactory.class, factory);
        assertInstanceOf(PdfHeader.class, factory.createHeader());
        assertInstanceOf(PdfBody.class, factory.createBody());
        assertFalse(factory.createBody() instanceof HtmlBody,
                "PDF factory must never produce an HtmlBody — family must stay consistent");
    }

    @Test
    @DisplayName("HtmlDocumentFactory is a DocumentFactory and yields an HTML family")
    void htmlFactoryIsAbstractFactoryAndProducesHtmlFamily() {
        var factory = new HtmlDocumentFactory();

        assertInstanceOf(DocumentFactory.class, factory);
        assertInstanceOf(HtmlHeader.class, factory.createHeader());
        assertInstanceOf(HtmlBody.class, factory.createBody());
        assertFalse(factory.createBody() instanceof PdfBody,
                "HTML factory must never produce a PdfBody — family must stay consistent");
    }
}
