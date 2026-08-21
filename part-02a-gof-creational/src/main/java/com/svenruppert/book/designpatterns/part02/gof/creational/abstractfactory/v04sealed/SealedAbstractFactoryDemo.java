package com.svenruppert.book.designpatterns.part02.gof.creational.abstractfactory.v04sealed;

public final class SealedAbstractFactoryDemo {

    private SealedAbstractFactoryDemo() {
    }

    public static void main(String[] args) {
        // A sealed interface lets us reason exhaustively over the family of factories
        // at compile time. The switch below has no default branch — adding a new
        // permitted factory would cause this code to stop compiling, which is the point.
        SealedDocumentFactory[] factories = {
                new PdfDocumentFactory(),
                new HtmlDocumentFactory()
        };

        for (SealedDocumentFactory factory : factories) {
            System.out.println(tag(factory) + " family — header: "
                    + factory.createHeader().getClass().getSimpleName()
                    + ", body: " + factory.createBody().getClass().getSimpleName());
        }
    }

    private static String tag(SealedDocumentFactory factory) {
        return switch (factory) {
            case PdfDocumentFactory pdf -> "PDF";
            case HtmlDocumentFactory html -> "HTML";
        };
    }
}
