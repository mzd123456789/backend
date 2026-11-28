package com.agrofores.paltform.audit.service;

import com.agrofores.paltform.audit.mapper.AuditMapper;
import com.agrofores.paltform.audit.model.dto.AuditResponse;
import com.agrofores.paltform.audit.model.entity.AuditLog;
import com.agrofores.paltform.audit.repository.AuditRepository;
import com.agrofores.paltform.audit.service.interfaces.AuditService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AuditServiceImpl implements AuditService {

    private final AuditRepository repository;
    private final AuditMapper mapper;

    @Override
    public void save(AuditLog auditLog) {

        repository.save(auditLog);

    }

    @Override
    public List<AuditResponse> getAll() {

        return repository.findAll()
                .stream().map(mapper::toResponse).toList();

    }

}
