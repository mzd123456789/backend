package com.agrofores.paltform.location.model.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class CountryResponse  {
    private String id;
    private String name;
    private String code;
}
