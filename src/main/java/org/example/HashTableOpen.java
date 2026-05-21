package org.example;

public class HashTableOpen {

    private Square[] table;
    private int size;

    public HashTableOpen(int size) {
        this.size = size;
        this.table = new Square[size];
    }

    private int hash(Square sq) {
        int key = (int) Math.round(sq.getPerimeter());
        return key % size;
    }

    public boolean insert(Square sq) {
        int pos = hash(sq);
        if (table[pos] != null) {
            System.out.printf(
                    "  [!] Колізія: позиція %d вже зайнята. Вставка відхилена.%n", pos);
            return false;
        }
        table[pos] = sq;
        System.out.printf(
                "  [+] Вставлено на позицію %d (ключ периметр=%.2f)%n",
                pos, sq.getPerimeter());
        return true;
    }

    public void display() {
        System.out.println("\n=== Хеш-таблиця (відкрита адресація, без колізій) ===");
        System.out.printf("%-6s %-10s %s%n", "Поз.", "Ключ", "Елемент");
        System.out.println("-".repeat(75));
        for (int i = 0; i < size; i++) {
            if (table[i] == null) {
                System.out.printf("%-6d %-10s %s%n", i, "---", "[порожньо]");
            } else {
                System.out.printf("%-6d %-10.2f %s%n",
                        i, table[i].getPerimeter(), table[i]);
            }
        }
        System.out.println("-".repeat(75));
    }
}
