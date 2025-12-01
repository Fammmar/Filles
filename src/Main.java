// Импорт необходимых классов для работы с вводом-выводом, сетью и файловой системой
import java.io.*;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

// Объявление публичного класса Main
public class Main {
    // Главный метод программы, точка входа
    public static void main(String[] args) {
        // Пример использования

        // URL файла для загрузки. Строка конкатенируется с ".mp3" для получения полного URL
        String fileURL = "https://rus.hitmotop.com/song/79363359" + ".mp3";

        // Путь к директории для сохранения файла
        String saveDir = "C:\\Users\\Anutic\\Desktop";

        // Блок try-catch для обработки возможных исключений
        try {
            // Создаем директорию для загрузок, если она не существует
            createDirectoryIfNotExists(saveDir);

            // Загружаем файл с использованием NIO API
            downloadFileNIO(fileURL, saveDir);

            // Или используем IO метод (закомментирован)
            // downloadFileIO(fileURL, saveDir);

        } catch (IOException e) { // Обработка исключений ввода-вывода
            // Вывод сообщения об ошибке в стандартный поток ошибок
            System.err.println("Ошибка при загрузке файла: " + e.getMessage());
            // Печать стека вызовов для отладки
            e.printStackTrace();
        }
    }

    public static void downloadFileNIO(String fileURL, String saveDir) throws IOException {
        // Создаем объект URL из строки
        URL url = new URL(fileURL);

        // Извлекаем имя файла из URL
        String fileName = getFileNameFromURL(url);

        // Создаем строку result, удаляя последние 4 символа из fileName (скорее всего, ".mp3")
        // Эта строка создается, но не используется в дальнейшем
        String result = fileName.substring(0, fileName.length() - 4);

        // Создаем полный путь для сохранения файла
        // File.separator - системно-зависимый разделитель путей (в Windows это "\")
        String filePath = saveDir + File.separator + fileName;

        // Вывод информационного сообщения о начале загрузки
        System.out.println("Загрузка файла: " + fileName);

        // Вывод пути, куда будет сохранен файл
        System.out.println("Сохраняем в: " + filePath);

        // Загружаем файл с использованием Files.copy
        // try-with-resources автоматически закроет InputStream после выполнения блока
        try (InputStream in = url.openStream()) {
            // Копируем данные из InputStream в файл по указанному пути
            // StandardCopyOption.REPLACE_EXISTING - заменяет файл, если он уже существует
            Files.copy(in, Paths.get(filePath), StandardCopyOption.REPLACE_EXISTING);
        } // InputStream автоматически закрывается здесь

        // Сообщение об успешной загрузке
        System.out.println("Файл успешно загружен");

        // Закомментированный код для запуска внешнего процесса
        // ProcessBuilder p = new ProcessBuilder();
        // // p.command("","C:\\Users\\Ivaner\\IdeaProjects\\PracticWork 8\\music.mp3 "+fileName);
        // // p.command("C:\\Users\\Ivaner\\IdeaProjects\\PracticWork 8\\music.mp3 "+fileName);
        // Process file = p.start();
    }

    public static void downloadFileIO(String fileURL, String photo, String saveDir) throws IOException {
        // Создаем объект URL из строки
        URL url = new URL(fileURL);

        // Извлекаем имя файла из URL
        String fileName = getFileNameFromURL(url);

        // Создаем полный путь для сохранения файла
        String filePath = saveDir + File.separator + fileName;

        // Вывод сообщения о начале загрузки с указанием метода
        System.out.println("Загрузка файла (IO метод): " + fileName);

        // Открываем соединение с URL и создаем поток для записи в файл
        // try-with-resources автоматически закроет оба потока
        try (InputStream in = url.openStream();
             FileOutputStream out = new FileOutputStream(filePath)) {

            // Буфер для чтения данных размером 4KB (4096 байт)
            byte[] buffer = new byte[4096];

            // Переменная для хранения количества прочитанных байт
            int bytesRead;

            // Читаем данные порциями и записываем в файл
            // in.read(buffer) читает до 4096 байт в буфер и возвращает количество прочитанных байт
            // -1 означает конец потока
            while ((bytesRead = in.read(buffer)) != -1) {
                // Записываем прочитанные данные в файл
                out.write(buffer, 0, bytesRead);
            }
        } // Оба потока автоматически закрываются здесь

        // Сообщение об успешной загрузке
        System.out.println("Файл успешно загружен!");
    }

    private static String getFileNameFromURL(URL url) {
        // Получаем путь из URL (часть после домена)
        String path = url.getPath();

        // Возвращаем подстроку после последнего символа '/'
        // Это извлекает имя файла из пути
        return path.substring(path.lastIndexOf('/') + 1);
    }


    private static void createDirectoryIfNotExists(String dirPath) {
        // Создаем объект File для указанного пути
        File directory = new File(dirPath);

        // Проверяем, существует ли директория
        if (!directory.exists()) {
            // Создаем директорию и все необходимые родительские директории
            directory.mkdirs();

            // Выводим сообщение о создании директории
            System.out.println("Создана директория: " + dirPath);
        }
    }
}



/*
Здессь используются :
/*
 * Метод для загрузки файла с использованием Java NIO (рекомендуемый способ)
 * @param fileURL URL файла для загрузки
 * @param saveDir директория для сохранения файла
 * @throws IOException если произошла ошибка ввода-вывода

     * Метод для загрузки файла с использованием Java IO (классический способ)
     * @param fileURL URL файла для загрузки
     * @param photo   неиспользуемый параметр (возможно, опечатка или остаток от старого кода)
     * @param saveDir директория для сохранения файла
     * @throws IOException если произошла ошибка ввода-вывода

 * Извлечение имени файла из URL
 * @param url объект URL
 * @return имя файла

 * Создание директории, если она не существует
 * @param dirPath путь к директории

 */