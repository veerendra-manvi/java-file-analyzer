package com.analyzer;

import java.io.File;

public class Utils {

    // Prevent instantiation
    private Utils() {}

    // Check if input string is null or empty after trimming
    public static boolean isEmpty(String input) {
        return input == null || input.trim().isEmpty();
    }

    // Get file extension safely (without dot), returns "others" if none
    public static String getFileExtension(File file) {
        String name = file.getName().toLowerCase();
        int lastDot = name.lastIndexOf('.');

        if (lastDot == -1 || lastDot == name.length() - 1) {
            return "others";
        }
        return name.substring(lastDot + 1);
    }

    // Convert bytes to readable format (future use)
    public static String readableFileSize(long bytes) {
        if (bytes < 1024) return bytes + " B";

        int unit = 1024;
        int exp = (int) (Math.log(bytes) / Math.log(unit));
        String pre = "KMGTPE".charAt(exp - 1) + "";

        return String.format("%.1f %sB", bytes / Math.pow(unit, exp), pre);
    }
}
