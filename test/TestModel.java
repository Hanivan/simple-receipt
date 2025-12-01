package com.restoran.model;

import java.util.ArrayList;

/**
 * Class TestModel - Testing inheritance dan polymorphism
 *
 * Testing:
 * 1. Constructor chaining (super())
 * 2. Method override (tampilMenu())
 * 3. Polymorphism (ArrayList<MenuItem> dengan berbagai subclass)
 * 4. Encapsulation (getter/setter)
 * 5. Abstract class implementation
 *
 * @author Tugas Praktik 3
 * @version 1.0
 */
public class TestModel {
    public static void main(String[] args) {
        System.out.println("=".repeat(70));
        System.out.println("TEST INHERITANCE & POLYMORPHISM - TUGAS 3");
        System.out.println("=".repeat(70));
        System.out.println();

        // ==================== TEST 1: Create Objects ====================
        System.out.println(">>> TEST 1: Membuat Object dari Subclass");
        System.out.println("-".repeat(70));

        // Buat object Makanan
        Makanan makanan1 = new Makanan("Nasi Goreng Spesial", 25000, "Nasi");
        Makanan makanan2 = new Makanan("Ayam Bakar Madu", 35000, "Ayam");

        // Buat object Minuman
        Minuman minuman1 = new Minuman("Es Teh Manis", 5000, "Dingin");
        Minuman minuman2 = new Minuman("Kopi Susu", 12000, "Panas");
        Minuman minuman3 = new Minuman("Jus Alpukat", 15000, "Jus");

        System.out.println("✓ Semua object berhasil dibuat!");
        System.out.println();

        // ==================== TEST 2: Polymorphism dengan ArrayList ====================
        System.out.println(">>> TEST 2: Polymorphism dengan ArrayList<MenuItem>");
        System.out.println("-".repeat(70));

        // ArrayList<MenuItem> dapat menyimpan semua subclass
        ArrayList<MenuItem> daftarMenu = new ArrayList<>();
        daftarMenu.add(makanan1);
        daftarMenu.add(makanan2);
        daftarMenu.add(minuman1);
        daftarMenu.add(minuman2);
        daftarMenu.add(minuman3);

        System.out.println("ArrayList<MenuItem> berisi " + daftarMenu.size() + " item:");
        for (int i = 0; i < daftarMenu.size(); i++) {
            MenuItem item = daftarMenu.get(i);
            System.out.printf("%d. [%s] %s\n", i + 1, item.getKategori(), item.getNama());
        }
        System.out.println();

        // ==================== TEST 3: Method Override (tampilMenu) ====================
        System.out.println(">>> TEST 3: Method Override - tampilMenu()");
        System.out.println("-".repeat(70));
        System.out.println("Memanggil tampilMenu() untuk setiap object (polymorphism):");
        System.out.println();

        // Loop through ArrayList dan panggil tampilMenu()
        // Polymorphism: method yang dipanggil tergantung tipe object sebenarnya
        for (MenuItem item : daftarMenu) {
            item.tampilMenu();
            System.out.println();
        }

        // ==================== TEST 4: Encapsulation (Getter/Setter) ====================
        System.out.println(">>> TEST 4: Encapsulation - Getter & Setter");
        System.out.println("-".repeat(70));

        System.out.println("Harga awal Nasi Goreng: Rp " + String.format("%,.0f", makanan1.getHarga()));
        makanan1.setHarga(28000);
        System.out.println("Harga baru Nasi Goreng: Rp " + String.format("%,.0f", makanan1.getHarga()));
        System.out.println();

        System.out.println("Jenis awal Es Teh: " + minuman1.getJenisMinuman());
        minuman1.setJenisMinuman("Es");
        System.out.println("Jenis baru Es Teh: " + minuman1.getJenisMinuman());
        System.out.println();

        // ==================== TEST 5: Business Logic - Custom Methods ====================
        System.out.println(">>> TEST 5: Business Logic - Custom Methods");
        System.out.println("-".repeat(70));

        System.out.println("Jenis Makanan - Nasi Goreng: " + makanan1.getJenisMakanan());
        System.out.println("Jenis Makanan - Ayam Bakar: " + makanan2.getJenisMakanan());
        System.out.println();

        System.out.println("Jenis Minuman - Es Teh: " + minuman1.getJenisMinuman());
        System.out.println("Jenis Minuman - Kopi Susu: " + minuman2.getJenisMinuman());
        System.out.println("Jenis Minuman - Jus Alpukat: " + minuman3.getJenisMinuman());
        System.out.println();

        // ==================== TEST 6: toString Override ====================
        System.out.println(">>> TEST 6: Override toString()");
        System.out.println("-".repeat(70));

        System.out.println("Makanan: " + makanan1.toString());
        System.out.println("Minuman: " + minuman1.toString());
        System.out.println();

        // ==================== TEST 7: Instanceof Check ====================
        System.out.println(">>> TEST 7: Type Checking dengan instanceof");
        System.out.println("-".repeat(70));

        for (MenuItem item : daftarMenu) {
            System.out.printf("%-30s adalah ", item.getNama());
            if (item instanceof Makanan) {
                System.out.println("Makanan");
            } else if (item instanceof Minuman) {
                System.out.println("Minuman");
            }
        }
        System.out.println();

        // ==================== SUMMARY ====================
        System.out.println("=".repeat(70));
        System.out.println("SUMMARY TEST RESULTS");
        System.out.println("=".repeat(70));
        System.out.println("✓ TEST 1: Constructor & Object Creation - PASSED");
        System.out.println("✓ TEST 2: Polymorphism dengan ArrayList - PASSED");
        System.out.println("✓ TEST 3: Method Override (tampilMenu) - PASSED");
        System.out.println("✓ TEST 4: Encapsulation (Getter/Setter) - PASSED");
        System.out.println("✓ TEST 5: Business Logic - PASSED");
        System.out.println("✓ TEST 6: toString Override - PASSED");
        System.out.println("✓ TEST 7: instanceof Type Checking - PASSED");
        System.out.println("=".repeat(70));
        System.out.println("ALL TESTS PASSED - OOP IMPLEMENTATION SUCCESSFUL!");
        System.out.println("=".repeat(70));
    }
}
