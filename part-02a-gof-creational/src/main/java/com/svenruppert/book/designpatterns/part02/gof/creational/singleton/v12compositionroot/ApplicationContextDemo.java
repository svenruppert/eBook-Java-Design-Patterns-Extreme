package com.svenruppert.book.designpatterns.part02.gof.creational.singleton.v12compositionroot;

public final class ApplicationContextDemo {

    private ApplicationContextDemo() {
    }

    public static void main(String[] args) {
        // Two independent contexts — no static state, no global access point.
        // Each context wires its own RuleEngine and AuditLog.
        var contextA = new ApplicationContext();
        var contextB = new ApplicationContext();

        System.out.println("Within context A — rule engine is stable: "
                + (contextA.ruleEngine() == contextA.ruleEngine()));
        System.out.println("Within context A — audit log routes to the same engine: "
                + (contextA.ruleEngine() == contextA.auditLog().ruleEngine()));
        System.out.println("Across A and B — rule engines are distinct: "
                + (contextA.ruleEngine() != contextB.ruleEngine()));
    }
}
