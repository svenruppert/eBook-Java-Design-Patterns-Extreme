package com.svenruppert.book.designpatterns.part02.gof.creational.factorymethod.v01classicgof;

import com.svenruppert.book.designpatterns.part02.gof.creational.factorymethod.Document;
import com.svenruppert.book.designpatterns.part02.gof.creational.factorymethod.HtmlDocument;

public final class HtmlCreator extends DocumentCreator {

    @Override
    protected Document createDocument() {
        return new HtmlDocument();
    }
}
