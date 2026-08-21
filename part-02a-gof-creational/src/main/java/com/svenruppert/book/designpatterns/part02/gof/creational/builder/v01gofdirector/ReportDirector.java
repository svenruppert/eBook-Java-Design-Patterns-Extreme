package com.svenruppert.book.designpatterns.part02.gof.creational.builder.v01gofdirector;

public final class ReportDirector {

    public Report assembleSummary(ReportBuilder builder) {
        builder.title("Status report");
        builder.section("Summary", "...");
        builder.section("Findings", "...");
        return builder.build();
    }
}
