package com.restoran.model;

import com.restoran.util.UIUtil;

/**
 * Class Minuman - Subclass dari MenuItem untuk item minuman
 *
 * KONSEP OOP YANG DIIMPLEMENTASIKAN:
 * 1. INHERITANCE: Extends MenuItem (mewarisi attributes dan methods)
 * 2. ENCAPSULATION: Attribute private dengan getter/setter
 * 3. POLYMORPHISM: Override method tampilMenu() dari parent class
 * 4. CONSTRUCTOR CHAINING: Memanggil super() untuk inisialisasi parent
 *
 * @author Tugas Praktik 3
 * @version 1.0
 */
public class Minuman extends MenuItem {
    // ==================== ADDITIONAL ATTRIBUTES ====================
    /**
     * Jenis minuman (e.g., "Dingin", "Panas", "Es", "Jus", "Kopi")
     * Data Type: String (reference type)
     * Encapsulation: private attribute dengan public getter/setter
     */
    private String jenisMinuman;

    // ==================== CONSTRUCTORS ====================
    /**
     * Constructor dengan semua parameters
     *
     * @param nama String - Nama minuman
     * @param harga double - Harga minuman
     * @param jenisMinuman String - Jenis/kategori minuman
     */
    public Minuman(String nama, double harga, String jenisMinuman) {
        // CONSTRUCTOR CHAINING: Panggil constructor parent (MenuItem)
        // super() harus dipanggil di baris pertama constructor
        // Pass null untuk kode (akan di-auto-assign oleh MenuManager)
        super(nama, harga, "Minuman", null);
        this.jenisMinuman = jenisMinuman;
    }

    /**
     * Constructor dengan kode
     *
     * @param nama String - Nama minuman
     * @param harga double - Harga minuman
     * @param jenisMinuman String - Jenis minuman (Dingin, Panas, Jus, dll)
     * @param kode String - Kode menu (B001, B002, etc.)
     */
    public Minuman(String nama, double harga, String jenisMinuman, String kode) {
        super(nama, harga, "Minuman", kode);
        this.jenisMinuman = jenisMinuman;
    }

    // ==================== GETTER & SETTER ====================
    /**
     * Getter untuk jenis minuman
     *
     * @return String - Jenis minuman
     */
    public String getJenisMinuman() {
        return jenisMinuman;
    }

    /**
     * Setter untuk jenis minuman
     *
     * @param jenisMinuman String - Jenis minuman baru
     */
    public void setJenisMinuman(String jenisMinuman) {
        this.jenisMinuman = jenisMinuman;
    }

    // ==================== ABSTRACT METHOD IMPLEMENTATION ====================
    /**
     * POLYMORPHISM: Override method abstract dari MenuItem
     * Implementasi khusus untuk menampilkan info minuman
     */
    @Override
    public void tampilMenu() {
        System.out.println(UIUtil.getEqualsLine());
        System.out.println(UIUtil.centerText("INFORMASI MINUMAN", 65));
        System.out.println(UIUtil.getEqualsLine());
        System.out.printf("Nama          : %s\n", nama);
        System.out.printf("Jenis         : %s\n", jenisMinuman);
        System.out.printf("Harga         : Rp %,.0f\n", harga);
        System.out.printf("Kategori      : %s\n", kategori);
        System.out.println(UIUtil.getEqualsLine());
    }

    // ==================== UTILITY METHODS ====================
    /**
     * Override toString untuk representasi String yang lebih detail
     *
     * @return String - Format dengan jenis minuman
     */
    @Override
    public String toString() {
        return String.format("%-25s [%s] Rp %,10.0f", nama, jenisMinuman, harga);
    }

    /**
     * Method untuk mendapatkan deskripsi singkat
     *
     * @return String - Deskripsi minuman
     */
    public String getDeskripsi() {
        return String.format("%s - %s, Rp %,.0f", nama, jenisMinuman, harga);
    }

    /**
     * Method untuk cek apakah minuman dingin
     *
     * @return boolean - true jika minuman dingin/es
     */
    public boolean isDingin() {
        return jenisMinuman.toLowerCase().contains("dingin") ||
               jenisMinuman.toLowerCase().contains("es");
    }
}
