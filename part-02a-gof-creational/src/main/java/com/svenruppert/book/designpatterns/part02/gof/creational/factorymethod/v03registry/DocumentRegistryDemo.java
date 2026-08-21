package com.svenruppert.book.designpatterns.part02.gof.creational.factorymethod.v03registry;

import com.svenruppert.book.designpatterns.part02.gof.creational.factorymethod.Document;

public final class DocumentRegistryDemo {

    private DocumentRegistryDemo() {
    }

    public static void main(String[] args) {
        var registry = new DocumentRegistry();

        Document pdf = registry.create(DocumentType.PDF);
        Document html = registry.create(DocumentType.HTML);

        System.out.println("Registry produced for PDF:  " + pdf.getClass().getSimpleName());
        System.out.println("Registry produced for HTML: " + html.getClass().getSimpleName());

        // Two calls for the same key yield distinct instances — the registry stores
        // factories, not pre-made objects.
        Document first = registry.create(DocumentType.PDF);
        Document second = registry.create(DocumentType.PDF);
        System.out.println("Two PDF lookups are distinct instances: " + (first != second));

        // The guard branch rejects unknown keys with a clear message.
        try {
            registry.create(null);
        } catch (IllegalArgumentException expected) {
            System.out.println("Null key rejected with: " + expected.getMessage());
        }
    }
}
