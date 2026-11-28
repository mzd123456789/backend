package com.agrofores.paltform.agroforestry.controller;


import com.agrofores.paltform.agroforestry.model.dto.request.PracticeRequest;
import com.agrofores.paltform.agroforestry.model.dto.response.PracticeResponse;
import com.agrofores.paltform.agroforestry.service.interfaces.PracticeService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/practices")
@RequiredArgsConstructor
public class PracticeController {

    private final PracticeService service;

    @PostMapping
    public UUID create(@RequestBody PracticeRequest request) {
        return service.create(request);
    }

    @GetMapping
    public List<PracticeResponse> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public PracticeResponse getById(@PathVariable UUID id) {
        return service.getById(id);
    }

    @PutMapping("/{id}")
    public void update(
            @PathVariable UUID id,
            @RequestBody PracticeRequest request
    ) {
        service.update(id, request);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable UUID id) {
        service.delete(id);
    }
}
