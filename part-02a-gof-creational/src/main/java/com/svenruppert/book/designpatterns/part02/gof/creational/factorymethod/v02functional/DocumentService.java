package com.svenruppert.book.designpatterns.part02.gof.creational.factorymethod.v02functional;

import com.svenruppert.book.designpatterns.part02.gof.creational.factorymethod.Document;

import java.util.function.Supplier;

// Variant 2 — functional collapse: creation as a Supplier / method reference.
// Usage: new DocumentService(PdfDocument::new), new DocumentService(HtmlDocument::new).
public final class DocumentService {

    private final Supplier<Document> factory;

    public DocumentService(Supplier<Document> factory) {
        this.factory = factory;
    }

    public void process() {
        Document document = factory.get();
        document.render();
    }
}
