package com.agrofores.paltform.agroforestry.model.dto.request;

import lombok.Data;

@Data
public class TreeRequest {

    private String species;
    private String varieties;
    private Integer numberOfTrees;
    private String treeAge;
    private Double surfaceHa;
    private String averageYield;
    private String fruitCharacteristics;
    private String importanceUse;
}
