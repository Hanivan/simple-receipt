package com.restoran.service;

import com.restoran.model.MenuManager;
import com.restoran.model.MenuItem;
import com.restoran.model.Pesanan;
import com.restoran.util.BillingUtil;
import com.restoran.util.ScenarioUtil;

/**
 * Class DemoService - Service layer untuk demo scenarios
 *
 * Memisahkan business logic untuk demo dari Main.java
 * Mengikuti Service Pattern untuk clean code architecture
 *
 * Updated to use OOP classes (MenuManager, Pesanan)
 */
public class DemoService {

    /**
     * Menjalankan semua skenario demo secara berurutan
     * Loop Structure: Sequential execution of 4 scenarios
     */
    public static void jalankanSkenarioDemo(MenuManager menuManager) {
        ScenarioUtil.tampilkanHeaderScenario(1, ScenarioUtil.Scenario1.JUDUL, ScenarioUtil.Scenario1.DESKRIPSI);
        prosesPesananDemo(ScenarioUtil.Scenario1.PESANAN, ScenarioUtil.Scenario1.JUMLAH,
                ScenarioUtil.Scenario1.TOTAL_ITEM, menuManager);

        ScenarioUtil.tampilkanHeaderScenario(2, ScenarioUtil.Scenario2.JUDUL, ScenarioUtil.Scenario2.DESKRIPSI);
        prosesPesananDemo(ScenarioUtil.Scenario2.PESANAN, ScenarioUtil.Scenario2.JUMLAH,
                ScenarioUtil.Scenario2.TOTAL_ITEM, menuManager);

        ScenarioUtil.tampilkanHeaderScenario(3, ScenarioUtil.Scenario3.JUDUL, ScenarioUtil.Scenario3.DESKRIPSI);
        prosesPesananDemo(ScenarioUtil.Scenario3.PESANAN, ScenarioUtil.Scenario3.JUMLAH,
                ScenarioUtil.Scenario3.TOTAL_ITEM, menuManager);

        ScenarioUtil.tampilkanHeaderScenario(4, ScenarioUtil.Scenario4.JUDUL, ScenarioUtil.Scenario4.DESKRIPSI);
        prosesPesananDemo(ScenarioUtil.Scenario4.PESANAN, ScenarioUtil.Scenario4.JUMLAH,
                ScenarioUtil.Scenario4.TOTAL_ITEM, menuManager);
    }

    /**
     * Proses pesanan untuk mode demo (dengan BOGO auto-select)
     * Loop Structure: for loop untuk memproses setiap item pesanan
     *
     * @param namaPesanan   String[] - Array nama menu yang dipesan
     * @param jumlahPesanan int[] - Array jumlah untuk setiap menu
     * @param totalItem     int - Jumlah item yang valid di array
     * @param menuManager   MenuManager - Menu manager instance
     */
    private static void prosesPesananDemo(String[] namaPesanan, int[] jumlahPesanan, int totalItem, MenuManager menuManager) {
        Pesanan pesanan = new Pesanan();

        System.out.println("\n>> MEMPROSES PESANAN...\n");

        // Loop Structure: for loop untuk memproses setiap item pesanan
        for (int i = 0; i < totalItem; i++) {
            OrderService.prosesSatuItem(namaPesanan[i], jumlahPesanan[i], pesanan, menuManager);
        }

        // Check for BOGO with demo mode enabled (no scanner needed for auto-select)
        MenuItem bogoMenu = OrderService.aplikasiPromoBOGO(pesanan, menuManager, true, null);

        // Cetak struk dengan info BOGO
        BillingUtil.cetakStrukPesanan(pesanan, bogoMenu);
    }
}
