package com.agrofores.paltform.agroforestry.model.dto;

import lombok.Data;

import java.util.List;

@Data
public class UpdateGeneralInfosDto {
    private String farmName;
    private String investigatorName;
    private String origin;
    private String originOther;
    private String systemType;
    private String systemTypeOther;
    private String sustainabilityLevel;
    private String replicationInterest;
    private String isNew;
    private List<String> traditionalPractices;
    private List<String> innovations;
    private List<String> mainFunctions;
}
