/**
 * Chapter 4.2 — Factory Method variants, listed in the order in which the book introduces them.
 *
 * <p>Each variant lives in its own numbered sub-package so a developer browsing the tree
 * can pick them up in reading order:
 *
 * <ol>
 *   <li>{@link com.svenruppert.book.designpatterns.part02.gof.creational.factorymethod.v01classicgof}
 *       — classic GoF factory method: the factory step lives as a {@code protected} hook
 *         inside a {@code final} template method on an abstract creator</li>
 *   <li>{@link com.svenruppert.book.designpatterns.part02.gof.creational.factorymethod.v02functional}
 *       — functional collapse: creation as a {@code Supplier} / method reference passed to a
 *         {@code DocumentService}</li>
 *   <li>{@link com.svenruppert.book.designpatterns.part02.gof.creational.factorymethod.v03registry}
 *       — parameterised form: a {@code DocumentRegistry} of {@code Supplier} values keyed by
 *         the {@code DocumentType} enum</li>
 *   <li>{@link com.svenruppert.book.designpatterns.part02.gof.creational.factorymethod.v04enumdispatch}
 *       — {@code DocumentFormat} enum with constant-specific {@code create()} implementations</li>
 * </ol>
 *
 * <p>The shared product family ({@link com.svenruppert.book.designpatterns.part02.gof.creational.factorymethod.Document},
 * {@link com.svenruppert.book.designpatterns.part02.gof.creational.factorymethod.PdfDocument},
 * {@link com.svenruppert.book.designpatterns.part02.gof.creational.factorymethod.HtmlDocument})
 * lives in this parent package because every variant produces the same domain types — only
 * the creation mechanism differs.
 *
 * <p>Excluded from this chapter (covered elsewhere in the book): the static factory-method
 * idiom ({@code of}, {@code from}, {@code valueOf}).
 */
package com.svenruppert.book.designpatterns.part02.gof.creational.factorymethod;
