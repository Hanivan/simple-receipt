package com.restoran.app;

import java.util.Scanner;

import com.restoran.util.BillingUtil;
import com.restoran.util.InputUtil;
import com.restoran.util.OrderUtil;
import com.restoran.util.ScenarioUtil;
import com.restoran.util.UIUtil;

/**
 * Class Main - Aplikasi Pemesanan Restoran
 *
 * DATA TYPES & STRUCTURES USED:
 * 1. Array (Menu[], String[], int[]) - Fixed-size collection untuk menyimpan
 * data
 * 2. Primitive types (double, int) - Tipe data dasar untuk angka
 * 3. Object types (String, Menu, Scanner) - Tipe data reference/object
 * 4. Constants (final) - Nilai tetap yang tidak berubah
 *
 * DESIGN DECISION:
 * - Array digunakan karena ukuran data tetap (max 4 pesanan, 12 menu)
 * - Lebih sederhana dan efisien untuk data dengan ukuran tetap
 * - Sesuai dengan requirement tanpa menggunakan loop/pengulangan
 */
public class Main {
    // ==================== KONSTANTA ====================
    private static final int MAX_PESANAN = 4;

    // Method utama
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        UIUtil.tampilkanHeader("SELAMAT DATANG DI RESTORAN KAMI");
        Menu.tampilkanDaftarMenu();
        UIUtil.tampilkanMenuUtama();

        String pilihan = scanner.nextLine().trim();

        if (pilihan.equals("1")) {
            inputInteraktif(scanner);
        } else if (pilihan.equals("2")) {
            jalankanSkenarioDemo();
        } else {
            System.out.println("\nMenjalankan mode demo...");
            jalankanSkenarioDemo();
        }

        scanner.close();
    }

    // ==================== ORDER PROCESSING ====================
    /**
     * Memproses pesanan dari input user
     * Data Structure: Parallel Arrays
     * - namaPesanan[i] berisi String nama menu
     * - jumlahPesanan[i] berisi int quantity
     * - pesanan[i] akan berisi Menu object hasil pencarian
     * - jumlah[i] akan berisi quantity final (setelah merge duplicate)
     *
     * Pattern: Input Array → Processing → Output Array
     * Decision Structure: Sequential if statements (no loops per requirement)
     *
     * @param namaPesanan   String[] - Array nama menu yang dipesan
     * @param jumlahPesanan int[] - Array jumlah untuk setiap menu
     * @param totalItem     int - Jumlah item yang valid di array
     *                      Data Type: String[], int[] (parallel arrays), int
     *                      (counter)
     */
    private static void prosesPesanan(String[] namaPesanan, int[] jumlahPesanan, int totalItem) {
        // Data Type: Array initialization dengan fixed size (MAX_PESANAN)
        // Array of objects: default value = null untuk object references
        // Array of primitives: default value = 0 untuk int
        Menu[] pesanan = new Menu[MAX_PESANAN]; // Array of objects (initially all null)
        int[] jumlah = new int[MAX_PESANAN]; // Array of primitives (initially all 0)

        System.out.println("\n>> MEMPROSES PESANAN...\n");

        // Proses setiap item menggunakan conditional statements (bukan loop)
        // Decision Structure: if dengan comparison operator untuk boundary check
        // Data Type: int comparison (totalItem >= n) returns boolean
        if (totalItem >= 1)
            prosesSatuItem(namaPesanan[0], jumlahPesanan[0], pesanan, jumlah);
        if (totalItem >= 2)
            prosesSatuItem(namaPesanan[1], jumlahPesanan[1], pesanan, jumlah);
        if (totalItem >= 3)
            prosesSatuItem(namaPesanan[2], jumlahPesanan[2], pesanan, jumlah);
        if (totalItem >= 4)
            prosesSatuItem(namaPesanan[3], jumlahPesanan[3], pesanan, jumlah);

        // Cetak struk menggunakan BillingUtil
        BillingUtil.cetakStrukPesanan(pesanan, jumlah);
    }

    private static void prosesSatuItem(String namaMenu, int qty, Menu[] pesanan, int[] jumlah) {
        OrderUtil.tambahkanItemKePesanan(namaMenu, qty, pesanan, jumlah);
    }

    // Method untuk input interaktif dari pengguna
    private static void inputInteraktif(Scanner scanner) {
        String[] namaPesanan = new String[MAX_PESANAN];
        int[] jumlahPesanan = new int[MAX_PESANAN];
        int totalItem = 0;

        InputUtil.tampilkanInstruksiForm();

        InputUtil.InputResult result1 = getInputPesanan(scanner, 1);
        if (result1 != null) {
            namaPesanan[0] = result1.namaMenu;
            jumlahPesanan[0] = result1.jumlah;
            totalItem++;

            if (totalItem < MAX_PESANAN) {
                InputUtil.InputResult result2 = getInputPesanan(scanner, 2);
                if (result2 != null) {
                    namaPesanan[1] = result2.namaMenu;
                    jumlahPesanan[1] = result2.jumlah;
                    totalItem++;

                    if (totalItem < MAX_PESANAN) {
                        InputUtil.InputResult result3 = getInputPesanan(scanner, 3);
                        if (result3 != null) {
                            namaPesanan[2] = result3.namaMenu;
                            jumlahPesanan[2] = result3.jumlah;
                            totalItem++;

                            if (totalItem < MAX_PESANAN) {
                                InputUtil.InputResult result4 = getInputPesanan(scanner, 4);
                                if (result4 != null) {
                                    namaPesanan[3] = result4.namaMenu;
                                    jumlahPesanan[3] = result4.jumlah;
                                    totalItem++;
                                }
                            }
                        }
                    }
                }
            }
        }

        if (totalItem > 0) {
            prosesPesanan(namaPesanan, jumlahPesanan, totalItem);
        } else {
            System.out.println("\nTidak ada pesanan yang dimasukkan.");
        }
    }

    // Method helper untuk mendapatkan input dengan retry jika format invalid atau menu tidak ditemukan
    private static InputUtil.InputResult getInputPesanan(Scanner scanner, int nomorPesanan) {
        while (true) {
            try {
                InputUtil.InputResult result = InputUtil.getInputPesanan(scanner, nomorPesanan);
                
                // Validasi menu exists jika result tidak null
                if (result != null && Menu.cariMenu(result.namaMenu) == null) {
                    System.out.println("! Menu '" + result.namaMenu + "' tidak ditemukan!");
                    continue;
                }
                
                return result;
            } catch (IllegalArgumentException e) {
                System.out.println("! " + e.getMessage());
            } catch (java.util.NoSuchElementException e) {
                return null;
            }
        }
    }

    // Method untuk menjalankan skenario demo
    private static void jalankanSkenarioDemo() {
        ScenarioUtil.tampilkanHeaderScenario(1, ScenarioUtil.Scenario1.JUDUL, ScenarioUtil.Scenario1.DESKRIPSI);
        prosesPesanan(ScenarioUtil.Scenario1.PESANAN, ScenarioUtil.Scenario1.JUMLAH, ScenarioUtil.Scenario1.TOTAL_ITEM);

        ScenarioUtil.tampilkanHeaderScenario(2, ScenarioUtil.Scenario2.JUDUL, ScenarioUtil.Scenario2.DESKRIPSI);
        prosesPesanan(ScenarioUtil.Scenario2.PESANAN, ScenarioUtil.Scenario2.JUMLAH, ScenarioUtil.Scenario2.TOTAL_ITEM);

        ScenarioUtil.tampilkanHeaderScenario(3, ScenarioUtil.Scenario3.JUDUL, ScenarioUtil.Scenario3.DESKRIPSI);
        prosesPesanan(ScenarioUtil.Scenario3.PESANAN, ScenarioUtil.Scenario3.JUMLAH, ScenarioUtil.Scenario3.TOTAL_ITEM);

        ScenarioUtil.tampilkanHeaderScenario(4, ScenarioUtil.Scenario4.JUDUL, ScenarioUtil.Scenario4.DESKRIPSI);
        prosesPesanan(ScenarioUtil.Scenario4.PESANAN, ScenarioUtil.Scenario4.JUMLAH, ScenarioUtil.Scenario4.TOTAL_ITEM);
    }
}
