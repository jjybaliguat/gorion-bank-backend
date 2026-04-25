package com.justinejeraldbaliguat.bankingsystemproject.utils;

import java.security.SecureRandom;

public class ReferenceGenerator {

    public static String generateReferenceNumber() {
        SecureRandom random = new SecureRandom();
        int number = 100000 + random.nextInt(900000); // 6-digit

        return "2026" + number;
    }
}
