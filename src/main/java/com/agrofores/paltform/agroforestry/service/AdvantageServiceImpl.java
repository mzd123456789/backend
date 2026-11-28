package com.agrofores.paltform.agroforestry.service;


import com.agrofores.paltform.agroforestry.model.dto.request.AdvantageRequest;
import com.agrofores.paltform.agroforestry.model.dto.response.AdvantageResponse;
import com.agrofores.paltform.agroforestry.model.entity.Advantage;
import com.agrofores.paltform.agroforestry.repository.AdvantageRepository;
import com.agrofores.paltform.agroforestry.service.interfaces.AdvantageService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class AdvantageServiceImpl implements AdvantageService {

    private final AdvantageRepository repository;

    @Override
    public UUID create(AdvantageRequest request) {
        Advantage a = new Advantage();
        a.setTitle(request.getTitle());
        a.setDescription(request.getDescription());
        repository.save(a);
        return a.getId();
    }

    @Override
    @Transactional(readOnly = true)
    public AdvantageResponse getById(UUID id) {
        Advantage a = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Advantage not found"));
        return map(a);
    }

    @Override
    @Transactional(readOnly = true)
    public List<AdvantageResponse> getAll() {
        return repository.findAll()
                .stream()
                .map(this::map)
                .toList();
    }

    @Override
    public void update(UUID id, AdvantageRequest request) {
        Advantage a = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Advantage not found"));
        a.setTitle(request.getTitle());
        a.setDescription(request.getDescription());
    }

    @Override
    public void delete(UUID id) {
        repository.deleteById(id);
    }

    private AdvantageResponse map(Advantage a) {
        AdvantageResponse r = new AdvantageResponse();
        r.setId(a.getId());
        r.setTitle(a.getTitle());
        r.setDescription(a.getDescription());
        return r;
    }
}
