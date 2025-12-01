package com.restoran.model;

import com.restoran.util.UIUtil;

/**
 * Class Makanan - Subclass dari MenuItem untuk item makanan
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
public class Makanan extends MenuItem {
    // ==================== ADDITIONAL ATTRIBUTES ====================
    /**
     * Jenis makanan (e.g., "Nasi", "Mie", "Ayam", "Sate", "Sayuran")
     * Data Type: String (reference type)
     * Encapsulation: private attribute dengan public getter/setter
     */
    private String jenisMakanan;

    // ==================== CONSTRUCTORS ====================
    /**
     * Constructor dengan semua parameters
     *
     * @param nama String - Nama makanan
     * @param harga double - Harga makanan
     * @param jenisMakanan String - Jenis/kategori makanan
     */
    public Makanan(String nama, double harga, String jenisMakanan) {
        // CONSTRUCTOR CHAINING: Panggil constructor parent (MenuItem)
        // super() harus dipanggil di baris pertama constructor
        // Pass null untuk kode (akan di-auto-assign oleh MenuManager)
        super(nama, harga, "Makanan", null);
        this.jenisMakanan = jenisMakanan;
    }

    /**
     * Constructor dengan kode
     *
     * @param nama String - Nama makanan
     * @param harga double - Harga makanan
     * @param jenisMakanan String - Jenis makanan (Nasi, Mie, Ayam, dll)
     * @param kode String - Kode menu (F001, F002, etc.)
     */
    public Makanan(String nama, double harga, String jenisMakanan, String kode) {
        super(nama, harga, "Makanan", kode);
        this.jenisMakanan = jenisMakanan;
    }

    // ==================== GETTER & SETTER ====================
    /**
     * Getter untuk jenis makanan
     *
     * @return String - Jenis makanan
     */
    public String getJenisMakanan() {
        return jenisMakanan;
    }

    /**
     * Setter untuk jenis makanan
     *
     * @param jenisMakanan String - Jenis makanan baru
     */
    public void setJenisMakanan(String jenisMakanan) {
        this.jenisMakanan = jenisMakanan;
    }

    // ==================== ABSTRACT METHOD IMPLEMENTATION ====================
    /**
     * POLYMORPHISM: Override method abstract dari MenuItem
     * Implementasi khusus untuk menampilkan info makanan
     */
    @Override
    public void tampilMenu() {
        System.out.println(UIUtil.getEqualsLine());
        System.out.println(UIUtil.centerText("INFORMASI MAKANAN", 65));
        System.out.println(UIUtil.getEqualsLine());
        System.out.printf("Nama          : %s\n", nama);
        System.out.printf("Jenis         : %s\n", jenisMakanan);
        System.out.printf("Harga         : Rp %,.0f\n", harga);
        System.out.printf("Kategori      : %s\n", kategori);
        System.out.println(UIUtil.getEqualsLine());
    }

    // ==================== UTILITY METHODS ====================
    /**
     * Override toString untuk representasi String yang lebih detail
     *
     * @return String - Format dengan jenis makanan
     */
    @Override
    public String toString() {
        return String.format("%-25s [%s] Rp %,10.0f", nama, jenisMakanan, harga);
    }

    /**
     * Method untuk mendapatkan deskripsi singkat
     *
     * @return String - Deskripsi makanan
     */
    public String getDeskripsi() {
        return String.format("%s - %s, Rp %,.0f", nama, jenisMakanan, harga);
    }
}
