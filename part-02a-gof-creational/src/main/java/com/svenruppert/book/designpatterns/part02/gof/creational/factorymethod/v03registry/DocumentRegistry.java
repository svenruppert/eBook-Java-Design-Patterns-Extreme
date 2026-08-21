package com.svenruppert.book.designpatterns.part02.gof.creational.factorymethod.v03registry;

import com.svenruppert.book.designpatterns.part02.gof.creational.factorymethod.Document;
import com.svenruppert.book.designpatterns.part02.gof.creational.factorymethod.HtmlDocument;
import com.svenruppert.book.designpatterns.part02.gof.creational.factorymethod.PdfDocument;

import java.util.EnumMap;
import java.util.Map;
import java.util.function.Supplier;

// Variant 3 — parameterised form: a registry of Supplier values keyed by an enum.
public final class DocumentRegistry {

    private final Map<DocumentType, Supplier<Document>> factories = new EnumMap<>(DocumentType.class);

    public DocumentRegistry() {
        factories.put(DocumentType.PDF, PdfDocument::new);
        factories.put(DocumentType.HTML, HtmlDocument::new);
    }

    public Document create(DocumentType type) {
        var factory = factories.get(type);
        if (factory == null) {
            throw new IllegalArgumentException("unknown document type: " + type);
        }
        return factory.get();
    }
}
