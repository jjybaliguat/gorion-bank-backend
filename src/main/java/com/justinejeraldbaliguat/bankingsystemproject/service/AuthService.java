package com.justinejeraldbaliguat.bankingsystemproject.service;

import com.justinejeraldbaliguat.bankingsystemproject.dto.AccountResponseDTO;
import com.justinejeraldbaliguat.bankingsystemproject.dto.LoginRequestDTO;
import com.justinejeraldbaliguat.bankingsystemproject.dto.LoginResponseDTO;
import com.justinejeraldbaliguat.bankingsystemproject.dto.UserResponseDTO;
import com.justinejeraldbaliguat.bankingsystemproject.exceptions.AccountNotFoundException;
import com.justinejeraldbaliguat.bankingsystemproject.exceptions.InvalidNumberOrPasswordException;
import com.justinejeraldbaliguat.bankingsystemproject.mapper.AccountMapper;
import com.justinejeraldbaliguat.bankingsystemproject.mapper.AuthMapper;
import com.justinejeraldbaliguat.bankingsystemproject.mapper.UserMapper;
import com.justinejeraldbaliguat.bankingsystemproject.model.Account;
import com.justinejeraldbaliguat.bankingsystemproject.model.User;
import com.justinejeraldbaliguat.bankingsystemproject.repository.AccountRepository;
import com.justinejeraldbaliguat.bankingsystemproject.repository.UserRepository;
import io.jsonwebtoken.JwtException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AccountRepository accountRepository;

    public AuthService(UserRepository userRepository, PasswordEncoder passwordEncoder, JwtService jwtService, AccountRepository accountRepository) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
        this.accountRepository = accountRepository;
    }

    public LoginResponseDTO login(LoginRequestDTO req) {
        User user = userRepository.findByPhoneNumber(req.getPhoneNumber())
                .orElseThrow(() -> new InvalidNumberOrPasswordException("Invalid phone number or password"));

        if (!passwordEncoder.matches(req.getPassword(), user.getPassword())) {
            throw new InvalidNumberOrPasswordException("Invalid phone number or password");
        }

        String accessToken = jwtService.generateAccessToken(user);
        String refreshToken = jwtService.generateRefreshToken(user);

        Account account = accountRepository.findByUser_Id(user.getId())
                .orElseThrow(() -> new AccountNotFoundException("Account not found"));

        UserResponseDTO userResponseDTO = UserMapper.toUserDTO(user, account);
        System.out.println(user.getUserName());
        System.out.println(userResponseDTO.getUserName());

        return AuthMapper.toLoginResponseDTO(userResponseDTO, accessToken,  refreshToken);
    }

    public boolean validateToken(String token) {
        try{
            jwtService.validateToken(token);
            return true;
        }catch(JwtException e){
            return false;
        }
    }
}
