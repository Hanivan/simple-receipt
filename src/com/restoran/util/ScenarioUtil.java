package com.restoran.util;

/**
 * Class ScenarioUtil - Utility untuk mengelola scenario demo
 * 
 * Berisi method untuk menampilkan scenario dan data scenario
 */
public class ScenarioUtil {
    
    private static final String BORDER_OPEN = "╔═════════════════════════════════════════════════════════════════╗";
    private static final String BORDER_CLOSE = "╚═════════════════════════════════════════════════════════════════╝";
    private static final int BORDER_WIDTH = 67;

    /**
     * Menampilkan header scenario dengan border
     * @param nomorScenario int - Nomor scenario (1-4)
     * @param judul String - Judul scenario
     * @param deskripsi String - Deskripsi scenario
     */
    public static void tampilkanHeaderScenario(int nomorScenario, String judul, String deskripsi) {
        System.out.println("\n\n");
        System.out.println(BORDER_OPEN);
        String line1 = "║ SKENARIO " + nomorScenario + ": " + judul;
        int padding = BORDER_WIDTH - line1.length() - 1;
        System.out.println(line1 + " ".repeat(Math.max(0, padding)) + "║");
        
        String line2 = "║ " + deskripsi;
        padding = BORDER_WIDTH - line2.length() - 1;
        System.out.println(line2 + " ".repeat(Math.max(0, padding)) + "║");
        System.out.println(BORDER_CLOSE);
    }

    /**
     * Data untuk scenario 1
     */
    public static class Scenario1 {
        public static final String JUDUL = "Pesanan Mendapat Potongan 10%";
        public static final String DESKRIPSI = "(Total Pembelian > Rp 100.000)";
        public static final String[] PESANAN = { "Nasi Padang", "Ayam Bakar Madu", "Mie Goreng Seafood", "Kopi Susu" };
        public static final int[] JUMLAH = { 2, 1, 1, 2 };
        public static final int TOTAL_ITEM = 4;
    }

    /**
     * Data untuk scenario 2
     */
    public static class Scenario2 {
        public static final String JUDUL = "Pesanan Mendapat Promo Beli 1 Gratis 1";
        public static final String DESKRIPSI = "Minuman (Total Pembelian > Rp 50.000)";
        public static final String[] PESANAN = { "Nasi Goreng Spesial", "Sate Ayam (10 tusuk)", "Jus Alpukat" };
        public static final int[] JUMLAH = { 1, 1, 2 };
        public static final int TOTAL_ITEM = 3;
    }

    /**
     * Data untuk scenario 3
     */
    public static class Scenario3 {
        public static final String JUDUL = "Pesanan Mendapat Potongan 10% + Promo Minuman";
        public static final String DESKRIPSI = "(Total > Rp 100.000 & Ada Minuman)";
        public static final String[] PESANAN = { "Ayam Bakar Madu", "Nasi Padang", "Cappuccino", "Thai Tea" };
        public static final int[] JUMLAH = { 2, 2, 2, 1 };
        public static final int TOTAL_ITEM = 4;
    }

    /**
     * Data untuk scenario 4
     */
    public static class Scenario4 {
        public static final String JUDUL = "Pesanan Tanpa Potongan dan Promo";
        public static final String DESKRIPSI = "(Total Pembelian < Rp 50.000)";
        public static final String[] PESANAN = { "Gado-Gado", "Es Teh Manis" };
        public static final int[] JUMLAH = { 1, 2 };
        public static final int TOTAL_ITEM = 2;
    }
}
