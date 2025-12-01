package com.restoran.util;

import java.util.Scanner;
import com.restoran.exception.OrderCancelledException;
import com.restoran.model.MenuManager;
import com.restoran.model.MenuItem;

/**
 * Class InputUtil - Utility untuk operasi input/parsing data
 * 
 * Berisi method untuk parsing input pengguna dan mengelola order array
 */
public class InputUtil {

    // ==================== CONSTANTS ====================
    // Konstanta untuk parsing dan keywords (menghindari magic strings)
    private static final String SEPARATOR = "=";
    private static final String KEYWORD_SELESAI = "selesai";
    private static final String KEYWORD_BATAL = "batal";

    /**
     * Mengambil input pesanan dari user dengan format fleksibel
     * Supports: "1 = 2" (nomor), "F001 = 2" (kode), "Nasi Goreng = 2" (nama)
     *
     * @param scanner Scanner - Scanner object untuk input
     * @param nomorPesanan int - Nomor pesanan
     * @param menuManager MenuManager - Menu manager untuk lookup menu
     * @return InputResult - Object berisi nama menu dan jumlah (atau null jika selesai/tab)
     * @throws IllegalArgumentException jika format tidak valid
     * @throws OrderCancelledException jika user membatalkan pesanan
     */
    public static InputResult getInputPesanan(Scanner scanner, int nomorPesanan, MenuManager menuManager) throws OrderCancelledException {
        String tipInput = menuManager.isTampilkanKode() ?
                "(nomor/kode/nama)" : "(nomor/nama)";

        System.out.print("Pesanan " + nomorPesanan + " " + tipInput +
                " atau ketik '" + KEYWORD_SELESAI + "' / '--kode': ");
        String input = scanner.nextLine().trim();

        // Check for empty input - ask again
        if (input.isEmpty()) {
            throw new IllegalArgumentException("Input tidak boleh kosong. Ketik 'selesai' jika ingin menyelesaikan atau 'batal' untuk membatalkan.");
        }

        // Check for "selesai" keyword (case-insensitive)
        if (input.equalsIgnoreCase(KEYWORD_SELESAI)) {
            return null;
        }

        // Check for "batal" keyword (case-insensitive)
        if (input.equalsIgnoreCase(KEYWORD_BATAL)) {
            throw new OrderCancelledException();
        }

        // Check for "--kode" command to toggle menu code display
        if (input.equalsIgnoreCase("--kode")) {
            menuManager.toggleTampilkanKode();
            String status = menuManager.isTampilkanKode() ? "DITAMPILKAN" : "DISEMBUNYIKAN";
            System.out.println("\nKode menu " + status);
            System.out.println("Silakan lihat menu di atas untuk melihat perubahannya.\n");
            // Return special marker to indicate --kode was pressed (handled by caller)
            throw new IllegalArgumentException("TAB_TOGGLE");
        }

        String menuInput;
        int jumlah;

        // Check if input contains "=" (old format: [menu] = [jumlah])
        if (input.contains(SEPARATOR)) {
            // OLD FORMAT: Parse as [menu] = [jumlah]
            try {
                String[] parts = input.split(SEPARATOR);
                if (parts.length != 2) {
                    throw new IllegalArgumentException("Format tidak valid, gunakan: [menu] = [jumlah]");
                }
                menuInput = parts[0].trim();
                String jumlahStr = parts[1].trim();

                if (jumlahStr.isEmpty()) {
                    throw new IllegalArgumentException("Jumlah tidak boleh kosong");
                }

                jumlah = Integer.parseInt(jumlahStr);
                if (jumlah <= 0) {
                    throw new IllegalArgumentException("Jumlah harus lebih dari 0");
                }
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("Jumlah harus berupa angka");
            }
        } else {
            // NEW FORMAT: Input is menu only, ask for quantity separately
            menuInput = input;

            // Ask for quantity
            System.out.print("Jumlah: ");
            String jumlahStr = scanner.nextLine().trim();

            try {
                jumlah = Integer.parseInt(jumlahStr);
                if (jumlah <= 0) {
                    throw new IllegalArgumentException("Jumlah harus lebih dari 0");
                }
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("Jumlah harus berupa angka");
            }
        }

        // Use flexible menu selection (auto-detect type)
        MenuItem menu = pilihMenuFleksibel(menuInput, menuManager);
        if (menu == null) {
            throw new IllegalArgumentException("Menu '" + menuInput + "' tidak ditemukan");
        }

        return new InputResult(menu.getNama(), jumlah);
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
        System.out.println("Masukkan pesanan Anda (tidak terbatas)");
        System.out.println("Format: Nama Menu = Jumlah");
        System.out.println("Contoh: Nasi Padang = 2");
        System.out.println("Ketik 'batal' untuk membatalkan pesanan");
    }

    /**
     * Mendapatkan keyword untuk menyelesaikan pesanan
     * @return String - Keyword "selesai"
     */
    public static String getKeywordSelesai() {
        return KEYWORD_SELESAI;
    }

    /**
     * Konfirmasi aksi dari user (Ya/Tidak)
     * Loop Structure: do-while loop untuk validasi input
     * Akan terus meminta input sampai user memasukkan "Ya" atau "Tidak"
     *
     * @param scanner Scanner - Scanner object untuk input
     * @param pesan String - Pesan konfirmasi
     * @return boolean - true jika Ya, false jika Tidak
     */
    public static boolean konfirmasi(Scanner scanner, String pesan) {
        String input;
        boolean valid;

        // Loop Structure: do-while loop - loop minimal 1 kali, validasi di akhir
        do {
            System.out.print(pesan + " (Ya/Tidak): ");
            input = scanner.nextLine().trim();
        
            valid = input.equalsIgnoreCase("Ya") ||
                    input.equalsIgnoreCase("Y") ||
                    input.equalsIgnoreCase("Tidak") ||
                    input.equalsIgnoreCase("T");
        
            if (!valid) {
                System.out.println("[!] Input tidak valid. Harap ketik 'Ya'/'Y' atau 'Tidak'/'T'.");
            }
        } while (!valid);
        

        return input.equalsIgnoreCase("Ya") || input.equalsIgnoreCase("Y");
    }

    /**
     * Generic menu selection dengan validasi range
     * Loop Structure: while loop untuk retry pada invalid input
     *
     * @param scanner Scanner - Scanner object untuk input
     * @param min int - Nilai minimum yang valid
     * @param max int - Nilai maksimum yang valid
     * @param prompt String - Pesan prompt untuk user
     * @return int - Pilihan user yang sudah tervalidasi
     */
    public static int pilihMenu(Scanner scanner, int min, int max, String prompt) {
        int pilihan = -1;
        boolean valid = false;

        // Loop Structure: while loop untuk validasi input
        while (!valid) {
            System.out.print(prompt);
            try {
                String input = scanner.nextLine().trim();
                pilihan = Integer.parseInt(input);

                if (pilihan >= min && pilihan <= max) {
                    valid = true;
                } else {
                    System.out.println("[!] Pilihan harus antara " + min + "-" + max);
                }
            } catch (NumberFormatException e) {
                System.out.println("[!] Input harus berupa angka");
            }
        }

        return pilihan;
    }

    /**
     * Unified input handler untuk memilih menu dengan fleksibel
     * Auto-detect input type: number (1-N), kode (F001, B001), atau name
     * Loop Structure: Uses decision structures (if-else) for auto-detection
     *
     * @param input String - Input dari user (bisa nomor, kode, atau nama)
     * @param menuManager MenuManager - Menu manager untuk lookup
     * @return MenuItem - Menu object jika ditemukan, null jika tidak
     */
    public static MenuItem pilihMenuFleksibel(String input, MenuManager menuManager) {
        if (input == null || input.trim().isEmpty()) {
            return null;
        }

        input = input.trim();

        // Decision Structure: Try parse sebagai nomor (1-based)
        try {
            int nomor = Integer.parseInt(input);
            return menuManager.cariMenuByNomor(nomor);  // cariMenuByNomor handles 1-based indexing
        } catch (NumberFormatException e) {
            // Not a number, continue to next check
        }

        // Decision Structure: Try sebagai menu code (F001, B001, etc.)
        // Pattern: [F|B][0-9]{3}
        if (input.matches("[FB]\\d{3}")) {
            MenuItem menu = menuManager.cariMenuByKode(input.toUpperCase());
            if (menu != null) return menu;
        }

        // Decision Structure: Try sebagai menu name (case-insensitive)
        return menuManager.cariMenuItem(input);
    }
}
