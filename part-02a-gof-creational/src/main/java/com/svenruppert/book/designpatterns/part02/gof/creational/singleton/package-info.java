/**
 * Chapter 4.1 — Singleton variants, listed in the exact order in which the book introduces them.
 *
 * <p>Each variant lives in its own numbered sub-package so that a developer browsing the
 * tree can pick them up in reading order:
 *
 * <ol>
 *   <li>{@link com.svenruppert.book.designpatterns.part02.gof.creational.singleton.v01eager}
 *       — eager static-final initialisation</li>
 *   <li>{@link com.svenruppert.book.designpatterns.part02.gof.creational.singleton.v02holder}
 *       — lazy holder idiom</li>
 *   <li>{@link com.svenruppert.book.designpatterns.part02.gof.creational.singleton.v03enum}
 *       — enum singleton (the canonical Bloch recommendation)</li>
 *   <li>{@link com.svenruppert.book.designpatterns.part02.gof.creational.singleton.v04staticfactory}
 *       — static-factory singleton hidden behind an interface</li>
 *   <li>{@link com.svenruppert.book.designpatterns.part02.gof.creational.singleton.v05lazyconstant}
 *       — {@code LazyConstant} (JEP 526 preview)</li>
 *   <li>{@link com.svenruppert.book.designpatterns.part02.gof.creational.singleton.v06synchronizedlazy}
 *       — synchronised lazy initialisation</li>
 *   <li>{@link com.svenruppert.book.designpatterns.part02.gof.creational.singleton.v07doublechecked}
 *       — double-checked locking with {@code volatile}</li>
 *   <li>{@link com.svenruppert.book.designpatterns.part02.gof.creational.singleton.v08caslazy}
 *       — lock-free lazy publication via {@code AtomicReference}</li>
 *   <li>{@link com.svenruppert.book.designpatterns.part02.gof.creational.singleton.v09brokenlazy}
 *       — deliberately broken lazy variant (textbook race, demonstration only)</li>
 *   <li>{@link com.svenruppert.book.designpatterns.part02.gof.creational.singleton.v10guarded}
 *       — guarded constructor that defends against reflection</li>
 *   <li>{@link com.svenruppert.book.designpatterns.part02.gof.creational.singleton.v11serializable}
 *       — serialisable singleton with {@code readResolve}</li>
 *   <li>{@link com.svenruppert.book.designpatterns.part02.gof.creational.singleton.v12compositionroot}
 *       — composition root: a de facto singleton without a global access point</li>
 * </ol>
 *
 * <p>{@link com.svenruppert.book.designpatterns.part02.gof.creational.singleton.RuleEngine}
 * lives in this parent package because it is reused as a stub service by the
 * {@code LazyConstant} variant (v05) and by the composition-root variant (v12).
 */
package com.svenruppert.book.designpatterns.part02.gof.creational.singleton;
