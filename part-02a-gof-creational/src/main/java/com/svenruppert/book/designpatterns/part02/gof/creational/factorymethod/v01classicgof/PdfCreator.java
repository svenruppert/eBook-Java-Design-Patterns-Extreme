package com.svenruppert.book.designpatterns.part02.gof.creational.factorymethod.v01classicgof;

import com.svenruppert.book.designpatterns.part02.gof.creational.factorymethod.Document;
import com.svenruppert.book.designpatterns.part02.gof.creational.factorymethod.PdfDocument;

public final class PdfCreator extends DocumentCreator {

    @Override
    protected Document createDocument() {
        return new PdfDocument();
    }
}
