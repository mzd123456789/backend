package com.agrofores.paltform.user.model.data;

import com.agrofores.paltform.audit.model.dto.AuditResponse;
import lombok.Builder;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
@Builder
public class UserDetailResponseData {
    private String id;
    private String fullName;
    private String email;
    private UserRole role;
    private String country;
    private int numberOfSystems;
    private List<AuditResponse> audits;

}
