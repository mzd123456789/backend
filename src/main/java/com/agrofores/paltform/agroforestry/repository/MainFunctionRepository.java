package com.agrofores.paltform.agroforestry.repository;

import com.agrofores.paltform.agroforestry.model.entity.MainFunction;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface MainFunctionRepository
        extends JpaRepository<MainFunction, UUID> {
}
