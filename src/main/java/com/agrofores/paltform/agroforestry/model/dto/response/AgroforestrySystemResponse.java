package com.agrofores.paltform.agroforestry.model.dto.response;

import com.agrofores.paltform.location.model.dto.LocationResponse;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;
import java.util.UUID;

@Data
public class AgroforestrySystemResponse {

    private UUID id;
    private String systemCode;
    private String status;
    private List<SystemImageResponse> images;

    private Boolean isNew;
    // ================= SYSTEM CHARACTERISTICS =================

    private String systemType;
    private String systemOrigin;

    private List<String> spatialStructure;
    private String sustainabilityLevel;
    private String replicationInterest;

    private String investigatorName;
    private LocalDateTime createdAt;
    private String farmName;

    private LocationResponse location;

    // ================= PRODUCTION =================

    private List<TreeResponse> trees;
    private List<AnnualCropResponse> annualCrops;
    private List<LivestockResponse> livestock;

    private ManagementPracticeResponse managementPractice;

    // ================= PRACTICES & ASSESSMENT =================

    private List<String> innovations;
    private List<String> traditionalPractices;

    private List<String> advantages;
    private List<String> mainFunctions;

    private Boolean isOwner;
}

