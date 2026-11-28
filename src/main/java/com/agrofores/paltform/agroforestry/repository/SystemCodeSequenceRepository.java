package com.agrofores.paltform.agroforestry.repository;


import com.agrofores.paltform.agroforestry.model.entity.SystemCodeSequence;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;

import java.util.Optional;

public interface SystemCodeSequenceRepository
        extends JpaRepository<SystemCodeSequence, Long> {

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    Optional<SystemCodeSequence> findByCountryCode(String countryCode);
}