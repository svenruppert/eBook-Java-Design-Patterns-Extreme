package com.svenruppert.book.designpatterns.part02.gof.creational.singleton.v10guarded;

import java.lang.reflect.InvocationTargetException;

public final class GuardedSingletonDemo {

    private GuardedSingletonDemo() {
    }

    public static void main(String[] args) throws NoSuchMethodException {
        GuardedSingleton first = GuardedSingleton.getInstance();
        GuardedSingleton second = GuardedSingleton.getInstance();

        System.out.println("First reference:  " + System.identityHashCode(first));
        System.out.println("Second reference: " + System.identityHashCode(second));
        System.out.println("Same identity:    " + (first == second));

        // A reflective second construction is blocked by the guard.
        var ctor = GuardedSingleton.class.getDeclaredConstructor();
        ctor.setAccessible(true);
        try {
            ctor.newInstance();
            System.out.println("Reflection attack: SUCCEEDED (this should never happen)");
        } catch (InvocationTargetException expected) {
            System.out.println("Reflection attack: blocked by guard — "
                    + expected.getCause().getMessage());
        } catch (IllegalAccessException | InstantiationException unexpected) {
            System.out.println("Reflection attack: unexpected outcome — "
                    + unexpected.getClass().getSimpleName());
        }
    }
}
