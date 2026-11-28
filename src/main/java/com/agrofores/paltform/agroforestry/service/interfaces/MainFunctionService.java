package com.agrofores.paltform.agroforestry.service.interfaces;

import com.agrofores.paltform.agroforestry.model.dto.request.MainFunctionRequest;
import com.agrofores.paltform.agroforestry.model.dto.response.MainFunctionResponse;

import java.util.List;
import java.util.UUID;

public interface MainFunctionService {

    UUID create(MainFunctionRequest request);

    MainFunctionResponse getById(UUID id);

    List<MainFunctionResponse> getAll();

    void update(UUID id, MainFunctionRequest request);

    void delete(UUID id);
}