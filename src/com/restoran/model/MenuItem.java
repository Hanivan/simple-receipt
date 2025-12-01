package com.restoran.model;

/**
 * Abstract Class MenuItem - Base class untuk semua item menu restoran
 *
 * KONSEP OOP YANG DIIMPLEMENTASIKAN:
 * 1. ABSTRAKSI: Class abstract yang mendefinisikan kontrak untuk semua menu item
 * 2. ENCAPSULATION: Attributes private/protected dengan getter/setter
 * 3. INHERITANCE: Base class untuk Makanan dan Minuman
 * 4. POLYMORPHISM: Method abstract tampilMenu() yang di-override di subclass
 *
 * @author Tugas Praktik 3
 * @version 1.0
 */
public abstract class MenuItem {
    // ==================== ATTRIBUTES ====================
    // Protected: dapat diakses oleh subclass (Makanan, Minuman)
    // Encapsulation: Data disembunyikan dari class lain

    /**
     * Nama item menu
     * Data Type: String (reference type)
     */
    protected String nama;

    /**
     * Harga item menu dalam Rupiah
     * Data Type: double (primitive type - 64-bit floating point)
     */
    protected double harga;

    /**
     * Kategori item menu ("Makanan" atau "Minuman")
     * Data Type: String (reference type)
     */
    protected String kategori;

    /**
     * Kode menu (F001, F002, ... untuk Makanan; B001, B002, ... untuk Minuman)
     * Data Type: String (reference type)
     */
    protected String kode;

    // ==================== CONSTRUCTOR ====================
    /**
     * Constructor untuk MenuItem
     * Dipanggil oleh subclass menggunakan super()
     *
     * @param nama String - Nama menu item
     * @param harga double - Harga menu item
     * @param kategori String - Kategori menu ("Makanan" atau "Minuman")
     * @param kode String - Kode menu (F001, B001, etc.) - bisa null untuk auto-assign
     */
    public MenuItem(String nama, double harga, String kategori, String kode) {
        this.nama = nama;
        this.harga = harga;
        this.kategori = kategori;
        this.kode = kode;
    }

    // ==================== ABSTRACT METHOD ====================
    /**
     * Method abstract untuk menampilkan informasi menu
     * POLYMORPHISM: Setiap subclass harus mengimplementasikan method ini
     * dengan cara yang berbeda sesuai dengan jenis menu
     *
     * Implementasi berbeda untuk:
     * - Makanan: menampilkan info makanan dengan jenis makanan
     * - Minuman: menampilkan info minuman dengan jenis minuman
     */
    public abstract void tampilMenu();

    // ==================== GETTER METHODS (Encapsulation) ====================
    /**
     * Getter untuk nama menu
     *
     * @return String - Nama menu item
     */
    public String getNama() {
        return nama;
    }

    /**
     * Getter untuk harga menu
     *
     * @return double - Harga menu item dalam Rupiah
     */
    public double getHarga() {
        return harga;
    }

    /**
     * Getter untuk kategori menu
     *
     * @return String - Kategori menu item
     */
    public String getKategori() {
        return kategori;
    }

    /**
     * Getter untuk kode menu
     *
     * @return String - Kode menu item (F001, B001, etc.)
     */
    public String getKode() {
        return kode;
    }

    // ==================== SETTER METHODS (Encapsulation) ====================
    /**
     * Setter untuk nama menu
     *
     * @param nama String - Nama menu baru
     */
    public void setNama(String nama) {
        this.nama = nama;
    }

    /**
     * Setter untuk harga menu
     * Validasi: harga harus positif
     *
     * @param harga double - Harga menu baru
     * @throws IllegalArgumentException jika harga <= 0
     */
    public void setHarga(double harga) {
        if (harga <= 0) {
            throw new IllegalArgumentException("Harga harus lebih dari 0");
        }
        this.harga = harga;
    }

    /**
     * Setter untuk kategori menu
     *
     * @param kategori String - Kategori menu baru
     */
    public void setKategori(String kategori) {
        this.kategori = kategori;
    }

    /**
     * Setter untuk kode menu
     *
     * @param kode String - Kode menu baru
     */
    public void setKode(String kode) {
        this.kode = kode;
    }

    // ==================== UTILITY METHODS ====================
    /**
     * Override toString untuk representasi String dari MenuItem
     *
     * @return String - Format: "Nama - Rp Harga"
     */
    @Override
    public String toString() {
        return String.format("%-25s Rp %,10.0f", nama, harga);
    }

    /**
     * Method untuk mendapatkan representasi String dengan kategori
     *
     * @return String - Format: "Nama - Rp Harga (Kategori)"
     */
    public String toStringWithCategory() {
        return String.format("%-25s Rp %,10.0f (%s)", nama, harga, kategori);
    }
}
