package com.agrofores.paltform.agroforestry.model.dto.request;

import lombok.Data;

@Data
public class LivestockRequest {

    private String species;
    private String races;
    private Integer number;
    private String importance;
}

