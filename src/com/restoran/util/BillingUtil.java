package com.restoran.util;

import com.restoran.app.Menu;

/**
 * Class BillingUtil - Utility untuk operasi billing/perhitungan dan struk
 * 
 * Berisi semua method yang berhubungan dengan perhitungan harga,
 * promo, diskon, dan pencetakan struk pesanan
 */
public class BillingUtil {

    private static final double PAJAK_PERSEN = 0.10;
    private static final double BIAYA_PELAYANAN = 20000.0;
    private static final double DISKON_PERSEN = 0.10;
    private static final double THRESHOLD_DISKON = 100000.0;
    private static final double THRESHOLD_PROMO_MINUMAN = 50000.0;

    /**
     * Menghitung subtotal harga pesanan (sebelum pajak, service, diskon)
     * Data Structure: Parallel Arrays
     *
     * @param pesanan Menu[] - Array berisi menu yang dipesan
     * @param jumlah  int[] - Array berisi jumlah untuk setiap menu (parallel)
     * @return double - Total harga sebelum pajak dan service
     *         Data Type: Menu[] (array of objects), int[] (array of primitives),
     *         double (return)
     */
    public static double hitungSubtotal(Menu[] pesanan, int[] jumlah) {
        double subtotal = 0;

        if (pesanan[0] != null)
            subtotal += pesanan[0].getHarga() * jumlah[0];
        if (pesanan[1] != null)
            subtotal += pesanan[1].getHarga() * jumlah[1];
        if (pesanan[2] != null)
            subtotal += pesanan[2].getHarga() * jumlah[2];
        if (pesanan[3] != null)
            subtotal += pesanan[3].getHarga() * jumlah[3];

        return subtotal;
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
     * @param pesanan  Menu[] - Array pesanan
     * @return double - Nilai diskon promo minuman
     */
    public static double hitungPromoMinuman(double subtotal, Menu[] pesanan) {
        if (subtotal > THRESHOLD_PROMO_MINUMAN) {
            Menu minumanTermahal = Menu.cariMinumanTermahal(pesanan);
            if (minumanTermahal != null) {
                return minumanTermahal.getHarga();
            }
        }
        return 0;
    }

    /**
     * Mencetak detail item pesanan
     * 
     * @param menu   Menu - Menu object
     * @param jumlah int - Jumlah item
     * @param nomor  int - Nomor urut
     */
    public static void cetakDetailItem(Menu menu, int jumlah, int nomor) {
        if (menu != null && jumlah > 0) {
            double totalItem = menu.getHarga() * jumlah;
            System.out.printf("%d. %-20s x%-2d @Rp %,10.0f = Rp %,10.0f\n",
                    nomor, menu.getNama(), jumlah, menu.getHarga(), totalItem);
        }
    }

    /**
     * Mencetak informasi biaya (label dan nilai)
     * 
     * @param label String - Label untuk biaya
     * @param nilai double - Nilai biaya
     */
    public static void cetakInfoBiaya(String label, double nilai) {
        System.out.printf("%-35s   Rp %,10.0f\n", label, nilai);
    }

    /**
     * Mencetak struk pesanan lengkap dengan semua perhitungan
     * 
     * @param pesanan Menu[] - Array pesanan
     * @param jumlah  int[] - Array jumlah
     */
    public static void cetakStrukPesanan(Menu[] pesanan, int[] jumlah) {
        System.out.println("\n");
        UIUtil.tampilkanHeader("STRUK PESANAN");
        System.out.println();

        // Detail pesanan
        int nomor = 1;
        if (pesanan[0] != null)
            cetakDetailItem(pesanan[0], jumlah[0], nomor++);
        if (pesanan[1] != null)
            cetakDetailItem(pesanan[1], jumlah[1], nomor++);
        if (pesanan[2] != null)
            cetakDetailItem(pesanan[2], jumlah[2], nomor++);
        if (pesanan[3] != null)
            cetakDetailItem(pesanan[3], jumlah[3], nomor++);

        System.out.println("-".repeat(65));

        // Perhitungan biaya
        double subtotal = hitungSubtotal(pesanan, jumlah);
        double pajak = hitungPajak(subtotal);
        double totalSebelumDiskon = hitungTotalSebelumDiskon(subtotal);
        double diskon = hitungDiskon(totalSebelumDiskon, subtotal);
        double promoMinuman = hitungPromoMinuman(subtotal, pesanan);

        cetakInfoBiaya("Subtotal:", subtotal);
        cetakInfoBiaya("Pajak (10%):", pajak);
        cetakInfoBiaya("Biaya Pelayanan:", BIAYA_PELAYANAN);

        System.out.println("-".repeat(65));
        cetakInfoBiaya("Total Sebelum Diskon:", totalSebelumDiskon);

        // Tampilkan diskon jika ada
        if (diskon > 0) {
            System.out.println("\nSELAMAT! Anda mendapat diskon 10% (pembelian > Rp 100.000)");
            cetakInfoBiaya("Diskon (10%):", diskon);
        }

        // Tampilkan promo minuman jika ada
        if (promoMinuman > 0) {
            Menu minumanGratis = Menu.cariMinumanTermahal(pesanan);
            System.out.println("\nSELAMAT! Anda mendapat BELI 1 GRATIS 1 untuk minuman");
            System.out.printf("Promo: %s GRATIS!\n", minumanGratis.getNama());
            cetakInfoBiaya("Potongan Promo Minuman:", promoMinuman);
        }

        // Total akhir
        double totalAkhir = totalSebelumDiskon - diskon - promoMinuman;

        if (diskon > 0 || promoMinuman > 0) {
            System.out.println("-".repeat(65));
        }

        System.out.println("=".repeat(65));
        cetakInfoBiaya("TOTAL PEMBAYARAN:", totalAkhir);
        UIUtil.tampilkanGarisPemisah();
        System.out.println(UIUtil.centerText("Terima kasih atas kunjungan Anda!", 65));
        UIUtil.tampilkanGarisPemisah();
    }
}
