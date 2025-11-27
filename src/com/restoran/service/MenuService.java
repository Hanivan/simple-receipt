package com.restoran.service;

import java.util.Scanner;

import com.restoran.app.Menu;
import com.restoran.util.InputUtil;
import com.restoran.util.UIUtil;

/**
 * Class MenuService - Service layer untuk operasi CRUD Menu
 *
 * Memisahkan business logic untuk manajemen menu dari Main.java
 * Mengikuti Service Pattern untuk clean code architecture
 */
public class MenuService {

    /**
     * Menambahkan menu baru (owner feature)
     * Loop Structure: while loop untuk validasi input
     *
     * @param scanner Scanner - Scanner object untuk input
     */
    public static void tambahMenuBaru(Scanner scanner) {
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
                    kategori = Menu.KATEGORI_MAKANAN;
                    validKategori = true;
                    break;
                case "2":
                    kategori = Menu.KATEGORI_MINUMAN;
                    validKategori = true;
                    break;
                default:
                    System.out.println("! Pilihan tidak valid. Pilih 1 atau 2");
                    break;
            }
        }

        // Input nama menu
        System.out.print("Nama menu: ");
        String nama = scanner.nextLine().trim();

        if (nama.isEmpty()) {
            System.out.println("! Nama tidak boleh kosong");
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
                    System.out.println("! Harga harus lebih dari 0");
                }
            } catch (NumberFormatException e) {
                System.out.println("! Input harus berupa angka");
            }
        }

        // Konfirmasi sebelum menambahkan (do-while loop di dalam konfirmasi)
        System.out.printf("\nMenu baru: %s - Rp %,.0f (%s)\n", nama, harga, kategori);
        if (InputUtil.konfirmasi(scanner, "Tambahkan menu ini?")) {
            Menu.tambahMenu(nama, harga, kategori);
        } else {
            System.out.println("! Batal menambahkan menu");
        }
    }

    /**
     * Mengubah harga menu (owner feature)
     * Loop Structure: while loop untuk validasi input
     *
     * @param scanner Scanner - Scanner object untuk input
     */
    public static void ubahHargaMenu(Scanner scanner) {
        UIUtil.tampilkanHeaderOperasi("UBAH");
        Menu.tampilkanMenuDenganNomor();

        // Input index dengan validasi
        int index = -1;
        boolean validIndex = false;
        while (!validIndex) {
            System.out.print("\nPilih nomor menu [0-" + (Menu.getJumlahMenu() - 1) + "]: ");
            try {
                String input = scanner.nextLine().trim();
                index = Integer.parseInt(input);
                if (index >= 0 && index < Menu.getJumlahMenu()) {
                    validIndex = true;
                } else {
                    System.out.println("! Nomor tidak valid");
                }
            } catch (NumberFormatException e) {
                System.out.println("! Input harus berupa angka");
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
                    System.out.println("! Harga harus lebih dari 0");
                }
            } catch (NumberFormatException e) {
                System.out.println("! Input harus berupa angka");
            }
        }

        // Konfirmasi sebelum mengubah
        if (InputUtil.konfirmasi(scanner, "Ubah harga menu ini?")) {
            Menu.ubahHarga(index, hargaBaru);
        } else {
            System.out.println("! Batal mengubah harga");
        }
    }

    /**
     * Menghapus menu (owner feature)
     * Loop Structure: while loop untuk validasi input
     *
     * @param scanner Scanner - Scanner object untuk input
     */
    public static void hapusMenu(Scanner scanner) {
        UIUtil.tampilkanHeaderOperasi("HAPUS");
        Menu.tampilkanMenuDenganNomor();

        // Input index dengan validasi
        int index = -1;
        boolean validIndex = false;
        while (!validIndex) {
            System.out.print("\nPilih nomor menu yang akan dihapus [0-" + (Menu.getJumlahMenu() - 1) + "]: ");
            try {
                String input = scanner.nextLine().trim();
                index = Integer.parseInt(input);
                if (index >= 0 && index < Menu.getJumlahMenu()) {
                    validIndex = true;
                } else {
                    System.out.println("! Nomor tidak valid");
                }
            } catch (NumberFormatException e) {
                System.out.println("! Input harus berupa angka");
            }
        }

        // Konfirmasi sebelum menghapus (critical operation)
        if (InputUtil.konfirmasi(scanner, "YAKIN ingin menghapus menu ini?")) {
            Menu.hapusMenu(index);
        } else {
            System.out.println("! Batal menghapus menu");
        }
    }
}
