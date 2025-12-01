package com.restoran.model;

import com.restoran.util.BillingUtil;
import com.restoran.service.OrderService;
import com.restoran.util.FileIOUtil;
import com.restoran.exception.PesananKosongException;
import java.io.IOException;

/**
 * TestOOPIntegration - Full OOP system integration tests
 *
 * Tests the complete integration of:
 * - MenuManager with MenuItem objects
 * - Pesanan with parallel ArrayLists
 * - OrderService with new OOP structure
 * - BillingUtil with MenuItem/Pesanan
 * - File I/O integration
 */
public class TestOOPIntegration {

    public static void main(String[] args) {
        System.out.println("=".repeat(70));
        System.out.println("TEST: OOP Integration - Full System");
        System.out.println("=".repeat(70));
        System.out.println();

        int testsPassed = 0;
        int totalTests = 0;

        // Test 1: MenuManager initialization with default menu
        totalTests++;
        System.out.println("TEST 1: MenuManager initialization");
        try {
            MenuManager menuManager = new MenuManager();
            if (menuManager.getJumlahItem() == 12) {
                System.out.println("✓ PASS: MenuManager initialized with 12 items");
                testsPassed++;
            } else {
                System.out.println("✗ FAIL: Expected 12 items, got " + menuManager.getJumlahItem());
            }
        } catch (Exception e) {
            System.out.println("✗ FAIL: " + e.getMessage());
        }
        System.out.println();

        // Test 2: Create order with Pesanan
        totalTests++;
        System.out.println("TEST 2: Create order with Pesanan");
        try {
            MenuManager menuManager = new MenuManager();
            Pesanan pesanan = new Pesanan();

            MenuItem item1 = menuManager.cariMenuByNomor(1);
            MenuItem item2 = menuManager.cariMenuByNomor(7);

            pesanan.tambahItem(item1, 2);
            pesanan.tambahItem(item2, 3);

            if (pesanan.getItems().size() == 2 &&
                pesanan.getQuantities().get(0) == 2 &&
                pesanan.getQuantities().get(1) == 3) {
                System.out.println("✓ PASS: Pesanan created with correct items and quantities");
                testsPassed++;
            } else {
                System.out.println("✗ FAIL: Pesanan data incorrect");
            }
        } catch (Exception e) {
            System.out.println("✗ FAIL: " + e.getMessage());
        }
        System.out.println();

        // Test 3: OrderService.prosesSatuItem integration
        totalTests++;
        System.out.println("TEST 3: OrderService integration");
        try {
            MenuManager menuManager = new MenuManager();
            Pesanan pesanan = new Pesanan();

            OrderService.prosesSatuItem("Nasi Goreng Spesial", 2, pesanan, menuManager);
            OrderService.prosesSatuItem("Es Teh Manis", 3, pesanan, menuManager);

            if (pesanan.getItems().size() == 2) {
                System.out.println("✓ PASS: OrderService correctly adds items to Pesanan");
                testsPassed++;
            } else {
                System.out.println("✗ FAIL: Expected 2 items, got " + pesanan.getItems().size());
            }
        } catch (Exception e) {
            System.out.println("✗ FAIL: " + e.getMessage());
        }
        System.out.println();

        // Test 4: Duplicate item merging
        totalTests++;
        System.out.println("TEST 4: Duplicate item merging");
        try {
            MenuManager menuManager = new MenuManager();
            Pesanan pesanan = new Pesanan();

            OrderService.prosesSatuItem("Nasi Goreng Spesial", 2, pesanan, menuManager);
            OrderService.prosesSatuItem("Nasi Goreng Spesial", 3, pesanan, menuManager);

            if (pesanan.getItems().size() == 1 && pesanan.getQuantities().get(0) == 5) {
                System.out.println("✓ PASS: Duplicate items merged correctly (2+3=5)");
                testsPassed++;
            } else {
                System.out.println("✗ FAIL: Duplicate merging failed");
            }
        } catch (Exception e) {
            System.out.println("✗ FAIL: " + e.getMessage());
        }
        System.out.println();

        // Test 5: BillingUtil with Pesanan
        totalTests++;
        System.out.println("TEST 5: BillingUtil integration");
        try {
            MenuManager menuManager = new MenuManager();
            Pesanan pesanan = new Pesanan();

            OrderService.prosesSatuItem("Nasi Goreng Spesial", 2, pesanan, menuManager);

            double subtotal = BillingUtil.hitungSubtotal(pesanan);
            double expectedSubtotal = 25000 * 2;

            if (subtotal == expectedSubtotal) {
                System.out.println("✓ PASS: BillingUtil calculates subtotal correctly");
                testsPassed++;
            } else {
                System.out.println("✗ FAIL: Expected " + expectedSubtotal + ", got " + subtotal);
            }
        } catch (Exception e) {
            System.out.println("✗ FAIL: " + e.getMessage());
        }
        System.out.println();

        // Test 6: BOGO promo integration
        totalTests++;
        System.out.println("TEST 6: BOGO promo integration");
        try {
            MenuManager menuManager = new MenuManager();
            Pesanan pesanan = new Pesanan();

            // Add beverages totaling > 50000
            OrderService.prosesSatuItem("Es Teh Manis", 5, pesanan, menuManager);      // 5000*5 = 25000
            OrderService.prosesSatuItem("Jus Alpukat", 2, pesanan, menuManager);        // 15000*2 = 30000
            // Total: 55000 > 50000

            MenuItem bogoMenu = OrderService.aplikasiPromoBOGO(pesanan, menuManager, true, null);

            if (bogoMenu != null) {
                System.out.println("✓ PASS: BOGO promo applied correctly");
                System.out.println("  Free item: " + bogoMenu.getNama());
                testsPassed++;
            } else {
                System.out.println("✗ FAIL: BOGO promo should apply but didn't");
            }
        } catch (Exception e) {
            System.out.println("✗ FAIL: " + e.getMessage());
        }
        System.out.println();

        // Test 7: Save and load menu (TXT format)
        totalTests++;
        System.out.println("TEST 7: Save/Load menu TXT integration");
        try {
            MenuManager menuManager1 = new MenuManager();

            // Save to file
            FileIOUtil.simpanMenu(menuManager1, "test_phase4", "TXT");

            // Load from file
            MenuManager menuManager2 = FileIOUtil.muatMenu("test_phase4.txt", "TXT");

            if (menuManager2.getJumlahItem() == menuManager1.getJumlahItem()) {
                System.out.println("✓ PASS: Menu save/load works correctly");
                testsPassed++;
            } else {
                System.out.println("✗ FAIL: Item count mismatch after load");
            }
        } catch (Exception e) {
            System.out.println("✗ FAIL: " + e.getMessage());
        }
        System.out.println();

        // Test 8: Save receipt
        totalTests++;
        System.out.println("TEST 8: Save receipt integration");
        try {
            MenuManager menuManager = new MenuManager();
            Pesanan pesanan = new Pesanan();

            OrderService.prosesSatuItem("Nasi Goreng Spesial", 2, pesanan, menuManager);
            OrderService.prosesSatuItem("Es Teh Manis", 3, pesanan, menuManager);

            String filename = FileIOUtil.simpanStruk(pesanan, menuManager, null);

            if (filename != null && filename.contains("struk_")) {
                System.out.println("✓ PASS: Receipt saved successfully");
                System.out.println("  File: " + filename);
                testsPassed++;
            } else {
                System.out.println("✗ FAIL: Receipt save failed");
            }
        } catch (Exception e) {
            System.out.println("✗ FAIL: " + e.getMessage());
        }
        System.out.println();

        // Test 9: Polymorphism in action
        totalTests++;
        System.out.println("TEST 9: Polymorphism - MenuItem hierarchy");
        try {
            MenuManager menuManager = new MenuManager();

            MenuItem makanan = menuManager.cariMenuByNomor(1);  // Makanan
            MenuItem minuman = menuManager.cariMenuByNomor(7);  // Minuman
            MenuItem makanan2 = menuManager.cariMenuByNomor(4); // Makanan lainnya

            boolean polymorphismWorks =
                makanan instanceof Makanan &&
                minuman instanceof Minuman &&
                makanan2 instanceof Makanan &&
                makanan instanceof MenuItem &&
                minuman instanceof MenuItem &&
                makanan2 instanceof MenuItem;

            if (polymorphismWorks) {
                System.out.println("✓ PASS: Polymorphism working correctly");
                System.out.println("  All items are MenuItem but have specific types");
                testsPassed++;
            } else {
                System.out.println("✗ FAIL: Polymorphism check failed");
            }
        } catch (Exception e) {
            System.out.println("✗ FAIL: " + e.getMessage());
        }
        System.out.println();

        // Test 10: Complete order workflow
        totalTests++;
        System.out.println("TEST 10: Complete order workflow (end-to-end)");
        try {
            // Initialize
            MenuManager menuManager = new MenuManager();
            Pesanan pesanan = new Pesanan();

            // Add items
            OrderService.prosesSatuItem("Nasi Goreng Spesial", 2, pesanan, menuManager);
            OrderService.prosesSatuItem("Es Teh Manis", 3, pesanan, menuManager);
            OrderService.prosesSatuItem("Jus Alpukat", 1, pesanan, menuManager);

            // Apply BOGO (beverages total: 5000*3 + 15000*1 = 30000, not enough for BOGO)
            MenuItem bogoMenu = OrderService.aplikasiPromoBOGO(pesanan, menuManager, true, null);

            // Calculate billing
            double subtotal = BillingUtil.hitungSubtotal(pesanan);
            double pajak = BillingUtil.hitungPajak(subtotal);
            double totalSebelumDiskon = BillingUtil.hitungTotalSebelumDiskon(subtotal);
            double diskon = BillingUtil.hitungDiskon(totalSebelumDiskon, subtotal);

            // Print receipt (to console)
            BillingUtil.cetakStrukPesanan(pesanan, bogoMenu);

            // Save receipt
            String filename = FileIOUtil.simpanStruk(pesanan, menuManager, null);

            if (subtotal == 80000 && filename != null) {
                System.out.println("✓ PASS: Complete workflow executed successfully");
                System.out.println("  Subtotal: Rp " + String.format("%,.0f", subtotal));
                System.out.println("  Receipt: " + filename);
                testsPassed++;
            } else {
                System.out.println("✗ FAIL: Workflow incomplete");
            }
        } catch (Exception e) {
            System.out.println("✗ FAIL: " + e.getMessage());
            e.printStackTrace();
        }
        System.out.println();

        // Summary
        System.out.println("=".repeat(70));
        System.out.println("PHASE 4 INTEGRATION TEST RESULTS");
        System.out.println("=".repeat(70));
        System.out.println("Tests Passed: " + testsPassed + " / " + totalTests);
        System.out.println("Success Rate: " + (testsPassed * 100 / totalTests) + "%");
        System.out.println("=".repeat(70));

        if (testsPassed == totalTests) {
            System.out.println("\n✓✓✓ ALL TESTS PASSED - PHASE 4 INTEGRATION COMPLETE! ✓✓✓\n");
        } else {
            System.out.println("\n⚠ SOME TESTS FAILED - Please review errors above\n");
        }
    }
}
