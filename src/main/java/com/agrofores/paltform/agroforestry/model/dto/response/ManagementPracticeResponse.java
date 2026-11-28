package com.agrofores.paltform.agroforestry.model.dto.response;

import lombok.Data;

import java.util.List;
import java.util.UUID;

@Data
public class ManagementPracticeResponse {

    private UUID id;
    private String irrigationType;
    private String fertilizationType;
    private String soilTillage;
    private String pesticideUse;
    private List<String> treeMaintenance;
}

