package com.agrofores.paltform.audit.service.interfaces;

import com.agrofores.paltform.audit.model.dto.AuditResponse;
import com.agrofores.paltform.audit.model.entity.AuditLog;

import java.util.List;

public interface AuditService {

    void save(AuditLog auditLog);

    List<AuditResponse> getAll();

}
