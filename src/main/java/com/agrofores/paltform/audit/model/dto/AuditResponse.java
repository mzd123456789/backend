package com.agrofores.paltform.audit.model.dto;

import com.agrofores.paltform.audit.model.entity.AuditAction;
import com.agrofores.paltform.audit.model.entity.AuditModule;
import com.agrofores.paltform.audit.model.entity.AuditStatus;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
public class AuditResponse {

    private UUID id;

    private String username;

    private String userId;

    private AuditModule module;

    private AuditAction action;

    private String description;

    private String entityId;

    private String entityType;

    private String endpoint;

    private String fullName;

    private String method;

    private String ipAddress;



    private AuditStatus status;

    private LocalDateTime createdAt;
}
