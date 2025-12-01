package com.restoran.exception;

/**
 * Exception yang dilempar ketika pelanggan membatalkan pesanan
 *
 * EXCEPTION HANDLING - Custom Exception
 */
public class OrderCancelledException extends Exception {

    /**
     * Constructor dengan pesan default
     */
    public OrderCancelledException() {
        super("Pesanan dibatalkan oleh pelanggan");
    }

    /**
     * Constructor dengan pesan custom
     *
     * @param message String - Pesan error
     */
    public OrderCancelledException(String message) {
        super(message);
    }

    /**
     * Constructor dengan pesan dan cause
     *
     * @param message String - Pesan error
     * @param cause Throwable - Penyebab exception
     */
    public OrderCancelledException(String message, Throwable cause) {
        super(message, cause);
    }
}
