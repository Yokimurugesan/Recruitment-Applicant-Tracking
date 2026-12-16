
package com.ats.auth.service;

import com.ats.auth.entity.RefreshToken;
import com.ats.auth.entity.User;
import com.ats.auth.repository.RefreshTokenRepository;
import com.ats.auth.security.JwtService;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.TransactionDefinition;
import org.springframework.transaction.support.TransactionTemplate;

import java.time.Instant;
import java.util.UUID;

@Service
public class RefreshTokenService {

    private final RefreshTokenRepository refreshTokenRepository;
    private final JwtService jwtService;
    private final long refreshExpirationMs;
    private final TransactionTemplate transactionTemplate;

    public RefreshTokenService(
            RefreshTokenRepository refreshTokenRepository,
            JwtService jwtService,
            PlatformTransactionManager transactionManager,
            @Value("${app.jwt.refresh-expiration-ms}") long refreshExpirationMs) {

        this.refreshTokenRepository = refreshTokenRepository;
        this.jwtService = jwtService;
        this.refreshExpirationMs = refreshExpirationMs;

        this.transactionTemplate = new TransactionTemplate(transactionManager);
        this.transactionTemplate.setPropagationBehavior(
                TransactionDefinition.PROPAGATION_REQUIRES_NEW
        );
    }

    // CREATE REFRESH TOKEN
    public String createRefreshToken(User user) {

        return transactionTemplate.execute(status -> {

            String rawToken = jwtService.generateRefreshToken();

            RefreshToken refreshToken = new RefreshToken();

            refreshToken.setUser(user);
            refreshToken.setTokenHash(
                    jwtService.hashRefreshToken(rawToken)
            );
            refreshToken.setTokenFamilyId(UUID.randomUUID());
            refreshToken.setExpiresAt(
                    Instant.now().plusMillis(refreshExpirationMs)
            );

            refreshTokenRepository.save(refreshToken);

            return rawToken;
        });
    }

    // VALIDATE AND ROTATE REFRESH TOKEN
    public RotationResult rotateRefreshToken(String rawToken) {

        RotationOutcome outcome = transactionTemplate.execute(status -> {

            String tokenHash = jwtService.hashRefreshToken(rawToken);

            RefreshToken existingToken = refreshTokenRepository
                    .findByTokenHashForUpdate(tokenHash)
                    .orElse(null);

            if (existingToken == null) {
                return new RotationOutcome(
                        null, "Invalid refresh token"
                );
            }

            Instant now = Instant.now();

            // Detect reuse of an already revoked token
            if (existingToken.getRevokedAt() != null) {

                refreshTokenRepository.revokeAllByTokenFamilyId(
                        existingToken.getTokenFamilyId()
                );

                return new RotationOutcome(
                        null,
                        "Refresh token reuse detected. Please login again."
                );
            }

            // Check expiration
            if (!existingToken.getExpiresAt().isAfter(now)) {

                existingToken.setRevokedAt(now);

                return new RotationOutcome(
                        null, "Refresh token has expired"
                );
            }

            User user = existingToken.getUser();

            // Check account status
            if (!user.isEnabled()) {

                refreshTokenRepository.revokeAllByUserId(user.getId());

                return new RotationOutcome(
                        null, "User account is disabled"
                );
            }

            // Get the user's role while the transaction is active
            String role = user.getRoles()
                    .stream()
                    .findFirst()
                    .orElseThrow(() ->
                            new IllegalArgumentException(
                                    "User has no assigned role"
                            )
                    )
                    .getRoleName();

            // Generate replacement refresh token
            String newRawToken = jwtService.generateRefreshToken();

            RefreshToken newToken = new RefreshToken();

            newToken.setUser(user);
            newToken.setTokenHash(
                    jwtService.hashRefreshToken(newRawToken)
            );
            newToken.setTokenFamilyId(
                    existingToken.getTokenFamilyId()
            );
            newToken.setExpiresAt(
                    now.plusMillis(refreshExpirationMs)
            );

            // Revoke old token and link its replacement
            existingToken.setRevokedAt(now);
            existingToken.setReplacedByTokenHash(
                    newToken.getTokenHash()
            );

            refreshTokenRepository.save(newToken);

            RotationResult result = new RotationResult(
                    newRawToken,
                    user.getId(),
                    user.getFullName(),
                    user.getEmail(),
                    role
            );

            return new RotationOutcome(result, null);
        });

        if (outcome == null) {
            throw new IllegalStateException(
                    "Refresh token operation failed"
            );
        }

        // Throw only after the transaction has committed
        if (outcome.errorMessage() != null) {
            throw new IllegalArgumentException(outcome.errorMessage());
        }

        return outcome.result();
    }

    // LOGOUT: REVOKE ONE REFRESH TOKEN
    public void revokeRefreshToken(String rawToken) {

        transactionTemplate.executeWithoutResult(status -> {

            String tokenHash = jwtService.hashRefreshToken(rawToken);

            refreshTokenRepository.findByTokenHashForUpdate(tokenHash)
                    .ifPresent(token -> {
                        if (token.getRevokedAt() == null) {
                            token.setRevokedAt(Instant.now());
                        }
                    });
        });
    }

    // LOGOUT ALL DEVICES
    public int revokeAllUserTokens(Long userId) {

        Integer count = transactionTemplate.execute(status ->
                refreshTokenRepository.revokeAllByUserId(userId)
        );

        return count == null ? 0 : count;
    }

    // RESULT RETURNED AFTER SUCCESSFUL ROTATION
    public record RotationResult(
            String refreshToken,
            Long userId,
            String fullName,
            String email,
            String role
    ) {}

    private record RotationOutcome(
            RotationResult result,
            String errorMessage
    ) {}
}
