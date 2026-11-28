package com.agrofores.paltform.agroforestry.service;

import com.agrofores.paltform.agroforestry.model.dto.request.PracticeRequest;
import com.agrofores.paltform.agroforestry.model.dto.response.PracticeResponse;
import com.agrofores.paltform.agroforestry.model.entity.Practice;
import com.agrofores.paltform.agroforestry.repository.PracticeRepository;
import com.agrofores.paltform.agroforestry.service.interfaces.PracticeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class PracticeServiceImpl implements PracticeService {

    private final PracticeRepository repository;

    @Override
    public UUID create(PracticeRequest request) {
        Practice p = new Practice();
        p.setName(request.getName());
        p.setCategory(request.getCategory());
        repository.save(p);
        return p.getId();
    }

    @Override
    @Transactional(readOnly = true)
    public PracticeResponse getById(UUID id) {
        Practice p = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Practice not found"));
        return map(p);
    }

    @Override
    @Transactional(readOnly = true)
    public List<PracticeResponse> getAll() {
        return repository.findAll()
                .stream()
                .map(this::map)
                .toList();
    }

    @Override
    public void update(UUID id, PracticeRequest request) {
        Practice p = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Practice not found"));
        p.setName(request.getName());
        p.setCategory(request.getCategory());
    }

    @Override
    public void delete(UUID id) {
        repository.deleteById(id);
    }

    private PracticeResponse map(Practice p) {
        PracticeResponse r = new PracticeResponse();
        r.setId(p.getId());
        r.setName(p.getName());
        r.setCategory(p.getCategory());
        return r;
    }
}