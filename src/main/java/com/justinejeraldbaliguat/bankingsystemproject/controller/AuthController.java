package com.justinejeraldbaliguat.bankingsystemproject.controller;

import com.justinejeraldbaliguat.bankingsystemproject.dto.LoginRequestDTO;
import com.justinejeraldbaliguat.bankingsystemproject.dto.LoginResponseDTO;
import com.justinejeraldbaliguat.bankingsystemproject.exceptions.UserNotFoundException;
import com.justinejeraldbaliguat.bankingsystemproject.mapper.AuthMapper;
import com.justinejeraldbaliguat.bankingsystemproject.mapper.UserMapper;
import com.justinejeraldbaliguat.bankingsystemproject.model.User;
import com.justinejeraldbaliguat.bankingsystemproject.repository.UserRepository;
import com.justinejeraldbaliguat.bankingsystemproject.service.AuthService;
import com.justinejeraldbaliguat.bankingsystemproject.service.JwtService;
import com.justinejeraldbaliguat.bankingsystemproject.service.UserService;
import io.jsonwebtoken.Claims;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CookieValue;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.Map;

@Controller
@RequestMapping("/api/auth")
@Tag(name = "Auth Controller", description = "Handles user authentication and Authorization")
public class AuthController {
    private final AuthService authService;
    private final JwtService jwtService;
    private final UserRepository userRepository;

    public AuthController(AuthService authService,  JwtService jwtService,  UserRepository userRepository) {
        this.authService = authService;
        this.jwtService = jwtService;
        this.userRepository = userRepository;
    }

    @PostMapping("/login")
    @Operation(
            summary = "Login",
            description = "It will return User infos with accessToken and refreshToken"
    )
    @ApiResponses(value = {

            @ApiResponse(
                    responseCode = "200",
                    description = "Login successful",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = LoginResponseDTO.class),
                            examples = @ExampleObject(
                                    name = "Success Response",
                                    value = """
                {
                  "accessToken": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
                  "refreshToken": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
                  "user": {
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
                }
                """
                            )
                    )
            ),

            @ApiResponse(
                    responseCode = "401",
                    description = "Invalid credentials",
                    content = @Content(
                            mediaType = "application/json",
                            examples = @ExampleObject(
                                    value = """
                {
                  "timestamp": "2026-04-25T08:00:00",
                  "status": 401,
                  "error": "Unauthorized",
                  "message": "Invalid phone number or password",
                  "path": "/api/auth/login"
                }
                """
                            )
                    )
            )
    })
    public ResponseEntity<?> login(@Valid @RequestBody LoginRequestDTO request, HttpServletResponse response) {
        LoginResponseDTO auth = authService.login(request);

        ResponseCookie refreshCookie = ResponseCookie.from("refreshToken", auth.getRefreshToken())
                .httpOnly(true)
                .secure(false) // true in production
                .path("/api/auth/refresh")
                .maxAge(60 * 60)
                .sameSite("strict")
                .build();

        response.addHeader(HttpHeaders.SET_COOKIE, refreshCookie.toString());

        return ResponseEntity.ok(AuthMapper.toLoginResponseDTO(auth.getUser(), auth.getAccessToken()));
    }

    @PostMapping("/logout")
    @Operation(
            summary = "Logout endpoint",
            description = "This will remove cookie value that has been set after login."
    )
    public ResponseEntity<?> logout(HttpServletResponse response) {
        ResponseCookie cookie = ResponseCookie.from("refreshToken", "")
                .httpOnly(true)
                .secure(false) // true in production
                .path("/api/auth/refresh")
                .maxAge(0)
                .sameSite("strict")
                .build();
        response.addHeader(HttpHeaders.SET_COOKIE, cookie.toString());

        return ResponseEntity.ok(Map.of("message", "Successfully logged out"));
    }

    @PostMapping("/refresh")
    @Operation(
            summary = "Refresh token endpoint",
            description = "When the accessToken expired, you can request a fresh accessToken. The server will use the refreshToken Cookie value."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Successfully request of fresh accessToken",
                    content = @Content(
                            mediaType = "application/json",
                            examples = @ExampleObject(
                                    name = "Success Response",
                                    value = """
                                        {
                                          "accessToken": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9..."
                                        }
                                    """
                            )
                    )
            )
    })
    public ResponseEntity<?> refresh(@CookieValue("refreshToken") String refreshToken) {
        Claims claims = jwtService.extractClaims(refreshToken);
        String phone = claims.getSubject();

        User user = userRepository.findByPhoneNumber(phone)
                .orElseThrow(() -> new UserNotFoundException("User not found"));

        String newAccessToken = jwtService.generateAccessToken(user);

        return ResponseEntity.ok(Map.of("accessToken", newAccessToken, "user", UserMapper.toUserDTO(user, user.getAccounts().getFirst())));
    }
}
