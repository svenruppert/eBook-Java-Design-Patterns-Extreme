package com.svenruppert.book.designpatterns.part02.gof.creational.singleton.v12compositionroot;

import com.svenruppert.book.designpatterns.part02.gof.creational.singleton.RuleEngine;

// Composition root: a de facto singleton without a global access point.
public final class ApplicationContext {

    private final RuleEngine ruleEngine = new RuleEngine();
    private final AuditLog auditLog = new AuditLog(ruleEngine);

    public RuleEngine ruleEngine() {
        return ruleEngine;
    }

    public AuditLog auditLog() {
        return auditLog;
    }
}
