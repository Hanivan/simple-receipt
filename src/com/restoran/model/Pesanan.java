package com.restoran.model;

import java.util.ArrayList;
import com.restoran.util.UIUtil;

/**
 * Class Pesanan - Mengelola pesanan pelanggan
 *
 * KONSEP OOP YANG DIIMPLEMENTASIKAN:
 * 1. ENCAPSULATION: Private attributes dengan public methods
 * 2. ARRAYLIST: Dynamic collection untuk menyimpan MenuItem dan quantities
 * 3. DATA STRUCTURES: Parallel ArrayLists untuk items dan quantities
 *
 * @author Tugas Praktik 3
 * @version 1.0
 */
public class Pesanan {
    // ==================== ATTRIBUTES ====================
    /**
     * Daftar item yang dipesan
     * Data Type: ArrayList<MenuItem> (dynamic collection)
     * Encapsulation: private attribute
     */
    private ArrayList<MenuItem> items;

    /**
     * Jumlah/quantity untuk setiap item (parallel dengan items)
     * Data Type: ArrayList<Integer> (dynamic collection)
     * items.get(i) memiliki quantity quantities.get(i)
     */
    private ArrayList<Integer> quantities;

    // ==================== CONSTRUCTOR ====================
    /**
     * Constructor - Inisialisasi ArrayLists kosong
     */
    public Pesanan() {
        this.items = new ArrayList<>();
        this.quantities = new ArrayList<>();
    }

    // ==================== CRUD OPERATIONS ====================
    /**
     * Tambah item ke pesanan
     * Jika item sudah ada, tambahkan quantity-nya
     *
     * @param item MenuItem - Item yang akan ditambahkan
     * @param qty int - Jumlah item
     */
    public void tambahItem(MenuItem item, int qty) {
        if (item == null) {
            throw new IllegalArgumentException("Item tidak boleh null");
        }
        if (qty <= 0) {
            throw new IllegalArgumentException("Quantity harus lebih dari 0");
        }

        // Cek apakah item sudah ada di pesanan (merge duplicate)
        int existingIndex = cariIndexItem(item.getNama());

        if (existingIndex >= 0) {
            // Item sudah ada, tambahkan quantity
            int currentQty = quantities.get(existingIndex);
            quantities.set(existingIndex, currentQty + qty);
        } else {
            // Item baru, tambahkan ke list
            items.add(item);
            quantities.add(qty);
        }
    }

    /**
     * Hapus item dari pesanan berdasarkan index
     *
     * @param index int - Index item yang akan dihapus (0-based)
     * @return boolean - true jika berhasil, false jika gagal
     */
    public boolean hapusItem(int index) {
        if (index < 0 || index >= items.size()) {
            return false;
        }

        items.remove(index);
        quantities.remove(index);
        return true;
    }

    /**
     * Update quantity item berdasarkan index
     *
     * @param index int - Index item yang akan diupdate
     * @param newQty int - Quantity baru
     * @return boolean - true jika berhasil, false jika gagal
     */
    public boolean updateQuantity(int index, int newQty) {
        if (index < 0 || index >= items.size()) {
            return false;
        }
        if (newQty <= 0) {
            throw new IllegalArgumentException("Quantity harus lebih dari 0");
        }

        quantities.set(index, newQty);
        return true;
    }

    /**
     * Hapus semua item dari pesanan
     */
    public void clearAll() {
        items.clear();
        quantities.clear();
    }

    // ==================== SEARCH OPERATIONS ====================
    /**
     * Cari index item berdasarkan nama (case-insensitive)
     *
     * @param nama String - Nama item yang dicari
     * @return int - Index item (>= 0) jika ditemukan, -1 jika tidak ditemukan
     */
    private int cariIndexItem(String nama) {
        for (int i = 0; i < items.size(); i++) {
            if (items.get(i).getNama().equalsIgnoreCase(nama)) {
                return i;
            }
        }
        return -1;
    }

    // ==================== GETTER METHODS ====================
    /**
     * Getter untuk daftar items
     *
     * @return ArrayList<MenuItem> - Daftar items
     */
    public ArrayList<MenuItem> getItems() {
        return items;
    }

    /**
     * Getter untuk daftar quantities
     *
     * @return ArrayList<Integer> - Daftar quantities
     */
    public ArrayList<Integer> getQuantities() {
        return quantities;
    }

    /**
     * Get item berdasarkan index
     *
     * @param index int - Index item
     * @return MenuItem - Item pada index tersebut, null jika invalid
     */
    public MenuItem getItem(int index) {
        if (index >= 0 && index < items.size()) {
            return items.get(index);
        }
        return null;
    }

    /**
     * Get quantity berdasarkan index
     *
     * @param index int - Index quantity
     * @return int - Quantity pada index tersebut, 0 jika invalid
     */
    public int getQuantity(int index) {
        if (index >= 0 && index < quantities.size()) {
            return quantities.get(index);
        }
        return 0;
    }

    /**
     * Mendapatkan jumlah item dalam pesanan
     *
     * @return int - Jumlah item
     */
    public int getJumlahItem() {
        return items.size();
    }

    /**
     * Cek apakah pesanan kosong
     *
     * @return boolean - true jika kosong, false jika ada item
     */
    public boolean isEmpty() {
        return items.isEmpty();
    }

    // ==================== CALCULATION METHODS ====================
    /**
     * Hitung subtotal (total harga sebelum pajak dan biaya)
     *
     * @return double - Subtotal dalam Rupiah
     */
    public double hitungSubtotal() {
        double subtotal = 0;

        for (int i = 0; i < items.size(); i++) {
            MenuItem item = items.get(i);
            int qty = quantities.get(i);
            subtotal += item.getHarga() * qty;
        }

        return subtotal;
    }

    /**
     * Hitung total minuman saja
     *
     * @return double - Total harga minuman
     */
    public double hitungTotalMinuman() {
        double total = 0;

        for (int i = 0; i < items.size(); i++) {
            MenuItem item = items.get(i);
            if (item instanceof Minuman) {
                int qty = quantities.get(i);
                total += item.getHarga() * qty;
            }
        }

        return total;
    }

    /**
     * Hitung total makanan saja
     *
     * @return double - Total harga makanan
     */
    public double hitungTotalMakanan() {
        double total = 0;

        for (int i = 0; i < items.size(); i++) {
            MenuItem item = items.get(i);
            if (item instanceof Makanan) {
                int qty = quantities.get(i);
                total += item.getHarga() * qty;
            }
        }

        return total;
    }

    /**
     * Mendapatkan daftar minuman dalam pesanan
     *
     * @return ArrayList<MenuItem> - Daftar minuman
     */
    public ArrayList<MenuItem> getMinumanList() {
        ArrayList<MenuItem> minumanList = new ArrayList<>();

        for (MenuItem item : items) {
            if (item instanceof Minuman) {
                minumanList.add(item);
            }
        }

        return minumanList;
    }

    // ==================== DISPLAY METHODS ====================
    /**
     * Tampilkan pesanan dalam format terstruktur
     */
    public void tampilkanPesanan() {
        if (isEmpty()) {
            System.out.println("Pesanan kosong.");
            return;
        }

        System.out.println(UIUtil.getEqualsLine());
        System.out.println(UIUtil.centerText("RINGKASAN PESANAN", 65));
        System.out.println(UIUtil.getEqualsLine());

        for (int i = 0; i < items.size(); i++) {
            MenuItem item = items.get(i);
            int qty = quantities.get(i);
            double totalHarga = item.getHarga() * qty;

            System.out.printf("%d. %-25s x%-3d @Rp %,10.0f = Rp %,10.0f\n",
                            i + 1, item.getNama(), qty, item.getHarga(), totalHarga);
        }

        System.out.println(UIUtil.getSeparatorLine());
        System.out.printf("Subtotal: %51s Rp %,10.0f\n", "", hitungSubtotal());
        System.out.println(UIUtil.getEqualsLine());
    }

    /**
     * Convert pesanan ke format String
     *
     * @return String - Representasi pesanan
     */
    @Override
    public String toString() {
        if (isEmpty()) {
            return "Pesanan kosong";
        }

        StringBuilder sb = new StringBuilder();
        sb.append(String.format("Pesanan (%d item):\n", items.size()));

        for (int i = 0; i < items.size(); i++) {
            MenuItem item = items.get(i);
            int qty = quantities.get(i);
            sb.append(String.format("  - %s x%d\n", item.getNama(), qty));
        }

        sb.append(String.format("Subtotal: Rp %,.0f", hitungSubtotal()));

        return sb.toString();
    }
}
