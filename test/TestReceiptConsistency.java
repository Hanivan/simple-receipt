package com.restoran.model;

import com.restoran.util.BillingUtil;
import com.restoran.service.OrderService;
import com.restoran.util.FileIOUtil;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

/**
 * TestReceiptConsistency - Verify console output and saved file are identical
 *
 * This test ensures that:
 * 1. Both BillingUtil (console) and FileIOUtil (file) use shared UIUtil formatting
 * 2. Console output and saved file have identical formatting
 * 3. All spacing, alignment, and content match exactly
 */
public class TestReceiptConsistency {

    public static void main(String[] args) {
        System.out.println("=".repeat(70));
        System.out.println("TEST: Receipt Consistency (Console vs Saved File)");
        System.out.println("=".repeat(70));
        System.out.println();

        int testsPassed = 0;
        int totalTests = 0;

        // Test 1: Simple order without discounts
        totalTests++;
        System.out.println("TEST 1: Simple order (no discounts/promos)");
        try {
            MenuManager menuManager = new MenuManager();
            Pesanan pesanan = new Pesanan();

            OrderService.prosesSatuItem("Nasi Goreng Spesial", 1, pesanan, menuManager);

            // Capture console output
            ByteArrayOutputStream consoleOutput = new ByteArrayOutputStream();
            PrintStream originalOut = System.out;
            System.setOut(new PrintStream(consoleOutput));

            BillingUtil.cetakStrukPesanan(pesanan, null);

            System.setOut(originalOut);
            String consoleReceipt = consoleOutput.toString();

            // Save to file
            String filename = FileIOUtil.simpanStruk(pesanan, menuManager, null);

            // Read file content
            StringBuilder fileContent = new StringBuilder();
            try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    fileContent.append(line).append("\n");
                }
            }

            String fileReceipt = fileContent.toString();

            // Compare (ignoring minor whitespace differences)
            boolean isIdentical = compareReceipts(consoleReceipt, fileReceipt);

            if (isIdentical) {
                System.out.println("✓ PASS: Console and file receipts are identical");
                testsPassed++;
            } else {
                System.out.println("✗ FAIL: Console and file receipts differ");
                System.out.println("\n--- CONSOLE OUTPUT ---");
                System.out.println(consoleReceipt);
                System.out.println("\n--- FILE OUTPUT ---");
                System.out.println(fileReceipt);
            }
        } catch (Exception e) {
            System.out.println("✗ FAIL: " + e.getMessage());
            e.printStackTrace();
        }
        System.out.println();

        // Test 2: Order with discount (>100k)
        totalTests++;
        System.out.println("TEST 2: Order with 10% discount (subtotal > 100k)");
        try {
            MenuManager menuManager = new MenuManager();
            Pesanan pesanan = new Pesanan();

            OrderService.prosesSatuItem("Nasi Goreng Spesial", 100, pesanan, menuManager);

            // Capture console output
            ByteArrayOutputStream consoleOutput = new ByteArrayOutputStream();
            PrintStream originalOut = System.out;
            System.setOut(new PrintStream(consoleOutput));

            BillingUtil.cetakStrukPesanan(pesanan, null);

            System.setOut(originalOut);
            String consoleReceipt = consoleOutput.toString();

            // Save to file
            String filename = FileIOUtil.simpanStruk(pesanan, menuManager, null);

            // Read file content
            StringBuilder fileContent = new StringBuilder();
            try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    fileContent.append(line).append("\n");
                }
            }

            String fileReceipt = fileContent.toString();

            boolean isIdentical = compareReceipts(consoleReceipt, fileReceipt);

            if (isIdentical) {
                System.out.println("✓ PASS: Console and file receipts are identical");
                testsPassed++;
            } else {
                System.out.println("✗ FAIL: Console and file receipts differ");
            }
        } catch (Exception e) {
            System.out.println("✗ FAIL: " + e.getMessage());
            e.printStackTrace();
        }
        System.out.println();

        // Test 3: Order with BOGO promo
        totalTests++;
        System.out.println("TEST 3: Order with BOGO promo");
        try {
            MenuManager menuManager = new MenuManager();
            Pesanan pesanan = new Pesanan();

            OrderService.prosesSatuItem("Nasi Goreng Spesial", 50, pesanan, menuManager);
            OrderService.prosesSatuItem("Es Jeruk", 10, pesanan, menuManager);
            OrderService.prosesSatuItem("Thai Tea", 1, pesanan, menuManager);

            // Apply BOGO
            MenuItem bogoMenu = OrderService.aplikasiPromoBOGO(pesanan, menuManager, true, null);

            // Capture console output
            ByteArrayOutputStream consoleOutput = new ByteArrayOutputStream();
            PrintStream originalOut = System.out;
            System.setOut(new PrintStream(consoleOutput));

            BillingUtil.cetakStrukPesanan(pesanan, bogoMenu);

            System.setOut(originalOut);
            String consoleReceipt = consoleOutput.toString();

            // Save to file
            String filename = FileIOUtil.simpanStruk(pesanan, menuManager, bogoMenu);

            // Read file content
            StringBuilder fileContent = new StringBuilder();
            try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    fileContent.append(line).append("\n");
                }
            }

            String fileReceipt = fileContent.toString();

            boolean isIdentical = compareReceipts(consoleReceipt, fileReceipt);

            if (isIdentical) {
                System.out.println("✓ PASS: Console and file receipts are identical");
                testsPassed++;
            } else {
                System.out.println("✗ FAIL: Console and file receipts differ");
            }
        } catch (Exception e) {
            System.out.println("✗ FAIL: " + e.getMessage());
            e.printStackTrace();
        }
        System.out.println();

        // Summary
        System.out.println("=".repeat(70));
        System.out.println("RECEIPT CONSISTENCY TEST RESULTS");
        System.out.println("=".repeat(70));
        System.out.println("Tests Passed: " + testsPassed + " / " + totalTests);
        System.out.println("Success Rate: " + (testsPassed * 100 / totalTests) + "%");
        System.out.println("=".repeat(70));

        if (testsPassed == totalTests) {
            System.out.println("\n✓✓✓ ALL TESTS PASSED - Receipts are consistent! ✓✓✓\n");
        } else {
            System.out.println("\n⚠ SOME TESTS FAILED - Please review errors above\n");
        }
    }

    /**
     * Compare two receipts ignoring minor whitespace differences
     */
    private static boolean compareReceipts(String console, String file) {
        // Normalize both strings
        String normalizedConsole = console.trim().replaceAll("\\r\\n", "\n");
        String normalizedFile = file.trim().replaceAll("\\r\\n", "\n");

        return normalizedConsole.equals(normalizedFile);
    }
}
