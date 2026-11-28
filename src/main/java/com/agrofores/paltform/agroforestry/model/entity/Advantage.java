package com.agrofores.paltform.agroforestry.model.entity;

import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.UuidGenerator;

import java.util.UUID;

@Entity
@Table(name = "advantages")
@Data
public class Advantage {

    @Id
    @GeneratedValue
    @UuidGenerator
    private UUID id;

    private String title;

    @Column(columnDefinition = "TEXT")
    private String description;
}
