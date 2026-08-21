package com.svenruppert.book.designpatterns.part02.gof.creational.builder.v01gofdirector;

import java.util.ArrayList;
import java.util.List;

public final class TextReportBuilder implements ReportBuilder {

    private String title;
    private final List<Report.Section> sections = new ArrayList<>();

    @Override
    public void title(String title) {
        this.title = title;
    }

    @Override
    public void section(String heading, String body) {
        sections.add(new Report.Section(heading, body));
    }

    @Override
    public Report build() {
        return new Report(title, sections);
    }
}
