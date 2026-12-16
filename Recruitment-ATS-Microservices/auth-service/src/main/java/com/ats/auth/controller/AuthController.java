
package com.ats.auth.controller;

import com.ats.auth.dto.AuthResponse;
import com.ats.auth.dto.LoginRequest;
import com.ats.auth.dto.RefreshTokenRequest;
import com.ats.auth.dto.RegisterRequest;
import com.ats.auth.dto.TokenRefreshResponse;
import com.ats.auth.entity.User;
import com.ats.auth.service.AuthService;
import com.ats.auth.service.RefreshTokenService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@Tag(
        name = "Authentication",
        description = "Registration, login, token refresh and logout APIs"
)
public class AuthController {

    private final AuthService authService;
    private final RefreshTokenService refreshTokenService;

    public AuthController(
            AuthService authService,
            RefreshTokenService refreshTokenService) {

        this.authService = authService;
        this.refreshTokenService = refreshTokenService;
    }

    // REGISTER
    @PostMapping("/register")
    @Operation(
            summary = "Register a candidate",
            description = "Creates a new candidate account."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Registration successful"),
            @ApiResponse(responseCode = "400", description = "Invalid registration data")
    })
    public ResponseEntity<AuthResponse> register(
            @Valid @RequestBody RegisterRequest request) {

        User user = authService.registerUser(request);

        AuthResponse response = new AuthResponse(
                user.getId(),
                user.getFullName(),
                user.getEmail(),
                null,
                null,
                "Registration successful"
        );

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    // LOGIN
    @PostMapping("/login")
    @Operation(
            summary = "Login",
            description = "Authenticates a user and returns access and refresh tokens."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Login successful"),
            @ApiResponse(responseCode = "401", description = "Invalid credentials")
    })
    public ResponseEntity<AuthResponse> login(
            @Valid @RequestBody LoginRequest request) {

        return ResponseEntity.ok(
                authService.login(request)
        );
    }

    // REFRESH TOKEN
    @PostMapping("/refresh")
    @Operation(
            summary = "Refresh access token",
            description = "Validates and rotates the refresh token, then issues a new access token."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Tokens refreshed"),
            @ApiResponse(responseCode = "400", description = "Invalid, expired or reused refresh token")
    })
    public ResponseEntity<TokenRefreshResponse> refresh(
            @Valid @RequestBody RefreshTokenRequest request) {

        return ResponseEntity.ok(
                authService.refresh(request.refreshToken())
        );
    }

    // LOGOUT
    @PostMapping("/logout")
    @Operation(
            summary = "Logout",
            description = "Revokes the supplied refresh token."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Logout successful")
    })
    public ResponseEntity<Map<String, String>> logout(
            @Valid @RequestBody RefreshTokenRequest request) {

        refreshTokenService.revokeRefreshToken(
                request.refreshToken()
        );

        return ResponseEntity.ok(
                Map.of("message", "Logout successful")
        );
    }

    // GET CURRENT USER
    @GetMapping("/me")
    @Operation(
            summary = "Get current user",
            description = "Returns the email of the authenticated user.",
            security = @SecurityRequirement(name = "bearerAuth")
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "User retrieved"),
            @ApiResponse(responseCode = "401", description = "Authentication required")
    })
    public ResponseEntity<Map<String, String>> getCurrentUser(
            @Parameter(hidden = true)
            java.security.Principal principal) {

        return ResponseEntity.ok(
                Map.of("email", principal.getName())
        );
    }
}
