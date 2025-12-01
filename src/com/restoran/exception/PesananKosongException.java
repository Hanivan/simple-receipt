package com.restoran.exception;

/**
 * Exception yang dilempar ketika pesanan kosong
 *
 * EXCEPTION HANDLING - Custom Exception
 */
public class PesananKosongException extends Exception {

    /**
     * Constructor dengan pesan default
     */
    public PesananKosongException() {
        super("Pesanan kosong, tidak ada item yang dapat diproses");
    }

    /**
     * Constructor dengan pesan custom
     *
     * @param message String - Pesan error
     */
    public PesananKosongException(String message) {
        super(message);
    }

    /**
     * Constructor dengan pesan dan cause
     *
     * @param message String - Pesan error
     * @param cause Throwable - Penyebab exception
     */
    public PesananKosongException(String message, Throwable cause) {
        super(message, cause);
    }
}
