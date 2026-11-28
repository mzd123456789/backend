package com.agrofores.paltform.otp.repository;

import com.agrofores.paltform.otp.model.entity.Otp;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface OtpRepository
        extends JpaRepository<Otp, UUID> {

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("""
        SELECT o FROM Otp o
        JOIN FETCH o.user
        WHERE o.challengeId = :challengeId
    """)
    Optional<Otp> findByChallengeIdForUpdate(
            @Param("challengeId") UUID challengeId
    );

    @Modifying
    @Query("""
        UPDATE Otp o
        SET o.used = true,
            o.usedAt = :now
        WHERE o.user.id = :userId
        AND o.used = false
    """)
    int invalidatePendingOtps(
            @Param("userId") UUID userId,
            @Param("now") LocalDateTime now
    );
    
}
