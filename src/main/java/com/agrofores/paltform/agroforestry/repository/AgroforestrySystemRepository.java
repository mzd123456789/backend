package com.agrofores.paltform.agroforestry.repository;

import com.agrofores.paltform.agroforestry.model.entity.AgroforestrySystem;
import com.agrofores.paltform.agroforestry.model.entity.ManagementPractice;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface AgroforestrySystemRepository
        extends JpaRepository<AgroforestrySystem, UUID>,
        JpaSpecificationExecutor<AgroforestrySystem> {
    boolean existsBySystemCode(String systemCode);

    Optional<AgroforestrySystem> findBySystemCode(String systemCode);

    Optional<AgroforestrySystem> findByIdAndUser_Id(UUID id, UUID userId);

    @Query("""
    SELECT s
    FROM AgroforestrySystem s
    LEFT JOIN FETCH s.location l
    LEFT JOIN FETCH l.country
""")
    List<AgroforestrySystem> findAllWithLocation();

    @Query("""
    SELECT s
    FROM AgroforestrySystem s
    LEFT JOIN FETCH s.location l
    LEFT JOIN FETCH l.country c
    WHERE c.id = :countryId
""")
    List<AgroforestrySystem> findAllByCountryId(@Param("countryId") UUID countryId);
    @Query("""
    SELECT s
    FROM AgroforestrySystem s
    LEFT JOIN FETCH s.location l
    LEFT JOIN FETCH l.country
    WHERE s.user.id = :userId
""")
    List<AgroforestrySystem> findAllByUserIdWithLocation(
            @Param("userId") UUID userId
    );
}