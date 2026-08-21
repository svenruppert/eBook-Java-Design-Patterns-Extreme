package com.svenruppert.book.designpatterns.part02.gof.creational.factorymethod.v01classicgof;

import com.svenruppert.book.designpatterns.part02.gof.creational.factorymethod.Document;

public final class ClassicFactoryMethodDemo {

    private ClassicFactoryMethodDemo() {
    }

    public static void main(String[] args) {
        DocumentCreator pdfCreator = new PdfCreator();
        DocumentCreator htmlCreator = new HtmlCreator();

        // The template method orchestrates the algorithm; the factory hook decides the
        // concrete product type.
        pdfCreator.process();
        htmlCreator.process();

        Document pdfDocument = pdfCreator.createDocument();
        Document htmlDocument = htmlCreator.createDocument();

        System.out.println("PDF creator produced:  " + pdfDocument.getClass().getSimpleName());
        System.out.println("HTML creator produced: " + htmlDocument.getClass().getSimpleName());
    }
}
