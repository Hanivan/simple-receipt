package com.restoran.service;

import java.util.Scanner;
import java.util.ArrayList;

import com.restoran.model.MenuManager;
import com.restoran.model.MenuItem;
import com.restoran.model.Pesanan;
import com.restoran.model.Minuman;
import com.restoran.util.BillingUtil;

/**
 * Class OrderService - Service layer untuk operasi pemesanan
 *
 * Memisahkan business logic untuk order processing dari Main.java
 * Mengikuti Service Pattern untuk clean code architecture
 *
 * Updated to use Pesanan and MenuManager OOP classes
 */
public class OrderService {

    /**
     * Memproses satu item pesanan dan menambahkannya ke Pesanan object
     *
     * @param namaMenu String - Nama menu yang dipesan
     * @param qty      int - Jumlah item
     * @param pesanan  Pesanan - Pesanan object (akan dimodifikasi)
     * @param menuManager MenuManager - Menu manager untuk mencari menu
     */
    public static void prosesSatuItem(String namaMenu, int qty, Pesanan pesanan, MenuManager menuManager) {
        MenuItem menu = menuManager.cariMenuItem(namaMenu);
        if (menu != null) {
            pesanan.tambahItem(menu, qty);
            System.out.printf("[+] %s (x%d) ditambahkan ke pesanan\n", menu.getNama(), qty);
        } else {
            System.out.printf("[!] Menu '%s' tidak ditemukan!\n", namaMenu);
        }
    }

    /**
     * Aplikasi promo BOGO (Buy One Get One) untuk minuman
     * Jika total minuman > THRESHOLD_PROMO_MINUMAN, user dapat memilih 1 minuman
     * gratis
     *
     * @param pesanan    Pesanan - Pesanan object
     * @param menuManager MenuManager - Menu manager
     * @param isDemoMode boolean - True jika mode demo (auto-select first beverage)
     * @param scanner    Scanner - Scanner object untuk input (null jika demo mode)
     * @return MenuItem - Menu yang dipilih untuk BOGO (null jika tidak ada promo)
     */
    public static MenuItem aplikasiPromoBOGO(Pesanan pesanan, MenuManager menuManager, boolean isDemoMode, Scanner scanner) {
        // Calculate beverages total
        double totalMinuman = pesanan.hitungTotalMinuman();
        ArrayList<MenuItem> daftarMinuman = menuManager.getMenuByKategori("Minuman");

        // Check if qualifies for BOGO
        if (totalMinuman > BillingUtil.THRESHOLD_PROMO_MINUMAN && daftarMinuman.size() > 0) {
            System.out.println("\n=== PROMO BOGO ===");
            System.out.printf("Selamat! Total minuman Anda melebihi Rp %,.0f\n",
                    BillingUtil.THRESHOLD_PROMO_MINUMAN);
            System.out.println("Anda berhak mendapat 1 minuman GRATIS!");
            System.out.println();

            // Show available beverages from menu
            System.out.println("Pilih minuman gratis Anda:");
            int nomorMinuman = 1;

            // Loop: Display beverages with numbers
            for (MenuItem item : daftarMinuman) {
                System.out.printf("%d. %s (Rp %,.0f)\n",
                        nomorMinuman, item.getNama(), item.getHarga());
                nomorMinuman++;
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
                    System.out.println("\n[!] Input tidak valid. Promo BOGO dibatalkan.");
                    return null;
                }
            }

            // Process the selection
            if (pilihan >= 1 && pilihan < nomorMinuman) {
                MenuItem selectedBeverage = daftarMinuman.get(pilihan - 1);
                pesanan.tambahItem(selectedBeverage, 1);
                System.out.println("\nMinuman gratis ditambahkan: " + selectedBeverage.getNama());
                System.out.println();
                return selectedBeverage;  // Return the selected beverage
            } else {
                System.out.println("\n[!] Pilihan tidak valid. Promo BOGO dibatalkan.");
            }

            System.out.println();
        }

        return null;  // No BOGO promo applied
    }
}
