package org.example;

import java.util.LinkedList;

public class HashTableChaining {

    private LinkedList<Square>[] table;
    private int size;

    @SuppressWarnings("unchecked")
    public HashTableChaining(int size) {
        this.size = size;
        this.table = new LinkedList[size];
        for (int i = 0; i < size; i++) {
            table[i] = new LinkedList<>();
        }
    }

    private int hash(Square sq) {
        int key = (int) Math.round(sq.getPerimeter());
        return key % size;
    }

    public boolean insert(Square sq) {
        int pos = hash(sq);
        boolean collision = !table[pos].isEmpty();
        table[pos].add(sq);
        if (collision) {
            System.out.printf(
                    "  [~] Колізія на позиції %d — елемент додано до ланцюжка " +
                            "(ключ периметр=%.2f)%n", pos, sq.getPerimeter());
        } else {
            System.out.printf(
                    "  [+] Вставлено на позицію %d (ключ периметр=%.2f)%n",
                    pos, sq.getPerimeter());
        }
        return true;
    }

    public void deleteByArea(double minArea) {
        System.out.printf("%n=== Видалення елементів з площею < %.2f ===%n", minArea);
        int removed = 0;
        for (int i = 0; i < size; i++) {
            final int pos = i;
            table[i].removeIf(sq -> {
                if (sq.getArea() < minArea) {
                    System.out.printf(
                            "  [-] Видалено з позиції %d: %s (площа=%.2f)%n",
                            pos, sq, sq.getArea());
                    return true;
                }
                return false;
            });
        }
        System.out.println("  Видалення завершено.");
    }

    public void display() {
        System.out.println(
                "\n=== Хеш-таблиця (роздільне зв'язування) ===");
        System.out.printf("%-6s %-10s %s%n", "Поз.", "Ключ", "Елементи");
        System.out.println("-".repeat(75));
        for (int i = 0; i < size; i++) {
            if (table[i].isEmpty()) {
                System.out.printf("%-6d %-10s %s%n", i, "---", "[порожньо]");
            } else {
                boolean first = true;
                for (Square sq : table[i]) {
                    if (first) {
                        System.out.printf("%-6d %-10.2f %s%n",
                                i, sq.getPerimeter(), sq);
                        first = false;
                    } else {
                        System.out.printf("%-6s %-10.2f %s%n",
                                "  |->", sq.getPerimeter(), sq);
                    }
                }
            }
        }
        System.out.println("-".repeat(75));
    }
}