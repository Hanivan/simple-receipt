package com.restoran.util;

import com.restoran.model.*;
import com.restoran.exception.*;
import java.io.*;
import java.util.ArrayList;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * FileIOUtil - Utility class untuk operasi File I/O
 *
 * KONSEP YANG DIIMPLEMENTASIKAN:
 * 1. FILE I/O: Read dan Write file
 * 2. EXCEPTION HANDLING: IOException, FileNotFoundException, custom exceptions
 * 3. MULTIPLE FORMATS: TXT, CSV, JSON
 *
 * Format yang didukung:
 * - TXT: Plain text dengan delimiter |
 * - CSV: Comma-separated values
 * - JSON: JavaScript Object Notation (manual parsing)
 *
 * @author Tugas Praktik 3
 * @version 1.0
 */
public class FileIOUtil {

    // ==================== CONSTANTS ====================
    public static final String FORMAT_TXT = "TXT";
    public static final String FORMAT_CSV = "CSV";
    public static final String FORMAT_JSON = "JSON";

    private static final String DELIMITER_TXT = "|";
    private static final String DELIMITER_CSV = ",";

    // ==================== SAVE MENU METHODS ====================

    /**
     * Simpan menu ke file dengan format yang dipilih
     *
     * @param menuManager MenuManager - Menu manager dengan data menu
     * @param filename String - Nama file (tanpa ekstensi)
     * @param format String - Format file (TXT, CSV, JSON)
     * @throws IOException jika terjadi error saat menulis file
     */
    public static void simpanMenu(MenuManager menuManager, String filename, String format)
            throws IOException {

        // Create data directory if not exists
        File dataDir = new File("data");
        if (!dataDir.exists()) {
            dataDir.mkdir();
        }

        String fullFilename = "data/" + filename + "." + format.toLowerCase();

        switch (format.toUpperCase()) {
            case FORMAT_TXT:
                simpanMenuTXT(menuManager, fullFilename);
                break;
            case FORMAT_CSV:
                simpanMenuCSV(menuManager, fullFilename);
                break;
            case FORMAT_JSON:
                simpanMenuJSON(menuManager, fullFilename);
                break;
            default:
                throw new IOException("Format tidak didukung: " + format);
        }
    }

    /**
     * Simpan menu ke file TXT
     * Format: TYPE|nama|harga|kategori|extra
     */
    private static void simpanMenuTXT(MenuManager menuManager, String filename)
            throws IOException {

        try (PrintWriter writer = new PrintWriter(new FileWriter(filename))) {
            // Header
            writer.println("# Restaurant Menu Data - TXT Format");
            writer.println("# Format: TYPE|kode|nama|harga|kategori|extra");
            writer.println("# TYPE: MAKANAN, MINUMAN");
            writer.println();

            ArrayList<MenuItem> items = menuManager.getDaftarMenu();

            for (MenuItem item : items) {
                if (item instanceof Makanan) {
                    Makanan makanan = (Makanan) item;
                    writer.printf("MAKANAN%s%s%s%s%s%.0f%s%s%s%s\n",
                            DELIMITER_TXT, (makanan.getKode() != null ? makanan.getKode() : ""),
                            DELIMITER_TXT, makanan.getNama(),
                            DELIMITER_TXT, makanan.getHarga(),
                            DELIMITER_TXT, makanan.getKategori(),
                            DELIMITER_TXT, makanan.getJenisMakanan());

                } else if (item instanceof Minuman) {
                    Minuman minuman = (Minuman) item;
                    writer.printf("MINUMAN%s%s%s%s%s%.0f%s%s%s%s\n",
                            DELIMITER_TXT, (minuman.getKode() != null ? minuman.getKode() : ""),
                            DELIMITER_TXT, minuman.getNama(),
                            DELIMITER_TXT, minuman.getHarga(),
                            DELIMITER_TXT, minuman.getKategori(),
                            DELIMITER_TXT, minuman.getJenisMinuman());
                }
            }

            System.out.println("[i] Menu berhasil disimpan ke: " + filename);
        }
    }

    /**
     * Simpan menu ke file CSV
     * Format: TYPE,nama,harga,kategori,extra
     */
    private static void simpanMenuCSV(MenuManager menuManager, String filename)
            throws IOException {

        try (PrintWriter writer = new PrintWriter(new FileWriter(filename))) {
            // Header CSV
            writer.println("TYPE,KODE,NAMA,HARGA,KATEGORI,EXTRA1,EXTRA2,EXTRA3");

            ArrayList<MenuItem> items = menuManager.getDaftarMenu();

            for (MenuItem item : items) {
                if (item instanceof Makanan) {
                    Makanan makanan = (Makanan) item;
                    writer.printf("MAKANAN,%s,%s,%.0f,%s,%s,,\n",
                            (makanan.getKode() != null ? makanan.getKode() : ""),
                            escapeCSV(makanan.getNama()),
                            makanan.getHarga(),
                            makanan.getKategori(),
                            escapeCSV(makanan.getJenisMakanan()));

                } else if (item instanceof Minuman) {
                    Minuman minuman = (Minuman) item;
                    writer.printf("MINUMAN,%s,%s,%.0f,%s,%s,,\n",
                            (minuman.getKode() != null ? minuman.getKode() : ""),
                            escapeCSV(minuman.getNama()),
                            minuman.getHarga(),
                            minuman.getKategori(),
                            escapeCSV(minuman.getJenisMinuman()));
                }
            }

            System.out.println("[i] Menu berhasil disimpan ke: " + filename);
        }
    }

    /**
     * Simpan menu ke file JSON
     * Format: Manual JSON generation (no library)
     */
    private static void simpanMenuJSON(MenuManager menuManager, String filename)
            throws IOException {

        try (PrintWriter writer = new PrintWriter(new FileWriter(filename))) {
            writer.println("{");
            writer.println("  \"restaurant\": \"Restoran Kami\",");
            writer.println("  \"menu\": [");

            ArrayList<MenuItem> items = menuManager.getDaftarMenu();

            for (int i = 0; i < items.size(); i++) {
                MenuItem item = items.get(i);
                boolean isLast = (i == items.size() - 1);

                writer.println("    {");

                if (item instanceof Makanan) {
                    Makanan makanan = (Makanan) item;
                    writer.println("      \"type\": \"MAKANAN\",");
                    writer.printf("      \"kode\": \"%s\",\n", (makanan.getKode() != null ? makanan.getKode() : ""));
                    writer.printf("      \"nama\": \"%s\",\n", escapeJSON(makanan.getNama()));
                    writer.printf("      \"harga\": %.0f,\n", makanan.getHarga());
                    writer.printf("      \"kategori\": \"%s\",\n", makanan.getKategori());
                    writer.printf("      \"jenisMakanan\": \"%s\"\n", escapeJSON(makanan.getJenisMakanan()));

                } else if (item instanceof Minuman) {
                    Minuman minuman = (Minuman) item;
                    writer.println("      \"type\": \"MINUMAN\",");
                    writer.printf("      \"kode\": \"%s\",\n", (minuman.getKode() != null ? minuman.getKode() : ""));
                    writer.printf("      \"nama\": \"%s\",\n", escapeJSON(minuman.getNama()));
                    writer.printf("      \"harga\": %.0f,\n", minuman.getHarga());
                    writer.printf("      \"kategori\": \"%s\",\n", minuman.getKategori());
                    writer.printf("      \"jenisMinuman\": \"%s\"\n", escapeJSON(minuman.getJenisMinuman()));
                }

                writer.print("    }");
                if (!isLast) {
                    writer.println(",");
                } else {
                    writer.println();
                }
            }

            writer.println("  ]");
            writer.println("}");

            System.out.println("[i] Menu berhasil disimpan ke: " + filename);
        }
    }

    // ==================== LOAD MENU METHODS ====================

    /**
     * Muat menu dari file dengan format yang dipilih
     *
     * @param filename String - Nama file lengkap dengan ekstensi
     * @param format String - Format file (TXT, CSV, JSON)
     * @return MenuManager - Menu manager dengan data yang dimuat
     * @throws IOException jika terjadi error saat membaca file
     * @throws FileFormatException jika format file tidak valid
     */
    public static MenuManager muatMenu(String filename, String format)
            throws IOException, FileFormatException {

        // Check if filename includes directory path, if not prepend data/
        String fullPath = filename.contains("/") ? filename : "data/" + filename;

        File file = new File(fullPath);
        if (!file.exists()) {
            throw new FileNotFoundException("File tidak ditemukan: " + fullPath);
        }

        switch (format.toUpperCase()) {
            case FORMAT_TXT:
                return muatMenuTXT(fullPath);
            case FORMAT_CSV:
                return muatMenuCSV(fullPath);
            case FORMAT_JSON:
                return muatMenuJSON(fullPath);
            default:
                throw new FileFormatException("Format tidak didukung: " + format);
        }
    }

    /**
     * Muat menu dari file TXT
     */
    private static MenuManager muatMenuTXT(String filename)
            throws IOException, FileFormatException {

        MenuManager menuManager = new MenuManager(true); // Empty menu

        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            int lineNumber = 0;

            while ((line = reader.readLine()) != null) {
                lineNumber++;

                // Skip comments and empty lines
                if (line.trim().startsWith("#") || line.trim().isEmpty()) {
                    continue;
                }

                try {
                    parseTXTLine(line, menuManager);
                } catch (Exception e) {
                    throw new FileFormatException(
                            "Error parsing line " + lineNumber + ": " + e.getMessage());
                }
            }
        }

        return menuManager;
    }

    /**
     * Parse satu baris TXT
     * Format baru: TYPE|kode|nama|harga|kategori|extra
     * Format lama: TYPE|nama|harga|kategori|extra (backward compatible)
     */
    private static void parseTXTLine(String line, MenuManager menuManager)
            throws FileFormatException {

        String[] parts = line.split("\\" + DELIMITER_TXT);

        if (parts.length < 4) {
            throw new FileFormatException("Format tidak lengkap");
        }

        String type = parts[0].trim();
        String kode = null;
        String nama;
        double harga;
        String kategori;
        int extraIndex;

        // Detect format: check if parts[1] looks like a kode (F001, B001, etc.)
        if (parts.length >= 6 && parts[1].trim().matches("[FB]\\d{3}")) {
            // New format with kode: TYPE|kode|nama|harga|kategori|extra
            kode = parts[1].trim();
            nama = parts[2].trim();
            harga = Double.parseDouble(parts[3].trim());
            kategori = parts[4].trim();
            extraIndex = 5;
        } else {
            // Old format without kode: TYPE|nama|harga|kategori|extra
            nama = parts[1].trim();
            harga = Double.parseDouble(parts[2].trim());
            kategori = parts[3].trim();
            extraIndex = 4;
        }

        MenuItem item = null;

        switch (type.toUpperCase()) {
            case "MAKANAN":
                if (parts.length <= extraIndex) throw new FileFormatException("Jenis makanan tidak ada");
                String jenisMakanan = parts[extraIndex].trim();
                item = new Makanan(nama, harga, jenisMakanan);
                break;

            case "MINUMAN":
                if (parts.length <= extraIndex) throw new FileFormatException("Jenis minuman tidak ada");
                String jenisMinuman = parts[extraIndex].trim();
                item = new Minuman(nama, harga, jenisMinuman);
                break;

            default:
                throw new FileFormatException("Tipe tidak dikenal: " + type);
        }

        // Set kode if present
        if (item != null) {
            if (kode != null && !kode.isEmpty()) {
                item.setKode(kode);
            }
            menuManager.tambahMenuItem(item);
        }
    }

    /**
     * Muat menu dari file CSV
     */
    private static MenuManager muatMenuCSV(String filename)
            throws IOException, FileFormatException {

        MenuManager menuManager = new MenuManager(true); // Empty menu

        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            int lineNumber = 0;

            while ((line = reader.readLine()) != null) {
                lineNumber++;

                // Skip header and empty lines
                if (lineNumber == 1 || line.trim().isEmpty()) {
                    continue;
                }

                try {
                    parseCSVLine(line, menuManager);
                } catch (Exception e) {
                    throw new FileFormatException(
                            "Error parsing line " + lineNumber + ": " + e.getMessage());
                }
            }
        }

        return menuManager;
    }

    /**
     * Parse satu baris CSV
     * Format baru: TYPE,KODE,NAMA,HARGA,KATEGORI,EXTRA1,EXTRA2,EXTRA3
     * Format lama: TYPE,NAMA,HARGA,KATEGORI,EXTRA1,EXTRA2,EXTRA3 (backward compatible)
     */
    private static void parseCSVLine(String line, MenuManager menuManager)
            throws FileFormatException {

        String[] parts = parseCSVLineWithQuotes(line);

        if (parts.length < 4) {
            throw new FileFormatException("Format CSV tidak lengkap");
        }

        String type = parts[0].trim();
        String kode = null;
        String nama;
        double harga;
        String kategori;
        int extraIndex;

        // Detect format: check if we have KODE field (parts[1] matches pattern)
        if (parts.length >= 6 && parts[1].trim().matches("[FB]\\d{3}")) {
            // New format with kode: TYPE,KODE,NAMA,HARGA,KATEGORI,EXTRA1,...
            kode = parts[1].trim();
            nama = unescapeCSV(parts[2].trim());
            harga = Double.parseDouble(parts[3].trim());
            kategori = parts[4].trim();
            extraIndex = 5;
        } else {
            // Old format without kode: TYPE,NAMA,HARGA,KATEGORI,EXTRA1,...
            nama = unescapeCSV(parts[1].trim());
            harga = Double.parseDouble(parts[2].trim());
            kategori = parts[3].trim();
            extraIndex = 4;
        }

        MenuItem item = null;

        switch (type.toUpperCase()) {
            case "MAKANAN":
                if (parts.length <= extraIndex || parts[extraIndex].trim().isEmpty()) {
                    throw new FileFormatException("Jenis makanan tidak ada");
                }
                String jenisMakanan = unescapeCSV(parts[extraIndex].trim());
                item = new Makanan(nama, harga, jenisMakanan);
                break;

            case "MINUMAN":
                if (parts.length <= extraIndex || parts[extraIndex].trim().isEmpty()) {
                    throw new FileFormatException("Jenis minuman tidak ada");
                }
                String jenisMinuman = unescapeCSV(parts[extraIndex].trim());
                item = new Minuman(nama, harga, jenisMinuman);
                break;

            default:
                throw new FileFormatException("Tipe tidak dikenal: " + type);
        }

        // Set kode if present
        if (item != null) {
            if (kode != null && !kode.isEmpty()) {
                item.setKode(kode);
            }
            menuManager.tambahMenuItem(item);
        }
    }

    /**
     * Muat menu dari file JSON
     */
    private static MenuManager muatMenuJSON(String filename)
            throws IOException, FileFormatException {

        MenuManager menuManager = new MenuManager(true); // Empty menu

        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            StringBuilder jsonContent = new StringBuilder();
            String line;

            while ((line = reader.readLine()) != null) {
                jsonContent.append(line).append("\n");
            }

            parseJSON(jsonContent.toString(), menuManager);
        }

        return menuManager;
    }

    /**
     * Parse JSON content (manual parsing - no library)
     */
    private static void parseJSON(String json, MenuManager menuManager)
            throws FileFormatException {

        // Simple JSON parser for our specific format
        String[] items = json.split("\\{");

        for (String item : items) {
            if (!item.contains("\"type\"")) continue;

            try {
                String type = extractJSONValue(item, "type");
                String kode = extractJSONValue(item, "kode");
                String nama = extractJSONValue(item, "nama");
                double harga = Double.parseDouble(extractJSONValue(item, "harga"));

                MenuItem menuItem = null;

                switch (type.toUpperCase()) {
                    case "MAKANAN":
                        String jenisMakanan = extractJSONValue(item, "jenisMakanan");
                        menuItem = new Makanan(nama, harga, jenisMakanan);
                        break;

                    case "MINUMAN":
                        String jenisMinuman = extractJSONValue(item, "jenisMinuman");
                        menuItem = new Minuman(nama, harga, jenisMinuman);
                        break;
                }

                // Set kode if present
                if (menuItem != null) {
                    if (kode != null && !kode.isEmpty()) {
                        menuItem.setKode(kode);
                    }
                    menuManager.tambahMenuItem(menuItem);
                }
            } catch (Exception e) {
                // Skip invalid items
            }
        }
    }

    /**
     * Extract value from JSON string
     */
    private static String extractJSONValue(String json, String key) {
        String pattern = "\"" + key + "\"\\s*:\\s*\"?([^,\"\\n}]+)\"?";
        java.util.regex.Pattern p = java.util.regex.Pattern.compile(pattern);
        java.util.regex.Matcher m = p.matcher(json);
        if (m.find()) {
            return m.group(1).trim();
        }
        return "";
    }

    // ==================== SAVE RECEIPT METHODS ====================

    /**
     * Simpan struk pesanan ke file
     *
     * @param pesanan Pesanan - Pesanan yang akan disimpan
     * @param menuManager MenuManager - Menu manager untuk get item details
     * @throws IOException jika terjadi error
     * @throws PesananKosongException jika pesanan kosong
     */
    public static String simpanStruk(Pesanan pesanan, MenuManager menuManager, MenuItem bogoMenu)
            throws IOException, PesananKosongException {

        if (pesanan.isEmpty()) {
            throw new PesananKosongException();
        }

        // Create receipts directory if not exists
        File receiptsDir = new File("receipts");
        if (!receiptsDir.exists()) {
            receiptsDir.mkdir();
        }

        // Generate filename with timestamp
        SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd_HHmmss");
        String timestamp = sdf.format(new Date());
        String filename = "receipts/struk_" + timestamp + ".txt";

        try (PrintWriter writer = new PrintWriter(new FileWriter(filename))) {
            // Header (use shared UIUtil formatting)
            writer.println("\n");
            writer.println(UIUtil.getEqualsLine());
            writer.println(UIUtil.getReceiptHeader());
            writer.println(UIUtil.getEqualsLine());
            writer.println();

            // Items (use shared UIUtil formatting)
            ArrayList<MenuItem> items = pesanan.getItems();
            ArrayList<Integer> quantities = pesanan.getQuantities();

            for (int i = 0; i < items.size(); i++) {
                MenuItem item = items.get(i);
                int qty = quantities.get(i);
                double totalHarga = item.getHarga() * qty;

                writer.println(UIUtil.formatItemLine(i + 1, item.getNama(), qty, item.getHarga(), totalHarga));
            }

            writer.println(UIUtil.getSeparatorLine());

            // Calculations (use BillingUtil methods for consistency)
            double subtotal = BillingUtil.hitungSubtotal(pesanan);
            double pajak = BillingUtil.hitungPajak(subtotal);
            double totalSebelumDiskon = BillingUtil.hitungTotalSebelumDiskon(subtotal);
            double diskon = BillingUtil.hitungDiskon(totalSebelumDiskon, subtotal);
            double promoMinuman = BillingUtil.hitungPromoMinuman(subtotal, bogoMenu);

            writer.println(UIUtil.formatBillingInfo("Subtotal:", subtotal));
            writer.println(UIUtil.formatBillingInfo("Pajak (10%):", pajak));
            writer.println(UIUtil.formatBillingInfo("Biaya Pelayanan:", 20000.0));
            writer.println(UIUtil.getSeparatorLine());
            writer.println(UIUtil.formatBillingInfo("Total Sebelum Diskon:", totalSebelumDiskon));

            // Show discount if applicable (SAME as console)
            if (diskon > 0) {
                writer.println();
                writer.println("SELAMAT! Anda mendapat diskon 10% (pembelian > Rp 100.000)");
                writer.println(UIUtil.formatBillingInfo("Diskon (10%):", diskon));
            }

            // Show BOGO promo if applicable (SAME as console)
            if (promoMinuman > 0 && bogoMenu != null) {
                writer.println();
                writer.println("SELAMAT! Anda mendapat BELI 1 GRATIS 1 untuk minuman");
                writer.printf("Promo: %s GRATIS!\n", bogoMenu.getNama());
                writer.println(UIUtil.formatBillingInfo("Potongan Promo Minuman:", promoMinuman));
            }

            // Total akhir (SAME as console)
            double totalAkhir = totalSebelumDiskon - diskon - promoMinuman;

            if (diskon > 0 || promoMinuman > 0) {
                writer.println(UIUtil.getSeparatorLine());
            }

            writer.println(UIUtil.getEqualsLine());
            writer.println(UIUtil.formatBillingInfo("TOTAL PEMBAYARAN:", totalAkhir));
            writer.println(UIUtil.getEqualsLine());
            writer.println(UIUtil.getReceiptFooter());
            writer.println(UIUtil.getEqualsLine());
        }

        return filename;
    }

    // ==================== UTILITY METHODS ====================

    /**
     * Escape string untuk CSV (handle comma dalam string)
     */
    private static String escapeCSV(String value) {
        if (value.contains(",") || value.contains("\"")) {
            return "\"" + value.replace("\"", "\"\"") + "\"";
        }
        return value;
    }

    /**
     * Unescape CSV string (remove quotes and handle double quotes)
     */
    private static String unescapeCSV(String value) {
        if (value.startsWith("\"") && value.endsWith("\"")) {
            value = value.substring(1, value.length() - 1);
            value = value.replace("\"\"", "\"");
        }
        return value;
    }

    /**
     * Parse CSV line properly handling quoted values with commas
     */
    private static String[] parseCSVLineWithQuotes(String line) {
        java.util.ArrayList<String> result = new java.util.ArrayList<>();
        boolean inQuotes = false;
        StringBuilder current = new StringBuilder();

        for (int i = 0; i < line.length(); i++) {
            char c = line.charAt(i);

            if (c == '"') {
                inQuotes = !inQuotes;
                current.append(c);
            } else if (c == ',' && !inQuotes) {
                result.add(current.toString());
                current = new StringBuilder();
            } else {
                current.append(c);
            }
        }
        result.add(current.toString());

        return result.toArray(new String[0]);
    }

    /**
     * Escape string untuk JSON (handle quotes dan special chars)
     */
    private static String escapeJSON(String value) {
        return value.replace("\"", "\\\"")
                    .replace("\\", "\\\\")
                    .replace("\n", "\\n")
                    .replace("\r", "\\r")
                    .replace("\t", "\\t");
    }

    /**
     * Deteksi format file dari ekstensi
     */
    public static String detectFormat(String filename) {
        if (filename.endsWith(".txt")) return FORMAT_TXT;
        if (filename.endsWith(".csv")) return FORMAT_CSV;
        if (filename.endsWith(".json")) return FORMAT_JSON;
        return FORMAT_TXT; // default
    }
}
