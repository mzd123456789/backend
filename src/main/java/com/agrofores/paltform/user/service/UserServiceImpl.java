package com.agrofores.paltform.user.service;

import com.agrofores.paltform.agroforestry.model.entity.AgroforestrySystem;
import com.agrofores.paltform.agroforestry.repository.AgroforestrySystemRepository;
import com.agrofores.paltform.audit.annotation.Auditable;
import com.agrofores.paltform.audit.mapper.AuditMapper;
import com.agrofores.paltform.audit.model.dto.AuditResponse;
import com.agrofores.paltform.audit.model.entity.AuditAction;
import com.agrofores.paltform.audit.model.entity.AuditLog;
import com.agrofores.paltform.audit.model.entity.AuditModule;
import com.agrofores.paltform.audit.repository.AuditRepository;
import com.agrofores.paltform.common.exception.BusinessException;
import com.agrofores.paltform.common.exception.NotFoundException;
import com.agrofores.paltform.location.model.entity.Country;
import com.agrofores.paltform.location.repository.CountryRepository;
import com.agrofores.paltform.user.mapper.UserMapper;
import com.agrofores.paltform.user.model.data.UserDetailResponseData;
import com.agrofores.paltform.user.model.data.UserRole;
import com.agrofores.paltform.user.model.dto.UserRequest;
import com.agrofores.paltform.user.model.dto.UserResponse;
import com.agrofores.paltform.user.model.dto.UserRoleResponse;
import com.agrofores.paltform.user.model.entity.User;
import com.agrofores.paltform.user.repository.UserRepository;
import com.agrofores.paltform.user.service.interfaces.UserService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final CountryRepository countryRepository;
    private final AgroforestrySystemRepository agroforestrySystemRepository;
    private final AuditRepository auditRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuditMapper auditMapper;
    private final UserMapper userMapper;

    @Override
    @Auditable(
            action = AuditAction.CREATE,
            module = AuditModule.USER,
            description = "Create new user"
    )
    public UserResponse create(UserRequest request) {

        if (userRepository.existsByEmail(request.getEmail())) {
            throw new BusinessException("Email already exists");
        }

        Country country = countryRepository.findById(request.getCountryID())
                .orElse(null);

        User user = userMapper.toEntity(request);
        user.setCountry(country);
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setHasPermission(request.getRole() == UserRole.ADMIN);
        user.setCreatedAt(LocalDateTime.now());

        return userMapper.toResponse(userRepository.save(user));
    }

    @Override
    public UserResponse getById(UUID id) {
        return userRepository.findById(id)
                .map(userMapper::toResponse)
                .orElseThrow(() -> new NotFoundException("User not found"));
    }
    @Override

    public UserRoleResponse getUserRole(UUID userID) {
        User user=  userRepository.findById(userID)
                .orElseThrow(() -> new NotFoundException("User not found"));
        UserRoleResponse userRoleResponse= UserRoleResponse.builder()
                .userRole(user.getUserRole())
                .email(user.getEmail())
                .fullName(user.getFullName())
                .id(user.getId())
                .build();
        return userRoleResponse;
    }



    @Override
    public List<UserResponse> getAll() {
        return userRepository.findAll()
                .stream()
                .map(userMapper::toResponse)
                .toList();
    }

    @Override
    @Auditable(
            action = AuditAction.UPDATE,
            module = AuditModule.USER,
            description = "Update user infos"
    )
    public UserResponse update(UUID id, UserRequest request) {

        User user = userRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("User not found"));

        if (request.getCountryID() != null) {
            Country country = countryRepository.findById(request.getCountryID())
                    .orElse(null);
            user.setCountry(country);
        }

        userMapper.updateEntity(request, user);

        if (request.getPassword() != null && !request.getPassword().isBlank()) {
            user.setPassword(passwordEncoder.encode(request.getPassword()));
        }

        return userMapper.toResponse(userRepository.save(user));
    }

    @Override
    @Auditable(
            action = AuditAction.DELETE,
            module = AuditModule.USER,
            description = "Delete User"
    )
    public void delete(UUID id) {

        if (!userRepository.existsById(id)) {
            throw new NotFoundException("User not found");
        }

        userRepository.deleteById(id);
    }
    @Override
    @Transactional
    public UserResponse setUserPermission(UUID id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("User not found"));
        user.setHasPermission(true);
        return userMapper.toResponse(userRepository.save(user));
    }


    @Override
    public UserDetailResponseData getUserDetail(UUID id) {

            User user = userRepository.findById(id)
                    .orElseThrow(() -> new NotFoundException("User not found"));

            List<AgroforestrySystem> systems =
                    agroforestrySystemRepository.findAllByUserIdWithLocation(id);

            List<AuditLog> auditLogs =
                    auditRepository.findAllByUser_Id(id);

            List<AuditResponse> audits = auditLogs.stream()
                    .map(auditMapper::toResponse)
                    .toList();

            return UserDetailResponseData.builder()
                    .id(user.getId().toString())
                    .fullName(user.getFullName())
                    .email(user.getEmail())
                    .role(user.getUserRole())
                    .country(user.getCountry() != null
                            ? user.getCountry().getName()
                            : null)
                    .numberOfSystems(systems.size())
                    .audits(audits)
                    .build();
    }

}
