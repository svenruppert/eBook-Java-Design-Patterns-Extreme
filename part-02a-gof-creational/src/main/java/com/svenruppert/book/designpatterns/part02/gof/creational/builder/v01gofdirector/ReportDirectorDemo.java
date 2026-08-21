package com.svenruppert.book.designpatterns.part02.gof.creational.builder.v01gofdirector;

public final class ReportDirectorDemo {

    private ReportDirectorDemo() {
    }

    public static void main(String[] args) {
        // The Director knows the assembly recipe; the Builder knows the concrete encoding.
        // Swapping the Builder swaps the output format without touching the recipe.
        Report report = new ReportDirector().assembleSummary(new TextReportBuilder());

        System.out.println("Title:    " + report.title());
        System.out.println("Sections: " + report.sections().size());
        for (Report.Section section : report.sections()) {
            System.out.println("  - " + section.heading() + ": " + section.body());
        }
    }
}
