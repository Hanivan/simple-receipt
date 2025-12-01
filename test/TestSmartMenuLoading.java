package com.restoran.model;

import com.restoran.util.FileIOUtil;
import java.io.File;
import java.io.IOException;

/**
 * TestSmartMenuLoading - Test 3-tier priority menu loading
 *
 * Priority Order:
 * 1. Newest menu file in data/ (TXT/CSV/JSON, excluding menu_default.txt)
 * 2. menu_default.txt
 * 3. Hardcoded menu
 */
public class TestSmartMenuLoading {

    public static void main(String[] args) throws IOException {
        System.out.println("=".repeat(70));
        System.out.println("TEST: Smart Menu Loading (3-Tier Priority)");
        System.out.println("=".repeat(70));
        System.out.println();

        int testsPassed = 0;
        int totalTests = 0;

        // Backup existing files
        backupExistingFiles();

        try {
            // Test 1: Load from newest file (Priority 1)
            totalTests++;
            System.out.println("TEST 1: Load from newest menu file (Priority 1)");
            System.out.println("-".repeat(70));
            try {
                // Create a custom menu file
                MenuManager customMenu = new MenuManager(true); // Empty
                customMenu.tambahMenuItem(new Makanan("Custom Nasi", 50000, "Nasi"));
                customMenu.tambahMenuItem(new Minuman("Custom Jus", 20000, "Jus"));
                FileIOUtil.simpanMenu(customMenu, "menu_custom", "TXT");

                // Wait a bit to ensure different timestamp
                Thread.sleep(100);

                // Now create MenuManager - should load custom menu
                MenuManager menuManager = new MenuManager();

                if (menuManager.getJumlahItem() == 2) {
                    System.out.println("✓ PASS: Loaded newest file (menu_custom.txt)");
                    testsPassed++;
                } else {
                    System.out.println("✗ FAIL: Expected 2 items, got " + menuManager.getJumlahItem());
                }

                // Cleanup
                new File("data/menu_custom.txt").delete();
            } catch (Exception e) {
                System.out.println("✗ FAIL: " + e.getMessage());
                e.printStackTrace();
            }
            System.out.println();

            // Test 2: Load from menu_default.txt when no newer files (Priority 2)
            totalTests++;
            System.out.println("TEST 2: Load from menu_default.txt (Priority 2)");
            System.out.println("-".repeat(70));
            try {
                // Ensure menu_default.txt exists
                File defaultFile = new File("data/menu_default.txt");
                if (!defaultFile.exists()) {
                    System.out.println("! Creating menu_default.txt for test...");
                    MenuManager defaultMenu = new MenuManager(true);
                    for (int i = 0; i < 12; i++) {
                        defaultMenu.tambahMenuItem(new Makanan("Item " + i, 10000, "Test"));
                    }
                    FileIOUtil.simpanMenu(defaultMenu, "menu_default", "TXT");
                }

                MenuManager menuManager = new MenuManager();

                if (menuManager.getJumlahItem() == 12) {
                    System.out.println("✓ PASS: Loaded from menu_default.txt");
                    testsPassed++;
                } else {
                    System.out.println("✗ FAIL: Expected 12 items, got " + menuManager.getJumlahItem());
                }
            } catch (Exception e) {
                System.out.println("✗ FAIL: " + e.getMessage());
                e.printStackTrace();
            }
            System.out.println();

            // Test 3: Fallback to hardcoded when no files (Priority 3)
            totalTests++;
            System.out.println("TEST 3: Fallback to hardcoded menu (Priority 3)");
            System.out.println("-".repeat(70));
            try {
                // Rename menu_default.txt temporarily
                File defaultFile = new File("data/menu_default.txt");
                File backup = new File("data/menu_default.txt.bak2");
                if (defaultFile.exists()) {
                    defaultFile.renameTo(backup);
                }

                System.out.println("(Simulating no menu files scenario...)");
                MenuManager menuManager = new MenuManager();

                if (menuManager.getJumlahItem() == 12) {
                    System.out.println("✓ PASS: Fallback to hardcoded menu works");
                    testsPassed++;
                } else {
                    System.out.println("✗ FAIL: Expected 12 items, got " + menuManager.getJumlahItem());
                }

                // Restore
                if (backup.exists()) {
                    backup.renameTo(defaultFile);
                }
            } catch (Exception e) {
                System.out.println("✗ FAIL: " + e.getMessage());
                e.printStackTrace();
            }
            System.out.println();

            // Test 4: Load newest file among multiple formats
            totalTests++;
            System.out.println("TEST 4: Load newest file among multiple formats");
            System.out.println("-".repeat(70));
            try {
                // Temporarily rename menu_default.txt to avoid interference
                File defaultFile = new File("data/menu_default.txt");
                File defaultBackup = new File("data/menu_default.txt.bak4");
                if (defaultFile.exists()) {
                    defaultFile.renameTo(defaultBackup);
                }

                // Create menu in TXT format
                MenuManager menu1 = new MenuManager(true);
                menu1.tambahMenuItem(new Makanan("TXT Item", 10000, "Test"));
                FileIOUtil.simpanMenu(menu1, "menu_test1", "TXT");

                Thread.sleep(100);

                // Create menu in CSV format (newer)
                MenuManager menu2 = new MenuManager(true);
                menu2.tambahMenuItem(new Makanan("CSV Item 1", 20000, "Test"));
                menu2.tambahMenuItem(new Makanan("CSV Item 2", 30000, "Test"));
                FileIOUtil.simpanMenu(menu2, "menu_test2", "CSV");

                Thread.sleep(100);

                // Create menu in JSON format (newest)
                MenuManager menu3 = new MenuManager(true);
                menu3.tambahMenuItem(new Makanan("JSON Item 1", 40000, "Test"));
                menu3.tambahMenuItem(new Makanan("JSON Item 2", 50000, "Test"));
                menu3.tambahMenuItem(new Makanan("JSON Item 3", 60000, "Test"));
                FileIOUtil.simpanMenu(menu3, "menu_test3", "JSON");

                // Load - should get JSON (newest)
                MenuManager menuManager = new MenuManager();

                if (menuManager.getJumlahItem() == 3) {
                    System.out.println("✓ PASS: Loaded newest file (JSON with 3 items)");
                    testsPassed++;
                } else {
                    System.out.println("✗ FAIL: Expected 3 items, got " + menuManager.getJumlahItem());
                }

                // Cleanup
                new File("data/menu_test1.txt").delete();
                new File("data/menu_test2.csv").delete();
                new File("data/menu_test3.json").delete();

                // Restore menu_default.txt
                if (defaultBackup.exists()) {
                    defaultBackup.renameTo(defaultFile);
                }
            } catch (Exception e) {
                System.out.println("✗ FAIL: " + e.getMessage());
                e.printStackTrace();
            }
            System.out.println();

            // Test 5: Skip test files (files starting with test_)
            totalTests++;
            System.out.println("TEST 5: Skip test files (test_*.txt)");
            System.out.println("-".repeat(70));
            try {
                // Create test file (should be skipped)
                MenuManager testMenu = new MenuManager(true);
                testMenu.tambahMenuItem(new Makanan("Should Skip", 99999, "Test"));
                FileIOUtil.simpanMenu(testMenu, "test_menu", "TXT");

                // Should load menu_default.txt instead
                MenuManager menuManager = new MenuManager();

                if (menuManager.getJumlahItem() == 12) {
                    System.out.println("✓ PASS: Skipped test_ file, loaded menu_default.txt");
                    testsPassed++;
                } else {
                    System.out.println("✗ FAIL: Should skip test files");
                }

                // Cleanup
                new File("data/test_menu.txt").delete();
            } catch (Exception e) {
                System.out.println("✗ FAIL: " + e.getMessage());
                e.printStackTrace();
            }
            System.out.println();

        } finally {
            // Restore original files
            restoreBackupFiles();
        }

        // Summary
        System.out.println("=".repeat(70));
        System.out.println("SMART MENU LOADING TEST RESULTS");
        System.out.println("=".repeat(70));
        System.out.println("Tests Passed: " + testsPassed + " / " + totalTests);
        System.out.println("Success Rate: " + (testsPassed * 100 / totalTests) + "%");
        System.out.println("=".repeat(70));

        if (testsPassed == totalTests) {
            System.out.println("\n✓✓✓ ALL TESTS PASSED - Smart menu loading works! ✓✓✓\n");
        } else {
            System.out.println("\n⚠ SOME TESTS FAILED - Please review errors above\n");
        }
    }

    private static void backupExistingFiles() {
        File defaultFile = new File("data/menu_default.txt");
        if (defaultFile.exists()) {
            defaultFile.renameTo(new File("data/menu_default.txt.backup_test"));
        }
    }

    private static void restoreBackupFiles() {
        File backup = new File("data/menu_default.txt.backup_test");
        if (backup.exists()) {
            backup.renameTo(new File("data/menu_default.txt"));
        }
    }
}
