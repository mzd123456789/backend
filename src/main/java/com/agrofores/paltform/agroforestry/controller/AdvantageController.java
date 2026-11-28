package com.agrofores.paltform.agroforestry.controller;


import com.agrofores.paltform.agroforestry.model.dto.request.AdvantageRequest;
import com.agrofores.paltform.agroforestry.model.dto.response.AdvantageResponse;
import com.agrofores.paltform.agroforestry.service.interfaces.AdvantageService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/advantages")
@RequiredArgsConstructor
public class AdvantageController {

    private final AdvantageService service;

    @PostMapping
    public UUID create(@RequestBody AdvantageRequest request) {
        return service.create(request);
    }

    @GetMapping
    public List<AdvantageResponse> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public AdvantageResponse getById(@PathVariable UUID id) {
        return service.getById(id);
    }

    @PutMapping("/{id}")
    public void update(
            @PathVariable UUID id,
            @RequestBody AdvantageRequest request
    ) {
        service.update(id, request);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable UUID id) {
        service.delete(id);
    }
}
