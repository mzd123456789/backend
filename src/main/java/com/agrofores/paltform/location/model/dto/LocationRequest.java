package com.agrofores.paltform.location.model.dto;

import lombok.Builder;
import lombok.Data;

import java.util.UUID;

@Data
public class LocationRequest {

    private UUID countryID;
    private String region;
    private String locality;
    private Double latitude;
    private Double longitude;

    private String address;
}
