package com.agrofores.paltform.agroforestry.model.dto.request;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.datatype.jsr310.deser.LocalDateDeserializer;
import lombok.Data;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Data
public class AgroforestrySystemCreateRequest {

    // STEP 1
    private UUID locationId;  // "Algeria - Biskra"
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    @JsonDeserialize(using = LocalDateDeserializer.class)    private LocalDate collectionDate;
    private String investigatorName;
    private String farmName;
    private Boolean isNew;

    // STEP 2
    private String systemType;  // ['Silvo-pastoral']
    private String systemTypeOther;
    private String origin;
    private String originOther;
    private List<String> spatialStructure;
    private String spatialStructureOther;

    private String sustainabilityLevel;
    private String replicationInterest;

    private List<String> innovations;
    private List<String> traditionalPractices;

    // Production
    private List<TreeRequest> trees;
    private List<AnnualCropRequest> annualCrops;
    private List<LivestockRequest> livestock;

    // Management
    private String irrigation;
    private String irrigationOther;

    private String fertilization;
    private String fertilizationOther;

    private String soilTillage;
    private String soilTillageOther;

    private String pesticideUse;

    private List<String> treeMaintenance;
    private String treeMaintenanceOther;

    // Assessment
    private List<String> advantages;
    private List<String> mainFunctions;
}