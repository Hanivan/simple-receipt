package com.restoran.util;

/**
 * ArrayUtil - Utility class untuk operasi array
 *
 * Menyediakan helper methods untuk dynamic array operations
 * seperti expansion dan manipulation array.
 */
public class ArrayUtil {

    /**
     * Expand String array dengan kapasitas baru (dynamic array pattern)
     * Loop Structure: for loop untuk copy elemen
     *
     * @param oldArray String[] - Array lama
     * @param newCapacity int - Kapasitas baru (harus lebih besar)
     * @return String[] - Array baru dengan kapasitas lebih besar
     */
    public static String[] expandStringArray(String[] oldArray, int newCapacity) {
        String[] newArray = new String[newCapacity];

        // Loop Structure: for loop untuk copy semua elemen dari array lama
        for (int i = 0; i < oldArray.length; i++) {
            newArray[i] = oldArray[i];
        }

        return newArray;
    }

    /**
     * Expand int array dengan kapasitas baru (dynamic array pattern)
     * Loop Structure: for loop untuk copy elemen
     *
     * @param oldArray int[] - Array lama
     * @param newCapacity int - Kapasitas baru (harus lebih besar)
     * @return int[] - Array baru dengan kapasitas lebih besar
     */
    public static int[] expandIntArray(int[] oldArray, int newCapacity) {
        int[] newArray = new int[newCapacity];

        // Loop Structure: for loop untuk copy semua elemen dari array lama
        for (int i = 0; i < oldArray.length; i++) {
            newArray[i] = oldArray[i];
        }

        return newArray;
    }

    /**
     * Expand Menu array dengan kapasitas baru (untuk future use)
     * Loop Structure: for loop untuk copy elemen
     *
     * @param oldArray Menu[] - Array lama
     * @param newCapacity int - Kapasitas baru
     * @return Menu[] - Array baru dengan kapasitas lebih besar
     */
    public static com.restoran.app.Menu[] expandMenuArray(com.restoran.app.Menu[] oldArray, int newCapacity) {
        com.restoran.app.Menu[] newArray = new com.restoran.app.Menu[newCapacity];

        // Loop Structure: for loop untuk copy semua elemen dari array lama
        for (int i = 0; i < oldArray.length; i++) {
            newArray[i] = oldArray[i];
        }

        return newArray;
    }
}
