package com.svenruppert.book.designpatterns.part02.gof.creational.abstractfactory.v02functionalrecord;

import com.svenruppert.book.designpatterns.part02.gof.creational.abstractfactory.v01classic.DocumentFactory;

public final class FunctionalDocumentFactoryDemo {

    private FunctionalDocumentFactoryDemo() {
    }

    public static void main(String[] args) {
        // The variant collapses a class-based abstract factory into a record holding
        // two Supplier values. Pre-canned static entry points hide the wiring.
        DocumentFactory pdf = FunctionalDocumentFactory.pdf();
        DocumentFactory html = FunctionalDocumentFactory.html();

        render(pdf,  "PDF");
        render(html, "HTML");

        System.out.println("Successive createHeader() calls return distinct instances: "
                + (pdf.createHeader() != pdf.createHeader()));
    }

    private static void render(DocumentFactory factory, String label) {
        System.out.println(label + " family — header: " + factory.createHeader().getClass().getSimpleName()
                + ", body: " + factory.createBody().getClass().getSimpleName());
    }
}
