/**
 * Chapter 4.3 — Abstract Factory variants, listed in the order in which the book introduces them.
 *
 * <p>Each variant lives in its own numbered sub-package so that a developer browsing the
 * tree can pick them up in reading order:
 *
 * <ol>
 *   <li>{@link com.svenruppert.book.designpatterns.part02.gof.creational.abstractfactory.v01classic}
 *       — classic open interface ({@code DocumentFactory})</li>
 *   <li>{@link com.svenruppert.book.designpatterns.part02.gof.creational.abstractfactory.v02functionalrecord}
 *       — functional collapse: family as a record of {@code Supplier} values</li>
 *   <li>{@link com.svenruppert.book.designpatterns.part02.gof.creational.abstractfactory.v03enum}
 *       — enum with one family per constant</li>
 *   <li>{@link com.svenruppert.book.designpatterns.part02.gof.creational.abstractfactory.v04sealed}
 *       — sealed alternative ({@code SealedDocumentFactory}) plus the concrete factories</li>
 * </ol>
 *
 * <p>The shared product types ({@link com.svenruppert.book.designpatterns.part02.gof.creational.abstractfactory.Header},
 * {@link com.svenruppert.book.designpatterns.part02.gof.creational.abstractfactory.Body} and the four
 * concrete {@code Pdf*}/{@code Html*} products) live in this parent package because every variant
 * relies on the same family of products.
 *
 * <p><b>Why the concrete factories live in {@code v04sealed} rather than {@code v01classic}.</b>
 * The book intentionally has the same pair of concrete factories ({@code PdfDocumentFactory}
 * and {@code HtmlDocumentFactory}) satisfy both the open contract ({@link com.svenruppert.book.designpatterns.part02.gof.creational.abstractfactory.v01classic.DocumentFactory})
 * and the sealed alternative ({@link com.svenruppert.book.designpatterns.part02.gof.creational.abstractfactory.v04sealed.SealedDocumentFactory}).
 * JLS §9.1.4 requires that, in an unnamed module, the permitted direct subclasses of a sealed
 * type live in the same package as the sealed type itself. Because this project does not
 * declare a {@code module-info.java}, the concretes must coexist with {@code SealedDocumentFactory}
 * in {@code v04sealed}. {@code v01classic} therefore owns only the open interface, and the v01
 * test imports the concretes from {@code v04sealed}.
 */
package com.svenruppert.book.designpatterns.part02.gof.creational.abstractfactory;
