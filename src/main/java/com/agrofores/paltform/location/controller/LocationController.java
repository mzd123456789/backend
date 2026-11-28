package com.agrofores.paltform.location.controller;

import com.agrofores.paltform.common.dto.ApiResponse;
import com.agrofores.paltform.location.model.dto.CountryRequest;
import com.agrofores.paltform.location.model.dto.CountryResponse;
import com.agrofores.paltform.location.model.dto.LocationRequest;
import com.agrofores.paltform.location.model.dto.LocationResponse;
import com.agrofores.paltform.location.service.interfaces.LocationService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/locations")
public class LocationController {

    private final LocationService locationService;

    public LocationController(LocationService locationService) {
        this.locationService = locationService;
    }

    @GetMapping
    public ApiResponse<List<LocationResponse>> getAllLocations() {
        return ApiResponse.success(
                locationService.getAllLocations(),
                "Locations Loaded Successfully"
        );
    }

    @GetMapping("/{id}")
    public ApiResponse<LocationResponse> getLocationById(@PathVariable UUID id) {
        return ApiResponse.success(
                locationService.getLocationById(id),
                "Location Loaded Successfully"
        );
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ApiResponse<LocationResponse> createLocation(
            @RequestBody LocationRequest request) {

        return ApiResponse.success(
                locationService.createLocation(request),
                "Location Created Successfully"
        );
    }

    @PutMapping("/{id}")
    public ApiResponse<LocationResponse> updateLocation(
            @PathVariable UUID id,
            @RequestBody LocationRequest request) {

        return ApiResponse.success(
                locationService.updateLocation(id, request),
                "Location Updated Successfully"
        );
    }

    @DeleteMapping("/{id}")
    public ApiResponse<UUID> deleteLocation(@PathVariable UUID id) {
        return ApiResponse.success(
                locationService.deleteLocation(id),
                "Location Deleted Successfully"
        );
    }
}
