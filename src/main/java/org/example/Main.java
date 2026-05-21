package org.example;

import java.util.Random;
import java.util.Scanner;


public class Main {

    private static Square generateSquare(Random rnd) {
        Square sq = null;
        do {
            double x    = Math.round(rnd.nextDouble() * 20 * 10.0) / 10.0;
            double y    = Math.round(rnd.nextDouble() * 20 * 10.0) / 10.0;
            double side = Math.round((1 + rnd.nextDouble() * 10) * 10.0) / 10.0;
            sq = new Square(x, y, side);
        } while (!sq.isValid());
        return sq;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random  rnd     = new Random(42);

        System.out.println("РІВЕНЬ 1: Відкрита адресація ");

        System.out.print("Введіть розмір хеш-таблиці (рекомендовано 11 або 13): ");
        int size1 = scanner.nextInt();
        HashTableOpen ht1 = new HashTableOpen(size1);


        System.out.println("\n-- Вставка елементів (без колізій) --");

        int inserted1 = 0;
        int attempts  = 0;
        while (inserted1 < size1 / 2 + 1 && attempts < 200) {
            Square sq = generateSquare(rnd);
            boolean ok = ht1.insert(sq);
            if (ok) inserted1++;
            attempts++;
        }

        ht1.display();


        System.out.println("РІВЕНЬ 2: Роздільне зв'язування ");

        System.out.print("Введіть розмір хеш-таблиці (рекомендовано 7): ");
        int size2 = scanner.nextInt();
        HashTableChaining ht2 = new HashTableChaining(size2);


        System.out.println("\n-- Вставка " + (size2 + 3) + " елементів (колізії очікуються) --");
        for (int i = 0; i < size2 + 3; i++) {
            Square sq = generateSquare(rnd);
            ht2.insert(sq);
        }

        ht2.display();


        System.out.println("РІВЕНЬ 3: Видалення за критерієм");

        System.out.print("Введіть порогове значення площі " +
                "(елементи з площею МЕНШЕ цього значення видаляться): ");
        double minArea = scanner.nextDouble();


        ht2.deleteByArea(minArea);

        System.out.println("\n-- Вміст таблиці після видалення --");
        ht2.display();

        scanner.close();
    }
}
