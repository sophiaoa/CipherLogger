package org.example;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import java.io.*;

public class FileService {
    // Свій логер для цього класу
    private static final Logger logger = LogManager.getLogger(FileService.class);

    public void saveEncrypted(String fileName, String content, int key) throws IOException {
        // DEBUG - це побачимо тільки у файлі
        logger.debug("FileService: відкриваю потік запису для '{}' з ключем {}", fileName, key);

        try (FileOutputStream fos = new FileOutputStream(fileName);
             CipherOutputStream cos = new CipherOutputStream(fos, key)) {

            for (char c : content.toCharArray()) {
                cos.write(c);
            }
        }
        logger.debug("FileService: запис байтів завершено.");
    }

    public String readDecrypted(String fileName, int key) throws IOException {
        logger.debug("FileService: відкриваю потік читання з '{}'", fileName);
        StringBuilder sb = new StringBuilder();

        try (FileInputStream fis = new FileInputStream(fileName);
             CipherInputStream cis = new CipherInputStream(fis, key)) {

            int i;
            while ((i = cis.read()) != -1) {
                sb.append((char) i);
            }
        }
        return sb.toString();
    }
}
