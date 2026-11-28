package com.agrofores.paltform.audit.controller;

import com.agrofores.paltform.audit.model.dto.AuditResponse;
import com.agrofores.paltform.audit.service.interfaces.AuditService;
import com.agrofores.paltform.common.dto.ApiResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/audit")
public class AuditController {

    private final AuditService AuditService;

    public AuditController(AuditService auditService) {
        AuditService = auditService;
    }

    @GetMapping
    public ApiResponse<List<AuditResponse>> getAll() {

        return ApiResponse.success(AuditService.getAll(),"Audits Loaded Successfully");

    }
}
