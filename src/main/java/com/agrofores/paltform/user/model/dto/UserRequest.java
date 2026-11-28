package com.agrofores.paltform.user.model.dto;

import com.agrofores.paltform.user.model.data.UserRole;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
public class UserRequest {
    private String fullName;
    private String email;
    private String password;
    private UserRole role;
    private UUID countryID;
}
