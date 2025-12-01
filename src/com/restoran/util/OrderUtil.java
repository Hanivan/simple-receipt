package com.restoran.util;

import com.restoran.app.Menu;

/**
 * Class OrderUtil - Utility untuk operasi order/pesanan
 * 
 * Berisi semua method yang berhubungan dengan pencarian dan manajemen pesanan
 * seperti mencari index menu dan slot kosong dalam array pesanan
 */
public class OrderUtil {
    
    /**
     * Mencari index menu yang sudah ada di pesanan
     * @param menu Menu - Menu object yang dicari
     * @param pesanan Menu[] - Array pesanan
     * @return int - Index menu jika ditemukan (-1 jika tidak ada)
     */
    public static int cariIndexMenuDalamPesanan(Menu menu, Menu[] pesanan) {
        if (menu == null)
            return -1;

        // Loop Structure: for loop untuk mencari menu dalam pesanan
        for (int i = 0; i < pesanan.length; i++) {
            if (pesanan[i] != null && pesanan[i].getNama().equals(menu.getNama())) {
                return i;
            }
        }

        return -1;
    }

    /**
     * Mencari slot kosong pertama di array pesanan
     * @param pesanan Menu[] - Array pesanan
     * @return int - Index slot kosong (-1 jika semua penuh)
     */
    public static int cariSlotKosong(Menu[] pesanan) {
        // Loop Structure: for loop untuk mencari slot kosong pertama
        for (int i = 0; i < pesanan.length; i++) {
            if (pesanan[i] == null) {
                return i;
            }
        }
        return -1;
    }

    /**
     * Menambahkan satu item menu ke pesanan dengan pengecekan duplikat
     * @param namaMenu String - Nama menu yang akan ditambahkan
     * @param qty int - Jumlah item
     * @param pesanan Menu[] - Array pesanan (akan dimodifikasi)
     * @param jumlah int[] - Array jumlah (akan dimodifikasi)
     */
    public static void tambahkanItemKePesanan(String namaMenu, int qty, Menu[] pesanan, int[] jumlah) {
        Menu menu = Menu.cariMenu(namaMenu);
        if (menu != null) {
            int indexExisting = cariIndexMenuDalamPesanan(menu, pesanan);

            if (indexExisting != -1) {
                jumlah[indexExisting] += qty;
                System.out.printf("[+] %s (x%d) ditambahkan ke pesanan yang sudah ada (total: x%d)\n",
                        menu.getNama(), qty, jumlah[indexExisting]);
            } else {
                int slotKosong = cariSlotKosong(pesanan);
                if (slotKosong != -1) {
                    pesanan[slotKosong] = menu;
                    jumlah[slotKosong] = qty;
                    System.out.printf("[+] %s (x%d) ditambahkan ke pesanan\n", menu.getNama(), qty);
                } else {
                    System.out.printf("[!] Pesanan penuh, tidak bisa menambahkan %s\n", namaMenu);
                }
            }
        } else {
            System.out.printf("[!] Menu '%s' tidak ditemukan!\n", namaMenu);
        }
    }
}
