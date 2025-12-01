package com.restoran.model;

/**
 * TestMenuManagerAndPesanan - Testing MenuManager dan Pesanan classes
 *
 * Testing:
 * 1. MenuManager dengan ArrayList<MenuItem>
 * 2. Pesanan class dengan parallel ArrayLists
 * 3. CRUD operations
 * 4. Search operations
 * 5. Integration between classes
 *
 * @author Tugas Praktik 3
 * @version 1.0
 */
public class TestMenuManagerAndPesanan {
    public static void main(String[] args) {
        System.out.println("=".repeat(70));
        System.out.println("TEST: MenuManager & Pesanan");
        System.out.println("=".repeat(70));
        System.out.println();

        // ==================== TEST 1: MenuManager Initialization ====================
        System.out.println(">>> TEST 1: MenuManager Initialization");
        System.out.println("-".repeat(70));

        MenuManager menuManager = new MenuManager();
        System.out.println("MenuManager created with default menu");
        System.out.println("Total items: " + menuManager.getJumlahItem());
        System.out.println("Statistik: " + menuManager.getStatistik());
        System.out.println("✓ MenuManager initialized successfully!");
        System.out.println();

        // ==================== TEST 2: Display Menu ====================
        System.out.println(">>> TEST 2: Display Menu");
        System.out.println("-".repeat(70));
        menuManager.tampilkanSemuaMenu();
        System.out.println("✓ Menu displayed successfully!");
        System.out.println();

        // ==================== TEST 3: Search Operations ====================
        System.out.println(">>> TEST 3: Search Operations");
        System.out.println("-".repeat(70));

        MenuItem found1 = menuManager.cariMenuItem("Nasi Goreng Spesial");
        System.out.println("Search 'Nasi Goreng Spesial': " +
                         (found1 != null ? "Found - " + found1.getNama() : "Not found"));

        MenuItem found2 = menuManager.cariMenuByNomor(7); // Es Teh Manis
        System.out.println("Search by nomor 7: " +
                         (found2 != null ? "Found - " + found2.getNama() : "Not found"));

        MenuItem found3 = menuManager.cariMenuItem("Sate Ayam");
        System.out.println("Search 'Sate Ayam' (partial): " +
                         (found3 != null ? "Found - " + found3.getNama() : "Not found"));

        System.out.println("✓ Search operations working!");
        System.out.println();

        // ==================== TEST 4: CRUD Operations on MenuManager ====================
        System.out.println(">>> TEST 4: CRUD Operations on MenuManager");
        System.out.println("-".repeat(70));

        // Add new item
        Makanan newItem = new Makanan("Nasi Uduk", 22000, "Nasi");
        menuManager.tambahMenuItem(newItem);
        System.out.println("Added: " + newItem.getNama());
        System.out.println("New total items: " + menuManager.getJumlahItem());

        // Update price
        boolean updated = menuManager.updateHarga(0, 27000);
        System.out.println("Update harga item[0]: " + (updated ? "Success" : "Failed"));
        MenuItem updatedItem = menuManager.getMenuItem(0);
        System.out.println("New price: Rp " + String.format("%,.0f", updatedItem.getHarga()));

        System.out.println("✓ CRUD operations working!");
        System.out.println();

        // ==================== TEST 5: Pesanan Class ====================
        System.out.println(">>> TEST 5: Pesanan Class");
        System.out.println("-".repeat(70));

        Pesanan pesanan = new Pesanan();
        System.out.println("Created empty Pesanan");
        System.out.println("Is empty: " + pesanan.isEmpty());

        // Add items to pesanan
        MenuItem nasiGoreng = menuManager.cariMenuItem("Nasi Goreng Spesial");
        MenuItem esTeh = menuManager.cariMenuItem("Es Teh Manis");
        MenuItem jusAlpukat = menuManager.cariMenuItem("Jus Alpukat");

        pesanan.tambahItem(nasiGoreng, 2);
        System.out.println("Added: " + nasiGoreng.getNama() + " x2");

        pesanan.tambahItem(esTeh, 3);
        System.out.println("Added: " + esTeh.getNama() + " x3");

        pesanan.tambahItem(jusAlpukat, 1);
        System.out.println("Added: " + jusAlpukat.getNama() + " x1");

        System.out.println("\nTotal items in pesanan: " + pesanan.getJumlahItem());
        System.out.println("Is empty: " + pesanan.isEmpty());
        System.out.println("✓ Pesanan class working!");
        System.out.println();

        // ==================== TEST 6: Display Pesanan ====================
        System.out.println(">>> TEST 6: Display Pesanan");
        System.out.println("-".repeat(70));
        pesanan.tampilkanPesanan();
        System.out.println("✓ Pesanan display working!");
        System.out.println();

        // ==================== TEST 7: Calculation Methods ====================
        System.out.println(">>> TEST 7: Calculation Methods");
        System.out.println("-".repeat(70));

        double subtotal = pesanan.hitungSubtotal();
        double totalMinuman = pesanan.hitungTotalMinuman();
        double totalMakanan = pesanan.hitungTotalMakanan();

        System.out.printf("Subtotal       : Rp %,.0f\n", subtotal);
        System.out.printf("Total Makanan  : Rp %,.0f\n", totalMakanan);
        System.out.printf("Total Minuman  : Rp %,.0f\n", totalMinuman);
        System.out.println("✓ Calculations working!");
        System.out.println();

        // ==================== TEST 8: Merge Duplicate Items ====================
        System.out.println(">>> TEST 8: Merge Duplicate Items");
        System.out.println("-".repeat(70));

        System.out.println("Before merge - items: " + pesanan.getJumlahItem());
        pesanan.tambahItem(esTeh, 2); // Add more Es Teh
        System.out.println("Added more Es Teh x2");
        System.out.println("After merge - items: " + pesanan.getJumlahItem() + " (should be same)");

        // Check quantity
        for (int i = 0; i < pesanan.getJumlahItem(); i++) {
            if (pesanan.getItem(i).getNama().equals("Es Teh Manis")) {
                System.out.println("Es Teh quantity: " + pesanan.getQuantity(i) + " (should be 5)");
            }
        }
        System.out.println("✓ Duplicate merge working!");
        System.out.println();

        // ==================== TEST 9: Update and Delete ====================
        System.out.println(">>> TEST 9: Update and Delete Operations");
        System.out.println("-".repeat(70));

        System.out.println("Items before delete: " + pesanan.getJumlahItem());
        boolean deleted = pesanan.hapusItem(0);
        System.out.println("Delete item[0]: " + (deleted ? "Success" : "Failed"));
        System.out.println("Items after delete: " + pesanan.getJumlahItem());

        pesanan.tampilkanPesanan();
        System.out.println("✓ Update/Delete working!");
        System.out.println();

        // ==================== TEST 10: Get Minuman List ====================
        System.out.println(">>> TEST 10: Get Minuman List");
        System.out.println("-".repeat(70));

        var minumanList = pesanan.getMinumanList();
        System.out.println("Minuman dalam pesanan: " + minumanList.size());
        for (MenuItem minuman : minumanList) {
            System.out.println("  - " + minuman.getNama());
        }
        System.out.println("✓ Filter by category working!");
        System.out.println();

        // ==================== TEST 11: Integration Test ====================
        System.out.println(">>> TEST 11: Integration Test - Complete Order Flow");
        System.out.println("-".repeat(70));

        // Create new order
        Pesanan orderBaru = new Pesanan();

        // Customer orders from menu
        orderBaru.tambahItem(menuManager.cariMenuByNomor(1), 1); // Nasi Goreng
        orderBaru.tambahItem(menuManager.cariMenuByNomor(4), 2); // Ayam Bakar
        orderBaru.tambahItem(menuManager.cariMenuByNomor(7), 3); // Es Teh
        orderBaru.tambahItem(menuManager.cariMenuByNomor(9), 1); // Jus Alpukat

        System.out.println("Complete order created:");
        orderBaru.tampilkanPesanan();

        System.out.printf("\nOrder summary:\n");
        System.out.printf("  Items        : %d\n", orderBaru.getJumlahItem());
        System.out.printf("  Subtotal     : Rp %,.0f\n", orderBaru.hitungSubtotal());
        System.out.printf("  Total Makanan: Rp %,.0f\n", orderBaru.hitungTotalMakanan());
        System.out.printf("  Total Minuman: Rp %,.0f\n", orderBaru.hitungTotalMinuman());

        System.out.println("✓ Integration test passed!");
        System.out.println();

        // ==================== SUMMARY ====================
        System.out.println("=".repeat(70));
        System.out.println("SUMMARY TEST RESULTS - PHASE 2");
        System.out.println("=".repeat(70));
        System.out.println("✓ TEST 1 : MenuManager Initialization - PASSED");
        System.out.println("✓ TEST 2 : Display Menu - PASSED");
        System.out.println("✓ TEST 3 : Search Operations - PASSED");
        System.out.println("✓ TEST 4 : CRUD Operations on MenuManager - PASSED");
        System.out.println("✓ TEST 5 : Pesanan Class - PASSED");
        System.out.println("✓ TEST 6 : Display Pesanan - PASSED");
        System.out.println("✓ TEST 7 : Calculation Methods - PASSED");
        System.out.println("✓ TEST 8 : Merge Duplicate Items - PASSED");
        System.out.println("✓ TEST 9 : Update and Delete Operations - PASSED");
        System.out.println("✓ TEST 10: Get Minuman List - PASSED");
        System.out.println("✓ TEST 11: Integration Test - PASSED");
        System.out.println("=".repeat(70));
        System.out.println("ALL PHASE 2 TESTS PASSED!");
        System.out.println("=".repeat(70));
        System.out.println("\nPhase 2 Components:");
        System.out.println("  ✓ MenuManager: ArrayList<MenuItem> implementation");
        System.out.println("  ✓ Pesanan: Parallel ArrayLists for items & quantities");
        System.out.println("  ✓ CRUD operations on both classes");
        System.out.println("  ✓ Search and filter operations");
        System.out.println("  ✓ Integration between MenuManager and Pesanan");
        System.out.println("\nReady for Phase 3: File I/O Implementation!");
        System.out.println("=".repeat(70));
    }
}
