package com.justinejeraldbaliguat.bankingsystemproject.controller;

import com.justinejeraldbaliguat.bankingsystemproject.dto.LoginRequestDTO;
import com.justinejeraldbaliguat.bankingsystemproject.dto.LoginResponseDTO;
import com.justinejeraldbaliguat.bankingsystemproject.dto.UserRequestDTO;
import com.justinejeraldbaliguat.bankingsystemproject.model.Account;
import com.justinejeraldbaliguat.bankingsystemproject.model.User;
import com.justinejeraldbaliguat.bankingsystemproject.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.Cookie;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/api/user")
@Tag(name = "User Controller", description = "Handles user registration and management")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping()
    @Operation(
            summary = "Register new user"
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "201",
                    description = "Register successful",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = UserRequestDTO.class),
                            examples = @ExampleObject(
                                    name = "Success Response",
                                    value = """
                                    {
                                        "id": 1,
                                        "firstName": "John",
                                        "middleName": "Middle",
                                        "lastName": "Doe",
                                        "email": "johndoe@gmail.com",
                                        "phoneNumber": "09123456789",
                                        "isVerified": true,
                                        "userName": "@johndoe",
                                        "account": {
                                            "id": 1,
                                            "balance": "10000.00",
                                            "status": "ACTIVE"
                                        }
                                    }
                                    """
                            )
                    )
            )
    })
    public ResponseEntity<?> registerUser(@Valid @RequestBody UserRequestDTO user) {
        return ResponseEntity.status(201).body(userService.registerUser(user));
    }
}
