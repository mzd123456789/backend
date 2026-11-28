package com.agrofores.paltform.user.mapper;

import com.agrofores.paltform.location.mapper.LocationMapper;
import com.agrofores.paltform.user.model.dto.UserRequest;
import com.agrofores.paltform.user.model.dto.UserResponse;
import com.agrofores.paltform.user.model.entity.User;
import org.mapstruct.*;

@Mapper(componentModel = "spring",uses = {LocationMapper .class})
public interface UserMapper {


    @Mapping(source = "userRole", target = "role")
    @Mapping(target = "password", ignore = true)
    @Mapping(
            target = "countryName",
            expression = "java(user.getCountry() != null ? user.getCountry().getName() : null)"
    )
    UserResponse toResponse(User user);

    @Mapping(target = "createdAt", expression = "java(java.time.LocalDateTime.now())")
    @Mapping(target = "enabled", constant = "true")
    @Mapping(target = "locked", constant = "false")
    @Mapping(target = "userRole", source = "role")
    @Mapping(target = "country", ignore = true)
    User toEntity(UserRequest request);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "userRole", source = "role")
    void updateEntity(UserRequest request, @MappingTarget User user);


}