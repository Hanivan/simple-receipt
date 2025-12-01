package com.restoran.model;

import java.util.ArrayList;
import com.restoran.util.UIUtil;
import com.restoran.util.FileIOUtil;
import java.io.File;

/**
 * Class MenuManager - Mengelola daftar menu restoran
 *
 * KONSEP OOP YANG DIIMPLEMENTASIKAN:
 * 1. ENCAPSULATION: Private ArrayList dengan public methods
 * 2. ARRAYLIST: Dynamic collection untuk menyimpan MenuItem
 * 3. POLYMORPHISM: ArrayList<MenuItem> dapat menyimpan Makanan dan Minuman
 *
 * Menggantikan static Menu[] array dengan ArrayList<MenuItem>
 *
 * @author Tugas Praktik 3
 * @version 2.0
 */
public class MenuManager {
    // ==================== CONSTANTS ====================
    public static final String KATEGORI_MAKANAN = "Makanan";
    public static final String KATEGORI_MINUMAN = "Minuman";

    // Default menu file and directory
    private static final String MENU_DIR = "data/";
    private static final String DEFAULT_MENU_FILE = "data/menu_default.txt";

    // ==================== ATTRIBUTES ====================
    /**
     * Daftar menu items (ArrayList untuk dynamic sizing)
     * Data Type: ArrayList<MenuItem>
     * Polymorphism: Dapat menyimpan Makanan dan Minuman
     */
    private ArrayList<MenuItem> daftarMenu;

    /**
     * Flag untuk menampilkan/menyembunyikan kode menu
     */
    private boolean tampilkanKode;

    // ==================== CONSTRUCTOR ====================
    /**
     * Constructor - Inisialisasi dengan menu default
     * Mencoba load dari file terlebih dahulu, jika gagal menggunakan hardcoded menu
     */
    public MenuManager() {
        this.daftarMenu = new ArrayList<>();
        this.tampilkanKode = false;
        loadMenuWithFallback();
    }

    /**
     * Constructor - Inisialisasi tanpa menu default
     *
     * @param empty boolean - true untuk menu kosong
     */
    public MenuManager(boolean empty) {
        this.daftarMenu = new ArrayList<>();
        this.tampilkanKode = false;
        if (!empty) {
            initializeDefaultMenu();
        }
    }

    // ==================== INITIALIZATION ====================
    /**
     * Load menu dengan fallback strategy (3-tier priority):
     * 1. Coba load dari file terbaru di data/ (TXT/CSV/JSON)
     * 2. Jika tidak ada, coba load dari menu_default.txt
     * 3. Jika gagal, gunakan hardcoded menu
     */
    private void loadMenuWithFallback() {
        // Priority 1: Cari file menu terbaru di data/
        File newestMenuFile = findNewestMenuFile();

        if (newestMenuFile != null) {
            try {
                // Load dari file terbaru
                String format = FileIOUtil.detectFormat(newestMenuFile.getName());
                MenuManager loadedMenu = FileIOUtil.muatMenu(newestMenuFile.getPath(), format);
                this.daftarMenu = loadedMenu.getDaftarMenu();
                regenerateAllKode();  // Auto-assign kode for loaded items
                System.out.println("[i] Menu dimuat dari file terbaru: " + newestMenuFile.getName());
                System.out.println("    Total item: " + daftarMenu.size());
                return;
            } catch (Exception e) {
                System.out.println("[!] Error saat memuat file terbaru: " + e.getMessage());
                System.out.println("[!] Mencoba fallback...");
            }
        }

        // Priority 2: Coba load dari menu_default.txt
        File defaultFile = new File(DEFAULT_MENU_FILE);
        if (defaultFile.exists()) {
            try {
                MenuManager loadedMenu = FileIOUtil.muatMenu(DEFAULT_MENU_FILE, "TXT");
                this.daftarMenu = loadedMenu.getDaftarMenu();
                regenerateAllKode();  // Auto-assign kode for loaded items
                System.out.println("[i] Menu dimuat dari file default: " + DEFAULT_MENU_FILE);
                System.out.println("    Total item: " + daftarMenu.size());
                return;
            } catch (Exception e) {
                System.out.println("[!] Error saat memuat menu default: " + e.getMessage());
                System.out.println("[!] Fallback ke menu hardcoded...");
            }
        }

        // Priority 3: Fallback ke hardcoded menu
        System.out.println("[!] File menu tidak ditemukan di data/");
        System.out.println("[i] Memuat menu hardcoded...");
        initializeDefaultMenu();
    }

    /**
     * Cari file menu terbaru di direktori data/
     * Mencari file dengan pattern: *.txt, *.csv, *.json (exclude menu_default.txt)
     *
     * @return File - File menu terbaru, atau null jika tidak ada
     */
    private File findNewestMenuFile() {
        File dataDir = new File(MENU_DIR);

        if (!dataDir.exists() || !dataDir.isDirectory()) {
            return null;
        }

        File newestFile = null;
        long newestTime = 0;

        // Scan semua file di data/
        File[] files = dataDir.listFiles();
        if (files == null) {
            return null;
        }

        for (File file : files) {
            String fileName = file.getName().toLowerCase();

            // Skip menu_default.txt (reserved untuk fallback)
            if (fileName.equals("menu_default.txt")) {
                continue;
            }

            // Cek apakah file menu (TXT, CSV, JSON)
            boolean isMenuFile = fileName.endsWith(".txt") ||
                                fileName.endsWith(".csv") ||
                                fileName.endsWith(".json");

            // Skip file yang bukan menu (hanya files yang explicitly starts with "test_")
            boolean isTestFile = fileName.startsWith("test_");

            if (isMenuFile && !isTestFile && file.lastModified() > newestTime) {
                newestTime = file.lastModified();
                newestFile = file;
            }
        }

        return newestFile;
    }

    /**
     * Inisialisasi menu default restoran (hardcoded)
     * Menggunakan data dari Tugas 2 sebagai baseline
     */
    private void initializeDefaultMenu() {
        // Kategori Makanan
        daftarMenu.add(new Makanan("Nasi Goreng Spesial", 25000, "Nasi"));
        daftarMenu.add(new Makanan("Nasi Padang", 30000, "Nasi"));
        daftarMenu.add(new Makanan("Mie Goreng Seafood", 28000, "Mie"));
        daftarMenu.add(new Makanan("Ayam Bakar Madu", 35000, "Ayam"));
        daftarMenu.add(new Makanan("Sate Ayam (10 tusuk)", 32000, "Sate"));
        daftarMenu.add(new Makanan("Gado-Gado", 20000, "Sayuran"));

        // Kategori Minuman
        daftarMenu.add(new Minuman("Es Teh Manis", 5000, "Dingin"));
        daftarMenu.add(new Minuman("Es Jeruk", 7000, "Dingin"));
        daftarMenu.add(new Minuman("Jus Alpukat", 15000, "Jus"));
        daftarMenu.add(new Minuman("Kopi Susu", 12000, "Panas"));
        daftarMenu.add(new Minuman("Cappuccino", 18000, "Panas"));
        daftarMenu.add(new Minuman("Thai Tea", 10000, "Dingin"));

        // Auto-generate kode for all items
        regenerateAllKode();
    }

    /**
     * Regenerate kode untuk semua menu items
     * Kode format: F001, F002, ... untuk Makanan; B001, B002, ... untuk Minuman
     */
    private void regenerateAllKode() {
        int foodCount = 1;
        int beverageCount = 1;

        for (MenuItem item : daftarMenu) {
            if (item instanceof Makanan) {
                item.setKode(String.format("F%03d", foodCount++));
            } else if (item instanceof Minuman) {
                item.setKode(String.format("B%03d", beverageCount++));
            }
        }
    }

    // ==================== CRUD OPERATIONS ====================
    /**
     * Tambah menu item baru
     *
     * @param item MenuItem - Menu item yang akan ditambahkan
     */
    public void tambahMenuItem(MenuItem item) {
        if (item == null) {
            throw new IllegalArgumentException("Menu item tidak boleh null");
        }
        daftarMenu.add(item);

        // Auto-assign kode if not set
        if (item.getKode() == null || item.getKode().isEmpty()) {
            assignKode(item);
        }
    }

    /**
     * Assign kode otomatis untuk menu item
     *
     * @param item MenuItem - Menu item yang akan diberi kode
     */
    private void assignKode(MenuItem item) {
        int count = 1;
        String prefix = (item instanceof Makanan) ? "F" : "B";

        // Count existing items of same type
        for (MenuItem existing : daftarMenu) {
            if (existing.getKategori().equals(item.getKategori())) {
                String existingKode = existing.getKode();
                if (existingKode != null && existingKode.startsWith(prefix)) {
                    try {
                        int num = Integer.parseInt(existingKode.substring(1));
                        if (num >= count) {
                            count = num + 1;
                        }
                    } catch (NumberFormatException e) {
                        // Skip invalid kode
                    }
                }
            }
        }

        item.setKode(String.format("%s%03d", prefix, count));
    }

    /**
     * Hapus menu item berdasarkan index
     *
     * @param index int - Index item yang akan dihapus (0-based)
     * @return boolean - true jika berhasil, false jika gagal
     */
    public boolean hapusMenuItem(int index) {
        if (index < 0 || index >= daftarMenu.size()) {
            return false;
        }
        daftarMenu.remove(index);
        return true;
    }

    /**
     * Update harga menu item
     *
     * @param index int - Index item yang akan diupdate
     * @param hargaBaru double - Harga baru
     * @return boolean - true jika berhasil, false jika gagal
     */
    public boolean updateHarga(int index, double hargaBaru) {
        if (index < 0 || index >= daftarMenu.size()) {
            return false;
        }
        if (hargaBaru <= 0) {
            return false;
        }

        MenuItem item = daftarMenu.get(index);
        item.setHarga(hargaBaru);
        return true;
    }

    // ==================== SEARCH OPERATIONS ====================
    /**
     * Cari menu berdasarkan nama (case-insensitive)
     *
     * @param nama String - Nama menu yang dicari
     * @return MenuItem - Menu item jika ditemukan, null jika tidak
     */
    public MenuItem cariMenuItem(String nama) {
        if (nama == null || nama.trim().isEmpty()) {
            return null;
        }

        String searchLower = nama.toLowerCase().trim();

        // Exact match
        for (MenuItem item : daftarMenu) {
            if (item.getNama().equalsIgnoreCase(nama)) {
                return item;
            }
        }

        // Partial match (untuk "Sate Ayam" -> "Sate Ayam (10 tusuk)")
        for (MenuItem item : daftarMenu) {
            if (item.getNama().toLowerCase().startsWith(searchLower)) {
                return item;
            }
        }

        return null;
    }

    /**
     * Cari menu berdasarkan index (nomor urut 1-based)
     * Nomor urut mengikuti urutan tampilan: Makanan dulu, baru Minuman
     *
     * @param nomor int - Nomor urut menu (1-based)
     * @return MenuItem - Menu item jika ditemukan, null jika tidak
     */
    public MenuItem cariMenuByNomor(int nomor) {
        if (nomor < 1 || nomor > daftarMenu.size()) {
            return null;
        }

        // Build display order list (Makanan first, then Minuman)
        ArrayList<MenuItem> displayOrder = new ArrayList<>();

        // Add all Makanan items first
        for (MenuItem item : daftarMenu) {
            if (item.getKategori().equals(KATEGORI_MAKANAN)) {
                displayOrder.add(item);
            }
        }

        // Then add all Minuman items
        for (MenuItem item : daftarMenu) {
            if (item.getKategori().equals(KATEGORI_MINUMAN)) {
                displayOrder.add(item);
            }
        }

        // Get item based on display order (1-based to 0-based)
        int index = nomor - 1;
        if (index >= 0 && index < displayOrder.size()) {
            return displayOrder.get(index);
        }

        return null;
    }

    /**
     * Cari menu berdasarkan kode (F001, B001, etc.)
     *
     * @param kode String - Kode menu yang dicari
     * @return MenuItem - Menu item jika ditemukan, null jika tidak
     */
    public MenuItem cariMenuByKode(String kode) {
        if (kode == null || kode.trim().isEmpty()) {
            return null;
        }

        String searchKode = kode.trim().toUpperCase();

        for (MenuItem item : daftarMenu) {
            if (item.getKode() != null && item.getKode().equalsIgnoreCase(searchKode)) {
                return item;
            }
        }

        return null;
    }

    // ==================== GETTER METHODS ====================
    /**
     * Get menu item berdasarkan index
     *
     * @param index int - Index item (0-based)
     * @return MenuItem - Menu item, null jika invalid
     */
    public MenuItem getMenuItem(int index) {
        if (index >= 0 && index < daftarMenu.size()) {
            return daftarMenu.get(index);
        }
        return null;
    }

    /**
     * Get seluruh daftar menu
     *
     * @return ArrayList<MenuItem> - Daftar menu
     */
    public ArrayList<MenuItem> getDaftarMenu() {
        return daftarMenu;
    }

    /**
     * Get jumlah item dalam menu
     *
     * @return int - Jumlah menu items
     */
    public int getJumlahItem() {
        return daftarMenu.size();
    }

    /**
     * Get daftar menu berdasarkan kategori
     *
     * @param kategori String - Kategori yang dicari
     * @return ArrayList<MenuItem> - Daftar menu dengan kategori tersebut
     */
    public ArrayList<MenuItem> getMenuByKategori(String kategori) {
        ArrayList<MenuItem> result = new ArrayList<>();

        for (MenuItem item : daftarMenu) {
            if (item.getKategori().equalsIgnoreCase(kategori)) {
                result.add(item);
            }
        }

        return result;
    }

    // ==================== DISPLAY METHODS ====================
    /**
     * Tampilkan seluruh daftar menu
     */
    public void tampilkanSemuaMenu() {
        System.out.println(UIUtil.getEqualsLine());
        System.out.println(UIUtil.centerText("DAFTAR MENU RESTORAN", 65));
        System.out.println(UIUtil.getEqualsLine());

        int nomor = 1;
        // Tampilkan Makanan
        nomor = tampilkanMenuByKategori(KATEGORI_MAKANAN, nomor);
        // Tampilkan Minuman
        nomor = tampilkanMenuByKategori(KATEGORI_MINUMAN, nomor);

        System.out.println(UIUtil.getEqualsLine());
    }

    /**
     * Tampilkan menu berdasarkan kategori dengan penomoran
     *
     * @param kategori String - Kategori menu
     * @param startNomor int - Nomor awal
     * @return int - Nomor berikutnya setelah kategori ini
     */
    private int tampilkanMenuByKategori(String kategori, int startNomor) {
        System.out.println("\n" + kategori.toUpperCase());
        System.out.println(UIUtil.getSeparatorLine());

        int nomor = startNomor;
        for (MenuItem item : daftarMenu) {
            if (item.getKategori().equals(kategori)) {
                if (tampilkanKode && item.getKode() != null) {
                    System.out.printf("%d. [%s] %-25s Rp %,10.0f\n",
                                    nomor, item.getKode(), item.getNama(), item.getHarga());
                } else {
                    System.out.printf("%d. %-25s Rp %,10.0f\n",
                                    nomor, item.getNama(), item.getHarga());
                }
                nomor++;
            }
        }

        return nomor;
    }

    /**
     * Tampilkan menu dengan index untuk editing
     */
    public void tampilkanMenuDenganIndex() {
        System.out.println("\n=== DAFTAR MENU (untuk editing) ===");

        for (int i = 0; i < daftarMenu.size(); i++) {
            MenuItem item = daftarMenu.get(i);
            System.out.printf("[%d] %-25s Rp %,10.0f (%s)\n",
                            i, item.getNama(), item.getHarga(), item.getKategori());
        }
    }

    // ==================== TOGGLE METHODS ====================
    /**
     * Toggle tampilan kode menu
     */
    public void toggleTampilkanKode() {
        this.tampilkanKode = !this.tampilkanKode;
    }

    /**
     * Cek apakah kode menu ditampilkan
     *
     * @return boolean - true jika ditampilkan
     */
    public boolean isTampilkanKode() {
        return tampilkanKode;
    }

    // ==================== UTILITY METHODS ====================
    /**
     * Cek apakah menu kosong
     *
     * @return boolean - true jika kosong
     */
    public boolean isEmpty() {
        return daftarMenu.isEmpty();
    }

    /**
     * Hapus semua menu
     */
    public void clearAll() {
        daftarMenu.clear();
    }

    /**
     * Get informasi statistik menu
     *
     * @return String - Statistik menu
     */
    public String getStatistik() {
        int totalMakanan = getMenuByKategori(KATEGORI_MAKANAN).size();
        int totalMinuman = getMenuByKategori(KATEGORI_MINUMAN).size();

        return String.format("Total Menu: %d (Makanan: %d, Minuman: %d)",
                           daftarMenu.size(), totalMakanan, totalMinuman);
    }
}
