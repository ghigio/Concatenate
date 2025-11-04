package com.example.pdfmerge;

import com.example.pdfmerge.cli.CliMain;
import com.example.pdfmerge.api.PdfMergeController;

public class App {
    public static void main(String[] args) {
        // Initialize the application
        if (args.length > 0 && args[0].equals("--api")) {
            // Start the API
            PdfMergeController controller = new PdfMergeController();
            controller.start();
        } else {
            // Start the command-line interface
            CliMain cli = new CliMain();
            cli.run(args);
        }
    }
}