package com.example.pdfmerge.api;

import com.example.pdfmerge.merge.PdfMerger;
import com.example.pdfmerge.cleanup.PageCleanup;
import com.example.pdfmerge.toc.TocGenerator;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pdf")
public class PdfMergeController {

    private final PdfMerger pdfMerger;
    private final PageCleanup pageCleanup;
    private final TocGenerator tocGenerator;

    public PdfMergeController(PdfMerger pdfMerger, PageCleanup pageCleanup, TocGenerator tocGenerator) {
        this.pdfMerger = pdfMerger;
        this.pageCleanup = pageCleanup;
        this.tocGenerator = tocGenerator;
    }

    @PostMapping("/merge")
    public String mergePdfs(@RequestBody List<String> pdfPaths) {
        // Cleanup page numbers from each PDF
        List<String> cleanedPdfPaths = pageCleanup.cleanupPageNumbers(pdfPaths);
        
        // Merge cleaned PDFs
        String mergedPdfPath = pdfMerger.mergePdfs(cleanedPdfPaths);
        
        // Generate table of contents
        tocGenerator.generateToc(mergedPdfPath);
        
        return mergedPdfPath;
    }
}