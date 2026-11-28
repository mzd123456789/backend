package com.agrofores.paltform.agroforestry.repository;

import com.agrofores.paltform.agroforestry.model.entity.Advantage;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface AdvantageRepository
        extends JpaRepository<Advantage, UUID> {
}
