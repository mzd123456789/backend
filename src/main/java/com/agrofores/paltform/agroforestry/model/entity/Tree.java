package com.agrofores.paltform.agroforestry.model.entity;

import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.UuidGenerator;

import java.util.UUID;

@Entity
@Table(name = "trees")
@Data
public class Tree {

    @Id
    @GeneratedValue
    @UuidGenerator
    private UUID id;

    private String species;
    private String varieties;
    private Integer numberOfTrees;
    private String treeAge;
    private Double surfaceHa;
    private String averageYield;
    private String fruitCharacteristics;
    private String importanceUse;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "system_id", nullable = false)
    private AgroforestrySystem system;
}

