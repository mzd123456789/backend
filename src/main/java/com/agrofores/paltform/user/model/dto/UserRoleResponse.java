package com.agrofores.paltform.user.model.dto;

import com.agrofores.paltform.common.dto.ApiResponse;
import com.agrofores.paltform.user.model.data.UserResponseData;
import com.agrofores.paltform.user.model.data.UserRole;
import lombok.Builder;
import lombok.Data;

import java.util.UUID;

@Data
@Builder
public class UserRoleResponse extends ApiResponse<UserResponseData> {
    private UUID id;
    private String fullName;
    private String email;
    private UserRole userRole;
}
