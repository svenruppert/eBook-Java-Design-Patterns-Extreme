package com.svenruppert.book.designpatterns.part02.gof.creational.abstractfactory.v04sealed;

import com.svenruppert.book.designpatterns.part02.gof.creational.abstractfactory.Body;
import com.svenruppert.book.designpatterns.part02.gof.creational.abstractfactory.Header;
import com.svenruppert.book.designpatterns.part02.gof.creational.abstractfactory.PdfBody;
import com.svenruppert.book.designpatterns.part02.gof.creational.abstractfactory.PdfHeader;
import com.svenruppert.book.designpatterns.part02.gof.creational.abstractfactory.v01classic.DocumentFactory;

// Concrete PDF family — satisfies both the open and the sealed contract.
public final class PdfDocumentFactory implements DocumentFactory, SealedDocumentFactory {

    @Override
    public Header createHeader() {
        return new PdfHeader();
    }

    @Override
    public Body createBody() {
        return new PdfBody();
    }
}
