package com.agrofores.paltform.agroforestry.model.dto.request;

import lombok.Data;

@Data
public class AnnualCropRequest {

    private String species;
    private String variety;
    private Double surfaceHa;
    private String sowingDate;
    private String harvestDate;
    private String averageYield;
    private String harvestCharacteristics;
    private String importance;
}

