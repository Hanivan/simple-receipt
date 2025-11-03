package com.restoran.util;

import java.util.Scanner;

/**
 * Class InputUtil - Utility untuk operasi input/parsing data
 * 
 * Berisi method untuk parsing input pengguna dan mengelola order array
 */
public class InputUtil {
    
    private static final String SEPARATOR = "=";

    /**
     * Mengambil input pesanan dari user dengan format: "Nama Menu = Jumlah"
     * @param scanner Scanner - Scanner object untuk input
     * @param nomorPesanan int - Nomor pesanan (1-4)
     * @return InputResult - Object berisi nama menu dan jumlah (atau null jika empty)
     *                      Throws IllegalArgumentException jika format tidak valid
     */
    public static InputResult getInputPesanan(Scanner scanner, int nomorPesanan) {
        System.out.print("Pesanan " + nomorPesanan + " (atau tekan Enter untuk selesai): ");
        String input = scanner.nextLine().trim();
        
        if (input.isEmpty()) {
            return null;
        }

        try {
            String[] parts = input.split(SEPARATOR);
            if (parts.length != 2) {
                throw new IllegalArgumentException("Format tidak valid, gunakan format: Nama Menu = Jumlah");
            }
            String namaMenu = parts[0].trim();
            String jumlahStr = parts[1].trim();
            
            if (jumlahStr.isEmpty()) {
                throw new IllegalArgumentException("Jumlah tidak boleh kosong");
            }
            
            int jumlah = Integer.parseInt(jumlahStr);
            if (jumlah <= 0) {
                throw new IllegalArgumentException("Jumlah harus lebih dari 0");
            }
            return new InputResult(namaMenu, jumlah);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Jumlah harus berupa angka");
        }
    }

    /**
     * Inner class untuk menyimpan hasil parsing input
     */
    public static class InputResult {
        public final String namaMenu;
        public final int jumlah;

        public InputResult(String namaMenu, int jumlah) {
            this.namaMenu = namaMenu;
            this.jumlah = jumlah;
        }
    }

    /**
     * Menampilkan instruksi form pemesanan
     */
    public static void tampilkanInstruksiForm() {
        System.out.println("\n>> FORM PEMESANAN");
        System.out.println("Masukkan pesanan Anda (maksimal 4 menu)");
        System.out.println("Format: Nama Menu = Jumlah");
        System.out.println("Contoh: Nasi Padang = 2\n");
    }
}
