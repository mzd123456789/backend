package com.agrofores.paltform.location.service;

import com.agrofores.paltform.audit.annotation.Auditable;
import com.agrofores.paltform.audit.model.entity.AuditAction;
import com.agrofores.paltform.audit.model.entity.AuditModule;
import com.agrofores.paltform.common.exception.NotFoundException;
import com.agrofores.paltform.location.mapper.CountryMapper;
import com.agrofores.paltform.location.mapper.LocationMapper;
import com.agrofores.paltform.location.model.dto.CountryRequest;
import com.agrofores.paltform.location.model.dto.CountryResponse;
import com.agrofores.paltform.location.model.dto.LocationRequest;
import com.agrofores.paltform.location.model.dto.LocationResponse;
import com.agrofores.paltform.location.model.entity.Country;
import com.agrofores.paltform.location.model.entity.Location;
import com.agrofores.paltform.location.repository.CountryRepository;
import com.agrofores.paltform.location.repository.LocationRepository;
import com.agrofores.paltform.location.service.interfaces.LocationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class LocationServiceImpl implements LocationService {

    @Autowired
    private LocationRepository locationRepository;

    @Autowired
    private CountryRepository countryRepository;

    @Autowired
    private LocationMapper locationMapper;

    @Override
    public List<LocationResponse> getAllLocations() {
        List<Location> locationList = locationRepository.findAllWithCountry();
        return locationList.stream()
                .map(locationMapper::toDto)
                .toList();
    }

    @Override
    public LocationResponse getLocationById(UUID id) {
        Location country = locationRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Location not found"));

        return locationMapper.toDto(country);
    }

    @Override
    @Auditable(
            action = AuditAction.UPDATE,
            module = AuditModule.LOCATION,
            description = "Update Location"
    )
    public LocationResponse updateLocation(UUID id, LocationRequest request) {
        Location country = locationRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Location not found"));

        locationMapper.updateEntity(request, country);

        Location updatedLocation = locationRepository.save(country);

        return locationMapper.toDto(updatedLocation);
    }

    @Override
    @Auditable(
            action = AuditAction.CREATE,
            module = AuditModule.LOCATION,
            description = "Create new Location"
    )
    public LocationResponse createLocation(LocationRequest request) {
        Country country = countryRepository.findById(request.getCountryID()).orElseThrow(() -> new NotFoundException("Country not found"));
        Location location = locationMapper.toEntity(request);
        location.setCountry(country);
        Location savedLocation = locationRepository.save(location);
        return locationMapper.toDto(savedLocation);
    }

    @Override
    @Auditable(
            action = AuditAction.DELETE,
            module = AuditModule.LOCATION,
            description = "Delete Location"
    )
    public UUID deleteLocation(UUID id) {
        Location country = locationRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Location not found"));

        locationRepository.delete(country);
        return country.getId();
    }
}
