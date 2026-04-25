package com.justinejeraldbaliguat.bankingsystemproject.exceptions;

public class InvalidNumberOrPasswordException extends RuntimeException {
    public InvalidNumberOrPasswordException(String message) {
        super(message);
    }
}
