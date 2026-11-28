package com.agrofores.paltform.agroforestry.controller;


import com.agrofores.paltform.agroforestry.model.dto.request.MainFunctionRequest;
import com.agrofores.paltform.agroforestry.model.dto.response.MainFunctionResponse;
import com.agrofores.paltform.agroforestry.service.interfaces.MainFunctionService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/functions")
@RequiredArgsConstructor
public class MainFunctionController {

    private final MainFunctionService service;

    @PostMapping
    public UUID create(@RequestBody MainFunctionRequest request) {
        return service.create(request);
    }

    @GetMapping
    public List<MainFunctionResponse> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public MainFunctionResponse getById(@PathVariable UUID id) {
        return service.getById(id);
    }

    @PutMapping("/{id}")
    public void update(
            @PathVariable UUID id,
            @RequestBody MainFunctionRequest request
    ) {
        service.update(id, request);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable UUID id) {
        service.delete(id);
    }
}
