package com.analyzer;

import java.io.File;
import java.util.Map;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter folder path: ");
String path = scanner.nextLine();

if (Utils.isEmpty(path)) {
    System.out.println("Folder path cannot be empty.");
    scanner.close();
    return;
}

        File folder = new File(path);

        if (!folder.exists()) {
            System.out.println("Path does not exist.");
            scanner.close();
            return;
        }

        if (!folder.isDirectory()) {
            System.out.println("Path is not a directory.");
            scanner.close();
            return;
        }

        Map<String, Integer> result = FileScanner.analyze(folder);

        System.out.println("Total files   : " + result.get("files"));
        System.out.println("Total folders : " + result.get("folders"));
        System.out.println("Java files    : " + result.get("java"));
        System.out.println("Text files    : " + result.get("txt"));
        System.out.println("Log files     : " + result.get("log"));
        System.out.println("Other files   : " + result.get("others"));

        ReportGenerator.generate(result, path);


        scanner.close();
    }
}
