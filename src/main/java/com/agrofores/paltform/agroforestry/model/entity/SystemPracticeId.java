package com.agrofores.paltform.agroforestry.model.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.io.Serializable;
import java.util.UUID;

@Embeddable
@Data
public class SystemPracticeId implements Serializable {
    private UUID systemId;
    private UUID practiceId;
}