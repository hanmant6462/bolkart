package com.bolkart.service.mapper;

import com.bolkart.common.dto.UserDto;
import com.bolkart.common.dto.UserRegistrationDto;
import com.bolkart.data.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface UserMapper {
    UserDto toDto(User user);
    
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "role", ignore = true)
    @Mapping(target = "addresses", ignore = true)
    @Mapping(target = "authorities", ignore = true)
    User toEntity(UserRegistrationDto dto);
}
