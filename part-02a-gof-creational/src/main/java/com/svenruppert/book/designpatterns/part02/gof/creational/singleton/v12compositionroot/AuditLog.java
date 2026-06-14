package com.svenruppert.book.designpatterns.part02.gof.creational.singleton.v12compositionroot;

import com.svenruppert.book.designpatterns.part02.gof.creational.singleton.RuleEngine;

public final class AuditLog {

    private final RuleEngine ruleEngine;

    public AuditLog(RuleEngine ruleEngine) {
        this.ruleEngine = ruleEngine;
    }

    public RuleEngine ruleEngine() {
        return ruleEngine;
    }
}
