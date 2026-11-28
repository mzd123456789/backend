package com.agrofores.paltform.agroforestry.repository;

import com.agrofores.paltform.agroforestry.model.entity.SystemImage;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface SystemImageRepository extends JpaRepository<SystemImage, Long> {


        Optional<SystemImage> findByIdAndSystem_Id(Long id, UUID system_id);

}