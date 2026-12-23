
package ru.climbing;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.stream.Stream;

public class SiteGenerator {

    public void generate(Path projectRoot) throws IOException {

        Path resources = projectRoot.resolve(
                "src/main/resources"
        );

        // Готовый сайт для публикации
        Path output = projectRoot.resolve("public");

        Path templates = resources.resolve("templates");
        Path staticFiles = resources.resolve("static");

        // Проверяем исходные папки
        if (!Files.isDirectory(templates)) {
            throw new IOException("Не найдена папка templates");
        }

        if (!Files.isDirectory(staticFiles)) {
            throw new IOException("Не найдена папка static");
        }

        Path index = templates.resolve("index.html");

        if (!Files.isRegularFile(index)) {
            throw new IOException("Не найден index.html");
        }

        // Создаём папку готового сайта
        Files.createDirectories(output);

        // Копируем главную страницу
        Files.copy(
                index,
                output.resolve("index.html"),
                StandardCopyOption.REPLACE_EXISTING
        );

        // Копируем CSS, JS и изображения
        copyDirectory(
                staticFiles,
                output.resolve("static")
        );

        System.out.println("HTML скопирован");
        System.out.println("CSS, JS и изображения скопированы");

        System.out.println();
        System.out.println("Сайт успешно создан!");
        System.out.println("Папка публикации: public");
    }

    private void copyDirectory(
            Path source,
            Path destination
    ) throws IOException {

        Files.createDirectories(destination);

        try (Stream<Path> paths = Files.walk(source)) {

            for (Path file : (Iterable<Path>) paths::iterator) {

                Path relative = source.relativize(file);
                Path target = destination.resolve(relative);

                if (Files.isDirectory(file)) {

                    Files.createDirectories(target);

                } else {

                    Files.copy(
                            file,
                            target,
                            StandardCopyOption.REPLACE_EXISTING
                    );
                }
            }
        }
    }
}
