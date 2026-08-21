package com.svenruppert.book.designpatterns.part02.gof.creational.abstractfactory.v04sealed;

import com.svenruppert.book.designpatterns.part02.gof.creational.abstractfactory.Body;
import com.svenruppert.book.designpatterns.part02.gof.creational.abstractfactory.Header;
import com.svenruppert.book.designpatterns.part02.gof.creational.abstractfactory.HtmlBody;
import com.svenruppert.book.designpatterns.part02.gof.creational.abstractfactory.HtmlHeader;
import com.svenruppert.book.designpatterns.part02.gof.creational.abstractfactory.v01classic.DocumentFactory;

// Concrete HTML family — satisfies both the open and the sealed contract.
public final class HtmlDocumentFactory implements DocumentFactory, SealedDocumentFactory {

    @Override
    public Header createHeader() {
        return new HtmlHeader();
    }

    @Override
    public Body createBody() {
        return new HtmlBody();
    }
}
