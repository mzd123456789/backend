package com.agrofores.paltform.agroforestry.model.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(
        name = "system_code_sequences",
        uniqueConstraints = @UniqueConstraint(columnNames = "countryCode")
)
@Data
public class SystemCodeSequence {

    @Id
    @GeneratedValue
    private Long id;

    @Column(nullable = false, length = 3)
    private String countryCode; // FRA, ALG, ITA

    @Column(nullable = false)
    private Long nextNumber;
}
