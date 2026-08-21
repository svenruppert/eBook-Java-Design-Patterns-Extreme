package com.svenruppert.book.designpatterns.part02.gof.creational.abstractfactory.v01classic;

import com.svenruppert.book.designpatterns.part02.gof.creational.abstractfactory.v04sealed.HtmlDocumentFactory;
import com.svenruppert.book.designpatterns.part02.gof.creational.abstractfactory.v04sealed.PdfDocumentFactory;

public final class ClassicAbstractFactoryDemo {

    private ClassicAbstractFactoryDemo() {
    }

    public static void main(String[] args) {
        // Picking a family at the call site is the only knob — once a factory is chosen,
        // every product it returns belongs to that family.
        render(new PdfDocumentFactory(),  "PDF");
        render(new HtmlDocumentFactory(), "HTML");
    }

    private static void render(DocumentFactory factory, String label) {
        var header = factory.createHeader();
        var body = factory.createBody();
        System.out.println(label + " family — header: " + header.getClass().getSimpleName()
                + ", body: " + body.getClass().getSimpleName());
    }
}
