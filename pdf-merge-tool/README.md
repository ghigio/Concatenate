# PDF Merge Tool

## Overview
The PDF Merge Tool is a Java-based command-line application designed to concatenate multiple PDF documents into a single PDF file. This tool provides features such as removing original page numbers, applying unified page numbering, and inserting a predefined table of contents with links to corresponding sections.

## Features
- **PDF Merging**: Combine multiple PDF files into one.
- **Page Cleanup**: Automatically remove original page numbers from source PDFs.
- **Unified Page Numbering**: Apply consistent page numbering to the final output.
- **Table of Contents**: Generate and insert a predefined table of contents with links to sections.

## Project Structure
```
pdf-merge-tool
├── src
│   ├── main
│   │   ├── java
│   │   │   └── com
│   │   │       └── example
│   │   │           └── pdfmerge
│   │   │               ├── App.java
│   │   │               ├── cli
│   │   │               │   └── CliMain.java
│   │   │               ├── api
│   │   │               │   └── PdfMergeController.java
│   │   │               ├── merge
│   │   │               │   └── PdfMerger.java
│   │   │               ├── cleanup
│   │   │               │   └── PageCleanup.java
│   │   │               ├── renumber
│   │   │               │   └── PageRenumberer.java
│   │   │               ├── toc
│   │   │               │   └── TocGenerator.java
│   │   │               └── util
│   │   │                   └── PdfUtils.java
│   │   └── resources
│   │       ├── toc-template.md
│   │       └── application.properties
│   └── test
│       └── java
│           └── com
│               └── example
│                   └── pdfmerge
│                       └── PdfMergeTest.java
├── pom.xml
├── README.md
└── LICENSE
```

## Getting Started

### Prerequisites
- Java Development Kit (JDK) 11 or higher
- Apache Maven

### Installation
1. Clone the repository:
   ```
   git clone <repository-url>
   cd pdf-merge-tool
   ```

2. Build the project using Maven:
   ```
   mvn clean install
   ```

### Usage
To use the PDF Merge Tool, you can run the application from the command line or use the API endpoints provided.

#### Command-Line Interface
Run the CLI with the following command:
```
java -jar target/pdf-merge-tool.jar [options]
```
Options include specifying input PDF files, output file name, and other configurations.

#### API
The application exposes a RESTful API for PDF merging. You can send requests to the endpoints defined in `PdfMergeController.java`.

## Contributing
Contributions are welcome! Please open an issue or submit a pull request for any enhancements or bug fixes.

## License
This project is licensed under the MIT License. See the LICENSE file for more details.