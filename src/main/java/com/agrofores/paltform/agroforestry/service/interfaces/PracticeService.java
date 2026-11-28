package com.agrofores.paltform.agroforestry.service.interfaces;

import com.agrofores.paltform.agroforestry.model.dto.request.PracticeRequest;
import com.agrofores.paltform.agroforestry.model.dto.response.PracticeResponse;

import java.util.List;
import java.util.UUID;

public interface PracticeService {

    UUID create(PracticeRequest request);

    PracticeResponse getById(UUID id);

    List<PracticeResponse> getAll();

    void update(UUID id, PracticeRequest request);

    void delete(UUID id);
}

