package com.restoran.app;

import java.util.Scanner;

import com.restoran.service.DemoService;
import com.restoran.service.MenuService;
import com.restoran.service.OrderService;
import com.restoran.util.ArrayUtil;
import com.restoran.util.BillingUtil;
import com.restoran.util.InputUtil;
import com.restoran.util.UIUtil;

/**
 * Class Main - Aplikasi Pemesanan Restoran
 *
 * DATA TYPES & STRUCTURES USED:
 * 1. Array (Menu[], String[], int[]) - Fixed-size collection untuk menyimpan
 * data
 * 2. Primitive types (double, int) - Tipe data dasar untuk angka
 * 3. Object types (String, Menu, Scanner) - Tipe data reference/object
 * 4. Constants (final) - Nilai tetap yang tidak berubah
 *
 * DESIGN DECISION:
 * - Array digunakan karena ukuran data tetap (max 4 pesanan, 12 menu)
 * - Lebih sederhana dan efisien untuk data dengan ukuran tetap
 * - Sesuai dengan requirement tanpa menggunakan loop/pengulangan
 */
public class Main {
    // ==================== CONSTANTS ====================
    // Konstanta untuk pilihan menu utama (menghindari magic strings)
    private static final int MENU_CUSTOMER = 1;
    private static final int MENU_OWNER = 2;
    private static final int MENU_DEMO = 3;
    private static final int MENU_EXIT = 4;

    // Konstanta untuk menu customer
    private static final int CUSTOMER_ORDER = 1;
    private static final int CUSTOMER_BACK = 2;

    // Konstanta untuk menu owner
    private static final int OWNER_ADD = 1;
    private static final int OWNER_EDIT = 2;
    private static final int OWNER_DELETE = 3;
    private static final int OWNER_VIEW = 4;
    private static final int OWNER_BACK = 5;

    // Scanner global untuk semua input
    private static Scanner scanner = new Scanner(System.in);

    // Method utama dengan do-while loop dan switch-case
    public static void main(String[] args) {
        boolean running = true;

        UIUtil.tampilkanHeader("SELAMAT DATANG DI RESTORAN KAMI");

        // Loop Structure: do-while loop untuk main menu navigation
        // Loop akan berjalan minimal 1 kali, lalu cek kondisi di akhir
        do {
            tampilkanMenuUtama();
            int pilihan = getMenuChoice();

            // Decision Structure: switch-case untuk menu selection (REQUIRED!)
            // Lebih efisien dan readable dibanding multiple if-else
            switch (pilihan) {
                case MENU_CUSTOMER:
                    menuPelanggan();
                    break;
                case MENU_OWNER:
                    menuPemilik();
                    break;
                case MENU_DEMO:
                    DemoService.jalankanSkenarioDemo();
                    break;
                case MENU_EXIT:
                    running = false;
                    System.out.println("\nTerima kasih telah menggunakan sistem kami!");
                    break;
                default:
                    System.out.println("\n! Pilihan tidak valid. Silakan pilih 1-4.");
                    break;
            }
        } while (running);

        scanner.close();
    }

    // ==================== MENU SYSTEM ====================
    /**
     * Menampilkan menu utama dengan pilihan role
     */
    private static void tampilkanMenuUtama() {
        System.out.println("\n");
        UIUtil.tampilkanGarisPemisah();
        System.out.println(UIUtil.centerText("MENU UTAMA", 65));
        UIUtil.tampilkanGarisPemisah();
        System.out.println("1. Mode Pelanggan (Pesan Menu)");
        System.out.println("2. Mode Pemilik (Kelola Menu)");
        System.out.println("3. Lihat Demo Skenario");
        System.out.println("4. Keluar");
        System.out.print("\nPilihan Anda (1-4): ");
    }

    /**
     * Mendapatkan pilihan menu dari user dengan validasi
     * Loop Structure: while loop untuk retry input yang invalid
     *
     * @return int - Pilihan menu yang valid
     */
    private static int getMenuChoice() {
        while (true) {
            try {
                String input = scanner.nextLine().trim();
                int pilihan = Integer.parseInt(input);
                return pilihan;
            } catch (NumberFormatException e) {
                System.out.print("! Input harus berupa angka. Pilih lagi: ");
            }
        }
    }

    /**
     * Menu untuk pelanggan (order makanan/minuman)
     * Loop Structure: do-while loop untuk customer menu navigation
     */
    private static void menuPelanggan() {
        boolean customerRunning = true;

        do {
            System.out.println("\n");
            UIUtil.tampilkanGarisPemisah();
            System.out.println(UIUtil.centerText("MODE PELANGGAN", 65));
            UIUtil.tampilkanGarisPemisah();
            Menu.tampilkanDaftarMenu();

            System.out.println("\n1. Mulai Pemesanan");
            System.out.println("2. Kembali ke Menu Utama");
            System.out.print("\nPilihan Anda (1-2): ");

            int pilihan = getMenuChoice();

            switch (pilihan) {
                case CUSTOMER_ORDER:
                    inputInteraktif();
                    break;
                case CUSTOMER_BACK:
                    customerRunning = false;
                    break;
                default:
                    System.out.println("\n! Pilihan tidak valid. Silakan pilih 1-2.");
                    break;
            }
        } while (customerRunning);
    }

    /**
     * Menu untuk pemilik (CRUD menu)
     * Loop Structure: do-while loop untuk owner menu navigation
     * Decision Structure: switch-case untuk CRUD operations
     */
    private static void menuPemilik() {
        boolean ownerRunning = true;

        do {
            UIUtil.tampilkanMenuPemilik();
            int pilihan = getMenuChoice();

            switch (pilihan) {
                case OWNER_ADD:
                    MenuService.tambahMenuBaru(scanner);
                    break;
                case OWNER_EDIT:
                    MenuService.ubahHargaMenu(scanner);
                    break;
                case OWNER_DELETE:
                    MenuService.hapusMenu(scanner);
                    break;
                case OWNER_VIEW:
                    Menu.tampilkanDaftarMenu();
                    break;
                case OWNER_BACK:
                    ownerRunning = false;
                    break;
                default:
                    System.out.println("\n! Pilihan tidak valid. Silakan pilih 1-5.");
                    break;
            }
        } while (ownerRunning);
    }

    // ==================== ORDER PROCESSING ====================
    /**
     * Memproses pesanan dari input user
     * Data Structure: Parallel Arrays
     * - namaPesanan[i] berisi String nama menu
     * - jumlahPesanan[i] berisi int quantity
     * - pesanan[i] akan berisi Menu object hasil pencarian
     * - jumlah[i] akan berisi quantity final (setelah merge duplicate)
     *
     * Pattern: Input Array → Processing → Output Array
     * Decision Structure: Sequential if statements (no loops per requirement)
     *
     * @param namaPesanan   String[] - Array nama menu yang dipesan
     * @param jumlahPesanan int[] - Array jumlah untuk setiap menu
     * @param totalItem     int - Jumlah item yang valid di array
     *                      Data Type: String[], int[] (parallel arrays), int
     *                      (counter)
     */
    private static void prosesPesanan(String[] namaPesanan, int[] jumlahPesanan, int totalItem) {
        // Data Type: Dynamic array initialization based on totalItem
        // Array size includes extra space for BOGO and other promos
        Menu[] pesanan = new Menu[totalItem > 0 ? totalItem + 5 : 10]; // +5 for BOGO/promos
        int[] jumlah = new int[totalItem > 0 ? totalItem + 5 : 10]; // +5 for BOGO/promos

        System.out.println("\n>> MEMPROSES PESANAN...\n");

        // Loop Structure: for loop untuk memproses setiap item pesanan
        // Iterasi dari 0 sampai totalItem untuk memproses semua pesanan
        for (int i = 0; i < totalItem; i++) {
            OrderService.prosesSatuItem(namaPesanan[i], jumlahPesanan[i], pesanan, jumlah);
        }

        // Check for BOGO (Buy One Get One) promo for beverages
        Menu bogoMenu = OrderService.aplikasiPromoBOGO(pesanan, jumlah, false, scanner);

        // Cetak struk menggunakan BillingUtil dengan info BOGO
        BillingUtil.cetakStrukPesanan(pesanan, jumlah, bogoMenu);
    }

    // Method untuk input interaktif dari pengguna
    // Loop Structure: while loop untuk unlimited order input
    private static void inputInteraktif() {
        // Dynamic arrays - start with initial capacity and expand as needed
        int capacity = 10; // Initial capacity
        String[] namaPesanan = new String[capacity];
        int[] jumlahPesanan = new int[capacity];
        int totalItem = 0;

        InputUtil.tampilkanInstruksiForm();
        System.out.println("Ketik '" + InputUtil.getKeywordSelesai() + "' untuk menyelesaikan pesanan\n");

        // Loop Structure: while loop untuk input tak terbatas
        boolean selesai = false;
        int nomorPesanan = 1;

        while (!selesai) {
            // Expand arrays if needed (dynamic array pattern)
            if (totalItem >= capacity) {
                capacity = capacity * 2; // Double the capacity
                namaPesanan = ArrayUtil.expandStringArray(namaPesanan, capacity);
                jumlahPesanan = ArrayUtil.expandIntArray(jumlahPesanan, capacity);
            }

            InputUtil.InputResult result = getInputPesanan(nomorPesanan);

            // Check for completion (null result means "selesai" was entered)
            if (result == null) {
                selesai = true;
            } else {
                namaPesanan[totalItem] = result.namaMenu;
                jumlahPesanan[totalItem] = result.jumlah;
                totalItem++;
                nomorPesanan++;
            }
        }

        if (totalItem > 0) {
            // Show summary and confirm before processing
            konfirmasiDanEditPesanan(namaPesanan, jumlahPesanan, totalItem, capacity);
        } else {
            System.out.println("\nTidak ada pesanan yang dimasukkan.");
        }
    }

    /**
     * Menampilkan ringkasan pesanan sebelum konfirmasi
     * Loop Structure: for loop untuk menampilkan semua item pesanan
     *
     * @param namaPesanan   String[] - Array nama menu
     * @param jumlahPesanan int[] - Array jumlah
     * @param totalItem     int - Jumlah item yang valid
     */
    private static void tampilkanRingkasanPesanan(String[] namaPesanan, int[] jumlahPesanan, int totalItem) {
        System.out.println("\n");
        UIUtil.tampilkanGarisPemisah();
        System.out.println(UIUtil.centerText("RINGKASAN PESANAN ANDA", 65));
        UIUtil.tampilkanGarisPemisah();
        System.out.println();

        // Loop Structure: for loop untuk menampilkan ringkasan
        for (int i = 0; i < totalItem; i++) {
            Menu menu = Menu.cariMenu(namaPesanan[i]);
            if (menu != null) {
                double totalHarga = menu.getHarga() * jumlahPesanan[i];
                System.out.printf("%d. %-25s x%-3d @Rp %,10.0f = Rp %,10.0f\n",
                        i + 1, namaPesanan[i], jumlahPesanan[i], menu.getHarga(), totalHarga);
            }
        }

        System.out.println();
        UIUtil.tampilkanGarisPemisah();
    }

    /**
     * Konfirmasi pesanan dengan opsi edit
     * Loop Structure: do-while loop untuk konfirmasi dan edit
     * Decision Structure: switch-case untuk menu edit
     *
     * @param namaPesanan   String[] - Array nama menu
     * @param jumlahPesanan int[] - Array jumlah
     * @param totalItem     int - Jumlah item (akan dimodifikasi jika ada perubahan)
     * @param capacity      int - Kapasitas array
     */
    private static void konfirmasiDanEditPesanan(String[] namaPesanan, int[] jumlahPesanan,
                                                   int totalItem, int capacity) {
        boolean konfirmasiSelesai = false;
        int currentTotal = totalItem;
        int currentCapacity = capacity;

        // Loop Structure: do-while loop untuk konfirmasi berulang
        do {
            // Tampilkan ringkasan
            tampilkanRingkasanPesanan(namaPesanan, jumlahPesanan, currentTotal);

            // Konfirmasi
            System.out.println("\nApakah pesanan sudah benar?");
            System.out.println("1. Ya, Proses Pesanan");
            System.out.println("2. Tidak, Edit Pesanan");
            System.out.print("\nPilihan Anda (1-2): ");

            int pilihan = getMenuChoice();

            // Decision Structure: switch-case untuk pilihan konfirmasi
            switch (pilihan) {
                case 1:
                    // Validasi: cek jika pesanan kosong
                    if (currentTotal == 0) {
                        System.out.println("\n! Tidak ada pesanan yang dapat diproses.");
                        System.out.println("Silakan tambah item terlebih dahulu atau batalkan pesanan.\n");
                        // Kembali ke menu edit
                        EditResult result = menuEditPesanan(namaPesanan, jumlahPesanan,
                                                             currentTotal, currentCapacity);
                        currentTotal = result.totalItem;
                        currentCapacity = result.capacity;
                        namaPesanan = result.namaPesanan;
                        jumlahPesanan = result.jumlahPesanan;
                    } else {
                        // Proses pesanan jika ada item
                        konfirmasiSelesai = true;
                        prosesPesanan(namaPesanan, jumlahPesanan, currentTotal);
                    }
                    break;
                case 2:
                    // Edit pesanan
                    EditResult result = menuEditPesanan(namaPesanan, jumlahPesanan,
                                                         currentTotal, currentCapacity);
                    currentTotal = result.totalItem;
                    currentCapacity = result.capacity;
                    namaPesanan = result.namaPesanan;
                    jumlahPesanan = result.jumlahPesanan;
                    break;
                default:
                    System.out.println("\n! Pilihan tidak valid. Silakan pilih 1 atau 2.");
                    break;
            }
        } while (!konfirmasiSelesai);
    }

    /**
     * Menu untuk edit pesanan (tambah/ubah/hapus item)
     * Loop Structure: do-while loop untuk edit berulang
     * Decision Structure: switch-case untuk operasi edit
     *
     * @param namaPesanan   String[] - Array nama menu
     * @param jumlahPesanan int[] - Array jumlah
     * @param totalItem     int - Jumlah item saat ini
     * @param capacity      int - Kapasitas array saat ini
     * @return EditResult - Result dengan array dan totalItem yang sudah diupdate
     */
    private static EditResult menuEditPesanan(String[] namaPesanan, int[] jumlahPesanan,
                                               int totalItem, int capacity) {
        boolean selesaiEdit = false;
        int currentTotal = totalItem;
        int currentCapacity = capacity;

        // Loop Structure: do-while loop untuk edit menu
        do {
            System.out.println("\n");
            UIUtil.tampilkanGarisPemisah();
            System.out.println(UIUtil.centerText("EDIT PESANAN", 65));
            UIUtil.tampilkanGarisPemisah();
            System.out.println("\n1. Ubah Jumlah Item");
            System.out.println("2. Tambah Item Baru");
            System.out.println("3. Hapus Item");
            System.out.println("4. Batalkan Semua Pesanan");
            System.out.println("5. Selesai Edit");
            System.out.print("\nPilihan Anda (1-5): ");

            int pilihan = getMenuChoice();

            // Decision Structure: switch-case untuk operasi edit
            switch (pilihan) {
                case 1: // Ubah jumlah
                    if (currentTotal > 0) {
                        System.out.print("\nNomor item yang akan diubah (1-" + currentTotal + "): ");
                        int nomor = getMenuChoice();
                        if (nomor >= 1 && nomor <= currentTotal) {
                            System.out.print("Jumlah baru: ");
                            int jumlahBaru = getMenuChoice();
                            if (jumlahBaru > 0) {
                                jumlahPesanan[nomor - 1] = jumlahBaru;
                                System.out.println("\nJumlah berhasil diubah!");
                            } else {
                                System.out.println("\n! Jumlah harus lebih dari 0");
                            }
                        } else {
                            System.out.println("\n! Nomor tidak valid");
                        }
                    } else {
                        System.out.println("\n! Tidak ada item untuk diubah");
                    }
                    break;

                case 2: // Tambah item baru
                    // Expand arrays if needed
                    if (currentTotal >= currentCapacity) {
                        currentCapacity = currentCapacity * 2;
                        namaPesanan = ArrayUtil.expandStringArray(namaPesanan, currentCapacity);
                        jumlahPesanan = ArrayUtil.expandIntArray(jumlahPesanan, currentCapacity);
                    }

                    InputUtil.InputResult result = getInputPesanan(currentTotal + 1);
                    if (result != null) {
                        namaPesanan[currentTotal] = result.namaMenu;
                        jumlahPesanan[currentTotal] = result.jumlah;
                        currentTotal++;
                        System.out.println("\nItem berhasil ditambahkan!");
                    }
                    break;

                case 3: // Hapus item
                    if (currentTotal > 0) {
                        System.out.print("\nNomor item yang akan dihapus (1-" + currentTotal + "): ");
                        int nomor = getMenuChoice();
                        if (nomor >= 1 && nomor <= currentTotal) {
                            // Shift elements left (remove item)
                            // Loop Structure: for loop untuk shift array
                            for (int i = nomor - 1; i < currentTotal - 1; i++) {
                                namaPesanan[i] = namaPesanan[i + 1];
                                jumlahPesanan[i] = jumlahPesanan[i + 1];
                            }
                            currentTotal--;
                            System.out.println("\nItem berhasil dihapus!");
                        } else {
                            System.out.println("\n! Nomor tidak valid");
                        }
                    } else {
                        System.out.println("\n! Tidak ada item untuk dihapus");
                    }
                    break;

                case 4: // Batalkan semua pesanan
                    if (InputUtil.konfirmasi(scanner, "YAKIN ingin membatalkan SEMUA pesanan?")) {
                        // Set total to 0 (empty order)
                        currentTotal = 0;
                        System.out.println("\nSemua pesanan dibatalkan!");
                        selesaiEdit = true;
                    } else {
                        System.out.println("\n! Batal membatalkan pesanan");
                    }
                    break;

                case 5: // Selesai edit
                    selesaiEdit = true;
                    break;

                default:
                    System.out.println("\n! Pilihan tidak valid. Silakan pilih 1-5.");
                    break;
            }
        } while (!selesaiEdit);

        return new EditResult(namaPesanan, jumlahPesanan, currentTotal, currentCapacity);
    }

    /**
     * Inner class untuk menyimpan hasil edit
     */
    private static class EditResult {
        String[] namaPesanan;
        int[] jumlahPesanan;
        int totalItem;
        int capacity;

        EditResult(String[] namaPesanan, int[] jumlahPesanan, int totalItem, int capacity) {
            this.namaPesanan = namaPesanan;
            this.jumlahPesanan = jumlahPesanan;
            this.totalItem = totalItem;
            this.capacity = capacity;
        }
    }

    // Method helper untuk mendapatkan input dengan retry jika format invalid atau menu tidak ditemukan
    private static InputUtil.InputResult getInputPesanan(int nomorPesanan) {
        while (true) {
            try {
                InputUtil.InputResult result = InputUtil.getInputPesanan(scanner, nomorPesanan);
                return result;
            } catch (IllegalArgumentException e) {
                // Check if this is a TAB_TOGGLE request
                if (e.getMessage().equals("TAB_TOGGLE")) {
                    // Redisplay menu with updated toggle state
                    Menu.tampilkanDaftarMenu();
                    continue;  // Ask for input again
                }
                System.out.println("! " + e.getMessage());
            } catch (java.util.NoSuchElementException e) {
                return null;
            }
        }
    }

}
