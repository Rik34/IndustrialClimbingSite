package ru.climbing;

import java.nio.file.Paths;

public class Main {

    public static void main(String[] args) {

        System.out.println("================================");
        System.out.println(" INDUSTRIAL CLIMBING SITE");
        System.out.println("================================");

        try {
            SiteGenerator generator = new SiteGenerator();

            generator.generate(
                    Paths.get(System.getProperty("user.dir"))
            );

            System.out.println();
            System.out.println("Сайт успешно создан!");
            System.out.println("Папка: target/site");

        } catch (Exception e) {
            System.err.println("Ошибка создания сайта:");
            e.printStackTrace();
        }
    }
}