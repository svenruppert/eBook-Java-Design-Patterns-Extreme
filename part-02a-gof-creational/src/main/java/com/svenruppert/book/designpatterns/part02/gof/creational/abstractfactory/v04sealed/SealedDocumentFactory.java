package com.svenruppert.book.designpatterns.part02.gof.creational.abstractfactory.v04sealed;

import com.svenruppert.book.designpatterns.part02.gof.creational.abstractfactory.Body;
import com.svenruppert.book.designpatterns.part02.gof.creational.abstractfactory.Header;

// Variant 4 — sealed alternative (same operations, closed family set).
public sealed interface SealedDocumentFactory permits PdfDocumentFactory, HtmlDocumentFactory {
    Header createHeader();
    Body createBody();
}
