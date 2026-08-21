package com.svenruppert.book.designpatterns.part02.gof.creational.factorymethod.v01classicgof;

import com.svenruppert.book.designpatterns.part02.gof.creational.factorymethod.Document;

// Variant 1 — classic GoF factory method: the factory step is a hook inside a template method.
public abstract class DocumentCreator {

    public final void process() {
        Document document = createDocument();
        document.render();
    }

    protected abstract Document createDocument();
}
