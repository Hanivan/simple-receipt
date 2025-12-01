package com.restoran.exception;

/**
 * Exception yang dilempar ketika menu item tidak ditemukan
 *
 * EXCEPTION HANDLING - Custom Exception
 * Extends Exception untuk checked exception
 */
public class MenuTidakDitemukanException extends Exception {

    /**
     * Constructor dengan pesan default
     */
    public MenuTidakDitemukanException() {
        super("Menu tidak ditemukan");
    }

    /**
     * Constructor dengan pesan custom
     *
     * @param message String - Pesan error
     */
    public MenuTidakDitemukanException(String message) {
        super(message);
    }

    /**
     * Constructor dengan pesan dan cause
     *
     * @param message String - Pesan error
     * @param cause Throwable - Penyebab exception
     */
    public MenuTidakDitemukanException(String message, Throwable cause) {
        super(message, cause);
    }
}
