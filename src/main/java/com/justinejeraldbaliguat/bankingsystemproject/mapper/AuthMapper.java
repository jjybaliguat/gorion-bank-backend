package com.justinejeraldbaliguat.bankingsystemproject.mapper;

import com.justinejeraldbaliguat.bankingsystemproject.dto.AccountResponseDTO;
import com.justinejeraldbaliguat.bankingsystemproject.dto.LoginResponseDTO;
import com.justinejeraldbaliguat.bankingsystemproject.dto.UserResponseDTO;
import com.justinejeraldbaliguat.bankingsystemproject.model.User;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class AuthMapper {

    public static LoginResponseDTO toLoginResponseDTO(UserResponseDTO user, String token, String refreshToken) {
        LoginResponseDTO dto = toLoginResponseDTO(user, token);
        dto.setRefreshToken(refreshToken);

        return dto;
    }

    public static LoginResponseDTO toLoginResponseDTO(UserResponseDTO user, String token) {
        LoginResponseDTO dto = new LoginResponseDTO();
        dto.setUser(user);
        dto.setAccessToken(token);

        return dto;
    }
}
