package com.restoran.util;

/**
 * Class UIUtil - Utility untuk operasi UI/Display
 * 
 * Berisi semua method yang berhubungan dengan tampilan/display
 * seperti menampilkan header, garis pemisah, dan centering text
 */
public class UIUtil {

    private static final int STANDARD_WIDTH = 65;

    /**
     * Menampilkan garis pemisah
     * Data Type: String (immutable)
     */
    public static void tampilkanGarisPemisah() {
        System.out.println("=".repeat(STANDARD_WIDTH));
    }

    /**
     * Menampilkan header dengan format tertentu
     * 
     * @param judul String - Judul yang akan ditampilkan di header
     *              Data Type: String (object reference)
     */
    public static void tampilkanHeader(String judul) {
        tampilkanGarisPemisah();
        System.out.println(centerText(judul, STANDARD_WIDTH));
        tampilkanGarisPemisah();
    }

    /**
     * Membuat teks menjadi center-aligned
     * 
     * @param text  String - Teks yang akan di-center
     * @param width int - Lebar total untuk centering
     * @return String - Teks yang sudah di-center dengan padding
     *         Data Type: String (immutable), int (primitive)
     */
    public static String centerText(String text, int width) {
        int padding = (width - text.length()) / 2;
        return " ".repeat(padding) + text;
    }

    /**
     * Menampilkan garis pemisah kecil
     */
    public static void tampilkanGarisPemisahKecil() {
        System.out.println("-".repeat(STANDARD_WIDTH));
    }

    /**
     * Menampilkan menu utama untuk pemilihan mode
     */
    public static void tampilkanMenuUtama() {
        System.out.println("\n");
        tampilkanGarisPemisah();
        System.out.println(centerText("MENU UTAMA", STANDARD_WIDTH));
        tampilkanGarisPemisah();
        System.out.println("\nSilakan pilih peran Anda:");
        System.out.println("1. Mode Pelanggan    - Pesan makanan dan minuman");
        System.out.println("2. Mode Pemilik      - Kelola menu restoran (CRUD)");
        System.out.println("3. Demo Skenario     - Lihat contoh pemesanan otomatis");
        System.out.println("4. Keluar            - Exit aplikasi");
        System.out.println("\nTip: Mode Pelanggan mendukung input fleksibel (nomor/nama/kode)");
        System.out.print("\nPilihan Anda (1-4): ");
    }

    /**
     * Menampilkan menu pemilik untuk operasi CRUD
     */
    public static void tampilkanMenuPemilik() {
        System.out.println("\n");
        tampilkanGarisPemisah();
        System.out.println(centerText("MODE PEMILIK - KELOLA MENU", STANDARD_WIDTH));
        tampilkanGarisPemisah();
        System.out.println("\nOperasi yang tersedia:");
        System.out.println("1. Tambah Menu Baru       - Menambahkan item menu baru");
        System.out.println("2. Ubah Harga Menu        - Mengubah harga menu yang ada");
        System.out.println("3. Hapus Menu             - Menghapus menu dari daftar");
        System.out.println("4. Lihat Daftar Menu      - Menampilkan semua menu");
        System.out.println("5. Kembali ke Menu Utama  - Kembali ke pilihan peran");
        System.out.print("\nPilihan Anda (1-5): ");
    }

    /**
     * Menampilkan header untuk operasi tertentu
     *
     * @param operasi String - Nama operasi (Add/Edit/Delete)
     */
    public static void tampilkanHeaderOperasi(String operasi) {
        System.out.println("\n");
        tampilkanGarisPemisah();

        // Header for different operations
        String judul;
        switch (operasi.toUpperCase()) {
            case "TAMBAH":
            case "ADD":
                judul = "TAMBAH MENU BARU";
                break;
            case "UBAH":
            case "EDIT":
                judul = "UBAH HARGA MENU";
                break;
            case "HAPUS":
            case "DELETE":
                judul = "HAPUS MENU";
                break;
            case "LIHAT":
            case "VIEW":
                judul = "DAFTAR MENU";
                break;
            default:
                judul = operasi.toUpperCase();
                break;
        }

        System.out.println(centerText(judul, STANDARD_WIDTH));
        tampilkanGarisPemisah();
    }

    /**
     * Menampilkan pesan sukses dengan visual indicator
     *
     * @param pesan String - Pesan yang akan ditampilkan
     */
    public static void tampilkanPesanSukses(String pesan) {
        System.out.println("\n" + pesan);
    }

    /**
     * Menampilkan pesan error dengan visual indicator
     *
     * @param pesan String - Pesan error yang akan ditampilkan
     */
    public static void tampilkanPesanError(String pesan) {
        System.out.println("\n! " + pesan);
    }

    /**
     * Menampilkan pesan info dengan visual indicator
     *
     * @param pesan String - Pesan info yang akan ditampilkan
     */
    public static void tampilkanPesanInfo(String pesan) {
        System.out.println("\n" + pesan);
    }
}
