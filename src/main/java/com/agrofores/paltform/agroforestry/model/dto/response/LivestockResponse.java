package com.agrofores.paltform.agroforestry.model.dto.response;

import lombok.Data;

import java.util.UUID;

@Data
public class LivestockResponse {

    private UUID id;
    private String species;
    private String races;
    private Integer number;
    private String importance;
}


