package com.restoran.service;

import java.util.Scanner;

import com.restoran.model.MenuManager;
import com.restoran.model.MenuItem;
import com.restoran.model.Makanan;
import com.restoran.model.Minuman;
import com.restoran.util.InputUtil;
import com.restoran.util.UIUtil;

/**
 * Class MenuService - Service layer untuk operasi CRUD Menu
 *
 * Memisahkan business logic untuk manajemen menu dari Main.java
 * Mengikuti Service Pattern untuk clean code architecture
 *
 * Updated to use MenuManager and MenuItem OOP classes
 */
public class MenuService {

    /**
     * Menambahkan menu baru (owner feature)
     * Loop Structure: while loop untuk validasi input
     *
     * @param scanner Scanner - Scanner object untuk input
     * @param menuManager MenuManager - Menu manager instance
     */
    public static void tambahMenuBaru(Scanner scanner, MenuManager menuManager) {
        UIUtil.tampilkanHeaderOperasi("TAMBAH");

        // Input kategori PERTAMA (while loop + switch-case)
        String kategori = "";
        boolean validKategori = false;
        while (!validKategori) {
            System.out.print("Kategori (1=Makanan, 2=Minuman): ");
            String input = scanner.nextLine().trim();

            // Decision Structure: switch-case untuk kategori selection
            switch (input) {
                case "1":
                    kategori = "Makanan";
                    validKategori = true;
                    break;
                case "2":
                    kategori = "Minuman";
                    validKategori = true;
                    break;
                default:
                    System.out.println("[!] Pilihan tidak valid. Pilih 1 atau 2");
                    break;
            }
        }

        // Input nama menu
        System.out.print("Nama menu: ");
        String nama = scanner.nextLine().trim();

        if (nama.isEmpty()) {
            System.out.println("[!] Nama tidak boleh kosong");
            return;
        }

        // Input harga dengan validasi (while loop)
        double harga = 0;
        boolean validHarga = false;
        while (!validHarga) {
            System.out.print("Harga (Rp): ");
            try {
                String input = scanner.nextLine().trim();
                harga = Double.parseDouble(input);
                if (harga > 0) {
                    validHarga = true;
                } else {
                    System.out.println("[!] Harga harus lebih dari 0");
                }
            } catch (NumberFormatException e) {
                System.out.println("[!] Input harus berupa angka");
            }
        }

        // Input jenis (Makanan/Minuman specific)
        String jenis = "";
        if (kategori.equals("Makanan")) {
            System.out.print("Jenis Makanan (Nasi/Mie/Ayam/Lainnya): ");
            jenis = scanner.nextLine().trim();
        } else {
            System.out.print("Jenis Minuman (Dingin/Panas): ");
            jenis = scanner.nextLine().trim();
        }

        // Konfirmasi sebelum menambahkan
        System.out.printf("\nMenu baru: %s - Rp %,.0f (%s - %s)\n", nama, harga, kategori, jenis);
        if (InputUtil.konfirmasi(scanner, "Tambahkan menu ini?")) {
            // Create appropriate MenuItem subclass
            MenuItem newItem;
            if (kategori.equals("Makanan")) {
                newItem = new Makanan(nama, harga, jenis);
            } else {
                newItem = new Minuman(nama, harga, jenis);
            }
            menuManager.tambahMenuItem(newItem);
            System.out.println("\n[i] Menu berhasil ditambahkan!");
        } else {
            System.out.println("[!] Batal menambahkan menu");
        }
    }

    /**
     * Mengubah harga menu (owner feature)
     * Loop Structure: while loop untuk validasi input
     *
     * @param scanner Scanner - Scanner object untuk input
     * @param menuManager MenuManager - Menu manager instance
     */
    public static void ubahHargaMenu(Scanner scanner, MenuManager menuManager) {
        UIUtil.tampilkanHeaderOperasi("UBAH");
        menuManager.tampilkanSemuaMenu();

        // Input index dengan validasi
        int index = -1;
        boolean validIndex = false;
        while (!validIndex) {
            System.out.print("\nPilih nomor menu [0-" + (menuManager.getJumlahItem() - 1) + "]: ");
            try {
                String input = scanner.nextLine().trim();
                index = Integer.parseInt(input);
                if (index >= 0 && index < menuManager.getJumlahItem()) {
                    validIndex = true;
                } else {
                    System.out.println("[!] Nomor tidak valid");
                }
            } catch (NumberFormatException e) {
                System.out.println("[!] Input harus berupa angka");
            }
        }

        // Input harga baru dengan validasi
        double hargaBaru = 0;
        boolean validHarga = false;
        while (!validHarga) {
            System.out.print("Harga baru (Rp): ");
            try {
                String input = scanner.nextLine().trim();
                hargaBaru = Double.parseDouble(input);
                if (hargaBaru > 0) {
                    validHarga = true;
                } else {
                    System.out.println("[!] Harga harus lebih dari 0");
                }
            } catch (NumberFormatException e) {
                System.out.println("[!] Input harus berupa angka");
            }
        }

        // Konfirmasi sebelum mengubah
        if (InputUtil.konfirmasi(scanner, "Ubah harga menu ini?")) {
            MenuItem item = menuManager.getMenuItem(index);
            if (item != null) {
                item.setHarga(hargaBaru);
                System.out.println("\n[i] Harga berhasil diubah!");
            }
        } else {
            System.out.println("[!] Batal mengubah harga");
        }
    }

    /**
     * Menghapus menu (owner feature)
     * Loop Structure: while loop untuk validasi input
     *
     * @param scanner Scanner - Scanner object untuk input
     * @param menuManager MenuManager - Menu manager instance
     */
    public static void hapusMenu(Scanner scanner, MenuManager menuManager) {
        UIUtil.tampilkanHeaderOperasi("HAPUS");
        menuManager.tampilkanSemuaMenu();

        // Input index dengan validasi
        int index = -1;
        boolean validIndex = false;
        while (!validIndex) {
            System.out.print("\nPilih nomor menu yang akan dihapus [0-" + (menuManager.getJumlahItem() - 1) + "]: ");
            try {
                String input = scanner.nextLine().trim();
                index = Integer.parseInt(input);
                if (index >= 0 && index < menuManager.getJumlahItem()) {
                    validIndex = true;
                } else {
                    System.out.println("[!] Nomor tidak valid");
                }
            } catch (NumberFormatException e) {
                System.out.println("[!] Input harus berupa angka");
            }
        }

        // Konfirmasi sebelum menghapus (critical operation)
        if (InputUtil.konfirmasi(scanner, "YAKIN ingin menghapus menu ini?")) {
            if (menuManager.hapusMenuItem(index)) {
                System.out.println("\n[i] Menu berhasil dihapus!");
            } else {
                System.out.println("[!] Gagal menghapus menu");
            }
        } else {
            System.out.println("[!] Batal menghapus menu");
        }
    }
}
