package com.agrofores.paltform.agroforestry.model.dto.response;

import lombok.Data;

import java.util.UUID;

@Data
public class TreeResponse {

    private UUID id;
    private String species;
    private String varieties;
    private Integer numberOfTrees;
    private String treeAge;
    private Double surfaceHa;
    private String averageYield;
    private String fruitCharacteristics;
    private String importanceUse;
}
