package com.svenruppert.book.designpatterns.part02.gof.creational.factorymethod.v02functional;

import com.svenruppert.book.designpatterns.part02.gof.creational.factorymethod.HtmlDocument;
import com.svenruppert.book.designpatterns.part02.gof.creational.factorymethod.PdfDocument;

public final class DocumentServiceDemo {

    private DocumentServiceDemo() {
    }

    public static void main(String[] args) {
        // The variant collapses to passing a method reference for the constructor.
        // No subclassing, no enum dispatch — only a Supplier.
        DocumentService pdfService = new DocumentService(PdfDocument::new);
        DocumentService htmlService = new DocumentService(HtmlDocument::new);

        System.out.println("Running PDF service...");
        pdfService.process();

        System.out.println("Running HTML service...");
        htmlService.process();

        System.out.println("Both services completed without intervention from the call site.");
    }
}
