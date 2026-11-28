package com.agrofores.paltform.user.model.data;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class UserResponseData {
    private String id;
    private String fullName;
    private String email;
    private String password;
    private UserRole role;
    private String country;

}
