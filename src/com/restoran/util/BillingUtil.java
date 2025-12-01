package com.restoran.util;

import com.restoran.model.MenuItem;
import com.restoran.model.Pesanan;

import java.util.ArrayList;

/**
 * Class BillingUtil - Utility untuk operasi billing/perhitungan dan struk
 *
 * Berisi semua method yang berhubungan dengan perhitungan harga,
 * promo, diskon, dan pencetakan struk pesanan
 *
 * Updated to work with MenuItem and Pesanan OOP classes
 */
public class BillingUtil {

    private static final double PAJAK_PERSEN = 0.10;
    private static final double BIAYA_PELAYANAN = 20000.0;
    private static final double DISKON_PERSEN = 0.10;
    private static final double THRESHOLD_DISKON = 100000.0;
    public static final double THRESHOLD_PROMO_MINUMAN = 50000.0;

    /**
     * Menghitung subtotal harga pesanan (sebelum pajak, service, diskon)
     *
     * @param pesanan Pesanan - Pesanan object
     * @return double - Total harga sebelum pajak dan service
     */
    public static double hitungSubtotal(Pesanan pesanan) {
        return pesanan.hitungSubtotal();
    }

    /**
     * Menghitung pajak (10% dari subtotal)
     * 
     * @param subtotal double - Subtotal pesanan
     * @return double - Nilai pajak
     *         Data Type: double (primitive type untuk floating point calculation)
     */
    public static double hitungPajak(double subtotal) {
        return subtotal * PAJAK_PERSEN;
    }

    /**
     * Menghitung total sebelum diskon (subtotal + pajak + service)
     * 
     * @param subtotal double - Subtotal pesanan
     * @return double - Total sebelum diskon
     *         Data Type: double (primitive)
     */
    public static double hitungTotalSebelumDiskon(double subtotal) {
        return subtotal + hitungPajak(subtotal) + BIAYA_PELAYANAN;
    }

    /**
     * Menghitung diskon jika memenuhi threshold
     * Decision Structure: if-else untuk conditional discount
     * 
     * @param totalSebelumDiskon double - Total sebelum diskon
     * @param subtotal           double - Subtotal untuk pengecekan threshold
     * @return double - Nilai diskon (0 jika tidak memenuhi threshold)
     *         Data Type: double (primitive), boolean comparison result
     */
    public static double hitungDiskon(double totalSebelumDiskon, double subtotal) {
        if (subtotal > THRESHOLD_DISKON) {
            return subtotal * DISKON_PERSEN;
        }
        return 0;
    }

    /**
     * Menghitung promo beli 1 gratis 1 minuman
     *
     * @param subtotal double - Subtotal pesanan
     * @param bogoMenu MenuItem - Menu yang dipilih untuk BOGO (null jika tidak ada)
     * @return double - Nilai diskon promo minuman
     */
    public static double hitungPromoMinuman(double subtotal, MenuItem bogoMenu) {
        if (subtotal > THRESHOLD_PROMO_MINUMAN && bogoMenu != null) {
            return bogoMenu.getHarga();
        }
        return 0;
    }

    /**
     * Mencetak detail item pesanan
     *
     * @param menu   MenuItem - MenuItem object
     * @param jumlah int - Jumlah item
     * @param nomor  int - Nomor urut
     */
    public static void cetakDetailItem(MenuItem menu, int jumlah, int nomor) {
        if (menu != null && jumlah > 0) {
            double totalItem = menu.getHarga() * jumlah;
            System.out.println(UIUtil.formatItemLine(nomor, menu.getNama(), jumlah, menu.getHarga(), totalItem));
        }
    }

    /**
     * Mencetak informasi biaya (label dan nilai)
     *
     * @param label String - Label untuk biaya
     * @param nilai double - Nilai biaya
     */
    public static void cetakInfoBiaya(String label, double nilai) {
        System.out.println(UIUtil.formatBillingInfo(label, nilai));
    }

    /**
     * Mencetak struk pesanan lengkap dengan semua perhitungan
     *
     * @param pesanan Pesanan - Pesanan object
     * @param bogoMenu MenuItem - Menu yang dipilih untuk BOGO (null jika tidak ada)
     */
    public static void cetakStrukPesanan(Pesanan pesanan, MenuItem bogoMenu) {
        System.out.println("\n");
        System.out.println(UIUtil.getEqualsLine());
        System.out.println(UIUtil.getReceiptHeader());
        System.out.println(UIUtil.getEqualsLine());
        System.out.println();

        // Detail pesanan
        int nomor = 1;
        ArrayList<MenuItem> items = pesanan.getItems();
        ArrayList<Integer> quantities = pesanan.getQuantities();

        // Loop Structure: for loop untuk mencetak detail setiap item
        for (int i = 0; i < items.size(); i++) {
            cetakDetailItem(items.get(i), quantities.get(i), nomor++);
        }

        System.out.println(UIUtil.getSeparatorLine());

        // Perhitungan biaya
        double subtotal = hitungSubtotal(pesanan);
        double pajak = hitungPajak(subtotal);
        double totalSebelumDiskon = hitungTotalSebelumDiskon(subtotal);
        double diskon = hitungDiskon(totalSebelumDiskon, subtotal);
        double promoMinuman = hitungPromoMinuman(subtotal, bogoMenu);

        cetakInfoBiaya("Subtotal:", subtotal);
        cetakInfoBiaya("Pajak (10%):", pajak);
        cetakInfoBiaya("Biaya Pelayanan:", BIAYA_PELAYANAN);

        System.out.println(UIUtil.getSeparatorLine());
        cetakInfoBiaya("Total Sebelum Diskon:", totalSebelumDiskon);

        // Tampilkan diskon jika ada
        if (diskon > 0) {
            System.out.println("\nSELAMAT! Anda mendapat diskon 10% (pembelian > Rp 100.000)");
            cetakInfoBiaya("Diskon (10%):", diskon);
        }

        // Tampilkan promo minuman jika ada
        if (promoMinuman > 0 && bogoMenu != null) {
            System.out.println("\nSELAMAT! Anda mendapat BELI 1 GRATIS 1 untuk minuman");
            System.out.printf("Promo: %s GRATIS!\n", bogoMenu.getNama());
            cetakInfoBiaya("Potongan Promo Minuman:", promoMinuman);
        }

        // Total akhir
        double totalAkhir = totalSebelumDiskon - diskon - promoMinuman;

        if (diskon > 0 || promoMinuman > 0) {
            System.out.println(UIUtil.getSeparatorLine());
        }

        System.out.println(UIUtil.getEqualsLine());
        cetakInfoBiaya("TOTAL PEMBAYARAN:", totalAkhir);
        System.out.println(UIUtil.getEqualsLine());
        System.out.println(UIUtil.getReceiptFooter());
        System.out.println(UIUtil.getEqualsLine());
    }
}
