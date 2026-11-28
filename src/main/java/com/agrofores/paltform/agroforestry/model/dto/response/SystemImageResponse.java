package com.agrofores.paltform.agroforestry.model.dto.response;

import lombok.Data;

@Data
public class SystemImageResponse {
    private Long id;
    private String contentType;
    private String data; // Base64
}
