package com.analyzer;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.Map;

public class ReportGenerator {

    public static void generate(Map<String, Integer> data, String folderPath) {
        try (FileWriter writer = new FileWriter("report.txt")) {

            writer.write("Folder Analysis Report\n");
            writer.write("======================\n");
            writer.write("Scanned Path : " + folderPath + "\n");
            writer.write("Generated At : " + LocalDateTime.now() + "\n\n");

            writer.write("Total files   : " + data.get("files") + "\n");
            writer.write("Total folders : " + data.get("folders") + "\n");
            writer.write("Java files    : " + data.get("java") + "\n");
            writer.write("Text files    : " + data.get("txt") + "\n");
            writer.write("Log files     : " + data.get("log") + "\n");
            writer.write("Other files   : " + data.get("others") + "\n");

            System.out.println("Report generated successfully: report.txt");

        } catch (IOException e) {
            System.out.println("Error writing report file.");
        }
    }
}
