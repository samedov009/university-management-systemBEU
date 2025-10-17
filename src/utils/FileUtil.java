package utils;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class FileUtil {

    public static List<String> readLines(String filePath) throws IOException {
        return Files.readAllLines(Path.of(filePath));
    }

    public static void writeLines(String filePath, List<String> lines) throws IOException {
        Files.write(Path.of(filePath), lines);
    }

    public static void appendLine(String filePath, String line) throws IOException {
        Files.writeString(Path.of(filePath), line + System.lineSeparator(),
                java.nio.file.StandardOpenOption.APPEND, java.nio.file.StandardOpenOption.CREATE);
    }
}

