package com.agrofores.paltform.user.model.dto;

import com.agrofores.paltform.auth.model.dto.AuthResponse;
import com.agrofores.paltform.auth.model.dto.AuthResponseData;
import com.agrofores.paltform.common.dto.ApiResponse;
import com.agrofores.paltform.user.model.data.UserResponseData;
import com.agrofores.paltform.user.model.data.UserRole;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class UserResponse extends ApiResponse<UserResponseData> {
    private String id;
    private String fullName;
    private String email;
    private String password;
    private UserRole role;
    private String countryName;
    private boolean hasPermission;
}
