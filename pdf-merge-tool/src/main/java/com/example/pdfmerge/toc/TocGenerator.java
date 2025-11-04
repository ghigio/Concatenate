package com.example.pdfmerge.toc;

import java.util.List;

public class TocGenerator {

    private List<String> sections;

    public TocGenerator(List<String> sections) {
        this.sections = sections;
    }

    public String generateToc() {
        StringBuilder tocBuilder = new StringBuilder();
        tocBuilder.append("# Table of Contents\n\n");

        for (int i = 0; i < sections.size(); i++) {
            tocBuilder.append(String.format("%d. [%s](#%s)\n", i + 1, sections.get(i), sections.get(i).toLowerCase().replace(" ", "-")));
        }

        return tocBuilder.toString();
    }

    public void insertTocIntoPdf(String pdfPath, String tocContent) {
        // Logic to insert the generated TOC into the specified PDF
    }
}