package ru.climbing;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.stream.Stream;

public class SiteGenerator {

    public void generate(Path projectRoot) throws IOException {

        Path resources = projectRoot.resolve(
                "src/main/resources"
        );

        Path output = projectRoot.resolve(
                "target/site"
        );

        Path templates = resources.resolve("templates");
        Path staticFiles = resources.resolve("static");

        // Проверяем исходные папки
        if (!Files.exists(templates)) {
            throw new IOException("Не найдена папка templates");
        }

        if (!Files.exists(staticFiles)) {
            throw new IOException("Не найдена папка static");
        }

        // Создаём папку готового сайта
        Files.createDirectories(output);

        // Копируем главную HTML-страницу
        Path index = templates.resolve("index.html");

        if (!Files.exists(index)) {
            throw new IOException("Не найден index.html");
        }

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
    }

    private void copyDirectory(
            Path source,
            Path destination
    ) throws IOException {

        Files.createDirectories(destination);

        try (Stream<Path> paths = Files.walk(source)) {

            paths.forEach(file -> {

                try {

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

                } catch (IOException e) {

                    throw new RuntimeException(e);
                }
            });
        }
    }
}