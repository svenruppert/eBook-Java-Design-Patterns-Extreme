package com.svenruppert.book.designpatterns.part02.gof.creational.abstractfactory.v03enum;

import com.svenruppert.book.designpatterns.part02.gof.creational.abstractfactory.HtmlBody;
import com.svenruppert.book.designpatterns.part02.gof.creational.abstractfactory.HtmlHeader;
import com.svenruppert.book.designpatterns.part02.gof.creational.abstractfactory.PdfBody;
import com.svenruppert.book.designpatterns.part02.gof.creational.abstractfactory.PdfHeader;
import com.svenruppert.book.designpatterns.part02.gof.creational.abstractfactory.v01classic.DocumentFactory;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;

@DisplayName("DocumentStyle (enum implementing DocumentFactory)")
class DocumentStyleTest {

    @Test
    @DisplayName("exactly two constants are defined")
    void exactlyTwoConstants() {
        assertEquals(2, DocumentStyle.values().length);
    }

    @Test
    @DisplayName("each constant is a DocumentFactory")
    void everyConstantIsAnAbstractFactory() {
        for (DocumentStyle style : DocumentStyle.values()) {
            assertInstanceOf(DocumentFactory.class, style);
        }
    }

    @Test
    @DisplayName("DocumentStyle.PDF yields a PDF family")
    void pdfConstantProducesPdfFamily() {
        assertInstanceOf(PdfHeader.class, DocumentStyle.PDF.createHeader());
        assertInstanceOf(PdfBody.class, DocumentStyle.PDF.createBody());
        assertFalse(DocumentStyle.PDF.createBody() instanceof HtmlBody);
    }

    @Test
    @DisplayName("DocumentStyle.HTML yields an HTML family")
    void htmlConstantProducesHtmlFamily() {
        assertInstanceOf(HtmlHeader.class, DocumentStyle.HTML.createHeader());
        assertInstanceOf(HtmlBody.class, DocumentStyle.HTML.createBody());
        assertFalse(DocumentStyle.HTML.createBody() instanceof PdfBody);
    }
}
