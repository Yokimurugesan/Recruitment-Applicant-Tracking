
package com.ats.auth.repository;

import com.ats.auth.entity.RefreshToken;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;
import java.util.UUID;

public interface RefreshTokenRepository
        extends JpaRepository<RefreshToken, Long> {

    // Find and lock a token during refresh
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("""
           SELECT rt
           FROM RefreshToken rt
           WHERE rt.tokenHash = :tokenHash
           """)
    Optional<RefreshToken> findByTokenHashForUpdate(
            @Param("tokenHash") String tokenHash
    );

    // Revoke every active token in a token family
    @Modifying
    @Query("""
           UPDATE RefreshToken rt
           SET rt.revokedAt = CURRENT_TIMESTAMP
           WHERE rt.tokenFamilyId = :familyId
           AND rt.revokedAt IS NULL
           """)
    int revokeAllByTokenFamilyId(
            @Param("familyId") UUID familyId
    );

    // Revoke every active token belonging to a user
    @Modifying
    @Query("""
           UPDATE RefreshToken rt
           SET rt.revokedAt = CURRENT_TIMESTAMP
           WHERE rt.user.id = :userId
           AND rt.revokedAt IS NULL
           """)
    int revokeAllByUserId(
            @Param("userId") Long userId
    );
}
