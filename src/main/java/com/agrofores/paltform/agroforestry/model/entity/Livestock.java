package com.agrofores.paltform.agroforestry.model.entity;

import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.UuidGenerator;

import java.util.UUID;

@Entity
@Table(name = "livestock")
@Data
public class Livestock {

    @Id
    @GeneratedValue
    @UuidGenerator
    private UUID id;

    private String species;
    private String races;
    private Integer number;
    private String importance;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "system_id", nullable = false)
    private AgroforestrySystem system;
}

