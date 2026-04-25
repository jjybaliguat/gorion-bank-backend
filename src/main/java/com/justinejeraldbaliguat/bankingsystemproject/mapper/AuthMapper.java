package com.justinejeraldbaliguat.bankingsystemproject.mapper;

import com.justinejeraldbaliguat.bankingsystemproject.dto.AccountResponseDTO;
import com.justinejeraldbaliguat.bankingsystemproject.dto.LoginResponseDTO;
import com.justinejeraldbaliguat.bankingsystemproject.dto.UserResponseDTO;
import com.justinejeraldbaliguat.bankingsystemproject.model.User;
import org.springframework.stereotype.Component;

@Component
public class AuthMapper {

    public static LoginResponseDTO toLoginResponseDTO(UserResponseDTO user, String token, String refreshToken) {
        LoginResponseDTO dto = new LoginResponseDTO();
        dto.setUser(user);
        dto.setAccessToken(token);
        dto.setRefreshToken(refreshToken);

        return dto;
    }
}
