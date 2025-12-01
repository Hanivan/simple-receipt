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
    // ==================== CONSTANTS ====================
    // Konstanta untuk kategori menu (menghindari magic strings)
    public static final String KATEGORI_MAKANAN = "Makanan";
    public static final String KATEGORI_MINUMAN = "Minuman";

    // Konstanta untuk special case search
    private static final String SATE_AYAM_KEYWORD = "sate ayam";

    // ==================== STATIC DATA MENU ====================
    // Toggle flag untuk menampilkan/menyembunyikan kode menu
    private static boolean tampilkanKode = false;

    // Data Type: Array of Objects (Menu[])
    // Array adalah fixed-size collection yang menyimpan objek Menu
    // Ukuran: 12 elemen (6 makanan + 6 minuman)
    // Setiap menu memiliki kode unik: F001-F099 (Food), B001-B099 (Beverage)
    private static Menu[] daftarMenu = {
            // Kategori Makanan (F001-F006)
            new Menu("F001", "Nasi Goreng Spesial", 25000, KATEGORI_MAKANAN),
            new Menu("F002", "Nasi Padang", 30000, KATEGORI_MAKANAN),
            new Menu("F003", "Mie Goreng Seafood", 28000, KATEGORI_MAKANAN),
            new Menu("F004", "Ayam Bakar Madu", 35000, KATEGORI_MAKANAN),
            new Menu("F005", "Sate Ayam (10 tusuk)", 32000, KATEGORI_MAKANAN),
            new Menu("F006", "Gado-Gado", 20000, KATEGORI_MAKANAN),

            // Kategori Minuman (B001-B006)
            new Menu("B001", "Es Teh Manis", 5000, KATEGORI_MINUMAN),
            new Menu("B002", "Es Jeruk", 7000, KATEGORI_MINUMAN),
            new Menu("B003", "Jus Alpukat", 15000, KATEGORI_MINUMAN),
            new Menu("B004", "Kopi Susu", 12000, KATEGORI_MINUMAN),
            new Menu("B005", "Cappuccino", 18000, KATEGORI_MINUMAN),
            new Menu("B006", "Thai Tea", 10000, KATEGORI_MINUMAN)
    };

    // ==================== STATIC MENU OPERATIONS ====================
    /**
     * Mendapatkan daftar menu
     *
     * @return Menu[] - Array daftar menu
     */
    public static Menu[] getDaftarMenu() {
        return daftarMenu;
    }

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

        // Cek exact match dulu menggunakan for-each loop
        // Loop Structure: for-each loop untuk iterasi array (tidak perlu index)
        for (Menu menu : daftarMenu) {
            if (menu.getNama().equalsIgnoreCase(namaMenu)) {
                return menu;
            }
        }

        // Khusus untuk Sate Ayam: jika input "Sate Ayam", cocokkan dengan "Sate Ayam (10 tusuk)"
        if (searchLower.equals(SATE_AYAM_KEYWORD)) {
            for (Menu menu : daftarMenu) {
                if (menu.getNama().toLowerCase().startsWith(SATE_AYAM_KEYWORD)) {
                    return menu;
                }
            }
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

        // Loop Structure: for-each loop untuk mencari minuman termahal
        for (Menu menu : pesanan) {
            if (menu != null && menu.getKategori().equals(KATEGORI_MINUMAN)) {
                if (menu.getHarga() > hargaTertinggi) {
                    hargaTertinggi = menu.getHarga();
                    minumanTermahal = menu;
                }
            }
        }

        return minumanTermahal;
    }

    /**
     * Menampilkan seluruh daftar menu (makanan dan minuman)
     */
    public static void tampilkanDaftarMenu() {
        UIUtil.tampilkanHeader("DAFTAR MENU RESTORAN");

        int nomor = 1;
        // Tampilkan makanan
        nomor = tampilkanMenuBerdasarkanKategori(KATEGORI_MAKANAN, nomor);
        // Tampilkan minuman (lanjutkan penomoran)
        tampilkanMenuBerdasarkanKategori(KATEGORI_MINUMAN, nomor);

        UIUtil.tampilkanGarisPemisah();
    }

    /**
     * Menampilkan menu berdasarkan kategori dengan penomoran global
     *
     * @param kategori String - Kategori menu ("Makanan" atau "Minuman")
     * @param startNomor int - Nomor awal untuk kategori ini
     * @return int - Nomor terakhir + 1 (untuk kategori berikutnya)
     */
    private static int tampilkanMenuBerdasarkanKategori(String kategori, int startNomor) {
        System.out.println("\n" + kategori.toUpperCase());
        UIUtil.tampilkanGarisPemisahKecil();

        int nomor = startNomor;
        // Loop Structure: for-each loop untuk menampilkan menu berdasarkan kategori
        for (Menu menu : daftarMenu) {
            if (menu.getKategori().equals(kategori)) {
                System.out.println(nomor + ". " + menu.toString());
                nomor++;
            }
        }

        return nomor;  // Return next number for next category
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

    // ==================== CRUD OPERATIONS ====================
    /**
     * Menambahkan menu baru ke daftarMenu (Owner feature)
     * Loop Structure: for loop untuk copy array lama ke array baru
     *
     * @param nama String - Nama menu baru
     * @param harga double - Harga menu
     * @param kategori String - Kategori (Makanan/Minuman)
     */
    public static void tambahMenu(String nama, double harga, String kategori) {
        // Validasi input
        if (nama == null || nama.trim().isEmpty()) {
            System.out.println("[!] Nama menu tidak boleh kosong");
            return;
        }
        if (harga <= 0) {
            System.out.println("[!] Harga harus lebih dari 0");
            return;
        }

        // Generate kode unik untuk menu baru
        String kode = generateKodeMenu(kategori);

        // Buat array baru dengan ukuran lebih besar 1
        Menu[] menuBaru = new Menu[daftarMenu.length + 1];

        // Loop Structure: for loop untuk copy semua elemen dari array lama
        for (int i = 0; i < daftarMenu.length; i++) {
            menuBaru[i] = daftarMenu[i];
        }

        // Tambahkan menu baru di akhir dengan kode
        menuBaru[daftarMenu.length] = new Menu(kode, nama, harga, kategori);
        daftarMenu = menuBaru;

        System.out.println("Menu '" + nama + "' dengan kode [" + kode + "] berhasil ditambahkan!");
    }

    /**
     * Generate kode unik untuk menu baru
     * F001-F999 untuk Makanan, B001-B999 untuk Minuman
     *
     * @param kategori String - Kategori menu
     * @return String - Kode unik yang di-generate
     */
    private static String generateKodeMenu(String kategori) {
        String prefix = kategori.equals(KATEGORI_MAKANAN) ? "F" : "B";
        int maxNumber = 0;

        // Loop Structure: for-each loop untuk mencari nomor tertinggi
        for (Menu menu : daftarMenu) {
            if (menu.kode.startsWith(prefix)) {
                try {
                    int number = Integer.parseInt(menu.kode.substring(1));
                    if (number > maxNumber) {
                        maxNumber = number;
                    }
                } catch (NumberFormatException e) {
                    // Skip invalid code
                }
            }
        }

        // Increment dan format sebagai 3 digit
        int newNumber = maxNumber + 1;
        return String.format("%s%03d", prefix, newNumber);
    }

    /**
     * Mengubah harga menu berdasarkan index (Owner feature)
     *
     * @param index int - Index menu dalam array (0-based)
     * @param hargaBaru double - Harga baru
     * @return boolean - true jika berhasil, false jika gagal
     */
    public static boolean ubahHarga(int index, double hargaBaru) {
        // Validasi index
        if (index < 0 || index >= daftarMenu.length) {
            System.out.println("[!] Index tidak valid");
            return false;
        }

        // Validasi harga
        if (hargaBaru <= 0) {
            System.out.println("[!] Harga harus lebih dari 0");
            return false;
        }

        double hargaLama = daftarMenu[index].harga;
        daftarMenu[index].harga = hargaBaru;

        System.out.printf("Harga '%s' diubah dari Rp %,.0f menjadi Rp %,.0f\n",
                daftarMenu[index].nama, hargaLama, hargaBaru);
        return true;
    }

    /**
     * Menghapus menu berdasarkan index (Owner feature)
     * Loop Structure: for loop untuk copy array tanpa elemen yang dihapus
     *
     * @param index int - Index menu yang akan dihapus (0-based)
     * @return boolean - true jika berhasil, false jika gagal
     */
    public static boolean hapusMenu(int index) {
        // Validasi index
        if (index < 0 || index >= daftarMenu.length) {
            System.out.println("[!] Index tidak valid");
            return false;
        }

        String namaMenuDihapus = daftarMenu[index].nama;

        // Buat array baru dengan ukuran lebih kecil 1
        Menu[] menuBaru = new Menu[daftarMenu.length - 1];

        // Loop Structure: for loop untuk copy semua elemen kecuali yang dihapus
        int newIndex = 0;
        for (int i = 0; i < daftarMenu.length; i++) {
            if (i != index) {
                menuBaru[newIndex] = daftarMenu[i];
                newIndex++;
            }
        }

        daftarMenu = menuBaru;
        System.out.println("Menu '" + namaMenuDihapus + "' berhasil dihapus!");
        return true;
    }

    /**
     * Menampilkan menu dengan nomor index untuk keperluan CRUD
     * Loop Structure: for loop untuk menampilkan semua menu dengan index
     */
    public static void tampilkanMenuDenganNomor() {
        System.out.println("\n=== DAFTAR MENU (untuk editing) ===");

        for (int i = 0; i < daftarMenu.length; i++) {
            System.out.printf("[%d] %-25s Rp %,10.0f (%s)\n",
                    i, daftarMenu[i].nama, daftarMenu[i].harga, daftarMenu[i].kategori);
        }
    }

    /**
     * Mendapatkan jumlah menu saat ini
     *
     * @return int - Jumlah menu dalam daftarMenu
     */
    public static int getJumlahMenu() {
        return daftarMenu.length;
    }

    /**
     * Mencari menu berdasarkan kode (e.g., F001, B001)
     * Loop Structure: for-each loop untuk iterasi array
     *
     * @param kode String - Kode menu yang dicari
     * @return Menu - Object menu jika ditemukan, null jika tidak
     */
    public static Menu cariMenuByKode(String kode) {
        if (kode == null) return null;

        String kodeUpper = kode.toUpperCase().trim();

        // Loop Structure: for-each loop untuk mencari berdasarkan kode
        for (Menu menu : daftarMenu) {
            if (menu.kode.equals(kodeUpper)) {
                return menu;
            }
        }

        return null;
    }

    /**
     * Mendapatkan menu berdasarkan index (0-based)
     *
     * @param index int - Index menu dalam array
     * @return Menu - Object menu jika index valid, null jika tidak
     */
    public static Menu getMenuByIndex(int index) {
        if (index >= 0 && index < daftarMenu.length) {
            return daftarMenu[index];
        }
        return null;
    }

    /**
     * Toggle tampilan kode menu (show/hide)
     * Setiap kali dipanggil akan flip boolean flag
     */
    public static void toggleTampilkanKode() {
        tampilkanKode = !tampilkanKode;
    }

    /**
     * Cek apakah kode menu sedang ditampilkan
     *
     * @return boolean - true jika kode ditampilkan, false jika tidak
     */
    public static boolean isTampilkanKode() {
        return tampilkanKode;
    }

    // ==================== ATTRIBUTES ====================
    // Data Type: String (object reference type)
    // Kode unik menu (e.g., F001, B001)
    private String kode;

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
     * Constructor untuk membuat object Menu dengan kode
     *
     * @param kode     String - Kode unik menu (e.g., F001, B001)
     * @param nama     String - Nama menu
     * @param harga    double - Harga menu (dalam Rupiah)
     * @param kategori String - Kategori ("Makanan" atau "Minuman")
     *                 Data Type: String, String, double, String (parameter types)
     */
    public Menu(String kode, String nama, double harga, String kategori) {
        // 'this' keyword: Reference ke object saat ini
        // Membedakan antara parameter dan instance variable
        this.kode = kode;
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

    /**
     * Getter untuk kode menu
     *
     * @return String - Kode menu (e.g., F001, B001)
     *         Data Type: String (return type)
     */
    public String getKode() {
        return kode;
    }

    // ==================== toString METHOD ====================
    /**
     * Override toString untuk formatting output
     * Conditional: Menampilkan dengan/tanpa kode berdasarkan flag tampilkanKode
     *
     * @return String - Formatted string dengan nama dan harga (dan kode jika toggle aktif)
     *         Data Type: String (return type)
     *         Format dengan kode: "[F001] Nasi Goreng - Rp 25,000"
     *         Format tanpa kode: "Nasi Goreng - Rp 25,000"
     */
    public String toString() {
        if (tampilkanKode) {
            // Decision Structure: if - tampilkan dengan kode
            return String.format("[%s] %-25s Rp %,10.0f", kode, nama, harga);
        } else {
            // Decision Structure: else - tampilkan tanpa kode
            return String.format("%-25s Rp %,10.0f", nama, harga);
        }
    }
}
