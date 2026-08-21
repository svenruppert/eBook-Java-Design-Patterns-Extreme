package com.svenruppert.book.designpatterns.part02.gof.creational.abstractfactory.v03enum;

import com.svenruppert.book.designpatterns.part02.gof.creational.abstractfactory.Body;
import com.svenruppert.book.designpatterns.part02.gof.creational.abstractfactory.Header;
import com.svenruppert.book.designpatterns.part02.gof.creational.abstractfactory.HtmlBody;
import com.svenruppert.book.designpatterns.part02.gof.creational.abstractfactory.HtmlHeader;
import com.svenruppert.book.designpatterns.part02.gof.creational.abstractfactory.PdfBody;
import com.svenruppert.book.designpatterns.part02.gof.creational.abstractfactory.PdfHeader;
import com.svenruppert.book.designpatterns.part02.gof.creational.abstractfactory.v01classic.DocumentFactory;

// Variant 3 — enum with one family per constant.
public enum DocumentStyle implements DocumentFactory {
    PDF {
        @Override public Header createHeader() { return new PdfHeader(); }
        @Override public Body createBody() { return new PdfBody(); }
    },
    HTML {
        @Override public Header createHeader() { return new HtmlHeader(); }
        @Override public Body createBody() { return new HtmlBody(); }
    }
}
