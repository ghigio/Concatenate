package com.example.pdfmerge.util;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;

public class PdfUtils {

    public static PDDocument loadPdf(String filePath) throws IOException {
        return PDDocument.load(new File(filePath));
    }

    public static void savePdf(PDDocument document, String outputPath) throws IOException {
        document.save(outputPath);
        document.close();
    }

    public static void removePageNumbers(PDDocument document) {
        for (PDPage page : document.getPages()) {
            // Logic to remove page numbers from the page content
            // This is a placeholder for actual implementation
        }
    }

    public static List<String> readLinesFromFile(String filePath) throws IOException {
        return Files.readAllLines(Paths.get(filePath));
    }

    public static void writeLinesToFile(String filePath, List<String> lines) throws IOException {
        Files.write(Paths.get(filePath), lines);
    }
}