package com.justinejeraldbaliguat.bankingsystemproject.model;

import jakarta.persistence.*;
import lombok.Data;

import java.util.Date;

@Data
@Entity
@Table(name = "otp_codes")
public class OtpCode {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String phoneNumber;

    @Column(unique = true, nullable = false)
    private String code;

    @Column(nullable = false)
    private Date expiresAt;

    @Column(nullable = false)
    private Date createdAt;
}
