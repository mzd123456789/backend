package com.agrofores.paltform.agroforestry.model.dto.response;

import lombok.Data;

import java.util.UUID;

@Data
public class AdvantageResponse {
    private UUID id;
    private String title;
    private String description;
}
