package com.justinejeraldbaliguat.bankingsystemproject.exceptions;

public class InsuffiecientBalanceException extends RuntimeException {
    public InsuffiecientBalanceException(String message) {
        super(message);
    }
}
