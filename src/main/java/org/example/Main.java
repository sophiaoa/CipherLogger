package org.example;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import java.io.IOException;
import java.util.Scanner;

public class Main {
    // Створюємо логер для цього класу
    private static final Logger logger = LogManager.getLogger(Main.class);

    static void main(String[] args) {
        // Логуємо початок роботи (рівень INFO - побачимо і в консолі, і в файлі)
        logger.info("Програма шифрування запустилася.");

        Scanner scanner = new Scanner(System.in);
        FileService fileService = new FileService();

        try {
            System.out.println("=== ШИФРАТОР ТЕКСТУ ===");

            System.out.println("Введіть текст, який треба зашифрувати:");
            String text = scanner.nextLine();
            // Технічний лог: що ввів користувач (рівень DEBUG - тільки у файл)
            logger.debug("Користувач ввів текст довжиною {} символів", text.length());

            System.out.print("Введіть один секретний символ-ключ: ");
            String keyStr = scanner.nextLine();

            int key = 0;
            if (!keyStr.isEmpty()) {
                key = keyStr.charAt(0);
                logger.debug("Обрано ключ: '{}' (код: {})", keyStr, key);
            } else {
                logger.warn("Користувач не ввів ключ! Використовується ключ 0.");
            }

            System.out.print("Введіть назву файлу (наприклад, secret.txt): ");
            String fileName = scanner.nextLine();

            logger.info("Починаємо процес шифрування у файл: {}", fileName);

            // Викликаємо сервіс
            fileService.saveEncrypted(fileName, text, key);

            System.out.println("Успішно! Дані збережено.");
            logger.info("Операція запису завершена успішно.");

            System.out.println("\n... Тепер читаємо назад ...");
            String decryptedText = fileService.readDecrypted(fileName, key);

            System.out.println("Розшифрований текст: >> " + decryptedText);
            logger.info("Операція читання завершена успішно.");

        } catch (IOException e) {
            // Логуємо помилку (рівень ERROR - червоним у консолі та у файл)
            logger.error("Помилка файлової системи: ", e);
            System.out.println("Помилка роботи з файлом (деталі в логах).");
        } catch (Exception e) {
            logger.error("Критична помилка: ", e);
            System.out.println("Щось пішло не так.");
        } finally {
            scanner.close();
            logger.info("Програма завершила роботу.");
        }
    }
}
