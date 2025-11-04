package com.example.pdfmerge.merge;

import com.example.pdfmerge.cleanup.PageCleanup;
import com.example.pdfmerge.renumber.PageRenumberer;
import com.example.pdfmerge.toc.TocGenerator;
import com.example.pdfmerge.util.PdfUtils;
import org.apache.pdfbox.multipdf.PDFMergerUtility;
import org.apache.pdfbox.pdmodel.PDDocument;

import java.io.File;
import java.io.IOException;
import java.util.List;

public class PdfMerger {

    private final PageCleanup pageCleanup;
    private final PageRenumberer pageRenumberer;
    private final TocGenerator tocGenerator;

    public PdfMerger() {
        this.pageCleanup = new PageCleanup();
        this.pageRenumberer = new PageRenumberer();
        this.tocGenerator = new TocGenerator();
    }

    public void mergePdfs(List<File> pdfFiles, File outputFile) throws IOException {
        PDFMergerUtility merger = new PDFMergerUtility();

        for (File pdfFile : pdfFiles) {
            PDDocument document = PDDocument.load(pdfFile);
            pageCleanup.removePageNumbers(document);
            merger.addSource(pdfFile);
        }

        merger.setDestinationFileName(outputFile.getAbsolutePath());
        merger.mergeDocuments(null);

        PDDocument finalDocument = PDDocument.load(outputFile);
        pageRenumberer.applyUnifiedPageNumbers(finalDocument);
        tocGenerator.insertTableOfContents(finalDocument);
        finalDocument.save(outputFile);
        finalDocument.close();
    }
}