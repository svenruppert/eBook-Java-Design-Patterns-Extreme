package com.svenruppert.book.designpatterns.part02.gof.creational.builder.v01gofdirector;

import java.util.List;

public record Report(String title, List<Section> sections) {

    public Report {
        sections = List.copyOf(sections);
    }

    public record Section(String heading, String body) {
    }
}
