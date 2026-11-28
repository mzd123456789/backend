package com.agrofores.paltform.location.controller;

import com.agrofores.paltform.audit.annotation.Auditable;
import com.agrofores.paltform.audit.model.entity.AuditAction;
import com.agrofores.paltform.audit.model.entity.AuditModule;
import com.agrofores.paltform.common.dto.ApiResponse;
import com.agrofores.paltform.location.model.dto.CountryRequest;
import com.agrofores.paltform.location.model.dto.CountryResponse;
import com.agrofores.paltform.location.service.interfaces.CountryService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/countries")
public class CountryController {

    private final CountryService countryService;

    public CountryController(CountryService countryService) {
        this.countryService = countryService;
    }

    @GetMapping
    @Auditable(
            action = AuditAction.VIEW,
            module = AuditModule.COUNTRY,
            description = "Create new agroforestry system"
    )
    public ApiResponse<List<CountryResponse>> getAllCountries() {
        return ApiResponse.success(countryService.getAllCountries(),"Countries Loaded Successfully");
    }

    @GetMapping("/{id}")

    public ResponseEntity<CountryResponse> getCountryById(@PathVariable UUID id) {
        return ResponseEntity.ok(countryService.getCountryById(id));
    }

    @PostMapping
    public ResponseEntity<CountryResponse> createCountry(@RequestBody CountryRequest request) {
        return new ResponseEntity<>(countryService.createCountry(request), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<CountryResponse> updateCountry(
            @PathVariable UUID id,
            @RequestBody CountryRequest request
    ) {
        return ResponseEntity.ok(countryService.updateCountry(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<UUID> deleteCountry(@PathVariable UUID id) {
        return ResponseEntity.ok(countryService.deleteCountry(id));
    }
}
