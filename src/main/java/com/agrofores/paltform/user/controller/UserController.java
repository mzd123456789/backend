package com.agrofores.paltform.user.controller;

import com.agrofores.paltform.common.dto.ApiResponse;
import com.agrofores.paltform.user.model.data.UserDetailResponseData;
import com.agrofores.paltform.user.model.dto.UserRequest;
import com.agrofores.paltform.user.model.dto.UserResponse;
import com.agrofores.paltform.user.model.dto.UserRoleResponse;
import com.agrofores.paltform.user.model.entity.User;
import com.agrofores.paltform.user.service.interfaces.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping
    public ResponseEntity<ApiResponse<UserResponse>> create(
            @Valid @RequestBody UserRequest request
    ) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success(userService.create(request),"Create User Successful"));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<UserResponse>> getById(
            @PathVariable UUID id
    ) {
        return ResponseEntity.ok(ApiResponse.success(userService.getById(id),"Successful Get The User"));
    }

    @PutMapping("/{id}/permission")
    public ResponseEntity<ApiResponse<UserResponse>> setPermission(
            @PathVariable UUID id
    ) {
        return ResponseEntity.ok(ApiResponse.success(userService.setUserPermission(id),"Successful Get The User"));
    }

    @GetMapping("/role")
    public ResponseEntity<ApiResponse<UserRoleResponse>> getUserRole(

    ) {
        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        User userDetails =
                (User) authentication.getPrincipal();
        System.out.println(userDetails.getId());
        return ResponseEntity.ok(ApiResponse.success(userService.getUserRole(userDetails.getId()),"Successful Get The User"));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<UserResponse>>> getAll() {
        return ResponseEntity.ok(ApiResponse.success(userService.getAll(),"Successful List User"));
    }
    @GetMapping("/detail/{id}")
    public ResponseEntity<ApiResponse<UserDetailResponseData>> getUserDetail(@PathVariable UUID id) {
        return ResponseEntity.ok(ApiResponse.success(userService.getUserDetail(id),"Successful List User"));
    }

    @GetMapping("/profile")
    public ResponseEntity<ApiResponse<UserDetailResponseData>> getUserP() {
        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        User userDetails =
                (User) authentication.getPrincipal();
        System.out.println(userDetails.getId());
        return ResponseEntity.ok(ApiResponse.success(userService.getUserDetail(userDetails.getId()),"Successful List User"));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<UserResponse>> update(
            @PathVariable UUID id,
            @Valid @RequestBody UserRequest request
    ) {
        return ResponseEntity.ok(ApiResponse.success(userService.update(id, request),"Successful Update User"));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(
            @PathVariable UUID id
    ) {
        userService.delete(id);
        return ResponseEntity.ok(
                ApiResponse.success(null, "User deleted successfully")
        );
    }
}
