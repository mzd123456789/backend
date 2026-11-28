package com.agrofores.paltform.agroforestry.service.interfaces;

import com.agrofores.paltform.agroforestry.model.dto.request.AdvantageRequest;
import com.agrofores.paltform.agroforestry.model.dto.response.AdvantageResponse;

import java.util.List;
import java.util.UUID;

public interface AdvantageService {

    UUID create(AdvantageRequest request);

    AdvantageResponse getById(UUID id);

    List<AdvantageResponse> getAll();

    void update(UUID id, AdvantageRequest request);

    void delete(UUID id);
}
