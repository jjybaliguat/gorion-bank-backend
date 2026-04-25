package com.justinejeraldbaliguat.bankingsystemproject.dto;

import com.justinejeraldbaliguat.bankingsystemproject.model.Account;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(description = "Register new user response")
public class UserResponseDTO {
    private Long id;
    private String firstName;
    private String middleName;
    private String lastName;
    private String phoneNumber;
    private String userName;
    private boolean isVerified;
    private String email;

    private AccountResponseDTO account;
}
