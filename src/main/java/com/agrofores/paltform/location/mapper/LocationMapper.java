package com.agrofores.paltform.location.mapper;


import com.agrofores.paltform.location.model.dto.LocationRequest;
import com.agrofores.paltform.location.model.dto.LocationResponse;
import com.agrofores.paltform.location.model.entity.Location;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValueMappingStrategy;

@Mapper(componentModel = "spring",
        nullValueMappingStrategy = NullValueMappingStrategy.RETURN_DEFAULT)
public interface LocationMapper {
    Location toEntity(LocationRequest request);

    @Mapping(source = "country.name", target = "countryName")
    @Mapping(source = "country.code", target = "countryCode")
    LocationResponse toDto(Location location);

    Location updateEntity(LocationRequest request, @MappingTarget Location location);
}
