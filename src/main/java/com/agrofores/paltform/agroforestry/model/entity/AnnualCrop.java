package com.agrofores.paltform.agroforestry.model.entity;

import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.UuidGenerator;

import java.util.UUID;

@Entity
@Table(name = "annual_crops")
@Data
public class AnnualCrop {

    @Id
    @GeneratedValue
    @UuidGenerator
    private UUID id;

    private String species;
    private String variety;
    private Double surfaceHa;
    private String sowingDate;
    private String harvestDate;
    private String averageYield;
    private String harvestCharacteristics;
    private String importance;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "system_id", nullable = false)
    private AgroforestrySystem system;
}
