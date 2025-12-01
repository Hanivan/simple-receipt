package com.restoran.exception;

/**
 * Exception yang dilempar ketika format file tidak valid
 *
 * EXCEPTION HANDLING - Custom Exception untuk file operations
 */
public class FileFormatException extends Exception {

    /**
     * Constructor dengan pesan default
     */
    public FileFormatException() {
        super("Format file tidak valid");
    }

    /**
     * Constructor dengan pesan custom
     *
     * @param message String - Pesan error
     */
    public FileFormatException(String message) {
        super(message);
    }

    /**
     * Constructor dengan pesan dan cause
     *
     * @param message String - Pesan error
     * @param cause Throwable - Penyebab exception
     */
    public FileFormatException(String message, Throwable cause) {
        super(message, cause);
    }
}
