package com.svenruppert.book.designpatterns.part02.gof.creational.builder.v01gofdirector;

public interface ReportBuilder {
    void title(String title);
    void section(String heading, String body);
    Report build();
}
