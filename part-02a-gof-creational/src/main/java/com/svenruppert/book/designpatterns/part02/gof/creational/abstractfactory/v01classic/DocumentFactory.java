package com.svenruppert.book.designpatterns.part02.gof.creational.abstractfactory.v01classic;

import com.svenruppert.book.designpatterns.part02.gof.creational.abstractfactory.Body;
import com.svenruppert.book.designpatterns.part02.gof.creational.abstractfactory.Header;

// Variant 1 — classic Abstract Factory (open interface).
public interface DocumentFactory {
    Header createHeader();
    Body createBody();
}
