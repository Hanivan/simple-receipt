package com.restoran.service;

import java.util.Scanner;

import com.restoran.app.Menu;
import com.restoran.util.BillingUtil;
import com.restoran.util.OrderUtil;

/**
 * Class OrderService - Service layer untuk operasi pemesanan
 *
 * Memisahkan business logic untuk order processing dari Main.java
 * Mengikuti Service Pattern untuk clean code architecture
 */
public class OrderService {

    /**
     * Memproses satu item pesanan dan menambahkannya ke array pesanan
     *
     * @param namaMenu String - Nama menu yang dipesan
     * @param qty      int - Jumlah item
     * @param pesanan  Menu[] - Array pesanan (akan dimodifikasi)
     * @param jumlah   int[] - Array jumlah (akan dimodifikasi)
     */
    public static void prosesSatuItem(String namaMenu, int qty, Menu[] pesanan, int[] jumlah) {
        OrderUtil.tambahkanItemKePesanan(namaMenu, qty, pesanan, jumlah);
    }

    /**
     * Aplikasi promo BOGO (Buy One Get One) untuk minuman
     * Jika total minuman > THRESHOLD_PROMO_MINUMAN, user dapat memilih 1 minuman
     * gratis
     *
     * @param pesanan    Menu[] - Array pesanan
     * @param jumlah     int[] - Array jumlah
     * @param isDemoMode boolean - True jika mode demo (auto-select first beverage)
     * @param scanner    Scanner - Scanner object untuk input (null jika demo mode)
     * @return Menu - Menu yang dipilih untuk BOGO (null jika tidak ada promo)
     */
    public static Menu aplikasiPromoBOGO(Menu[] pesanan, int[] jumlah, boolean isDemoMode, Scanner scanner) {
        // Calculate beverages total
        double totalMinuman = 0;
        int countMinuman = 0;

        // Loop: Calculate beverages total and count
        for (int i = 0; i < pesanan.length; i++) {
            if (pesanan[i] != null && pesanan[i].getKategori().equals(Menu.KATEGORI_MINUMAN)) {
                totalMinuman += pesanan[i].getHarga() * jumlah[i];
                countMinuman++;
            }
        }

        // Check if qualifies for BOGO
        if (totalMinuman > BillingUtil.THRESHOLD_PROMO_MINUMAN && countMinuman > 0) {
            System.out.println("\n=== PROMO BOGO ===");
            System.out.printf("Selamat! Total minuman Anda melebihi Rp %,.0f\n",
                    BillingUtil.THRESHOLD_PROMO_MINUMAN);
            System.out.println("Anda berhak mendapat 1 minuman GRATIS!");
            System.out.println();

            // Show available beverages from menu
            System.out.println("Pilih minuman gratis Anda:");
            Menu[] daftarMenu = Menu.getDaftarMenu();
            int nomorMinuman = 1;

            // Loop: Display beverages with numbers
            for (int i = 0; i < daftarMenu.length; i++) {
                if (daftarMenu[i].getKategori().equals(Menu.KATEGORI_MINUMAN)) {
                    System.out.printf("%d. %s (Rp %,.0f)\n",
                            nomorMinuman, daftarMenu[i].getNama(), daftarMenu[i].getHarga());
                    nomorMinuman++;
                }
            }

            // Get user choice with validation (or auto-select in demo mode)
            int pilihan;
            if (isDemoMode) {
                // Demo mode: automatically select first beverage
                pilihan = 1;
                System.out.println("\n[DEMO MODE] Auto-selecting: 1");
            } else {
                // Interactive mode: ask user
                System.out.print("\nPilih nomor minuman gratis (1-" + (nomorMinuman - 1) + "): ");
                try {
                    String input = scanner.nextLine().trim();
                    pilihan = Integer.parseInt(input);
                } catch (NumberFormatException e) {
                    System.out.println("\n! Input tidak valid. Promo BOGO dibatalkan.");
                    return null;
                }
            }

            // Process the selection
            if (pilihan >= 1 && pilihan < nomorMinuman) {
                // Find the selected beverage
                int currentNumber = 1;
                for (int i = 0; i < daftarMenu.length; i++) {
                    if (daftarMenu[i].getKategori().equals(Menu.KATEGORI_MINUMAN)) {
                        if (currentNumber == pilihan) {
                            // Add free beverage to order
                            Menu selectedBeverage = daftarMenu[i];
                            OrderUtil.tambahkanItemKePesanan(selectedBeverage.getNama(), 1, pesanan, jumlah);
                            System.out.println("\nMinuman gratis ditambahkan: " + selectedBeverage.getNama());
                            System.out.println();
                            return selectedBeverage;  // Return the selected beverage
                        }
                        currentNumber++;
                    }
                }
            } else {
                System.out.println("\n! Pilihan tidak valid. Promo BOGO dibatalkan.");
            }

            System.out.println();
        }

        return null;  // No BOGO promo applied
    }
}
