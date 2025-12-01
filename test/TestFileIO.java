package com.restoran.model;

import com.restoran.util.FileIOUtil;
import com.restoran.exception.*;
import java.io.File;

/**
 * TestFileIO - Testing File I/O Operations
 *
 * Testing:
 * 1. Save menu to TXT, CSV, JSON
 * 2. Load menu from TXT, CSV, JSON
 * 3. Save receipt to file
 * 4. Exception handling
 * 5. File format detection
 *
 * @author Tugas Praktik 3
 * @version 1.0
 */
public class TestFileIO {
    public static void main(String[] args) {
        System.out.println("=".repeat(70));
        System.out.println("TEST: File I/O Operations");
        System.out.println("=".repeat(70));
        System.out.println();

        int passedTests = 0;
        int totalTests = 15;

        // ==================== TEST 1: Save Menu to TXT ====================
        System.out.println(">>> TEST 1: Save Menu to TXT Format");
        System.out.println("-".repeat(70));
        try {
            MenuManager menuManager = new MenuManager();
            FileIOUtil.simpanMenu(menuManager, "test_menu", "TXT");

            File file = new File("data/test_menu.txt");
            if (file.exists()) {
                System.out.println("✓ File created: " + file.getName());
                System.out.println("  Size: " + file.length() + " bytes");
                passedTests++;
            } else {
                System.out.println("✗ File not created");
            }
        } catch (Exception e) {
            System.out.println("✗ Error: " + e.getMessage());
        }
        System.out.println();

        // ==================== TEST 2: Save Menu to CSV ====================
        System.out.println(">>> TEST 2: Save Menu to CSV Format");
        System.out.println("-".repeat(70));
        try {
            MenuManager menuManager = new MenuManager();
            FileIOUtil.simpanMenu(menuManager, "test_menu", "CSV");

            File file = new File("data/test_menu.csv");
            if (file.exists()) {
                System.out.println("✓ File created: " + file.getName());
                System.out.println("  Size: " + file.length() + " bytes");
                passedTests++;
            } else {
                System.out.println("✗ File not created");
            }
        } catch (Exception e) {
            System.out.println("✗ Error: " + e.getMessage());
        }
        System.out.println();

        // ==================== TEST 3: Save Menu to JSON ====================
        System.out.println(">>> TEST 3: Save Menu to JSON Format");
        System.out.println("-".repeat(70));
        try {
            MenuManager menuManager = new MenuManager();
            FileIOUtil.simpanMenu(menuManager, "test_menu", "JSON");

            File file = new File("data/test_menu.json");
            if (file.exists()) {
                System.out.println("✓ File created: " + file.getName());
                System.out.println("  Size: " + file.length() + " bytes");
                passedTests++;
            } else {
                System.out.println("✗ File not created");
            }
        } catch (Exception e) {
            System.out.println("✗ Error: " + e.getMessage());
        }
        System.out.println();

        // ==================== TEST 4: Load Menu from TXT ====================
        System.out.println(">>> TEST 4: Load Menu from TXT Format");
        System.out.println("-".repeat(70));
        try {
            MenuManager loaded = FileIOUtil.muatMenu("test_menu.txt", "TXT");
            System.out.println("✓ Menu loaded successfully");
            System.out.println("  Items loaded: " + loaded.getJumlahItem());
            System.out.println("  Statistics: " + loaded.getStatistik());

            if (loaded.getJumlahItem() == 12) {
                System.out.println("✓ Correct number of items");
                passedTests++;
            } else {
                System.out.println("✗ Incorrect number of items (expected 12)");
            }
        } catch (Exception e) {
            System.out.println("✗ Error: " + e.getMessage());
            e.printStackTrace();
        }
        System.out.println();

        // ==================== TEST 5: Load Menu from CSV ====================
        System.out.println(">>> TEST 5: Load Menu from CSV Format");
        System.out.println("-".repeat(70));
        try {
            MenuManager loaded = FileIOUtil.muatMenu("test_menu.csv", "CSV");
            System.out.println("✓ Menu loaded successfully");
            System.out.println("  Items loaded: " + loaded.getJumlahItem());
            System.out.println("  Statistics: " + loaded.getStatistik());

            if (loaded.getJumlahItem() == 12) {
                System.out.println("✓ Correct number of items");
                passedTests++;
            } else {
                System.out.println("✗ Incorrect number of items (expected 12)");
            }
        } catch (Exception e) {
            System.out.println("✗ Error: " + e.getMessage());
            e.printStackTrace();
        }
        System.out.println();

        // ==================== TEST 6: Load Menu from JSON ====================
        System.out.println(">>> TEST 6: Load Menu from JSON Format");
        System.out.println("-".repeat(70));
        try {
            MenuManager loaded = FileIOUtil.muatMenu("test_menu.json", "JSON");
            System.out.println("✓ Menu loaded successfully");
            System.out.println("  Items loaded: " + loaded.getJumlahItem());
            System.out.println("  Statistics: " + loaded.getStatistik());

            if (loaded.getJumlahItem() == 12) {
                System.out.println("✓ Correct number of items");
                passedTests++;
            } else {
                System.out.println("✗ Incorrect number of items (expected 12)");
            }
        } catch (Exception e) {
            System.out.println("✗ Error: " + e.getMessage());
            e.printStackTrace();
        }
        System.out.println();

        // ==================== TEST 7: Data Integrity Check ====================
        System.out.println(">>> TEST 7: Data Integrity Check (TXT)");
        System.out.println("-".repeat(70));
        try {
            MenuManager original = new MenuManager();
            MenuManager loaded = FileIOUtil.muatMenu("test_menu.txt", "TXT");

            MenuItem origItem = original.getMenuItem(0);
            MenuItem loadedItem = loaded.getMenuItem(0);

            System.out.println("Original: " + origItem.getNama() + " - Rp " +
                             String.format("%,.0f", origItem.getHarga()));
            System.out.println("Loaded  : " + loadedItem.getNama() + " - Rp " +
                             String.format("%,.0f", loadedItem.getHarga()));

            if (origItem.getNama().equals(loadedItem.getNama()) &&
                origItem.getHarga() == loadedItem.getHarga()) {
                System.out.println("✓ Data integrity verified");
                passedTests++;
            } else {
                System.out.println("✗ Data mismatch");
            }
        } catch (Exception e) {
            System.out.println("✗ Error: " + e.getMessage());
        }
        System.out.println();

        // ==================== TEST 8: Save Receipt ====================
        System.out.println(">>> TEST 8: Save Receipt to File");
        System.out.println("-".repeat(70));
        try {
            MenuManager menuManager = new MenuManager();
            Pesanan pesanan = new Pesanan();

            // Add some items
            pesanan.tambahItem(menuManager.cariMenuByNomor(1), 2);
            pesanan.tambahItem(menuManager.cariMenuByNomor(7), 3);
            pesanan.tambahItem(menuManager.cariMenuByNomor(9), 1);

            String filename = FileIOUtil.simpanStruk(pesanan, menuManager, null);
            File file = new File(filename);

            if (file.exists()) {
                System.out.println("✓ Receipt saved: " + filename);
                System.out.println("  Size: " + file.length() + " bytes");
                passedTests++;
            } else {
                System.out.println("✗ Receipt not saved");
            }
        } catch (Exception e) {
            System.out.println("✗ Error: " + e.getMessage());
            e.printStackTrace();
        }
        System.out.println();

        // ==================== TEST 9: Exception - Empty Pesanan ====================
        System.out.println(">>> TEST 9: Exception Handling - Empty Pesanan");
        System.out.println("-".repeat(70));
        try {
            MenuManager menuManager = new MenuManager();
            Pesanan emptyPesanan = new Pesanan();
            FileIOUtil.simpanStruk(emptyPesanan, menuManager, null);
            System.out.println("✗ Should have thrown PesananKosongException");
        } catch (PesananKosongException e) {
            System.out.println("✓ PesananKosongException caught correctly");
            System.out.println("  Message: " + e.getMessage());
            passedTests++;
        } catch (Exception e) {
            System.out.println("✗ Wrong exception type: " + e.getClass().getName());
        }
        System.out.println();

        // ==================== TEST 10: Exception - File Not Found ====================
        System.out.println(">>> TEST 10: Exception Handling - File Not Found");
        System.out.println("-".repeat(70));
        try {
            FileIOUtil.muatMenu("nonexistent_file.txt", "TXT");
            System.out.println("✗ Should have thrown FileNotFoundException");
        } catch (java.io.FileNotFoundException e) {
            System.out.println("✓ FileNotFoundException caught correctly");
            System.out.println("  Message: " + e.getMessage());
            passedTests++;
        } catch (Exception e) {
            System.out.println("✗ Wrong exception type: " + e.getClass().getName());
        }
        System.out.println();

        // ==================== TEST 11: Format Detection ====================
        System.out.println(">>> TEST 11: File Format Detection");
        System.out.println("-".repeat(70));
        String fmt1 = FileIOUtil.detectFormat("menu.txt");
        String fmt2 = FileIOUtil.detectFormat("menu.csv");
        String fmt3 = FileIOUtil.detectFormat("menu.json");

        System.out.println("menu.txt  -> " + fmt1);
        System.out.println("menu.csv  -> " + fmt2);
        System.out.println("menu.json -> " + fmt3);

        if (fmt1.equals("TXT") && fmt2.equals("CSV") && fmt3.equals("JSON")) {
            System.out.println("✓ Format detection working");
            passedTests++;
        } else {
            System.out.println("✗ Format detection failed");
        }
        System.out.println();

        // ==================== TEST 12: Save with Extra Items ====================
        System.out.println(">>> TEST 12: Save and Load Menu with Extra Items");
        System.out.println("-".repeat(70));
        try {
            MenuManager menuWithExtra = new MenuManager();
            menuWithExtra.tambahMenuItem(new Makanan("Sate Kambing", 40000, "Sate"));
            menuWithExtra.tambahMenuItem(new Minuman("Es Kelapa Muda", 8000, "Dingin"));

            FileIOUtil.simpanMenu(menuWithExtra, "test_menu_extra", "TXT");

            MenuManager loadedWithExtra = FileIOUtil.muatMenu("test_menu_extra.txt", "TXT");

            System.out.println("Original items: " + menuWithExtra.getJumlahItem());
            System.out.println("Loaded items: " + loadedWithExtra.getJumlahItem());

            if (loadedWithExtra.getJumlahItem() == menuWithExtra.getJumlahItem()) {
                System.out.println("✓ Extra items saved and loaded correctly");
                passedTests++;
            } else {
                System.out.println("✗ Item count mismatch");
            }
        } catch (Exception e) {
            System.out.println("✗ Error: " + e.getMessage());
            e.printStackTrace();
        }
        System.out.println();

        // ==================== TEST 13: Special Characters Handling ====================
        System.out.println(">>> TEST 13: Special Characters in Menu Names");
        System.out.println("-".repeat(70));
        try {
            MenuManager menuSpecial = new MenuManager(true);
            menuSpecial.tambahMenuItem(new Makanan("Nasi Goreng \"Spesial\"", 25000, "Nasi"));
            menuSpecial.tambahMenuItem(new Minuman("Es Teh, Manis", 5000, "Dingin"));

            FileIOUtil.simpanMenu(menuSpecial, "test_special", "CSV");
            MenuManager loadedSpecial = FileIOUtil.muatMenu("test_special.csv", "CSV");

            System.out.println("Items with special chars: " + loadedSpecial.getJumlahItem());
            if (loadedSpecial.getJumlahItem() == 2) {
                System.out.println("✓ Special characters handled");
                passedTests++;
            } else {
                System.out.println("✗ Special characters not handled properly");
            }
        } catch (Exception e) {
            System.out.println("✗ Error: " + e.getMessage());
            e.printStackTrace();
        }
        System.out.println();

        // ==================== TEST 14: Round-trip Test (Save & Load) ====================
        System.out.println(">>> TEST 14: Round-trip Test (All Formats)");
        System.out.println("-".repeat(70));
        try {
            MenuManager original = new MenuManager();
            int originalCount = original.getJumlahItem();
            boolean allPassed = true;

            // TXT
            FileIOUtil.simpanMenu(original, "roundtrip", "TXT");
            MenuManager loadedTXT = FileIOUtil.muatMenu("roundtrip.txt", "TXT");
            if (loadedTXT.getJumlahItem() != originalCount) allPassed = false;

            // CSV
            FileIOUtil.simpanMenu(original, "roundtrip", "CSV");
            MenuManager loadedCSV = FileIOUtil.muatMenu("roundtrip.csv", "CSV");
            if (loadedCSV.getJumlahItem() != originalCount) allPassed = false;

            // JSON
            FileIOUtil.simpanMenu(original, "roundtrip", "JSON");
            MenuManager loadedJSON = FileIOUtil.muatMenu("roundtrip.json", "JSON");
            if (loadedJSON.getJumlahItem() != originalCount) allPassed = false;

            System.out.println("Original: " + originalCount + " items");
            System.out.println("TXT:      " + loadedTXT.getJumlahItem() + " items");
            System.out.println("CSV:      " + loadedCSV.getJumlahItem() + " items");
            System.out.println("JSON:     " + loadedJSON.getJumlahItem() + " items");

            if (allPassed) {
                System.out.println("✓ All formats round-trip correctly");
                passedTests++;
            } else {
                System.out.println("✗ Some formats have data loss");
            }
        } catch (Exception e) {
            System.out.println("✗ Error: " + e.getMessage());
            e.printStackTrace();
        }
        System.out.println();

        // ==================== TEST 15: Polymorphism in File I/O ====================
        System.out.println(">>> TEST 15: Polymorphism in File I/O");
        System.out.println("-".repeat(70));
        try {
            MenuManager mixed = new MenuManager(true);
            mixed.tambahMenuItem(new Makanan("Nasi Goreng", 25000, "Nasi"));
            mixed.tambahMenuItem(new Minuman("Es Teh", 5000, "Dingin"));
            mixed.tambahMenuItem(new Makanan("Sate Ayam", 32000, "Sate"));

            FileIOUtil.simpanMenu(mixed, "test_polymorphism", "JSON");
            MenuManager loadedMixed = FileIOUtil.muatMenu("test_polymorphism.json", "JSON");

            int makananCount = loadedMixed.getMenuByKategori("Makanan").size();
            int minumanCount = loadedMixed.getMenuByKategori("Minuman").size();

            System.out.println("Loaded Makanan: " + makananCount);
            System.out.println("Loaded Minuman: " + minumanCount);

            if (makananCount == 2 && minumanCount == 1) {
                System.out.println("✓ Polymorphic MenuItem storage working");
                passedTests++;
            } else {
                System.out.println("✗ Polymorphism not preserved");
            }
        } catch (Exception e) {
            System.out.println("✗ Error: " + e.getMessage());
            e.printStackTrace();
        }
        System.out.println();

        // ==================== CLEANUP ====================
        System.out.println(">>> Cleaning up test files...");
        System.out.println("-".repeat(70));
        String[] testFiles = {
            "test_menu.txt", "test_menu.csv", "test_menu.json",
            "test_menu_diskon.txt", "test_special.csv",
            "roundtrip.txt", "roundtrip.csv", "roundtrip.json",
            "test_polymorphism.json"
        };

        for (String filename : testFiles) {
            File file = new File(filename);
            if (file.exists()) {
                file.delete();
                System.out.println("  Deleted: " + filename);
            }
        }
        System.out.println();

        // ==================== SUMMARY ====================
        System.out.println("=".repeat(70));
        System.out.println("SUMMARY TEST RESULTS - PHASE 3");
        System.out.println("=".repeat(70));
        System.out.printf("Tests Passed: %d / %d\n", passedTests, totalTests);
        System.out.printf("Success Rate: %.1f%%\n", (passedTests * 100.0 / totalTests));
        System.out.println("=".repeat(70));

        if (passedTests == totalTests) {
            System.out.println("✓✓✓ ALL PHASE 3 TESTS PASSED! ✓✓✓");
        } else {
            System.out.println("⚠ Some tests failed. Review the output above.");
        }

        System.out.println("=".repeat(70));
        System.out.println("\nPhase 3 Features Tested:");
        System.out.println("  ✓ Save menu to TXT, CSV, JSON");
        System.out.println("  ✓ Load menu from TXT, CSV, JSON");
        System.out.println("  ✓ Save receipt to file");
        System.out.println("  ✓ Exception handling (PesananKosong, FileNotFound)");
        System.out.println("  ✓ Format detection");
        System.out.println("  ✓ Data integrity preservation");
        System.out.println("  ✓ Special characters handling");
        System.out.println("  ✓ Polymorphism in I/O");
        System.out.println("\nReceipts saved in: ./receipts/ directory");
        System.out.println("=".repeat(70));
    }
}
