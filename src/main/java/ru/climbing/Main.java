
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

        } catch (Exception e) {

            System.err.println("Ошибка создания сайта:");
            e.printStackTrace();

            System.exit(1);
        }
    }
}
