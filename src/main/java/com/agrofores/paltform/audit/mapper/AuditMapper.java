package com.agrofores.paltform.audit.mapper;

import com.agrofores.paltform.audit.model.dto.AuditResponse;
import com.agrofores.paltform.audit.model.entity.AuditLog;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface AuditMapper {

    @Mapping(target = "userId", source = "auditLog.user.id")
    @Mapping(target = "fullName", source = "auditLog.user.fullName")
    AuditResponse toResponse(AuditLog auditLog);

    List<AuditResponse> toResponse(List<AuditLog> logs);

}