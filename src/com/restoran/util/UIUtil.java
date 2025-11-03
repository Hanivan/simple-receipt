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
        System.out.println("Pilih mode:");
        System.out.println("1. Input Pemesanan Manual");
        System.out.println("2. Lihat Demo Skenario");
        System.out.print("\nPilihan Anda (1/2) [Enter untuk demo]: ");
    }
}
