package org.example.transaction.exception;

/**
 * Exception thrown when there are insufficient funds for a transaction.
 */
public class InsufficientFundsException extends RuntimeException {
    public InsufficientFundsException(String message) {
        super(message);
    }

    public InsufficientFundsException(String message, Throwable cause) {
        super(message, cause);
    }
}

