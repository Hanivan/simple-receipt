package com.restoran.app;

import com.restoran.util.UIUtil;

/**
 * Class Menu - Representasi item menu restoran
 *
 * DATA TYPES USED:
 * - String: Object type untuk menyimpan teks (nama, kategori)
 * - double: Primitive type untuk menyimpan harga (floating point)
 *
 * ENCAPSULATION:
 * - Private fields: Data disembunyikan dari class lain
 * - Public methods: Akses ke data melalui getter methods
 * - Immutable: Tidak ada setter, object tidak dapat diubah setelah dibuat
 *
 * @author Tugas Praktik 1
 * @version 1.0
 */
public class Menu {
    // ==================== STATIC DATA MENU ====================
    // Data Type: Array of Objects (Menu[])
    // Array adalah fixed-size collection yang menyimpan objek Menu
    // Ukuran: 12 elemen (6 makanan + 6 minuman)
    private static Menu[] daftarMenu = {
            // Kategori Makanan
            new Menu("Nasi Goreng Spesial", 25000, "Makanan"),
            new Menu("Nasi Padang", 30000, "Makanan"),
            new Menu("Mie Goreng Seafood", 28000, "Makanan"),
            new Menu("Ayam Bakar Madu", 35000, "Makanan"),
            new Menu("Sate Ayam (10 tusuk)", 32000, "Makanan"),
            new Menu("Gado-Gado", 20000, "Makanan"),

            // Kategori Minuman
            new Menu("Es Teh Manis", 5000, "Minuman"),
            new Menu("Es Jeruk", 7000, "Minuman"),
            new Menu("Jus Alpukat", 15000, "Minuman"),
            new Menu("Kopi Susu", 12000, "Minuman"),
            new Menu("Cappuccino", 18000, "Minuman"),
            new Menu("Thai Tea", 10000, "Minuman")
    };

    // ==================== STATIC MENU OPERATIONS ====================
    /**
     * Mencari menu berdasarkan nama (case-insensitive)
     * Untuk "Sate Ayam", akan menemukan "Sate Ayam (10 tusuk)" 
     * (matching nama tanpa info dalam kurung)
     * 
     * @param namaMenu String - Nama menu yang dicari
     * @return Menu - Object menu jika ditemukan, null jika tidak
     *         Data Type: String (parameter), Menu (return type - object reference)
     */
    public static Menu cariMenu(String namaMenu) {
        String searchLower = namaMenu.toLowerCase().trim();
        
        // Cek exact match dulu
        if (daftarMenu.length > 0 && daftarMenu[0].getNama().equalsIgnoreCase(namaMenu))
            return daftarMenu[0];
        if (daftarMenu.length > 1 && daftarMenu[1].getNama().equalsIgnoreCase(namaMenu))
            return daftarMenu[1];
        if (daftarMenu.length > 2 && daftarMenu[2].getNama().equalsIgnoreCase(namaMenu))
            return daftarMenu[2];
        if (daftarMenu.length > 3 && daftarMenu[3].getNama().equalsIgnoreCase(namaMenu))
            return daftarMenu[3];
        if (daftarMenu.length > 4 && daftarMenu[4].getNama().equalsIgnoreCase(namaMenu))
            return daftarMenu[4];
        if (daftarMenu.length > 5 && daftarMenu[5].getNama().equalsIgnoreCase(namaMenu))
            return daftarMenu[5];
        if (daftarMenu.length > 6 && daftarMenu[6].getNama().equalsIgnoreCase(namaMenu))
            return daftarMenu[6];
        if (daftarMenu.length > 7 && daftarMenu[7].getNama().equalsIgnoreCase(namaMenu))
            return daftarMenu[7];
        if (daftarMenu.length > 8 && daftarMenu[8].getNama().equalsIgnoreCase(namaMenu))
            return daftarMenu[8];
        if (daftarMenu.length > 9 && daftarMenu[9].getNama().equalsIgnoreCase(namaMenu))
            return daftarMenu[9];
        if (daftarMenu.length > 10 && daftarMenu[10].getNama().equalsIgnoreCase(namaMenu))
            return daftarMenu[10];
        if (daftarMenu.length > 11 && daftarMenu[11].getNama().equalsIgnoreCase(namaMenu))
            return daftarMenu[11];
        
        // Khusus untuk Sate Ayam: jika input "Sate Ayam", cocokkan dengan "Sate Ayam (10 tusuk)"
        if (searchLower.equals("sate ayam")) {
            if (daftarMenu.length > 4 && daftarMenu[4].getNama().toLowerCase().startsWith("sate ayam"))
                return daftarMenu[4];
        }
        
        return null;
    }

    /**
     * Mencari minuman termahal dalam array pesanan
     * 
     * @param pesanan Menu[] - Array pesanan
     * @return Menu - Minuman dengan harga tertinggi, null jika tidak ada
     */
    public static Menu cariMinumanTermahal(Menu[] pesanan) {
        Menu minumanTermahal = null;
        double hargaTertinggi = 0;

        if (pesanan[0] != null && pesanan[0].getKategori().equals("Minuman")) {
            if (pesanan[0].getHarga() > hargaTertinggi) {
                hargaTertinggi = pesanan[0].getHarga();
                minumanTermahal = pesanan[0];
            }
        }
        if (pesanan[1] != null && pesanan[1].getKategori().equals("Minuman")) {
            if (pesanan[1].getHarga() > hargaTertinggi) {
                hargaTertinggi = pesanan[1].getHarga();
                minumanTermahal = pesanan[1];
            }
        }
        if (pesanan[2] != null && pesanan[2].getKategori().equals("Minuman")) {
            if (pesanan[2].getHarga() > hargaTertinggi) {
                hargaTertinggi = pesanan[2].getHarga();
                minumanTermahal = pesanan[2];
            }
        }
        if (pesanan[3] != null && pesanan[3].getKategori().equals("Minuman")) {
            if (pesanan[3].getHarga() > hargaTertinggi) {
                hargaTertinggi = pesanan[3].getHarga();
                minumanTermahal = pesanan[3];
            }
        }

        return minumanTermahal;
    }

    /**
     * Menampilkan seluruh daftar menu (makanan dan minuman)
     */
    public static void tampilkanDaftarMenu() {
        UIUtil.tampilkanHeader("DAFTAR MENU RESTORAN");
        tampilkanMenuBerdasarkanKategori("Makanan");
        tampilkanMenuBerdasarkanKategori("Minuman");
        UIUtil.tampilkanGarisPemisah();
    }

    /**
     * Menampilkan menu berdasarkan kategori
     * 
     * @param kategori String - Kategori menu ("Makanan" atau "Minuman")
     */
    private static void tampilkanMenuBerdasarkanKategori(String kategori) {
        System.out.println("\n" + kategori.toUpperCase());
        UIUtil.tampilkanGarisPemisahKecil();

        int nomor = 1;
        if (kategori.equals("Makanan")) {
            tampilkanItemMenu(0, nomor++);
            tampilkanItemMenu(1, nomor++);
            tampilkanItemMenu(2, nomor++);
            tampilkanItemMenu(3, nomor++);
            tampilkanItemMenu(4, nomor++);
            tampilkanItemMenu(5, nomor++);
        } else if (kategori.equals("Minuman")) {
            tampilkanItemMenu(6, nomor++);
            tampilkanItemMenu(7, nomor++);
            tampilkanItemMenu(8, nomor++);
            tampilkanItemMenu(9, nomor++);
            tampilkanItemMenu(10, nomor++);
            tampilkanItemMenu(11, nomor++);
        }
    }

    /**
     * Menampilkan satu item menu
     * 
     * @param index int - Index menu dalam array
     * @param nomor int - Nomor urut untuk display
     */
    private static void tampilkanItemMenu(int index, int nomor) {
        if (index < daftarMenu.length) {
            System.out.println(nomor + ". " + daftarMenu[index].toString());
        }
    }

    // ==================== ATTRIBUTES ====================
    // Data Type: String (object reference type)
    // Access Modifier: private (encapsulation)
    private String nama;

    // Data Type: double (primitive type - 64-bit floating point)
    // Digunakan untuk harga karena bisa ada nilai desimal
    private double harga;

    // Data Type: String (object reference type)
    // Kategori: "Makanan" atau "Minuman"
    private String kategori;

    // ==================== CONSTRUCTOR ====================
    /**
     * Constructor untuk membuat object Menu
     * 
     * @param nama     String - Nama menu
     * @param harga    double - Harga menu (dalam Rupiah)
     * @param kategori String - Kategori ("Makanan" atau "Minuman")
     *                 Data Type: String, double, String (parameter types)
     */
    public Menu(String nama, double harga, String kategori) {
        // 'this' keyword: Reference ke object saat ini
        // Membedakan antara parameter dan instance variable
        this.nama = nama;
        this.harga = harga;
        this.kategori = kategori;
    }

    // ==================== GETTER METHODS ====================
    /**
     * Getter untuk nama menu
     * 
     * @return String - Nama menu
     *         Data Type: String (return type)
     */
    public String getNama() {
        return nama;
    }

    /**
     * Getter untuk harga menu
     * 
     * @return double - Harga menu dalam Rupiah
     *         Data Type: double (return type)
     */
    public double getHarga() {
        return harga;
    }

    /**
     * Getter untuk kategori menu
     * 
     * @return String - Kategori menu ("Makanan" atau "Minuman")
     *         Data Type: String (return type)
     */
    public String getKategori() {
        return kategori;
    }

    // ==================== toString METHOD ====================
    /**
     * Override toString untuk formatting output
     * 
     * @return String - Formatted string dengan nama dan harga
     *         Data Type: String (return type)
     *         Format: "%-25s" = left-aligned, 25 chars untuk nama
     *         "%,10.0f" = right-aligned, 10 digits, ribuan separator, no decimal
     */
    public String toString() {
        return String.format("%-25s Rp %,10.0f", nama, harga);
    }
}
