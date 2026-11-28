package com.agrofores.paltform.agroforestry.model.dto.response;

import lombok.Data;

import java.util.UUID;

@Data
public class PracticeResponse {
    private UUID id;
    private String name;
    private String category;
}
