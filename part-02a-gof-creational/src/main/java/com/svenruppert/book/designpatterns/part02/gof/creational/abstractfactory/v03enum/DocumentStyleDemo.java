package com.svenruppert.book.designpatterns.part02.gof.creational.abstractfactory.v03enum;

public final class DocumentStyleDemo {

    private DocumentStyleDemo() {
    }

    public static void main(String[] args) {
        // Each enum constant is itself an abstract factory: zero allocation cost,
        // exhaustive at compile time, and trivially serialisable.
        for (DocumentStyle style : DocumentStyle.values()) {
            System.out.println(style + " family — header: "
                    + style.createHeader().getClass().getSimpleName()
                    + ", body: " + style.createBody().getClass().getSimpleName());
        }
    }
}
