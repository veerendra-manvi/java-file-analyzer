package com.analyzer;

import java.io.File;
import java.util.HashMap;
import java.util.Map;

public class FileScanner {

    public static Map<String, Integer> analyze(File folder) {
        Map<String, Integer> result = new HashMap<>();

        result.put("files", 0);
        result.put("folders", 0);
        result.put("java", 0);
        result.put("txt", 0);
        result.put("log", 0);
        result.put("others", 0);

        File[] items = folder.listFiles();

        if (items == null) {
            return result;
        }

        for (File item : items) {
            if (item.isDirectory()) {
                result.put("folders", result.get("folders") + 1);
            } else if (item.isFile()) {
                result.put("files", result.get("files") + 1);

                String extension = Utils.getFileExtension(item);

                switch (extension) {
                    case "java":
                    case "txt":
                    case "log":
                        result.put(extension, result.get(extension) + 1);
                        break;
                    default:
                        result.put("others", result.get("others") + 1);
                }
            }
        }

        return result;
    }
}
