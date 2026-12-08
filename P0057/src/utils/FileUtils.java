package utils;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.List;

/**
 * Doc va ghi file text (UTF-8). Khong biet noi dung moi dong la gi.
 */
public final class FileUtils {

    // Ngan tao doi tuong vi lop chi chua ham static
    private FileUtils() {
    }

    // Doc tat ca dong cua file, file chua ton tai thi tra ve danh sach rong
    public static List<String> readLines(String fileName) throws IOException {
        File file = new File(fileName);

        // Chua co file -> chua co du lieu
        if (!file.exists()) {
            return new ArrayList<>();
        }

        return Files.readAllLines(file.toPath(), StandardCharsets.UTF_8);
    }

    // Ghi them mot dong vao cuoi file, chua co file thi tao moi
    public static void appendLine(String fileName, String line) throws IOException {
        File file = new File(fileName);
        List<String> lineList = new ArrayList<>();

        // Kiem tra file ton tai truoc khi ghi them
        if (!file.exists()) {
            file.createNewFile();
        }

        lineList.add(line);
        Files.write(file.toPath(), lineList, StandardCharsets.UTF_8, StandardOpenOption.APPEND);
    }
}
