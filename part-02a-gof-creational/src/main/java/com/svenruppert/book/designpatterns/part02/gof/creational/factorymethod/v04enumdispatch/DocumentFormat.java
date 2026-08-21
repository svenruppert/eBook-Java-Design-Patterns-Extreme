package com.svenruppert.book.designpatterns.part02.gof.creational.factorymethod.v04enumdispatch;

import com.svenruppert.book.designpatterns.part02.gof.creational.factorymethod.Document;
import com.svenruppert.book.designpatterns.part02.gof.creational.factorymethod.HtmlDocument;
import com.svenruppert.book.designpatterns.part02.gof.creational.factorymethod.PdfDocument;

// Variant 4 — enum with constant-specific creation; create() is package-private on purpose.
public enum DocumentFormat {
    PDF {
        @Override Document create() { return new PdfDocument(); }
    },
    HTML {
        @Override Document create() { return new HtmlDocument(); }
    };

    abstract Document create();
}
