package com.agrofores.paltform.location.model.dto;

import lombok.Data;

import java.util.UUID;

@Data
public class LocationResponse {

    private UUID id;
    private String countryName;
    private String countryCode;
    private String userNumbers;
    private String recordNumbers;
    private String region;
    private String locality;
    private Double latitude;
    private Double longitude;
    private String address;
}