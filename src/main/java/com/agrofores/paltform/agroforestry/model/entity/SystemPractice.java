package com.agrofores.paltform.agroforestry.model.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "system_practices")
@Data
public class SystemPractice {

    @EmbeddedId
    private SystemPracticeId id;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("systemId")
    private AgroforestrySystem system;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("practiceId")
    private Practice practice;
}
