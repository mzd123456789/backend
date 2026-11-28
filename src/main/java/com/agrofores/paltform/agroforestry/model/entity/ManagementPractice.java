package com.agrofores.paltform.agroforestry.model.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.UuidGenerator;

import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "management_practices")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ManagementPractice {

    @Id
    @GeneratedValue
    @UuidGenerator
    private UUID id;

    private String irrigationType;
    private String fertilizationType;
    private String soilTillage;
    private String pesticideUse;
    private List<String> treeMaintenance;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "system_id", nullable = false, unique = true)
    private AgroforestrySystem system;
}
