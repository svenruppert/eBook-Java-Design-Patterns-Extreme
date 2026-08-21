/**
 * Chapter 4.4 — Builder variants, listed in the order in which the book introduces them.
 *
 * <p>Each variant lives in its own numbered sub-package so a developer browsing the tree
 * can pick them up in reading order:
 *
 * <ol>
 *   <li>{@link com.svenruppert.book.designpatterns.part02.gof.creational.builder.v01gofdirector}
 *       — classic GoF Builder with a {@code Director} driving an interface-typed builder</li>
 *   <li>{@link com.svenruppert.book.designpatterns.part02.gof.creational.builder.v02fluentinner}
 *       — fluent static inner-class Builder idiom with validation in {@code build()}</li>
 *   <li>{@link com.svenruppert.book.designpatterns.part02.gof.creational.builder.v03recordcompact}
 *       — record with a compact constructor: the counterpoint that shows when a Builder
 *         is overkill</li>
 *   <li>{@link com.svenruppert.book.designpatterns.part02.gof.creational.builder.v04recordbuilder}
 *       — record with both a {@code Builder} and a {@code from(...)} copy-builder, plus
 *         defensive copies in the compact constructor</li>
 * </ol>
 *
 * <p>The variants do not share product types — each variant is self-contained in its
 * sub-package.
 *
 * <p>Excluded from this chapter (covered elsewhere in the book): nested DSL builder,
 * step builder, self-type builder, and the functional builder form.
 */
package com.svenruppert.book.designpatterns.part02.gof.creational.builder;
