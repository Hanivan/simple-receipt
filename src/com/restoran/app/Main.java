package com.restoran.app;

import java.util.Scanner;
import java.io.IOException;

import com.restoran.model.MenuManager;
import com.restoran.model.MenuItem;
import com.restoran.model.Pesanan;
import com.restoran.service.MenuService;
import com.restoran.service.OrderService;
import com.restoran.util.BillingUtil;
import com.restoran.util.FileIOUtil;
import com.restoran.util.InputUtil;
import com.restoran.util.UIUtil;
import com.restoran.exception.PesananKosongException;
import com.restoran.exception.OrderCancelledException;
import com.restoran.exception.FileFormatException;
import java.io.FileNotFoundException;

/**
 * Class MainOOP - Aplikasi Pemesanan Restoran (OOP Version)
 *
 * Tugas 3: Full OOP Implementation with:
 * - Abstract MenuItem class with inheritance (Makanan, Minuman)
 * - ArrayList-based data management (MenuManager, Pesanan)
 * - File I/O operations (save/load menu, save receipts)
 * - Exception handling (custom exceptions + IOException)
 *
 * All previous features preserved:
 * - Loop structures (for, while, do-while)
 * - Decision structures (if-else, switch-case)
 * - Service pattern architecture
 * - BOGO promo
 * - Dynamic order management
 */
public class Main {
    // ==================== CONSTANTS ====================
    private static final int MENU_CUSTOMER = 1;
    private static final int MENU_OWNER = 2;
    private static final int MENU_EXIT = 3;

    // Customer menu
    private static final int CUSTOMER_ORDER = 1;
    private static final int CUSTOMER_BACK = 2;

    // Owner menu
    private static final int OWNER_ADD = 1;
    private static final int OWNER_EDIT = 2;
    private static final int OWNER_DELETE = 3;
    private static final int OWNER_VIEW = 4;
    private static final int OWNER_SAVE = 5;
    private static final int OWNER_LOAD = 6;
    private static final int OWNER_BACK = 7;

    // Scanner global
    private static Scanner scanner = new Scanner(System.in);

    // MenuManager instance (replaces static Menu)
    private static MenuManager menuManager;

    public static void main(String[] args) {
        // Initialize MenuManager with default menu
        menuManager = new MenuManager();

        boolean running = true;

        UIUtil.tampilkanHeader("SELAMAT DATANG DI RESTORAN KAMI");
        System.out.println(UIUtil.centerText("Pemrograman Berbasis Desktop 279 - Tugas 3", 65));
        System.out.println();

        do {
            tampilkanMenuUtama();
            int pilihan = getMenuChoice();

            switch (pilihan) {
                case MENU_CUSTOMER:
                    menuPelanggan();
                    break;
                case MENU_OWNER:
                    menuPemilik();
                    break;
                case MENU_EXIT:
                    running = false;
                    System.out.println("\nTerima kasih telah menggunakan sistem kami!");
                    break;
                default:
                    System.out.println("\n[!] Pilihan tidak valid. Silakan pilih 1-3.");
                    break;
            }
        } while (running);

        scanner.close();
    }

    // ==================== MENU SYSTEM ====================
    private static void tampilkanMenuUtama() {
        System.out.println("\n");
        UIUtil.tampilkanGarisPemisah();
        System.out.println(UIUtil.centerText("MENU UTAMA", 65));
        UIUtil.tampilkanGarisPemisah();
        System.out.println("1. Mode Pelanggan (Pesan Menu)");
        System.out.println("2. Mode Pemilik (Kelola Menu)");
        System.out.println("3. Keluar");
        System.out.print("\nPilihan Anda (1-3): ");
    }

    private static int getMenuChoice() {
        while (true) {
            try {
                String input = scanner.nextLine().trim();
                int pilihan = Integer.parseInt(input);
                return pilihan;
            } catch (NumberFormatException e) {
                System.out.print("[!] Input harus berupa angka. Pilih lagi: ");
            }
        }
    }

    // ==================== CUSTOMER MODE ====================
    private static void menuPelanggan() {
        boolean customerRunning = true;

        do {
            System.out.println("\n");
            UIUtil.tampilkanGarisPemisah();
            System.out.println(UIUtil.centerText("MODE PELANGGAN", 65));
            UIUtil.tampilkanGarisPemisah();
            menuManager.tampilkanSemuaMenu();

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
                    System.out.println("\n[!] Pilihan tidak valid. Silakan pilih 1-2.");
                    break;
            }
        } while (customerRunning);
    }

    private static void inputInteraktif() {
        Pesanan pesanan = new Pesanan();

        InputUtil.tampilkanInstruksiForm();
        System.out.println("Ketik '" + InputUtil.getKeywordSelesai() + "' untuk menyelesaikan pesanan\n");

        boolean selesai = false;
        boolean dibatalkan = false;
        int nomorPesanan = 1;

        while (!selesai && !dibatalkan) {
            try {
                InputUtil.InputResult result = getInputPesanan(nomorPesanan);

                if (result == null) {
                    selesai = true;
                } else {
                    OrderService.prosesSatuItem(result.namaMenu, result.jumlah, pesanan, menuManager);
                    nomorPesanan++;
                }
            } catch (OrderCancelledException e) {
                dibatalkan = true;
            }
        }

        if (dibatalkan) {
            System.out.println("\n[i] Pesanan dibatalkan.");
        } else if (!pesanan.isEmpty()) {
            konfirmasiDanEditPesanan(pesanan);
        } else {
            System.out.println("\nTidak ada pesanan yang dimasukkan.");
        }
    }

    private static void konfirmasiDanEditPesanan(Pesanan pesanan) {
        boolean konfirmasiSelesai = false;

        do {
            pesanan.tampilkanPesanan();

            System.out.println("\nApakah pesanan sudah benar?");
            System.out.println("1. Ya, Proses Pesanan");
            System.out.println("2. Tidak, Edit Pesanan");
            System.out.println("3. Batalkan Pesanan");
            System.out.print("\nPilihan Anda (1-3): ");

            int pilihan = getMenuChoice();

            switch (pilihan) {
                case 1:
                    if (pesanan.isEmpty()) {
                        System.out.println("\n[!] Tidak ada pesanan yang dapat diproses.");
                        System.out.println("Silakan tambah item terlebih dahulu atau batalkan pesanan.\n");
                    } else {
                        konfirmasiSelesai = true;
                        prosesPesanan(pesanan);
                    }
                    break;
                case 2:
                    menuEditPesanan(pesanan);
                    break;
                case 3:
                    // Batalkan pesanan - konfirmasi dulu
                    if (InputUtil.konfirmasi(scanner, "Yakin ingin membatalkan pesanan?")) {
                        System.out.println("\n[i] Pesanan dibatalkan.");
                        konfirmasiSelesai = true; // Keluar dari loop
                    }
                    break;
                default:
                    System.out.println("\n[!] Pilihan tidak valid. Silakan pilih 1-3.");
                    break;
            }
        } while (!konfirmasiSelesai);
    }

    private static void menuEditPesanan(Pesanan pesanan) {
        boolean selesaiEdit = false;

        do {
            System.out.println("\n");
            UIUtil.tampilkanGarisPemisah();
            System.out.println(UIUtil.centerText("EDIT PESANAN", 65));
            UIUtil.tampilkanGarisPemisah();
            System.out.println("\n1. Ubah Jumlah Item");
            System.out.println("2. Tambah Item Baru");
            System.out.println("3. Hapus Item");
            System.out.println("4. Selesai Edit");
            System.out.print("\nPilihan Anda (1-4): ");

            int pilihan = getMenuChoice();

            switch (pilihan) {
                case 1: // Ubah jumlah
                    if (!pesanan.isEmpty()) {
                        pesanan.tampilkanPesanan();
                        System.out.print("\nNomor item yang akan diubah (1-" + pesanan.getItems().size() + "): ");
                        int nomor = getMenuChoice();
                        if (nomor >= 1 && nomor <= pesanan.getItems().size()) {
                            System.out.print("Jumlah baru: ");
                            int jumlahBaru = getMenuChoice();
                            if (jumlahBaru > 0) {
                                pesanan.updateQuantity(nomor - 1, jumlahBaru);
                                System.out.println("\nJumlah berhasil diubah!");
                            } else {
                                System.out.println("\n[!] Jumlah harus lebih dari 0");
                            }
                        } else {
                            System.out.println("\n[!] Nomor tidak valid");
                        }
                    } else {
                        System.out.println("\n[!] Tidak ada item untuk diubah");
                    }
                    break;

                case 2: // Tambah item baru
                    try {
                        InputUtil.InputResult result = getInputPesanan(pesanan.getItems().size() + 1);
                        if (result != null) {
                            OrderService.prosesSatuItem(result.namaMenu, result.jumlah, pesanan, menuManager);
                            System.out.println("\nItem berhasil ditambahkan!");
                        }
                    } catch (OrderCancelledException e) {
                        // Batal menambah item, lanjutkan edit
                        System.out.println("\n[i] Batal menambah item.");
                    }
                    break;

                case 3: // Hapus item
                    if (!pesanan.isEmpty()) {
                        pesanan.tampilkanPesanan();
                        System.out.print("\nNomor item yang akan dihapus (1-" + pesanan.getItems().size() + "): ");
                        int nomor = getMenuChoice();
                        if (nomor >= 1 && nomor <= pesanan.getItems().size()) {
                            pesanan.hapusItem(nomor - 1);
                            System.out.println("\nItem berhasil dihapus!");
                        } else {
                            System.out.println("\n[!] Nomor tidak valid");
                        }
                    } else {
                        System.out.println("\n[!] Tidak ada item untuk dihapus");
                    }
                    break;

                case 4: // Selesai edit
                    selesaiEdit = true;
                    break;

                default:
                    System.out.println("\n[!] Pilihan tidak valid. Silakan pilih 1-4.");
                    break;
            }
        } while (!selesaiEdit);
    }

    private static void prosesPesanan(Pesanan pesanan) {
        System.out.println("\n>> MEMPROSES PESANAN...\n");

        // Apply BOGO promo
        MenuItem bogoMenu = OrderService.aplikasiPromoBOGO(pesanan, menuManager, false, scanner);

        // Print receipt to console
        BillingUtil.cetakStrukPesanan(pesanan, bogoMenu);

        // Save receipt to file
        try {
            String filename = FileIOUtil.simpanStruk(pesanan, menuManager, bogoMenu);
            System.out.println("\n[i] Struk berhasil disimpan: " + filename);
        } catch (PesananKosongException e) {
            System.out.println("\n[!] Gagal menyimpan struk: " + e.getMessage());
        } catch (IOException e) {
            System.out.println("\n[!] Error saat menyimpan struk: " + e.getMessage());
        }
    }

    private static InputUtil.InputResult getInputPesanan(int nomorPesanan) throws OrderCancelledException {
        while (true) {
            try {
                return InputUtil.getInputPesanan(scanner, nomorPesanan, menuManager);
            } catch (IllegalArgumentException e) {
                // Check if this is --kode toggle command
                if ("TAB_TOGGLE".equals(e.getMessage())) {
                    // Redisplay menu with updated kode visibility
                    System.out.println();
                    menuManager.tampilkanSemuaMenu();
                    System.out.println();
                    // Continue to next iteration (ask for input again)
                } else {
                    System.out.println("[!] " + e.getMessage());
                }
            } catch (java.util.NoSuchElementException e) {
                return null;
            }
        }
    }

    // ==================== OWNER MODE ====================
    private static void menuPemilik() {
        boolean ownerRunning = true;

        do {
            tampilkanMenuPemilik();
            int pilihan = getMenuChoice();

            switch (pilihan) {
                case OWNER_ADD:
                    MenuService.tambahMenuBaru(scanner, menuManager);
                    break;
                case OWNER_EDIT:
                    MenuService.ubahHargaMenu(scanner, menuManager);
                    break;
                case OWNER_DELETE:
                    MenuService.hapusMenu(scanner, menuManager);
                    break;
                case OWNER_VIEW:
                    menuManager.tampilkanSemuaMenu();
                    System.out.println("\n" + menuManager.getStatistik());
                    break;
                case OWNER_SAVE:
                    simpanMenuKeFile();
                    break;
                case OWNER_LOAD:
                    muatMenuDariFile();
                    break;
                case OWNER_BACK:
                    ownerRunning = false;
                    break;
                default:
                    System.out.println("\n[!] Pilihan tidak valid. Silakan pilih 1-7.");
                    break;
            }
        } while (ownerRunning);
    }

    private static void tampilkanMenuPemilik() {
        System.out.println("\n");
        UIUtil.tampilkanGarisPemisah();
        System.out.println(UIUtil.centerText("MODE PEMILIK", 65));
        UIUtil.tampilkanGarisPemisah();
        System.out.println("1. Tambah Menu Baru");
        System.out.println("2. Ubah Harga Menu");
        System.out.println("3. Hapus Menu");
        System.out.println("4. Lihat Semua Menu");
        System.out.println("5. Simpan Menu ke File");
        System.out.println("6. Muat Menu dari File");
        System.out.println("7. Kembali ke Menu Utama");
        System.out.print("\nPilihan Anda (1-7): ");
    }

    private static void simpanMenuKeFile() {
        System.out.println("\n");
        UIUtil.tampilkanGarisPemisah();
        System.out.println(UIUtil.centerText("SIMPAN MENU KE FILE", 65));
        UIUtil.tampilkanGarisPemisah();

        System.out.print("Nama file (tanpa ekstensi): ");
        String filename = scanner.nextLine().trim();

        if (filename.isEmpty()) {
            System.out.println("[!] Nama file tidak boleh kosong");
            return;
        }

        System.out.println("\nPilih format:");
        System.out.println("1. TXT (Plain Text)");
        System.out.println("2. CSV (Excel-compatible)");
        System.out.println("3. JSON");
        System.out.print("\nPilihan Anda (1-3): ");

        int pilihan = getMenuChoice();
        String format = "";

        switch (pilihan) {
            case 1:
                format = "TXT";
                break;
            case 2:
                format = "CSV";
                break;
            case 3:
                format = "JSON";
                break;
            default:
                System.out.println("[!] Pilihan tidak valid");
                return;
        }

        try {
            FileIOUtil.simpanMenu(menuManager, filename, format);
        } catch (IOException e) {
            System.out.println("\n[!] Error saat menyimpan menu: " + e.getMessage());
        }
    }

    private static void muatMenuDariFile() {
        System.out.println("\n");
        UIUtil.tampilkanGarisPemisah();
        System.out.println(UIUtil.centerText("MUAT MENU DARI FILE", 65));
        UIUtil.tampilkanGarisPemisah();

        System.out.print("Nama file (dengan ekstensi, misal: menu.txt): ");
        String filename = scanner.nextLine().trim();

        if (filename.isEmpty()) {
            System.out.println("[!] Nama file tidak boleh kosong");
            return;
        }

        // Detect format from extension
        String format = FileIOUtil.detectFormat(filename);

        System.out.println("\nFormat terdeteksi: " + format);
        System.out.println("[!] PERINGATAN: Data menu saat ini akan digantikan!");

        if (InputUtil.konfirmasi(scanner, "Lanjutkan memuat menu?")) {
            try {
                MenuManager loadedMenu = FileIOUtil.muatMenu(filename, format);
                menuManager = loadedMenu;  // Replace current menu
                System.out.println("\n[i] Menu berhasil dimuat dari: data/" + filename);
                System.out.println("[i] Total item: " + menuManager.getJumlahItem());
            } catch (FileNotFoundException e) {
                System.out.println("\n[!] File tidak ditemukan: data/" + filename);
            } catch (FileFormatException e) {
                System.out.println("\n[!] Format file tidak valid: " + e.getMessage());
            } catch (IOException e) {
                System.out.println("\n[!] Error saat memuat menu: " + e.getMessage());
            }
        } else {
            System.out.println("[!] Batal memuat menu");
        }
    }
}
