package com.agrofores.paltform.agroforestry.service;

import com.agrofores.paltform.agroforestry.model.dto.request.MainFunctionRequest;
import com.agrofores.paltform.agroforestry.model.dto.response.MainFunctionResponse;
import com.agrofores.paltform.agroforestry.model.entity.MainFunction;
import com.agrofores.paltform.agroforestry.repository.MainFunctionRepository;
import com.agrofores.paltform.agroforestry.service.interfaces.MainFunctionService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class MainFunctionServiceImpl implements MainFunctionService {

    private final MainFunctionRepository repository;

    @Override
    public UUID create(MainFunctionRequest request) {
        MainFunction f = new MainFunction();
        f.setName(request.getName());
        repository.save(f);
        return f.getId();
    }

    @Override
    @Transactional(readOnly = true)
    public MainFunctionResponse getById(UUID id) {
        MainFunction f = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("MainFunction not found"));
        return map(f);
    }

    @Override
    @Transactional(readOnly = true)
    public List<MainFunctionResponse> getAll() {
        return repository.findAll()
                .stream()
                .map(this::map)
                .toList();
    }

    @Override
    public void update(UUID id, MainFunctionRequest request) {
        MainFunction f = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("MainFunction not found"));
        f.setName(request.getName());
    }

    @Override
    public void delete(UUID id) {
        repository.deleteById(id);
    }

    private MainFunctionResponse map(MainFunction f) {
        MainFunctionResponse r = new MainFunctionResponse();
        r.setId(f.getId());
        r.setName(f.getName());
        return r;
    }
}
