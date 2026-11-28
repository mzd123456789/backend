package com.agrofores.paltform.location.repository;

import com.agrofores.paltform.location.model.entity.Location;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface LocationRepository extends JpaRepository<Location, UUID> {
    @Query("SELECT l FROM Location l JOIN FETCH l.country")
    List<Location> findAllWithCountry();

    @Query("""
    SELECT l
    FROM Location l
    JOIN FETCH l.country
    WHERE l.id = :id
""")
    Optional<Location> findByIdWithCountry(@Param("id") UUID id);
}