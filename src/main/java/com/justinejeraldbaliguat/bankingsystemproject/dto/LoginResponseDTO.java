package com.justinejeraldbaliguat.bankingsystemproject.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(description = "Login response")
public class LoginResponseDTO {
    private UserResponseDTO user;
    private String accessToken;
    private String refreshToken;
}
