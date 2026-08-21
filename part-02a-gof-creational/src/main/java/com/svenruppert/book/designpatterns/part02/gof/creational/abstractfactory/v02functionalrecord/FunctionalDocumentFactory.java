package com.svenruppert.book.designpatterns.part02.gof.creational.abstractfactory.v02functionalrecord;

import com.svenruppert.book.designpatterns.part02.gof.creational.abstractfactory.Body;
import com.svenruppert.book.designpatterns.part02.gof.creational.abstractfactory.Header;
import com.svenruppert.book.designpatterns.part02.gof.creational.abstractfactory.HtmlBody;
import com.svenruppert.book.designpatterns.part02.gof.creational.abstractfactory.HtmlHeader;
import com.svenruppert.book.designpatterns.part02.gof.creational.abstractfactory.PdfBody;
import com.svenruppert.book.designpatterns.part02.gof.creational.abstractfactory.PdfHeader;
import com.svenruppert.book.designpatterns.part02.gof.creational.abstractfactory.v01classic.DocumentFactory;

import java.util.function.Supplier;

// Variant 2 — functional collapse: a family as a record of Supplier values.
public record FunctionalDocumentFactory(Supplier<Header> headerFactory,
                                        Supplier<Body> bodyFactory) implements DocumentFactory {

    @Override
    public Header createHeader() {
        return headerFactory.get();
    }

    @Override
    public Body createBody() {
        return bodyFactory.get();
    }

    public static DocumentFactory pdf() {
        return new FunctionalDocumentFactory(PdfHeader::new, PdfBody::new);
    }

    public static DocumentFactory html() {
        return new FunctionalDocumentFactory(HtmlHeader::new, HtmlBody::new);
    }
}
