package com.svenruppert.book.designpatterns.part02.gof.creational.builder.v01gofdirector;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

@DisplayName("ReportDirector (classic GoF builder)")
class ReportDirectorTest {

    @Test
    @DisplayName("assembleSummary builds a status report with Summary and Findings in order")
    void assembleSummaryBuildsExpectedReport() {
        Report report = new ReportDirector().assembleSummary(new TextReportBuilder());

        assertEquals("Status report", report.title());
        assertEquals(2, report.sections().size());
        assertEquals("Summary", report.sections().get(0).heading());
        assertEquals("Findings", report.sections().get(1).heading());
    }
}
