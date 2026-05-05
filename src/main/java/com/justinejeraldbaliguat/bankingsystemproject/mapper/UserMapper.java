package com.justinejeraldbaliguat.bankingsystemproject.mapper;

import com.justinejeraldbaliguat.bankingsystemproject.dto.AccountResponseDTO;
import com.justinejeraldbaliguat.bankingsystemproject.dto.UserRequestDTO;
import com.justinejeraldbaliguat.bankingsystemproject.dto.UserResponseDTO;
import com.justinejeraldbaliguat.bankingsystemproject.model.Account;
import com.justinejeraldbaliguat.bankingsystemproject.model.User;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    public static User toUserEntity(UserRequestDTO dto) {
        User user = new User();
        user.setFirstName(dto.getFirstName());
        user.setMiddleName(dto.getMiddleName());
        user.setLastName(dto.getLastName());
        user.setPhoneNumber(dto.getPhoneNumber());
        user.setUserName(dto.getUserName());
        user.setEmail(dto.getEmail());
        user.setPassword(dto.getPassword());
        user.setVerified(true);

        return user;
    }

    public static UserResponseDTO toUserDTO(User user, Account account) {
        UserResponseDTO dto = new UserResponseDTO();
        dto.setId(user.getId());
        dto.setFirstName(user.getFirstName());
        dto.setMiddleName(user.getMiddleName());
        dto.setLastName(user.getLastName());
        dto.setPhoneNumber(user.getPhoneNumber());
        System.out.println(user.getUserName());
        dto.setUserName(user.getUsername());
        System.out.println(dto.getUserName());
        dto.setEmail(user.getEmail());
        dto.setVerified(user.isVerified());

        if(account!=null){
            AccountResponseDTO accountDTO = AccountMapper.toAccountDTO(account);
            dto.setAccount(accountDTO);
        }

        return dto;
    }
}
