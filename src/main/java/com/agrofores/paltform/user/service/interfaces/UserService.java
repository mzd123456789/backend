package com.agrofores.paltform.user.service.interfaces;

import com.agrofores.paltform.user.model.data.UserDetailResponseData;
import com.agrofores.paltform.user.model.dto.UserRequest;
import com.agrofores.paltform.user.model.dto.UserResponse;
import com.agrofores.paltform.user.model.dto.UserRoleResponse;

import java.util.List;
import java.util.UUID;

public interface UserService {

    UserResponse create(UserRequest request);

    UserResponse getById(UUID id);
    UserRoleResponse getUserRole(UUID id);

    List<UserResponse> getAll();

    UserResponse update(UUID id, UserRequest request);
    UserResponse setUserPermission(UUID id);
    UserDetailResponseData getUserDetail(UUID id);
    void delete(UUID id);
}