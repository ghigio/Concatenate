package com.example.pdfmerge.cli;

import com.example.pdfmerge.merge.PdfMerger;
import org.apache.commons.cli.*;

import java.io.File;
import java.util.List;

public class CliMain {
    public static void main(String[] args) {
        Options options = new Options();

        options.addOption("i", "input", true, "Input PDF files (comma-separated)");
        options.addOption("o", "output", true, "Output PDF file");
        options.addOption("t", "toc", true, "Table of contents file");

        CommandLineParser parser = new DefaultParser();
        CommandLine cmd;

        try {
            cmd = parser.parse(options, args);

            if (!cmd.hasOption("i") || !cmd.hasOption("o")) {
                throw new ParseException("Input and output files are required.");
            }

            String[] inputFiles = cmd.getOptionValue("i").split(",");
            String outputFile = cmd.getOptionValue("o");
            String tocFile = cmd.getOptionValue("t");

            PdfMerger pdfMerger = new PdfMerger();
            List<File> pdfFiles = pdfMerger.prepareInputFiles(inputFiles);
            pdfMerger.mergePdfs(pdfFiles, outputFile, tocFile);

            System.out.println("PDFs merged successfully into: " + outputFile);
        } catch (ParseException e) {
            System.err.println("Error parsing command line options: " + e.getMessage());
            HelpFormatter formatter = new HelpFormatter();
            formatter.printHelp("pdf-merge-tool", options);
        } catch (Exception e) {
            System.err.println("An error occurred: " + e.getMessage());
        }
    }
}