package com.svenruppert.book.designpatterns.part02.gof.creational.factorymethod.v04enumdispatch;

public final class DocumentFormatDemo {

    private DocumentFormatDemo() {
    }

    public static void main(String[] args) {
        // The variant uses constant-specific overrides — DocumentFormat itself carries
        // the factory step, so each constant knows how to produce its own product.
        for (DocumentFormat format : DocumentFormat.values()) {
            var product = format.create();
            System.out.println(format + " produced: " + product.getClass().getSimpleName());
        }
    }
}
