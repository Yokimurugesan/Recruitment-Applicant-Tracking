
package com.ats.auth.service;

import com.ats.auth.dto.AuthResponse;
import com.ats.auth.dto.LoginRequest;
import com.ats.auth.dto.RegisterRequest;
import com.ats.auth.dto.TokenRefreshResponse;
import com.ats.auth.entity.Role;
import com.ats.auth.entity.User;
import com.ats.auth.exception.InvalidCredentialsException;
import com.ats.auth.repository.RoleRepository;
import com.ats.auth.repository.UserRepository;
import com.ats.auth.security.JwtService;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.Locale;
import java.util.Set;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final RefreshTokenService refreshTokenService;

    public AuthService(
            UserRepository userRepository,
            RoleRepository roleRepository,
            PasswordEncoder passwordEncoder,
            JwtService jwtService,
            RefreshTokenService refreshTokenService) {

        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
        this.refreshTokenService = refreshTokenService;
    }

    // REGISTER NEW CANDIDATE
    @Transactional
    public User registerUser(RegisterRequest request) {

        String normalizedEmail = request.email()
                .trim()
                .toLowerCase(Locale.ROOT);

        if (userRepository.existsByEmail(normalizedEmail)) {
            throw new IllegalArgumentException(
                    "Email is already registered"
            );
        }

        Role candidateRole = roleRepository
                .findByRoleName("CANDIDATE")
                .orElseThrow(() ->
                        new IllegalStateException(
                                "CANDIDATE role not found"
                        )
                );

        User user = new User();

        user.setFullName(request.fullName().trim());
        user.setEmail(normalizedEmail);
        user.setPasswordHash(
                passwordEncoder.encode(request.password())
        );
        user.setEnabled(true);
        user.setRoles(new HashSet<>(Set.of(candidateRole)));

        return userRepository.save(user);
    }

    // LOGIN
    @Transactional
    public AuthResponse login(LoginRequest request) {

        String normalizedEmail = request.email()
                .trim()
                .toLowerCase(Locale.ROOT);

        User user = userRepository
                .findByEmail(normalizedEmail)
                .orElseThrow(() ->
                        new InvalidCredentialsException(
                                "Invalid email or password"
                        )
                );

        if (!user.isEnabled()) {
            throw new InvalidCredentialsException(
                    "User account is disabled"
            );
        }

        if (!passwordEncoder.matches(
                request.password(),
                user.getPasswordHash())) {

            throw new InvalidCredentialsException(
                    "Invalid email or password"
            );
        }

        String role = user.getRoles()
                .stream()
                .findFirst()
                .orElseThrow(() ->
                        new IllegalStateException(
                                "User has no assigned role"
                        )
                )
                .getRoleName();

        String accessToken = jwtService.generateToken(
                user.getId(),
                user.getEmail(),
                role
        );

        String refreshToken =
                refreshTokenService.createRefreshToken(user);

        return new AuthResponse(
                user.getId(),
                user.getFullName(),
                user.getEmail(),
                accessToken,
                refreshToken,
                "Login successful"
        );
    }

    // REFRESH ACCESS AND REFRESH TOKENS
    public TokenRefreshResponse refresh(String rawRefreshToken) {

        RefreshTokenService.RotationResult result =
                refreshTokenService.rotateRefreshToken(
                        rawRefreshToken
                );

        String newAccessToken = jwtService.generateToken(
                result.userId(),
                result.email(),
                result.role()
        );

        return new TokenRefreshResponse(
                newAccessToken,
                result.refreshToken(),
                "Token refreshed successfully"
        );
    }
}
