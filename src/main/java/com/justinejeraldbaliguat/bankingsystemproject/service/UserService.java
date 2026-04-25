package com.justinejeraldbaliguat.bankingsystemproject.service;

import com.justinejeraldbaliguat.bankingsystemproject.dto.UserRequestDTO;
import com.justinejeraldbaliguat.bankingsystemproject.dto.UserResponseDTO;
import com.justinejeraldbaliguat.bankingsystemproject.exceptions.EmailAlreadyExistsException;
import com.justinejeraldbaliguat.bankingsystemproject.exceptions.PhoneNumberExistsException;
import com.justinejeraldbaliguat.bankingsystemproject.exceptions.UsernameAlreadyExistsException;
import com.justinejeraldbaliguat.bankingsystemproject.mapper.UserMapper;
import com.justinejeraldbaliguat.bankingsystemproject.model.Account;
import com.justinejeraldbaliguat.bankingsystemproject.model.AccountStatus;
import com.justinejeraldbaliguat.bankingsystemproject.model.User;
import com.justinejeraldbaliguat.bankingsystemproject.repository.AccountRepository;
import com.justinejeraldbaliguat.bankingsystemproject.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class UserService {
    private final UserRepository userRepository;
    private final AccountRepository accountRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, AccountRepository accountRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.accountRepository = accountRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public UserResponseDTO registerUser(UserRequestDTO userRequestDTO) {
        if (userRepository.existsByPhoneNumber(userRequestDTO.getPhoneNumber()))
            throw new PhoneNumberExistsException("Phone number " + userRequestDTO.getPhoneNumber() + " already exists");
        if (userRepository.existsByEmail(userRequestDTO.getEmail()))
            throw new EmailAlreadyExistsException("Email " + userRequestDTO.getEmail() + " already exists");
        if(userRepository.existsByuserName(userRequestDTO.getUserName()))
            throw new UsernameAlreadyExistsException("Username " + userRequestDTO.getUserName() + " already exists");

        userRequestDTO.setPassword(passwordEncoder.encode(userRequestDTO.getPassword()));
        User newUser = userRepository.save(UserMapper.toUserEntity(userRequestDTO)); // save user

        // create user account with default balance for testing purposes
        Account account = new Account();
        account.setUser(newUser);
        account.setBalance(new BigDecimal("10000"));
        account.setStatus(AccountStatus.ACTIVE);
        Account newAccount = accountRepository.save(account);

        return UserMapper.toUserDTO(newUser, newAccount);
    }
}
