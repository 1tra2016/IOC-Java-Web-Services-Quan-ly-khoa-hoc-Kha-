package com.example.coursems.mapper;

import com.example.coursems.dto.user.RegisterDTO;
import org.mapstruct.Mapper;
import com.example.coursems.dto.user.UserResponse;
import com.example.coursems.entity.User;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface UserMapper {
    UserResponse toResponseDTO(User user);

    User toEntity(RegisterDTO dto);
}