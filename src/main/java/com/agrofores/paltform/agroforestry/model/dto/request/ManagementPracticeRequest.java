package com.agrofores.paltform.agroforestry.model.dto.request;

import lombok.Data;

import java.util.List;

@Data
public class ManagementPracticeRequest {

    private String irrigationType;
    private String fertilizationType;
    private String soilTillage;
    private String pesticideUse;
    private List<String> treeMaintenance;
}


