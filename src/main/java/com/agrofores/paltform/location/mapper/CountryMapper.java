package com.agrofores.paltform.location.mapper;

import com.agrofores.paltform.agroforestry.model.dto.request.AgroforestrySystemCreateRequest;
import com.agrofores.paltform.agroforestry.model.entity.AgroforestrySystem;
import com.agrofores.paltform.location.model.dto.CountryRequest;
import com.agrofores.paltform.location.model.dto.CountryResponse;
import com.agrofores.paltform.location.model.entity.Country;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValueMappingStrategy;

@Mapper(componentModel = "spring",
        nullValueMappingStrategy = NullValueMappingStrategy.RETURN_DEFAULT)
public interface CountryMapper {
    Country toEntity(CountryRequest request);
    CountryResponse toDto(Country country);

    Country updateEntity(CountryRequest request, @MappingTarget Country country);
}
