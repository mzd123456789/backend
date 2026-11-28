package com.agrofores.paltform.agroforestry.repository;

import com.agrofores.paltform.agroforestry.model.entity.Practice;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface PracticeRepository
        extends JpaRepository<Practice, UUID> {
}
