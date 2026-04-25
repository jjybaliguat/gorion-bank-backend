package com.justinejeraldbaliguat.bankingsystemproject.exceptions;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.HashMap;
import java.util.Map;

@ControllerAdvice
public class GlobalExceptionHandler {
    private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @ExceptionHandler(PhoneNumberExistsException.class)
    public ResponseEntity<Map<String, String>> handlePhoneNumberExistsException(PhoneNumberExistsException ex) {
        log.warn("Phone number already exists {}",  ex.getMessage());
        Map<String, String> errors = new HashMap<>();
        errors.put("message", "Phone number already exists");

        return ResponseEntity.badRequest().body(errors);
    }

    @ExceptionHandler(EmailAlreadyExistsException.class)
    public ResponseEntity<Map<String, String>> handleEmailExistsException(EmailAlreadyExistsException ex) {
        log.warn("Email address already exists {}",  ex.getMessage());
        Map<String, String> errors = new HashMap<>();
        errors.put("message", "Email address already exists");

        return ResponseEntity.badRequest().body(errors);
    }

    @ExceptionHandler(UsernameAlreadyExistsException.class)
    public ResponseEntity<Map<String, String>> handleUserNameAlreadyExists(UsernameAlreadyExistsException ex) {
        log.warn("Username already taken {}",  ex.getMessage());
        Map<String, String> errors = new HashMap<>();
        errors.put("message", "username already taken");

        return ResponseEntity.badRequest().body(errors);
    }

    @ExceptionHandler(InvalidNumberOrPasswordException.class)
    public ResponseEntity<Map<String, String>> handleInvalidNumberOrPassword(InvalidNumberOrPasswordException ex) {
        log.warn("Invalid email or password  {}",  ex.getMessage());
        Map<String, String> errors = new HashMap<>();
        errors.put("message", "Invalid email or password");

        return ResponseEntity.badRequest().body(errors);
    }

    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<Map<String, String>> handleUserNotFound(UserNotFoundException ex) {
        log.warn("User not found  {}",  ex.getMessage());
        Map<String, String> errors = new HashMap<>();
        errors.put("message", "User not found");

        return ResponseEntity.badRequest().body(errors);
    }

    @ExceptionHandler(AccountNotFoundException.class)
    public ResponseEntity<Map<String, String>> handleAccountNotFound(AccountNotFoundException ex) {
        log.warn("Account not found  {}",  ex.getMessage());
        Map<String, String> errors = new HashMap<>();
        errors.put("message", "Account not found");

        return ResponseEntity.badRequest().body(errors);
    }

    @ExceptionHandler(InsuffiecientBalanceException.class)
    public ResponseEntity<Map<String, String>> handleInsufficientBalance(InsuffiecientBalanceException ex) {
        log.warn("Insufficient balance  {}",  ex.getMessage());
        Map<String, String> errors = new HashMap<>();
        errors.put("message", "Insufficient balance");

        return ResponseEntity.badRequest().body(errors);
    }
}
