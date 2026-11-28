package com.agrofores.paltform.agroforestry.model.dto.response;

import lombok.Data;

import java.util.UUID;

@Data
public class AnnualCropResponse {

    private UUID id;
    private String species;
    private String variety;
    private Double surfaceHa;
    private String lifecycle;
    private String averageYield;
    private String sowingDate;
    private String harvestDate;
    private String harvestCharacteristics;
    private String importance;
}


